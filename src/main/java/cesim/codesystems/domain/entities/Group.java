package cesim.codesystems.domain.entities;

import java.util.List;

public record Group(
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
    String type,
    Boolean actual,
    CodeableConcept code,
    String name,
    Integer quantity,
    List<Member> member,
    List<Characteristic> characteristic
) { }
