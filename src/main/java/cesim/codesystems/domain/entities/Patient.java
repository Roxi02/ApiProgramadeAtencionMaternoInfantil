package cesim.codesystems.domain.entities;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public record Patient(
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
        List<HumanName> name,
        List<ContactPoint> telecom,
        Gender gender,
        LocalDate birthDate,
        Boolean deceasedBoolean,
        LocalDateTime deceasedDateTime,
        List<Address> address,
        CodeableConcept maritalStatus,
        Boolean multipleBirthBoolean,
        Integer multipleBirthInteger,
        List<Attachment> photo,
        List<Contact> contact,
        List<Communication> communication,
        List<Reference> generalPractitioner,
        Reference managingOrganization,
        List<Link> link
) {
}