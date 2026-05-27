package cesim.codesystems.domain.entities;

import java.time.LocalDateTime;
import java.util.List;

public record Composition(
        Meta meta,
        String implicitRules,
        String language,
        Narrative text,
        List<Resource> contained,
        List<Extension> extension,
        List<Extension> modifierExtension,
        String resourceType,
        List<Identifier> identifier,
        String status,
        CodeableConcept type,
        Reference subject,
        LocalDateTime date,
        List<Reference> author,
        String title,
        String note
) {
}
