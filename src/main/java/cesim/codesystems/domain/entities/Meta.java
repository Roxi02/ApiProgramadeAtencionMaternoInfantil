package cesim.codesystems.domain.entities;

import java.time.Instant;
import java.util.List;

public record Meta(
        String versionId,
        Instant lastUpdated,
        String source,
        List<String> profile,
        List<Coding> security,
        List<Coding> tag
) {
}