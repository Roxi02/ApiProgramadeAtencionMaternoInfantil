package cesim.codesystems.domain.usecases.dependencies.Compositions;

import cesim.codesystems.domain.entities.Composition;

import java.time.LocalDateTime;
import java.util.List;

public interface SearchCompositionService {
    List<Composition> search(String subjectRef, LocalDateTime from, LocalDateTime to, String status);
}
