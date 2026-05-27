package cesim.codesystems.domain.usecases.ServiceRequests;

import cesim.codesystems.domain.entities.ServiceRequest;
import cesim.codesystems.domain.usecases.Usecase;
import cesim.codesystems.domain.usecases.dependencies.ServiceRequests.CreateServiceRequestService;

import java.util.concurrent.CompletableFuture;

public class CreateServiceRequestUsecase implements Usecase<CreateServiceRequestUsecase.Input, CreateServiceRequestUsecase.Output> {
    final CreateServiceRequestService createServiceRequestService;

    public CreateServiceRequestUsecase(CreateServiceRequestService createServiceRequestService) {
        this.createServiceRequestService = createServiceRequestService;
    }

    @Override
    public CompletableFuture<CreateServiceRequestUsecase.Output> execute(CreateServiceRequestUsecase.Input request) {
        return CompletableFuture.supplyAsync(() -> new Output(createServiceRequestService.create(request.serviceRequest())));
    }

    public static record Input(ServiceRequest serviceRequest) {
    }

    public static record Output(ServiceRequest serviceRequest) {
    }
}
