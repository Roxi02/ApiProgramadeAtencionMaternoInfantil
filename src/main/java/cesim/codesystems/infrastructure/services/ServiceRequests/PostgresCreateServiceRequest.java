package cesim.codesystems.infrastructure.services.ServiceRequests;

import cesim.codesystems.domain.entities.ServiceRequest;
import cesim.codesystems.domain.usecases.dependencies.ServiceRequests.CreateServiceRequestService;
import cesim.codesystems.infrastructure.models.ServiceRequestModel;
import cesim.codesystems.infrastructure.repository.ServiceRequestRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PostgresCreateServiceRequest implements CreateServiceRequestService {
    final ServiceRequestRepository serviceRequestRepository;

    @Override
    public ServiceRequest create(ServiceRequest serviceRequest) {
        ServiceRequestModel model = ServiceRequestModel.builder().resource(serviceRequest).build();
        return serviceRequestRepository.save(model).getResource();
    }
}
