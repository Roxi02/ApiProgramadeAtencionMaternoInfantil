package cesim.codesystems.presentation;

import cesim.codesystems.domain.entities.Encounter;
import cesim.codesystems.domain.usecases.Encounters.CreateEncounterUsecase;
import cesim.codesystems.domain.usecases.Encounters.GetEncounterByIdUseCase;
import cesim.codesystems.domain.usecases.Encounters.SearchEncounterUsecase;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@Tag(
        name = "cesim/codesystems/infrastructure/services/Encounters",
        description = "The encounter related service",
        externalDocs = @io.swagger.v3.oas.annotations.ExternalDocumentation(
                description = "FHIR Encounter Documentation",
                url = "https://www.hl7.org/fhir/encounter.html"
        )
)
@RequestMapping("/api/v1/encounters")
@RequiredArgsConstructor
public class EncounterController {
    private final CreateEncounterUsecase createEncounterUsecase;
    private final GetEncounterByIdUseCase getEncounterByIdUseCase;
    private final SearchEncounterUsecase searchEncounterUsecase;

    @PostMapping("/")
    public CompletableFuture<Encounter> createEncounter(@RequestBody CreateEncounterUsecase.Input input) {
        return createEncounterUsecase
                .execute(input)
                .thenApply(CreateEncounterUsecase.Output::encounter)
                .exceptionally(throwable -> {
                    throw new RuntimeException("Failed to create Encounter", throwable);
                });
    }

    @GetMapping("/{id}")
    public CompletableFuture<Encounter> getEncounterById(@PathVariable String id) {
        return getEncounterByIdUseCase
                .execute(new GetEncounterByIdUseCase.Input(id))
                .thenApply(GetEncounterByIdUseCase.Output::encounter)
                .exceptionally(throwable -> {
                    throw new RuntimeException("Failed to get Encounter", throwable);
                });
    }

    @GetMapping("/search")
    public CompletableFuture<List<Encounter>> search(
            @RequestParam(required = false) String subjectRef,
            @RequestParam(required = false) String from,
            @RequestParam(required = false) String to,
            @RequestParam(required = false) String status) {
        LocalDateTime fromDate = from == null || from.isBlank() ? null : LocalDateTime.parse(from);
        LocalDateTime toDate = to == null || to.isBlank() ? null : LocalDateTime.parse(to);

        return searchEncounterUsecase
                .execute(new SearchEncounterUsecase.Input(subjectRef, fromDate, toDate, status))
                .thenApply(SearchEncounterUsecase.Output::encounters)
                .exceptionally(throwable -> {
                    throw new RuntimeException("Failed to search Encounters", throwable);
                });
    }
}
