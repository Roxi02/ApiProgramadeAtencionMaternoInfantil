package cesim.codesystems.domain.usecases.ServiceRequests;

import cesim.codesystems.domain.entities.ServiceRequest;
import cesim.codesystems.domain.usecases.Usecase;
import cesim.codesystems.domain.usecases.dependencies.ServiceRequests.GetServiceRequestByIdService;

import java.util.concurrent.CompletableFuture;

public class GetServiceRequestByIdUseCase implements Usecase<GetServiceRequestByIdUseCase.Input, GetServiceRequestByIdUseCase.Output> {
    private final GetServiceRequestByIdService getServiceRequestByIdService;

    public GetServiceRequestByIdUseCase(GetServiceRequestByIdService getServiceRequestByIdService) {
        this.getServiceRequestByIdService = getServiceRequestByIdService;
    }

    @Override
    public CompletableFuture<GetServiceRequestByIdUseCase.Output> execute(GetServiceRequestByIdUseCase.Input request) {
        return CompletableFuture.supplyAsync(() -> new Output(getServiceRequestByIdService.getById(request.id())));
    }

    public static record Input(String id) {
    }

    public static record Output(ServiceRequest serviceRequest) {
    }
}
