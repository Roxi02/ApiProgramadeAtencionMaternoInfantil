package cesim.codesystems.domain.usecases.dependencies.Conditions;

import cesim.codesystems.domain.entities.Condition;

public interface UpdateConditionService {
    Condition update(String id, Condition condition);
}
