package cesim.codesystems.domain.usecases.dependencies.Observations;

import cesim.codesystems.domain.entities.Observation;

public interface CreateObservationService {
    Observation create(Observation observation);
}
