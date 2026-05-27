package cesim.codesystems.infrastructure.services.MedicationRequests;

import cesim.codesystems.domain.entities.MedicationRequest;
import cesim.codesystems.domain.usecases.dependencies.MedicationRequests.SearchMedicationRequestService;
import cesim.codesystems.infrastructure.repository.MedicationRequestRepository;
import cesim.codesystems.infrastructure.services.search.SearchFilterUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.StreamSupport;

@Service
@RequiredArgsConstructor
public class PostgresSearchMedicationRequest implements SearchMedicationRequestService {
    private final MedicationRequestRepository medicationRequestRepository;

    @Override
    public List<MedicationRequest> search(String subjectRef, LocalDateTime from, LocalDateTime to, String status) {
        return StreamSupport.stream(medicationRequestRepository.findAll().spliterator(), false)
                .map(model -> model.getResource())
                .filter(mr -> SearchFilterUtils.matchesSubject(subjectRef, mr.subject() != null ? mr.subject().reference() : null))
                .filter(mr -> SearchFilterUtils.matchesStatus(status, mr.status()))
                .filter(mr -> SearchFilterUtils.matchesRange(mr.authoredOn(), from, to))
                .toList();
    }
}
