package cesim.codesystems.domain.entities;

public record Identifier(
        Identifier.Use use,
        CodeableConcept type,
        String system,
        String value,
        Period period,
        Reference assigner) {
    public enum Use {
        USUAL("usual"),
        OFFICIAL("official"),
        TEMP("temp"),
        SECONDARY("secondary");

        private final String value;

        Use(String value) {
            this.value = value;
        }

        public String getValue() {
            return value;
        }
    }
}
