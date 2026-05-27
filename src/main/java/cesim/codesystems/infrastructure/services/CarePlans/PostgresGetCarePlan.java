package cesim.codesystems.infrastructure.services.CarePlans;

import cesim.codesystems.domain.entities.CarePlan;
import cesim.codesystems.domain.usecases.dependencies.CarePlans.GetCarePlanByIdService;
import cesim.codesystems.infrastructure.models.CarePlanModel;
import cesim.codesystems.infrastructure.repository.CarePlanRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PostgresGetCarePlan implements GetCarePlanByIdService {
    private final CarePlanRepository carePlanRepository;

    public CarePlan getById(String id) {
        CarePlanModel model = carePlanRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("CarePlan not found with id: " + id));
        return model.getResource();
    }
}
