package cesim.codesystems.infrastructure.services.CarePlans;

import cesim.codesystems.domain.entities.CarePlan;
import cesim.codesystems.domain.usecases.dependencies.CarePlans.CreateCarePlanService;
import cesim.codesystems.infrastructure.models.CarePlanModel;
import cesim.codesystems.infrastructure.repository.CarePlanRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PostgresCreateCarePlan implements CreateCarePlanService {
    final CarePlanRepository carePlanRepository;

    @Override
    public CarePlan create(CarePlan carePlan) {
        try {
            CarePlanModel model = CarePlanModel.builder()
                    .resource(carePlan)
                    .build();
            CarePlanModel savedModel = carePlanRepository.save(model);
            return savedModel.getResource();
        } catch (Exception e) {
            throw new RuntimeException("Error: ", e);
        }
    }
}
