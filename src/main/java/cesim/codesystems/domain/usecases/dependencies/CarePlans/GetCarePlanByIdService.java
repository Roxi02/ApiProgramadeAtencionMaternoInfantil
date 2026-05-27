package cesim.codesystems.domain.usecases.dependencies.CarePlans;

import cesim.codesystems.domain.entities.CarePlan;

public interface GetCarePlanByIdService {
    CarePlan getById(String id);
}
