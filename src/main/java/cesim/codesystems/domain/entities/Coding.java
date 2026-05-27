package cesim.codesystems.domain.entities;

public record Coding(
        String system,
        String version,
        String code,
        String display,
        Boolean userSelected) {
}
