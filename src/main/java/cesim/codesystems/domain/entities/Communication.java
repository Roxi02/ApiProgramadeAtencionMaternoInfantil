package cesim.codesystems.domain.entities;

public record Communication(
        CodeableConcept language,
        Boolean preferred
) {
}