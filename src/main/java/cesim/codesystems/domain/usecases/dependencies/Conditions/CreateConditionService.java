package cesim.codesystems.domain.usecases.dependencies.Conditions;

import cesim.codesystems.domain.entities.Condition;

public interface CreateConditionService {
    Condition create(Condition condition);
}
