package cesim.codesystems.domain.usecases.dependencies.Encounters;

import cesim.codesystems.domain.entities.Encounter;

import java.time.LocalDateTime;
import java.util.List;

public interface SearchEncounterService {
    List<Encounter> search(String subjectRef, LocalDateTime from, LocalDateTime to, String status);
}
