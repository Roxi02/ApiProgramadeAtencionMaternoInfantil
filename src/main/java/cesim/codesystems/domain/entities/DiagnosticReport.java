package cesim.codesystems.domain.entities;

import java.time.LocalDateTime;
import java.util.List;

public record DiagnosticReport(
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
        List<CodeableConcept> category,
        CodeableConcept code,
        Reference subject,
        Reference encounter,
        LocalDateTime effectiveDateTime,
        LocalDateTime issued,
        List<Reference> performer,
        List<Reference> result,
        String conclusion
) {
}
