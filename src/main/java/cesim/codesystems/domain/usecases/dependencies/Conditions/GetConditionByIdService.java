package cesim.codesystems.domain.usecases.dependencies.Conditions;

import cesim.codesystems.domain.entities.Condition;

public interface GetConditionByIdService {
    Condition getById(String id);
}
