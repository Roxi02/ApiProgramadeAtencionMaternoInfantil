package cesim.codesystems.infrastructure.services.CarePlans;

import cesim.codesystems.domain.entities.CarePlan;
import cesim.codesystems.domain.usecases.dependencies.CarePlans.UpdateCarePlanService;
import cesim.codesystems.infrastructure.models.CarePlanModel;
import cesim.codesystems.infrastructure.repository.CarePlanRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PostgresUpdateCarePlan implements UpdateCarePlanService {
    private final CarePlanRepository carePlanRepository;

    @Override
    public CarePlan update(String id, CarePlan carePlan) {
        CarePlanModel existing = carePlanRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("CarePlan not found with id: " + id));
        existing.setResource(carePlan);
        return carePlanRepository.save(existing).getResource();
    }
}
