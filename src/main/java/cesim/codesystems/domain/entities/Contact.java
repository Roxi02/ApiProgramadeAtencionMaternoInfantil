package cesim.codesystems.domain.entities;

import java.util.List;

public record Contact(
        List<CodeableConcept> relationship,
        HumanName name,
        List<ContactPoint> telecom,
        Address address,
        Gender gender,
        Reference organization,
        Period period
) {
}