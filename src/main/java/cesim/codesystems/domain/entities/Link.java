package cesim.codesystems.domain.entities;

public record Link(
        Reference other,
        LinkType type
) {
}