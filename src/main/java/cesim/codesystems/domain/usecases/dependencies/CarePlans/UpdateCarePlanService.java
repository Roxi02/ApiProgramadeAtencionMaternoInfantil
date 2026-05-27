package cesim.codesystems.domain.usecases.dependencies.CarePlans;

import cesim.codesystems.domain.entities.CarePlan;

public interface UpdateCarePlanService {
    CarePlan update(String id, CarePlan carePlan);
}
