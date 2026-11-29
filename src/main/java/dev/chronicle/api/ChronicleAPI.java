package dev.chronicle.api;

import dev.chronicle.query.EventRow;
import dev.chronicle.query.QuerySpec;
import dev.chronicle.recovery.ConflictPolicy;
import dev.chronicle.recovery.RecoveryPlan;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import org.bukkit.Location;

/**
 * Public developer API for Chronicle.
 *
 * <p><b>API version 1.</b> Within a major API version, existing methods keep their
 * signatures and semantics; new methods may be added. Breaking changes bump
 * {@link #API_VERSION}.</p>
 *
 * <p><b>Threading contract:</b></p>
 * <ul>
 *   <li>Every {@code CompletableFuture} method runs its database work off the server thread
 *       and completes on a Chronicle worker. Never block on the returned future from the
 *       server thread.</li>
 *   <li>{@link #log} is safe to call from any thread and never blocks on I/O.</li>
 *   <li>{@link #scheduleRollback} and {@link #scheduleRestore} must be called from the
 *       server thread because they start a scheduler-driven task.</li>
 * </ul>
 */
public interface ChronicleAPI {

    int API_VERSION = 1;

    /** Asynchronous historical query. */
    CompletableFuture<List<EventRow>> query(QuerySpec spec);

    /** Asynchronous match count. */
    CompletableFuture<Long> count(QuerySpec spec);

    /** Plans a recovery without changing the world; also serves as a dry-run preview. */
    CompletableFuture<RecoveryPlan> preview(QuerySpec spec, RecoveryPlan.Kind kind,
                                            ConflictPolicy policy);

    /**
     * Starts a rollback. Must be called on the server thread.
     *
     * @return the operation id, or -1 when nothing matched
     */
    long scheduleRollback(QuerySpec spec, ConflictPolicy policy, String actorName);

    /** Starts a restore. Must be called on the server thread. */
    long scheduleRestore(QuerySpec spec, ConflictPolicy policy, String actorName);

    /** Cancels a running operation. Safe from any thread. */
    boolean cancelOperation(long operationId);

    /** Status snapshot of an operation, or null when unknown. */
    OperationStatus operationStatus(long operationId);

    /**
     * Submits a custom record. Safe from any thread; never blocks.
     *
     * @param pluginName owning plugin, recorded as the actor
     * @param type       free-form event type, e.g. {@code "claim-created"}
     * @param location   world position the record refers to
     * @param message    optional searchable text
     * @param data       optional opaque payload, returned verbatim by queries
     */
    void log(String pluginName, String type, Location location, String message, byte[] data);

    /** Registers a listener for records as they are submitted. */
    void subscribe(LogSubscriber subscriber);

    void unsubscribe(LogSubscriber subscriber);

    /** Receives every record submitted through the pipeline. Called on the producer thread. */
    @FunctionalInterface
    interface LogSubscriber {
        void onRecord(EventRow row);
    }

    /** Immutable operation progress snapshot. */
    record OperationStatus(long id, String state, int applied, int total, boolean running) {
    }
}
