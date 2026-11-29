package dev.chronicle.storage;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * A deliberately small fixed-ceiling connection pool.
 *
 * <p>Chronicle does not pull in a third party pooling library: the requirements here are
 * narrow (a hard ceiling, a borrow timeout, validation on borrow, and deterministic close)
 * and owning the code keeps the dependency surface and the shutdown semantics auditable.</p>
 */
public final class ConnectionPool implements AutoCloseable {

    private final String url;
    private final Properties props;
    private final int max;
    private final long borrowTimeoutMs;
    private final BlockingQueue<Connection> idle;
    private final AtomicInteger created = new AtomicInteger();
    private final List<Connection> all = new ArrayList<>();
    private volatile boolean closed;

    public ConnectionPool(String url, Properties props, int max, long borrowTimeoutMs) {
        this.url = url;
        this.props = props;
        this.max = Math.max(1, max);
        this.borrowTimeoutMs = borrowTimeoutMs;
        this.idle = new ArrayBlockingQueue<>(this.max);
    }

    private Connection open() throws SQLException {
        Connection c = DriverManager.getConnection(url, props);
        c.setAutoCommit(true);
        synchronized (all) {
            all.add(c);
        }
        return c;
    }

    public Connection borrow() throws SQLException {
        if (closed) {
            throw new SQLException("connection pool is closed");
        }
        Connection c = idle.poll();
        if (c != null) {
            if (isValid(c)) {
                return c;
            }
            discard(c);
        }
        // Create lazily up to the ceiling.
        while (true) {
            int n = created.get();
            if (n < max) {
                if (created.compareAndSet(n, n + 1)) {
                    try {
                        return open();
                    } catch (SQLException e) {
                        created.decrementAndGet();
                        throw e;
                    }
                }
            } else {
                break;
            }
        }
        try {
            c = idle.poll(borrowTimeoutMs, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new SQLException("interrupted while waiting for a connection", e);
        }
        if (c == null) {
            throw new SQLException("timed out waiting for a database connection after "
                    + borrowTimeoutMs + "ms (pool ceiling " + max + ")");
        }
        if (!isValid(c)) {
            discard(c);
            created.incrementAndGet();
            return open();
        }
        return c;
    }

    private boolean isValid(Connection c) {
        try {
            return !c.isClosed() && c.isValid(2);
        } catch (SQLException e) {
            return false;
        }
    }

    private void discard(Connection c) {
        created.decrementAndGet();
        synchronized (all) {
            all.remove(c);
        }
        try {
            c.close();
        } catch (SQLException ignored) {
            // Closing a broken connection is best effort.
        }
    }

    public void release(Connection c) {
        if (c == null) {
            return;
        }
        if (closed) {
            discard(c);
            return;
        }
        try {
            if (!c.getAutoCommit()) {
                c.rollback();
                c.setAutoCommit(true);
            }
        } catch (SQLException e) {
            discard(c);
            return;
        }
        if (!idle.offer(c)) {
            discard(c);
        }
    }

    public int size() {
        return created.get();
    }

    public int idleCount() {
        return idle.size();
    }

    @Override
    public void close() {
        closed = true;
        List<Connection> copy;
        synchronized (all) {
            copy = new ArrayList<>(all);
            all.clear();
        }
        for (Connection c : copy) {
            try {
                c.close();
            } catch (SQLException ignored) {
                // Best effort during shutdown.
            }
        }
        idle.clear();
        created.set(0);
    }
}
