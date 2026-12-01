package dev.chronicle.storage;

import java.io.File;
import java.net.URL;
import java.net.URLClassLoader;
import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.DriverPropertyInfo;
import java.sql.SQLException;
import java.sql.SQLFeatureNotSupportedException;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import java.util.logging.Logger;

/**
 * Makes a JDBC driver available to {@link DriverManager} for a server-engine connection.
 *
 * <p>Chronicle bundles the SQLite driver and deliberately does not shade a MySQL one: a
 * second copy would add megabytes and a second driver registration. The documented remedy
 * for a server without a driver used to be "place a jar in the server's libraries", which
 * an administrator cannot always do on a hosted server. This class makes that remedy
 * actionable inside the plugin's own data folder.</p>
 *
 * <p>Order of resolution:</p>
 * <ol>
 *   <li>A driver class already visible to the plugin/server class loader. This is the
 *       normal case and costs nothing.</li>
 *   <li>Any {@code *.jar} in {@code plugins/Chronicle/lib/}, loaded through a child
 *       {@link URLClassLoader} whose parent is the plugin's loader.</li>
 * </ol>
 *
 * <p>A driver loaded from a child loader must be wrapped before registration:
 * {@code DriverManager} refuses to hand out a driver whose class is not loadable by the
 * caller's loader, so registering the foreign instance directly would appear to succeed
 * and then fail with "No suitable driver". {@link Shim} is loaded by this class's loader
 * and delegates every call.</p>
 *
 * <p>Nothing here weakens validation: the driver still performs the real handshake, and a
 * failure to find one is reported with the exact directory that was searched.</p>
 */
final class JdbcDrivers {

    private static final String[] CANDIDATES = {
        "com.mysql.cj.jdbc.Driver",
        "org.mariadb.jdbc.Driver",
        "com.mysql.jdbc.Driver",
    };

    private static volatile URLClassLoader libLoader;
    private static volatile String loadedFrom;

    private JdbcDrivers() {
    }

    /** The jar a driver was loaded from, or {@code null} when the server supplied it. */
    static String loadedFrom() {
        return loadedFrom;
    }

    /**
     * Ensures a driver accepts {@code url}, loading one from {@code libDir} if needed.
     *
     * @throws SQLException when no driver can be found, naming the directory searched
     */
    static void ensure(Logger log, String url, File libDir) throws SQLException {
        for (String cn : CANDIDATES) {
            try {
                Class<?> c = Class.forName(cn);
                Driver d = (Driver) c.getDeclaredConstructor().newInstance();
                if (d.acceptsURL(url)) {
                    // Already visible. Register defensively: a plugin loader does not
                    // always see the server library's META-INF/services entries.
                    register(d);
                    return;
                }
            } catch (Throwable ignored) {
                // Try the next known driver class.
            }
        }
        if (loadFromLib(log, url, libDir)) {
            return;
        }
        throw new SQLException("no MySQL/MariaDB JDBC driver is available for " + url
                + ". Place a MySQL Connector/J or MariaDB Connector/J jar in "
                + (libDir == null ? "plugins/Chronicle/lib/" : libDir.getAbsolutePath())
                + " and restart, or use database.type: sqlite."
                + " Chronicle does not bundle a MySQL driver.");
    }

    private static boolean loadFromLib(Logger log, String url, File libDir) {
        if (libDir == null || !libDir.isDirectory()) {
            return false;
        }
        File[] jars = libDir.listFiles((d, n) -> n.toLowerCase(java.util.Locale.ROOT)
                .endsWith(".jar"));
        if (jars == null || jars.length == 0) {
            return false;
        }
        java.util.Arrays.sort(jars);
        List<URL> urls = new ArrayList<>();
        for (File f : jars) {
            try {
                urls.add(f.toURI().toURL());
            } catch (Exception e) {
                log.warning("Chronicle: ignoring unreadable driver jar " + f + ": " + e);
            }
        }
        if (urls.isEmpty()) {
            return false;
        }
        URLClassLoader loader = new URLClassLoader("chronicle-jdbc",
                urls.toArray(new URL[0]), JdbcDrivers.class.getClassLoader());
        for (String cn : CANDIDATES) {
            try {
                Class<?> c = Class.forName(cn, true, loader);
                Driver d = (Driver) c.getDeclaredConstructor().newInstance();
                if (!d.acceptsURL(url)) {
                    continue;
                }
                register(new Shim(d));
                libLoader = loader;
                loadedFrom = cn + " from " + libDir.getAbsolutePath();
                log.info("Chronicle: loaded JDBC driver " + loadedFrom);
                return true;
            } catch (Throwable ignored) {
                // Try the next candidate in this loader.
            }
        }
        try {
            loader.close();
        } catch (Exception ignored) {
            // Nothing was registered from it.
        }
        return false;
    }

    private static void register(Driver d) throws SQLException {
        for (java.util.Enumeration<Driver> e = DriverManager.getDrivers(); e.hasMoreElements();) {
            Driver existing = e.nextElement();
            if (existing.getClass().getName().equals(d.getClass().getName())) {
                return;
            }
        }
        DriverManager.registerDriver(d);
    }

    /** Releases a loader opened for a driver jar. Safe to call when none was opened. */
    static void closeLibLoader() {
        URLClassLoader l = libLoader;
        libLoader = null;
        loadedFrom = null;
        if (l != null) {
            try {
                l.close();
            } catch (Exception ignored) {
                // Closing is best-effort; the JVM is shutting down.
            }
        }
    }

    /** Delegates to a driver loaded by a child class loader. */
    private static final class Shim implements Driver {
        private final Driver delegate;

        Shim(Driver delegate) {
            this.delegate = delegate;
        }

        @Override
        public Connection connect(String url, Properties info) throws SQLException {
            return delegate.connect(url, info);
        }

        @Override
        public boolean acceptsURL(String url) throws SQLException {
            return delegate.acceptsURL(url);
        }

        @Override
        public DriverPropertyInfo[] getPropertyInfo(String url, Properties info)
                throws SQLException {
            return delegate.getPropertyInfo(url, info);
        }

        @Override
        public int getMajorVersion() {
            return delegate.getMajorVersion();
        }

        @Override
        public int getMinorVersion() {
            return delegate.getMinorVersion();
        }

        @Override
        public boolean jdbcCompliant() {
            return delegate.jdbcCompliant();
        }

        @Override
        public Logger getParentLogger() throws SQLFeatureNotSupportedException {
            return delegate.getParentLogger();
        }
    }
}
