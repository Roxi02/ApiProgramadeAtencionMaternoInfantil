package cesim.codesystems.domain.usecases.Patients;
import cesim.codesystems.domain.entities.Patient;
import cesim.codesystems.domain.usecases.Usecase;
import cesim.codesystems.domain.usecases.dependencies.Patients.CreatePatientService;

import java.util.concurrent.CompletableFuture;

public class CreatePatientUsecase implements Usecase<CreatePatientUsecase.Input, CreatePatientUsecase.Output> {
    final CreatePatientService createPatientService;

    public CreatePatientUsecase(CreatePatientService createPatientService) {
        this.createPatientService = createPatientService;
    }

    @Override
    public CompletableFuture<CreatePatientUsecase.Output> execute(CreatePatientUsecase.Input request) {
        return CompletableFuture.supplyAsync(() -> {
            Patient createdPatient = createPatientService.create(request.patient());
            return new Output(createdPatient);
        });
    }

    public static record Input(Patient patient) {
    }
    public static record Output(Patient patient) {
    }
}
