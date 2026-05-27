package cesim.codesystems.infrastructure.services.Conditions;

import cesim.codesystems.domain.entities.Condition;
import cesim.codesystems.domain.usecases.dependencies.Conditions.GetConditionByIdService;
import cesim.codesystems.infrastructure.models.ConditionModel;
import cesim.codesystems.infrastructure.repository.ConditionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PostgresGetCondition implements GetConditionByIdService {
    private final ConditionRepository conditionRepository;

    public Condition getById(String id) {
        ConditionModel model = conditionRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Condition not found with id: " + id));
        return model.getResource();
    }
}
