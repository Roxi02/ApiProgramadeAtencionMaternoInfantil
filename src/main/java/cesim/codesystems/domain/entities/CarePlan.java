package cesim.codesystems.domain.entities;

import java.time.LocalDateTime;
import java.util.List;

public record CarePlan(
        Meta meta,
        String implicitRules,
        String language,
        Narrative text,
        List<Resource> contained,
        List<Extension> extension,
        List<Extension> modifierExtension,
        String resourceType,
        List<Identifier> identifier,
        String status,
        String intent,
        List<CodeableConcept> category,
        String title,
        String description,
        Reference subject,
        Reference encounter,
        Period period,
        LocalDateTime created,
        List<Reference> contributor,
        List<Reference> careTeam,
        List<Reference> addresses,
        List<Reference> supportingInfo,
        List<Reference> goal,
        String note
) {
}
