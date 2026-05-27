package cesim.codesystems.domain.entities;

public record Characteristic(
        CodeableConcept code,
        Boolean valueBoolean,
        CodeableConcept valueCodeableConcept,
        Quantity valueQuantity,
        Range valueRange,
        Reference valueReference,
        String valueString,
        Boolean exclude,
        Period period
) {}