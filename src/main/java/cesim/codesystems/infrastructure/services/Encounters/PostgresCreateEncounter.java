package cesim.codesystems.infrastructure.services.Encounters;

import cesim.codesystems.domain.entities.Encounter;
import cesim.codesystems.domain.usecases.dependencies.Encounters.CreateEncounterService;
import cesim.codesystems.infrastructure.models.EncounterModel;
import cesim.codesystems.infrastructure.repository.EncounterRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PostgresCreateEncounter implements CreateEncounterService {
    final EncounterRepository encounterRepository;

    @Override
    public Encounter create(Encounter encounter) {
        try {
            EncounterModel model = EncounterModel.builder()
                    .resource(encounter)
                    .build();
            EncounterModel savedModel = encounterRepository.save(model);
            return savedModel.getResource();
        } catch (Exception e) {
            throw new RuntimeException("Error: ", e);
        }
    }
}
