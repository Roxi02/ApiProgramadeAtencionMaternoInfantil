package cesim.codesystems.domain.usecases.Patients;

import cesim.codesystems.domain.entities.Patient;
import cesim.codesystems.domain.usecases.Usecase;
import cesim.codesystems.domain.usecases.dependencies.Patients.UpdatePatientService;

import java.util.concurrent.CompletableFuture;

public class UpdatePatientUsecase implements Usecase<UpdatePatientUsecase.Input, UpdatePatientUsecase.Output> {
    final UpdatePatientService updatePatientService;

    public UpdatePatientUsecase(UpdatePatientService updatePatientService) {
        this.updatePatientService = updatePatientService;
    }

    @Override
    public CompletableFuture<UpdatePatientUsecase.Output> execute(UpdatePatientUsecase.Input request) {
        return CompletableFuture.supplyAsync(() -> {
            Patient updated = updatePatientService.update(request.id(), request.patient());
            return new Output(updated);
        });
    }

    public static record Input(String id, Patient patient) {
    }

    public static record Output(Patient patient) {
    }
}
