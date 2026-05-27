package cesim.codesystems.domain.entities;

import java.time.LocalDateTime;
import java.util.List;

public record Condition(
        Meta meta,
        String implicitRules,
        String language,
        Narrative text,
        List<Resource> contained,
        List<Extension> extension,
        List<Extension> modifierExtension,
        String resourceType,
        List<Identifier> identifier,
        String clinicalStatus,
        String verificationStatus,
        List<CodeableConcept> category,
        CodeableConcept severity,
        CodeableConcept code,
        List<CodeableConcept> bodySite,
        Reference subject,
        Reference encounter,
        LocalDateTime onsetDateTime,
        LocalDateTime abatementDateTime,
        LocalDateTime recordedDate,
        List<Reference> recorder,
        List<Reference> asserter,
        List<CodeableConcept> stage,
        List<CodeableConcept> evidence,
        String note
) {
}
