package cesim.codesystems.domain.entities;

import java.time.LocalDate;
import java.util.List;

public record RelatedPerson(
        Meta meta,
        String implicitRules,
        String language,
        Narrative text,
        List<Resource> contained,
        List<Extension> extension,
        List<Extension> modifierExtension,
        String resourceType,
        List<Identifier> identifier,
        Boolean active,
        Reference patient,
        List<CodeableConcept> relationship,
        List<HumanName> name,
        List<ContactPoint> telecom,
        Gender gender,
        LocalDate birthDate,
        List<Address> address,
        List<Attachment> photo,
        Period period,
        List<Communication> communication
) {
}
