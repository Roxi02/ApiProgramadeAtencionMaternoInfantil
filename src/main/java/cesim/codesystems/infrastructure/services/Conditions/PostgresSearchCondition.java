package cesim.codesystems.infrastructure.services.Conditions;

import cesim.codesystems.domain.entities.Condition;
import cesim.codesystems.domain.usecases.dependencies.Conditions.SearchConditionService;
import cesim.codesystems.infrastructure.repository.ConditionRepository;
import cesim.codesystems.infrastructure.services.search.SearchFilterUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.StreamSupport;

@Service
@RequiredArgsConstructor
public class PostgresSearchCondition implements SearchConditionService {
    private final ConditionRepository conditionRepository;

    @Override
    public List<Condition> search(String subjectRef, LocalDateTime from, LocalDateTime to, String clinicalStatus) {
        return StreamSupport.stream(conditionRepository.findAll().spliterator(), false)
                .map(model -> model.getResource())
                .filter(cond -> SearchFilterUtils.matchesSubject(subjectRef, cond.subject() != null ? cond.subject().reference() : null))
                .filter(cond -> SearchFilterUtils.matchesStatus(clinicalStatus, cond.clinicalStatus()))
                .filter(cond -> SearchFilterUtils.matchesRange(cond.recordedDate(), from, to))
                .toList();
    }
}
