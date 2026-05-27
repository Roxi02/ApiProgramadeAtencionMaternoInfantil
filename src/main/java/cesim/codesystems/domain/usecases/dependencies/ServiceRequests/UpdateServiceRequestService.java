package cesim.codesystems.domain.usecases.dependencies.ServiceRequests;

import cesim.codesystems.domain.entities.ServiceRequest;

public interface UpdateServiceRequestService {
    ServiceRequest update(String id, ServiceRequest serviceRequest);
}
