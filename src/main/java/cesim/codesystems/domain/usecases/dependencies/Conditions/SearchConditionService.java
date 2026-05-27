package cesim.codesystems.domain.usecases.dependencies.Conditions;

import cesim.codesystems.domain.entities.Condition;

import java.time.LocalDateTime;
import java.util.List;

public interface SearchConditionService {
    List<Condition> search(String subjectRef, LocalDateTime from, LocalDateTime to, String clinicalStatus);
}
