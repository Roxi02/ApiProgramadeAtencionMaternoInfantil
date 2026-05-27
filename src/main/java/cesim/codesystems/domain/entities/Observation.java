package cesim.codesystems.domain.entities;

import java.time.LocalDateTime;
import java.util.List;

public record Observation(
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
        Period effectivePeriod,
        LocalDateTime issued,
        List<Reference> performer,
        Quantity<Double> valueQuantity,
        CodeableConcept valueCodeableConcept,
        String valueString,
        Boolean valueBoolean,
        Integer valueInteger,
        Range valueRange,
        CodeableConcept interpretation,
        String note
) {
}
