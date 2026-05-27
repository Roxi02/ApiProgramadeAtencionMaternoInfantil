package cesim.codesystems.infrastructure.services.Conditions;

import cesim.codesystems.domain.entities.Condition;
import cesim.codesystems.domain.usecases.dependencies.Conditions.UpdateConditionService;
import cesim.codesystems.infrastructure.models.ConditionModel;
import cesim.codesystems.infrastructure.repository.ConditionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PostgresUpdateCondition implements UpdateConditionService {
    private final ConditionRepository conditionRepository;

    @Override
    public Condition update(String id, Condition condition) {
        ConditionModel existing = conditionRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Condition not found with id: " + id));
        existing.setResource(condition);
        return conditionRepository.save(existing).getResource();
    }
}
