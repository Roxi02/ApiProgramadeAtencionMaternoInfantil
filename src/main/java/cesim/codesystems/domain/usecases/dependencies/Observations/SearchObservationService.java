package cesim.codesystems.domain.usecases.dependencies.Observations;

import cesim.codesystems.domain.entities.Observation;

import java.time.LocalDateTime;
import java.util.List;

public interface SearchObservationService {
    List<Observation> search(String subjectRef, LocalDateTime from, LocalDateTime to, String status);
}
