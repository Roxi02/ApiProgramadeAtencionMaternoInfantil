package cesim.codesystems.domain.entities;

import java.time.LocalDateTime;
import java.util.List;

public record Encounter(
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
        List<CodeableConcept> type,
        CodeableConcept serviceType,
        Reference subject,
        List<Reference> participant,
        Period actualPeriod,
        LocalDateTime plannedStartDate,
        LocalDateTime plannedEndDate,
        List<Reference> reason,
        List<Reference> diagnosis,
        Reference partOf,
        String note
) {
}
