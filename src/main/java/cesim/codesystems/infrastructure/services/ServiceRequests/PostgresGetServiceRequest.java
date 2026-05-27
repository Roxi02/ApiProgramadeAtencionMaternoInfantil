package cesim.codesystems.infrastructure.services.ServiceRequests;

import cesim.codesystems.domain.entities.ServiceRequest;
import cesim.codesystems.domain.usecases.dependencies.ServiceRequests.GetServiceRequestByIdService;
import cesim.codesystems.infrastructure.models.ServiceRequestModel;
import cesim.codesystems.infrastructure.repository.ServiceRequestRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PostgresGetServiceRequest implements GetServiceRequestByIdService {
    private final ServiceRequestRepository serviceRequestRepository;

    public ServiceRequest getById(String id) {
        ServiceRequestModel model = serviceRequestRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("ServiceRequest not found with id: " + id));
        return model.getResource();
    }
}
