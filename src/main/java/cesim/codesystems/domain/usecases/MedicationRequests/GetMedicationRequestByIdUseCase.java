package cesim.codesystems.domain.usecases.MedicationRequests;

import cesim.codesystems.domain.entities.MedicationRequest;
import cesim.codesystems.domain.usecases.Usecase;
import cesim.codesystems.domain.usecases.dependencies.MedicationRequests.GetMedicationRequestByIdService;

import java.util.concurrent.CompletableFuture;

public class GetMedicationRequestByIdUseCase implements Usecase<GetMedicationRequestByIdUseCase.Input, GetMedicationRequestByIdUseCase.Output> {
    private final GetMedicationRequestByIdService getMedicationRequestByIdService;

    public GetMedicationRequestByIdUseCase(GetMedicationRequestByIdService getMedicationRequestByIdService) {
        this.getMedicationRequestByIdService = getMedicationRequestByIdService;
    }

    @Override
    public CompletableFuture<GetMedicationRequestByIdUseCase.Output> execute(GetMedicationRequestByIdUseCase.Input request) {
        return CompletableFuture.supplyAsync(() -> new Output(getMedicationRequestByIdService.getById(request.id())));
    }

    public static record Input(String id) {
    }

    public static record Output(MedicationRequest medicationRequest) {
    }
}
