package cesim.codesystems.domain.usecases.dependencies.RelatedPersons;

import cesim.codesystems.domain.entities.RelatedPerson;

public interface CreateRelatedPersonService {
    RelatedPerson create(RelatedPerson relatedPerson);
}
