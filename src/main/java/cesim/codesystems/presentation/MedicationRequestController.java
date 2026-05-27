package cesim.codesystems.presentation;

import cesim.codesystems.domain.entities.MedicationRequest;
import cesim.codesystems.domain.usecases.MedicationRequests.CreateMedicationRequestUsecase;
import cesim.codesystems.domain.usecases.MedicationRequests.GetMedicationRequestByIdUseCase;
import cesim.codesystems.domain.usecases.MedicationRequests.SearchMedicationRequestUsecase;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@Tag(
        name = "cesim/codesystems/infrastructure/services/MedicationRequests",
        description = "The medication request related service",
        externalDocs = @io.swagger.v3.oas.annotations.ExternalDocumentation(
                description = "FHIR MedicationRequest Documentation",
                url = "https://www.hl7.org/fhir/medicationrequest.html"
        )
)
@RequestMapping("/api/v1/medicationrequests")
@RequiredArgsConstructor
public class MedicationRequestController {
    private final CreateMedicationRequestUsecase createMedicationRequestUsecase;
    private final GetMedicationRequestByIdUseCase getMedicationRequestByIdUseCase;
    private final SearchMedicationRequestUsecase searchMedicationRequestUsecase;

    @PostMapping("/")
    public CompletableFuture<MedicationRequest> create(@RequestBody CreateMedicationRequestUsecase.Input input) {
        return createMedicationRequestUsecase.execute(input).thenApply(CreateMedicationRequestUsecase.Output::medicationRequest);
    }

    @GetMapping("/{id}")
    public CompletableFuture<MedicationRequest> getById(@PathVariable String id) {
        return getMedicationRequestByIdUseCase.execute(new GetMedicationRequestByIdUseCase.Input(id))
                .thenApply(GetMedicationRequestByIdUseCase.Output::medicationRequest);
    }

    @GetMapping("/search")
    public CompletableFuture<List<MedicationRequest>> search(
            @RequestParam(required = false) String subjectRef,
            @RequestParam(required = false) String from,
            @RequestParam(required = false) String to,
            @RequestParam(required = false) String status) {
        LocalDateTime fromDate = from == null || from.isBlank() ? null : LocalDateTime.parse(from);
        LocalDateTime toDate = to == null || to.isBlank() ? null : LocalDateTime.parse(to);
        return searchMedicationRequestUsecase.execute(new SearchMedicationRequestUsecase.Input(subjectRef, fromDate, toDate, status))
                .thenApply(SearchMedicationRequestUsecase.Output::medicationRequests);
    }
}
