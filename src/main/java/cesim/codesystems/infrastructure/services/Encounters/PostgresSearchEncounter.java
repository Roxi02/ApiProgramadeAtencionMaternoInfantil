package cesim.codesystems.infrastructure.services.Encounters;

import cesim.codesystems.domain.entities.Encounter;
import cesim.codesystems.domain.usecases.dependencies.Encounters.SearchEncounterService;
import cesim.codesystems.infrastructure.repository.EncounterRepository;
import cesim.codesystems.infrastructure.services.search.SearchFilterUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.StreamSupport;

@Service
@RequiredArgsConstructor
public class PostgresSearchEncounter implements SearchEncounterService {
    private final EncounterRepository encounterRepository;

    @Override
    public List<Encounter> search(String subjectRef, LocalDateTime from, LocalDateTime to, String status) {
        return StreamSupport.stream(encounterRepository.findAll().spliterator(), false)
                .map(model -> model.getResource())
                .filter(enc -> SearchFilterUtils.matchesSubject(subjectRef, enc.subject() != null ? enc.subject().reference() : null))
                .filter(enc -> SearchFilterUtils.matchesStatus(status, enc.status()))
                .filter(enc -> SearchFilterUtils.matchesRange(enc.plannedStartDate(), from, to))
                .toList();
    }
}
