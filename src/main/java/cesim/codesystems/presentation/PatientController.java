package cesim.codesystems.presentation;

import cesim.codesystems.domain.entities.Patient;
import cesim.codesystems.domain.usecases.Patients.CreatePatientUsecase;
import cesim.codesystems.domain.usecases.Patients.GetPatientByIdUseCase;
import cesim.codesystems.domain.usecases.Patients.SearchPatientUsecase;
import cesim.codesystems.domain.usecases.Patients.UpdatePatientUsecase;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;




@RestController
@Tag(
        name = "cesim/codesystems/infrastructure/services/Patients",
        description = "The code system related service",
        externalDocs = @io.swagger.v3.oas.annotations.ExternalDocumentation(
                description = "FHIR Code System Documentation",
                url = "https://www.hl7.org/fhir/patient.html"
        )
)
@RequestMapping("/api/v1/patients")
@RequiredArgsConstructor
public class PatientController {
    private final CreatePatientUsecase createPatientUsecase;
    private final GetPatientByIdUseCase getPatientByIdUseCase;
    private final UpdatePatientUsecase updatePatientUsecase;
    private final SearchPatientUsecase searchPatientUsecase;

    @PostMapping("/")
    public CompletableFuture<Patient> CreatePatient(@RequestBody CreatePatientUsecase.Input input) {
        return createPatientUsecase
                .execute(input)
                .thenApply(CreatePatientUsecase.Output::patient)
                .exceptionally(throwable -> {
                    throw new RuntimeException("Failed to create Patient", throwable);
                });
    }

    @GetMapping("/{id}")
    public CompletableFuture<Patient> GetPatientById(@PathVariable String id) {
        return getPatientByIdUseCase
                .execute(new GetPatientByIdUseCase.Input(id))
                .thenApply(GetPatientByIdUseCase.Output::patient)
                .exceptionally(throwable -> {
                    throw new RuntimeException("Failed to get Patient", throwable);
                });
    }

    @PatchMapping("/{id}")
    public CompletableFuture<Patient> updatePatient(@PathVariable String id, @RequestBody Patient patient) {
        return updatePatientUsecase
                .execute(new UpdatePatientUsecase.Input(id, patient))
                .thenApply(UpdatePatientUsecase.Output::patient)
                .exceptionally(throwable -> {
                    throw new RuntimeException("Failed to update Patient", throwable);
                });
    }

    @GetMapping("/search")
    public CompletableFuture<List<Patient>> searchPatients(
            @RequestParam(required = false) String identifier,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Boolean active) {
        return searchPatientUsecase
                .execute(new SearchPatientUsecase.Input(identifier, name, active))
                .thenApply(SearchPatientUsecase.Output::patients)
                .exceptionally(throwable -> {
                    throw new RuntimeException("Failed to search Patients", throwable);
                });
    }

}
