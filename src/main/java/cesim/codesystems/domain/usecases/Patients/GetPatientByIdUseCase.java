package cesim.codesystems.domain.usecases.Patients;

import cesim.codesystems.domain.entities.Patient;
import cesim.codesystems.domain.usecases.Usecase;
import cesim.codesystems.domain.usecases.dependencies.Patients.GetPatientByIdService;

import java.util.concurrent.CompletableFuture;

public class GetPatientByIdUseCase implements Usecase<GetPatientByIdUseCase.Input, GetPatientByIdUseCase.Output> {
    private final GetPatientByIdService getPatientByIdService;

    public GetPatientByIdUseCase(GetPatientByIdService getPatientByIdService) {
        this.getPatientByIdService = getPatientByIdService;
    }
    @Override
    public CompletableFuture<GetPatientByIdUseCase.Output> execute(GetPatientByIdUseCase.Input request) {
        return CompletableFuture.supplyAsync(() -> {
            Patient requestPatient = getPatientByIdService.getById(request.id());
            return new Output(requestPatient);
        });
    }

    public static record Input(String id) {
    }

    public static record Output(Patient patient) {
    }
}
