package cesim.codesystems.infrastructure.services.ServiceRequests;

import cesim.codesystems.domain.entities.ServiceRequest;
import cesim.codesystems.domain.usecases.dependencies.ServiceRequests.UpdateServiceRequestService;
import cesim.codesystems.infrastructure.models.ServiceRequestModel;
import cesim.codesystems.infrastructure.repository.ServiceRequestRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PostgresUpdateServiceRequest implements UpdateServiceRequestService {
    private final ServiceRequestRepository serviceRequestRepository;

    @Override
    public ServiceRequest update(String id, ServiceRequest serviceRequest) {
        ServiceRequestModel existing = serviceRequestRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("ServiceRequest not found with id: " + id));
        existing.setResource(serviceRequest);
        return serviceRequestRepository.save(existing).getResource();
    }
}
