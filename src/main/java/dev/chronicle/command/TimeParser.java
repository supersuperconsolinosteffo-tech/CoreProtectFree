package dev.chronicle.command;

import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Parses CoreProtect-compatible relative time expressions into an absolute window.
 *
 * <p>Accepted forms: {@code 2w,5d,7h,2m,10s}, {@code 5d2h}, {@code 2.50h}, {@code 6mo},
 * and the range form {@code 1h-2h} meaning "between one and two hours ago".</p>
 */
public final class TimeParser {

    /** A resolved window in epoch milliseconds. */
    public record Window(long from, long to) {
        public long durationMs() {
            return to - from;
        }
    }

    private static final Pattern PART = Pattern.compile("(\\d+(?:\\.\\d+)?)(mo|w|d|h|m|s)");

    private TimeParser() {
    }

    public static Window parse(String input, long now) {
        if (input == null || input.isBlank()) {
            return new Window(0L, now);
        }
        String text = input.trim().toLowerCase(Locale.ROOT);
        int dash = text.indexOf('-');
        if (dash > 0 && dash < text.length() - 1) {
            long near = parseDuration(text.substring(0, dash));
            long far = parseDuration(text.substring(dash + 1));
            if (near < 0 || far < 0) {
                throw new IllegalArgumentException("invalid time range: " + input);
            }
            long lo = Math.min(near, far);
            long hi = Math.max(near, far);
            return new Window(now - hi, now - lo);
        }
        long duration = parseDuration(text);
        if (duration < 0) {
            throw new IllegalArgumentException("invalid time expression: " + input);
        }
        return new Window(now - duration, now);
    }

    /** Returns milliseconds, or -1 when the expression cannot be parsed. */
    public static long parseDuration(String text) {
        if (text == null || text.isBlank()) {
            return -1;
        }
        String cleaned = text.trim().toLowerCase(Locale.ROOT).replace(",", "");
        Matcher matcher = PART.matcher(cleaned);
        long total = 0;
        int consumed = 0;
        boolean any = false;
        while (matcher.find()) {
            if (matcher.start() != consumed) {
                return -1; // unexpected characters between parts
            }
            consumed = matcher.end();
            any = true;
            double value;
            try {
                value = Double.parseDouble(matcher.group(1));
            } catch (NumberFormatException e) {
                return -1;
            }
            total += (long) (value * unitMillis(matcher.group(2)));
        }
        if (!any || consumed != cleaned.length()) {
            return -1;
        }
        return total;
    }

    private static long unitMillis(String unit) {
        return switch (unit) {
            case "mo" -> 30L * 24 * 60 * 60 * 1000;
            case "w" -> 7L * 24 * 60 * 60 * 1000;
            case "d" -> 24L * 60 * 60 * 1000;
            case "h" -> 60L * 60 * 1000;
            case "m" -> 60L * 1000;
            case "s" -> 1000L;
            default -> 0L;
        };
    }

    public static String formatDuration(long millis) {
        if (millis < 1000) {
            return millis + "ms";
        }
        long seconds = millis / 1000;
        long days = seconds / 86400;
        long hours = (seconds % 86400) / 3600;
        long minutes = (seconds % 3600) / 60;
        long secs = seconds % 60;
        StringBuilder sb = new StringBuilder();
        if (days > 0) {
            sb.append(days).append('d');
        }
        if (hours > 0) {
            sb.append(hours).append('h');
        }
        if (minutes > 0) {
            sb.append(minutes).append('m');
        }
        if (secs > 0 || sb.length() == 0) {
            sb.append(secs).append('s');
        }
        return sb.toString();
    }
}
