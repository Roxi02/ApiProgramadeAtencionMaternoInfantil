package cesim.codesystems.infrastructure.services.Observations;

import cesim.codesystems.domain.entities.Observation;
import cesim.codesystems.domain.usecases.dependencies.Observations.SearchObservationService;
import cesim.codesystems.infrastructure.repository.ObservationRepository;
import cesim.codesystems.infrastructure.services.search.SearchFilterUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.StreamSupport;

@Service
@RequiredArgsConstructor
public class PostgresSearchObservation implements SearchObservationService {
    private final ObservationRepository observationRepository;

    @Override
    public List<Observation> search(String subjectRef, LocalDateTime from, LocalDateTime to, String status) {
        return StreamSupport.stream(observationRepository.findAll().spliterator(), false)
                .map(model -> model.getResource())
                .filter(obs -> SearchFilterUtils.matchesSubject(subjectRef, obs.subject() != null ? obs.subject().reference() : null))
                .filter(obs -> SearchFilterUtils.matchesStatus(status, obs.status()))
                .filter(obs -> SearchFilterUtils.matchesRange(obs.effectiveDateTime(), from, to))
                .toList();
    }
}
