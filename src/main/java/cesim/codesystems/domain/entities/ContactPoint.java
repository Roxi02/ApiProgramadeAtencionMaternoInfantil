package cesim.codesystems.domain.entities;

public record ContactPoint(
        ContactPoint.System system,
        String value,
        ContactPoint.Use use,
        Integer rank,
        Period period) {
    public enum System {
        PHONE("phone"),
        FAX("fax"),
        EMAIL("email"),
        PAGER("pager"),
        URL("url"),
        SMS("sms"),
        OTHER("other");

        private final String value;

        System(String value) {
            this.value = value;
        }

        public String getValue() {
            return value;
        }
    }

    public enum Use {
        HOME("home"),
        WORK("work"),
        TEMP("temp"),
        OLD("old"),
        BILLING("billing");

        private final String value;

        Use(String value) {
            this.value = value;
        }

        public String getValue() {
            return value;
        }
    }
}
