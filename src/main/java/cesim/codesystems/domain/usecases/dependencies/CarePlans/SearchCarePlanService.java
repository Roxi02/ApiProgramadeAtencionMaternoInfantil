package cesim.codesystems.domain.usecases.dependencies.CarePlans;

import cesim.codesystems.domain.entities.CarePlan;

import java.time.LocalDateTime;
import java.util.List;

public interface SearchCarePlanService {
    List<CarePlan> search(String subjectRef, LocalDateTime from, LocalDateTime to, String status);
}
