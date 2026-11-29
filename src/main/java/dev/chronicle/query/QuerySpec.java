package dev.chronicle.query;

import dev.chronicle.model.Action;
import dev.chronicle.model.Category;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/**
 * A fully specified historical query.
 *
 * <p>Instances are produced by the command parser or the public API and are treated as
 * immutable once handed to the query engine. Every field maps to a bound SQL parameter;
 * no user supplied text is ever concatenated into SQL.</p>
 */
public final class QuerySpec {

    /** Explicit axis aligned box, e.g. from a WorldEdit selection. */
    public record Box(String world, int minX, int minY, int minZ, int maxX, int maxY, int maxZ) {
        public boolean contains(String w, int x, int y, int z) {
            return world.equals(w) && x >= minX && x <= maxX && y >= minY && y <= maxY
                    && z >= minZ && z <= maxZ;
        }

        public long volume() {
            return (long) (maxX - minX + 1) * (maxY - minY + 1) * (maxZ - minZ + 1);
        }
    }

    public final List<String> actors = new ArrayList<>();
    public final List<String> actorUuids = new ArrayList<>();
    public final List<String> excludeActors = new ArrayList<>();
    public final Set<Category> categories = new LinkedHashSet<>();
    public final Set<Action> actions = new LinkedHashSet<>();
    public final Set<String> includeMaterials = new LinkedHashSet<>();
    public final Set<String> excludeMaterials = new LinkedHashSet<>();
    public final List<String> textIncludePrefixes = new ArrayList<>();
    public final List<String> textExcludePrefixes = new ArrayList<>();

    public long timeFrom;
    public long timeTo;
    public String world;
    public String server;
    public Box box;
    public Integer radius;
    public Integer radiusY;
    public int centerX;
    public int centerY;
    public int centerZ;

    public int limit = 100;
    public int offset;
    public boolean newestFirst = true;
    public boolean includeReverted = true;
    public long operationId = -1L;

    /** Text search categories the prefix filters apply to. */
    public boolean textFilterApplies() {
        return !textIncludePrefixes.isEmpty() || !textExcludePrefixes.isEmpty();
    }

    public QuerySpec copy() {
        QuerySpec q = new QuerySpec();
        q.actors.addAll(actors);
        q.actorUuids.addAll(actorUuids);
        q.excludeActors.addAll(excludeActors);
        q.categories.addAll(categories);
        q.actions.addAll(actions);
        q.includeMaterials.addAll(includeMaterials);
        q.excludeMaterials.addAll(excludeMaterials);
        q.textIncludePrefixes.addAll(textIncludePrefixes);
        q.textExcludePrefixes.addAll(textExcludePrefixes);
        q.timeFrom = timeFrom;
        q.timeTo = timeTo;
        q.world = world;
        q.server = server;
        q.box = box;
        q.radius = radius;
        q.radiusY = radiusY;
        q.centerX = centerX;
        q.centerY = centerY;
        q.centerZ = centerZ;
        q.limit = limit;
        q.offset = offset;
        q.newestFirst = newestFirst;
        q.includeReverted = includeReverted;
        q.operationId = operationId;
        return q;
    }

    /** True when the query is constrained enough to avoid a full history scan. */
    public boolean isBounded() {
        return timeFrom > 0 || !actors.isEmpty() || !actorUuids.isEmpty() || box != null
                || radius != null || world != null || !categories.isEmpty()
                || !includeMaterials.isEmpty() || operationId >= 0;
    }

    public String describe() {
        StringBuilder sb = new StringBuilder();
        if (!actors.isEmpty()) {
            sb.append("u:").append(String.join(",", actors)).append(' ');
        }
        if (timeFrom > 0) {
            sb.append("since:").append(timeFrom).append(' ');
        }
        if (world != null) {
            sb.append("w:").append(world).append(' ');
        }
        if (radius != null) {
            sb.append("r:").append(radius).append(' ');
        }
        if (box != null) {
            sb.append("box:").append(box.world()).append(' ');
        }
        if (!categories.isEmpty()) {
            sb.append("a:").append(categories.stream().map(c -> c.key).toList()).append(' ');
        }
        if (!includeMaterials.isEmpty()) {
            sb.append("i:").append(String.join(",", includeMaterials)).append(' ');
        }
        if (!excludeMaterials.isEmpty()) {
            sb.append("e:").append(String.join(",", excludeMaterials)).append(' ');
        }
        return sb.toString().trim();
    }
}
