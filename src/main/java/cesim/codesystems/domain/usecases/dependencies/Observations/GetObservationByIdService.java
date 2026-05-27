package cesim.codesystems.domain.usecases.dependencies.Observations;

import cesim.codesystems.domain.entities.Observation;

public interface GetObservationByIdService {
    Observation getById(String id);
}
