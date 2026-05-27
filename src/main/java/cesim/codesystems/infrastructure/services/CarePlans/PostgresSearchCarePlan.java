package cesim.codesystems.infrastructure.services.CarePlans;

import cesim.codesystems.domain.entities.CarePlan;
import cesim.codesystems.domain.usecases.dependencies.CarePlans.SearchCarePlanService;
import cesim.codesystems.infrastructure.repository.CarePlanRepository;
import cesim.codesystems.infrastructure.services.search.SearchFilterUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.StreamSupport;

@Service
@RequiredArgsConstructor
public class PostgresSearchCarePlan implements SearchCarePlanService {
    private final CarePlanRepository carePlanRepository;

    @Override
    public List<CarePlan> search(String subjectRef, LocalDateTime from, LocalDateTime to, String status) {
        return StreamSupport.stream(carePlanRepository.findAll().spliterator(), false)
                .map(model -> model.getResource())
                .filter(cp -> SearchFilterUtils.matchesSubject(subjectRef, cp.subject() != null ? cp.subject().reference() : null))
                .filter(cp -> SearchFilterUtils.matchesStatus(status, cp.status()))
                .filter(cp -> SearchFilterUtils.matchesRange(cp.created(), from, to))
                .toList();
    }
}
