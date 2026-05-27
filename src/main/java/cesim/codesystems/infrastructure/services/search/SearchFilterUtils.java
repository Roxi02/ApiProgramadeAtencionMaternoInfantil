package cesim.codesystems.infrastructure.services.search;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;

public final class SearchFilterUtils {
    private SearchFilterUtils() {
    }

    public static boolean matchesSubject(String requested, String actual) {
        if (requested == null || requested.isBlank()) {
            return true;
        }
        return actual != null && requested.equalsIgnoreCase(actual);
    }

    public static boolean matchesStatus(String requested, String actual) {
        if (requested == null || requested.isBlank()) {
            return true;
        }
        return actual != null && requested.equalsIgnoreCase(actual);
    }

    public static boolean matchesRange(LocalDateTime candidate, LocalDateTime from, LocalDateTime to) {
        if (candidate == null) {
            return from == null && to == null;
        }
        if (from != null && candidate.isBefore(from)) {
            return false;
        }
        if (to != null && candidate.isAfter(to)) {
            return false;
        }
        return true;
    }

    public static LocalDateTime asLocalDateTime(Date date) {
        if (date == null) {
            return null;
        }
        return date.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
    }
}
