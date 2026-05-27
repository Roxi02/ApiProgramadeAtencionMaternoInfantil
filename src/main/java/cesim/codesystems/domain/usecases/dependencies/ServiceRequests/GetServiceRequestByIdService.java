package cesim.codesystems.domain.usecases.dependencies.ServiceRequests;

import cesim.codesystems.domain.entities.ServiceRequest;

public interface GetServiceRequestByIdService {
    ServiceRequest getById(String id);
}
