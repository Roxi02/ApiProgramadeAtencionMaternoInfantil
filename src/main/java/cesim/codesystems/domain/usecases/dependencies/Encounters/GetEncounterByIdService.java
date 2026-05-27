package cesim.codesystems.domain.usecases.dependencies.Encounters;

import cesim.codesystems.domain.entities.Encounter;

public interface GetEncounterByIdService {
    Encounter getById(String id);
}
