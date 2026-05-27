package cesim.codesystems.domain.usecases.ServiceRequests;

import cesim.codesystems.domain.entities.ServiceRequest;
import cesim.codesystems.domain.usecases.Usecase;
import cesim.codesystems.domain.usecases.dependencies.ServiceRequests.UpdateServiceRequestService;

import java.util.concurrent.CompletableFuture;

public class UpdateServiceRequestUsecase implements Usecase<UpdateServiceRequestUsecase.Input, UpdateServiceRequestUsecase.Output> {
    final UpdateServiceRequestService updateServiceRequestService;

    public UpdateServiceRequestUsecase(UpdateServiceRequestService updateServiceRequestService) {
        this.updateServiceRequestService = updateServiceRequestService;
    }

    @Override
    public CompletableFuture<UpdateServiceRequestUsecase.Output> execute(UpdateServiceRequestUsecase.Input request) {
        return CompletableFuture.supplyAsync(() -> new Output(updateServiceRequestService.update(request.id(), request.serviceRequest())));
    }

    public static record Input(String id, ServiceRequest serviceRequest) {
    }

    public static record Output(ServiceRequest serviceRequest) {
    }
}
