package cesim.codesystems.domain.entities;

import java.time.LocalDateTime;
import java.util.List;

public record MedicationRequest(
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
        String intent,
        String priority,
        CodeableConcept medicationCodeableConcept,
        Reference subject,
        Reference encounter,
        LocalDateTime authoredOn,
        Reference requester,
        List<CodeableConcept> reasonCode,
        List<Reference> reasonReference,
        String note
) {
}
