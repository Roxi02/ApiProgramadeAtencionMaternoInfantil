package cesim.codesystems.infrastructure.services.RelatedPersons;

import cesim.codesystems.domain.entities.RelatedPerson;
import cesim.codesystems.domain.usecases.dependencies.RelatedPersons.GetRelatedPersonByIdService;
import cesim.codesystems.infrastructure.models.RelatedPersonModel;
import cesim.codesystems.infrastructure.repository.RelatedPersonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PostgresGetRelatedPerson implements GetRelatedPersonByIdService {
    private final RelatedPersonRepository relatedPersonRepository;

    public RelatedPerson getById(String id) {
        RelatedPersonModel model = relatedPersonRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("RelatedPerson not found with id: " + id));
        return model.getResource();
    }
}
