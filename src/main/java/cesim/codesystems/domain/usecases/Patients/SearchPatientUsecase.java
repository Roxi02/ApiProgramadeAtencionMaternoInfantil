package cesim.codesystems.domain.usecases.Patients;

import cesim.codesystems.domain.entities.Patient;
import cesim.codesystems.domain.usecases.Usecase;
import cesim.codesystems.domain.usecases.dependencies.Patients.SearchPatientService;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class SearchPatientUsecase implements Usecase<SearchPatientUsecase.Input, SearchPatientUsecase.Output> {
    final SearchPatientService searchPatientService;

    public SearchPatientUsecase(SearchPatientService searchPatientService) {
        this.searchPatientService = searchPatientService;
    }

    @Override
    public CompletableFuture<SearchPatientUsecase.Output> execute(SearchPatientUsecase.Input request) {
        return CompletableFuture.supplyAsync(() -> {
            List<Patient> results = searchPatientService.search(request.identifier(), request.name(), request.active());
            return new Output(results);
        });
    }

    public static record Input(String identifier, String name, Boolean active) {
    }

    public static record Output(List<Patient> patients) {
    }
}
