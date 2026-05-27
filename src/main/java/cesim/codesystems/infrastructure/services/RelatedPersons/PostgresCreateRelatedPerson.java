package cesim.codesystems.infrastructure.services.RelatedPersons;

import cesim.codesystems.domain.entities.RelatedPerson;
import cesim.codesystems.domain.usecases.dependencies.RelatedPersons.CreateRelatedPersonService;
import cesim.codesystems.infrastructure.models.RelatedPersonModel;
import cesim.codesystems.infrastructure.repository.RelatedPersonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PostgresCreateRelatedPerson implements CreateRelatedPersonService {
    final RelatedPersonRepository relatedPersonRepository;

    @Override
    public RelatedPerson create(RelatedPerson relatedPerson) {
        try {
            RelatedPersonModel model = RelatedPersonModel.builder()
                    .resource(relatedPerson)
                    .build();
            RelatedPersonModel savedModel = relatedPersonRepository.save(model);
            return savedModel.getResource();
        } catch (Exception e) {
            throw new RuntimeException("Error: ", e);
        }
    }
}
