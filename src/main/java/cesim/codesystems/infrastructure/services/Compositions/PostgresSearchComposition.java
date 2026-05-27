package cesim.codesystems.infrastructure.services.Compositions;

import cesim.codesystems.domain.entities.Composition;
import cesim.codesystems.domain.usecases.dependencies.Compositions.SearchCompositionService;
import cesim.codesystems.infrastructure.repository.CompositionRepository;
import cesim.codesystems.infrastructure.services.search.SearchFilterUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.StreamSupport;

@Service
@RequiredArgsConstructor
public class PostgresSearchComposition implements SearchCompositionService {
    private final CompositionRepository compositionRepository;

    @Override
    public List<Composition> search(String subjectRef, LocalDateTime from, LocalDateTime to, String status) {
        return StreamSupport.stream(compositionRepository.findAll().spliterator(), false)
                .map(model -> model.getResource())
                .filter(c -> SearchFilterUtils.matchesSubject(subjectRef, c.subject() != null ? c.subject().reference() : null))
                .filter(c -> SearchFilterUtils.matchesStatus(status, c.status()))
                .filter(c -> SearchFilterUtils.matchesRange(c.date(), from, to))
                .toList();
    }
}
