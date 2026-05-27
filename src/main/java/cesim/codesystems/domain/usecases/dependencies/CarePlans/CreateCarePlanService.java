package cesim.codesystems.domain.usecases.dependencies.CarePlans;

import cesim.codesystems.domain.entities.CarePlan;

public interface CreateCarePlanService {
    CarePlan create(CarePlan carePlan);
}
