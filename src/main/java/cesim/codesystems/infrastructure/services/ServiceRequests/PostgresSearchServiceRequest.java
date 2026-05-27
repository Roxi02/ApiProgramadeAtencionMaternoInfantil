package cesim.codesystems.infrastructure.services.ServiceRequests;

import cesim.codesystems.domain.entities.ServiceRequest;
import cesim.codesystems.domain.usecases.dependencies.ServiceRequests.SearchServiceRequestService;
import cesim.codesystems.infrastructure.repository.ServiceRequestRepository;
import cesim.codesystems.infrastructure.services.search.SearchFilterUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.StreamSupport;

@Service
@RequiredArgsConstructor
public class PostgresSearchServiceRequest implements SearchServiceRequestService {
    private final ServiceRequestRepository serviceRequestRepository;

    @Override
    public List<ServiceRequest> search(String subjectRef, LocalDateTime from, LocalDateTime to, String status) {
        return StreamSupport.stream(serviceRequestRepository.findAll().spliterator(), false)
                .map(model -> model.getResource())
                .filter(sr -> SearchFilterUtils.matchesSubject(subjectRef, sr.subject() != null ? sr.subject().reference() : null))
                .filter(sr -> SearchFilterUtils.matchesStatus(status, sr.status()))
                .filter(sr -> SearchFilterUtils.matchesRange(sr.authoredOn(), from, to))
                .toList();
    }
}
