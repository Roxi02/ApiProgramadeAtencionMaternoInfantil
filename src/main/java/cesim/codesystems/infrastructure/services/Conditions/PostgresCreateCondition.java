package cesim.codesystems.infrastructure.services.Conditions;

import cesim.codesystems.domain.entities.Condition;
import cesim.codesystems.domain.usecases.dependencies.Conditions.CreateConditionService;
import cesim.codesystems.infrastructure.models.ConditionModel;
import cesim.codesystems.infrastructure.repository.ConditionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PostgresCreateCondition implements CreateConditionService {
    final ConditionRepository conditionRepository;

    @Override
    public Condition create(Condition condition) {
        try {
            ConditionModel model = ConditionModel.builder()
                    .resource(condition)
                    .build();
            ConditionModel savedModel = conditionRepository.save(model);
            return savedModel.getResource();
        } catch (Exception e) {
            throw new RuntimeException("Error: ", e);
        }
    }
}
