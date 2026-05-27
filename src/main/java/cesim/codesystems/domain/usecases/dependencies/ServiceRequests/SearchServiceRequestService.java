package cesim.codesystems.domain.usecases.dependencies.ServiceRequests;

import cesim.codesystems.domain.entities.ServiceRequest;

import java.time.LocalDateTime;
import java.util.List;

public interface SearchServiceRequestService {
    List<ServiceRequest> search(String subjectRef, LocalDateTime from, LocalDateTime to, String status);
}
