package cesim.codesystems.presentation;

import cesim.codesystems.domain.entities.Observation;
import cesim.codesystems.domain.usecases.Observations.CreateObservationUsecase;
import cesim.codesystems.domain.usecases.Observations.GetObservationByIdUseCase;
import cesim.codesystems.domain.usecases.Observations.SearchObservationUsecase;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@Tag(
        name = "cesim/codesystems/infrastructure/services/Observations",
        description = "The observation related service",
        externalDocs = @io.swagger.v3.oas.annotations.ExternalDocumentation(
                description = "FHIR Observation Documentation",
                url = "https://www.hl7.org/fhir/observation.html"
        )
)
@RequestMapping("/api/v1/observations")
@RequiredArgsConstructor
public class ObservationController {
    private final CreateObservationUsecase createObservationUsecase;
    private final GetObservationByIdUseCase getObservationByIdUseCase;
    private final SearchObservationUsecase searchObservationUsecase;

    @PostMapping("/")
    public CompletableFuture<Observation> createObservation(@RequestBody CreateObservationUsecase.Input input) {
        return createObservationUsecase
                .execute(input)
                .thenApply(CreateObservationUsecase.Output::observation)
                .exceptionally(throwable -> {
                    throw new RuntimeException("Failed to create Observation", throwable);
                });
    }

    @GetMapping("/{id}")
    public CompletableFuture<Observation> getObservationById(@PathVariable String id) {
        return getObservationByIdUseCase
                .execute(new GetObservationByIdUseCase.Input(id))
                .thenApply(GetObservationByIdUseCase.Output::observation)
                .exceptionally(throwable -> {
                    throw new RuntimeException("Failed to get Observation", throwable);
                });
    }

    @GetMapping("/search")
    public CompletableFuture<List<Observation>> search(
            @RequestParam(required = false) String subjectRef,
            @RequestParam(required = false) String from,
            @RequestParam(required = false) String to,
            @RequestParam(required = false) String status) {
        LocalDateTime fromDate = from == null || from.isBlank() ? null : LocalDateTime.parse(from);
        LocalDateTime toDate = to == null || to.isBlank() ? null : LocalDateTime.parse(to);

        return searchObservationUsecase
                .execute(new SearchObservationUsecase.Input(subjectRef, fromDate, toDate, status))
                .thenApply(SearchObservationUsecase.Output::observations)
                .exceptionally(throwable -> {
                    throw new RuntimeException("Failed to search Observations", throwable);
                });
    }
}
