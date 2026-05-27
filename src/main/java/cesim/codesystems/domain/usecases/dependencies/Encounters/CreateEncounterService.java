package cesim.codesystems.domain.usecases.dependencies.Encounters;

import cesim.codesystems.domain.entities.Encounter;

public interface CreateEncounterService {
    Encounter create(Encounter encounter);
}
