package cesim.codesystems.infrastructure.services.Encounters;

import cesim.codesystems.domain.entities.Encounter;
import cesim.codesystems.domain.usecases.dependencies.Encounters.GetEncounterByIdService;
import cesim.codesystems.infrastructure.models.EncounterModel;
import cesim.codesystems.infrastructure.repository.EncounterRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PostgresGetEncounter implements GetEncounterByIdService {
    private final EncounterRepository encounterRepository;

    public Encounter getById(String id) {
        EncounterModel model = encounterRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Encounter not found with id: " + id));
        return model.getResource();
    }
}
