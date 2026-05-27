package cesim.codesystems.domain.entities;

public record Member(
        Reference entity,
        Period period,
        Boolean inactive
) {}
