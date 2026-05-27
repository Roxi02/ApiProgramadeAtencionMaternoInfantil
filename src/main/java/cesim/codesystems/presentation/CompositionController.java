package cesim.codesystems.presentation;

import cesim.codesystems.domain.entities.Composition;
import cesim.codesystems.domain.usecases.Compositions.CreateCompositionUsecase;
import cesim.codesystems.domain.usecases.Compositions.GetCompositionByIdUseCase;
import cesim.codesystems.domain.usecases.Compositions.SearchCompositionUsecase;
import cesim.codesystems.domain.usecases.Compositions.UpdateCompositionUsecase;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@Tag(
        name = "cesim/codesystems/infrastructure/services/Compositions",
        description = "The composition related service",
        externalDocs = @io.swagger.v3.oas.annotations.ExternalDocumentation(
                description = "FHIR Composition Documentation",
                url = "https://www.hl7.org/fhir/composition.html"
        )
)
@RequestMapping("/api/v1/compositions")
@RequiredArgsConstructor
public class CompositionController {
    private final CreateCompositionUsecase createCompositionUsecase;
    private final GetCompositionByIdUseCase getCompositionByIdUseCase;
    private final UpdateCompositionUsecase updateCompositionUsecase;
    private final SearchCompositionUsecase searchCompositionUsecase;

    @PostMapping("/")
    public CompletableFuture<Composition> create(@RequestBody CreateCompositionUsecase.Input input) {
        return createCompositionUsecase.execute(input).thenApply(CreateCompositionUsecase.Output::composition);
    }

    @GetMapping("/{id}")
    public CompletableFuture<Composition> getById(@PathVariable String id) {
        return getCompositionByIdUseCase.execute(new GetCompositionByIdUseCase.Input(id))
                .thenApply(GetCompositionByIdUseCase.Output::composition);
    }

    @PatchMapping("/{id}")
    public CompletableFuture<Composition> update(@PathVariable String id, @RequestBody Composition composition) {
        return updateCompositionUsecase.execute(new UpdateCompositionUsecase.Input(id, composition))
                .thenApply(UpdateCompositionUsecase.Output::composition);
    }

    @GetMapping("/search")
    public CompletableFuture<List<Composition>> search(
            @RequestParam(required = false) String subjectRef,
            @RequestParam(required = false) String from,
            @RequestParam(required = false) String to,
            @RequestParam(required = false) String status) {
        LocalDateTime fromDate = from == null || from.isBlank() ? null : LocalDateTime.parse(from);
        LocalDateTime toDate = to == null || to.isBlank() ? null : LocalDateTime.parse(to);
        return searchCompositionUsecase.execute(new SearchCompositionUsecase.Input(subjectRef, fromDate, toDate, status))
                .thenApply(SearchCompositionUsecase.Output::compositions);
    }
}
