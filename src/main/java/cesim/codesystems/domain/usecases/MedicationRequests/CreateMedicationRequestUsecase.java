package cesim.codesystems.domain.usecases.MedicationRequests;

import cesim.codesystems.domain.entities.MedicationRequest;
import cesim.codesystems.domain.usecases.Usecase;
import cesim.codesystems.domain.usecases.dependencies.MedicationRequests.CreateMedicationRequestService;

import java.util.concurrent.CompletableFuture;

public class CreateMedicationRequestUsecase implements Usecase<CreateMedicationRequestUsecase.Input, CreateMedicationRequestUsecase.Output> {
    final CreateMedicationRequestService createMedicationRequestService;

    public CreateMedicationRequestUsecase(CreateMedicationRequestService createMedicationRequestService) {
        this.createMedicationRequestService = createMedicationRequestService;
    }

    @Override
    public CompletableFuture<CreateMedicationRequestUsecase.Output> execute(CreateMedicationRequestUsecase.Input request) {
        return CompletableFuture.supplyAsync(() -> new Output(createMedicationRequestService.create(request.medicationRequest())));
    }

    public static record Input(MedicationRequest medicationRequest) {
    }

    public static record Output(MedicationRequest medicationRequest) {
    }
}
