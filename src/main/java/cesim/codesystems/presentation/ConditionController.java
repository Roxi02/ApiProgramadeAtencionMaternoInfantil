package cesim.codesystems.presentation;

import cesim.codesystems.domain.entities.Condition;
import cesim.codesystems.domain.usecases.Conditions.CreateConditionUsecase;
import cesim.codesystems.domain.usecases.Conditions.GetConditionByIdUseCase;
import cesim.codesystems.domain.usecases.Conditions.SearchConditionUsecase;
import cesim.codesystems.domain.usecases.Conditions.UpdateConditionUsecase;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@Tag(
        name = "cesim/codesystems/infrastructure/services/Conditions",
        description = "The condition related service",
        externalDocs = @io.swagger.v3.oas.annotations.ExternalDocumentation(
                description = "FHIR Condition Documentation",
                url = "https://www.hl7.org/fhir/condition.html"
        )
)
@RequestMapping("/api/v1/conditions")
@RequiredArgsConstructor
public class ConditionController {
    private final CreateConditionUsecase createConditionUsecase;
    private final GetConditionByIdUseCase getConditionByIdUseCase;
    private final SearchConditionUsecase searchConditionUsecase;
    private final UpdateConditionUsecase updateConditionUsecase;

    @PostMapping("/")
    public CompletableFuture<Condition> createCondition(@RequestBody CreateConditionUsecase.Input input) {
        return createConditionUsecase
                .execute(input)
                .thenApply(CreateConditionUsecase.Output::condition)
                .exceptionally(throwable -> {
                    throw new RuntimeException("Failed to create Condition", throwable);
                });
    }

    @GetMapping("/{id}")
    public CompletableFuture<Condition> getConditionById(@PathVariable String id) {
        return getConditionByIdUseCase
                .execute(new GetConditionByIdUseCase.Input(id))
                .thenApply(GetConditionByIdUseCase.Output::condition)
                .exceptionally(throwable -> {
                    throw new RuntimeException("Failed to get Condition", throwable);
                });
    }

    @PatchMapping("/{id}")
    public CompletableFuture<Condition> updateCondition(@PathVariable String id, @RequestBody Condition condition) {
        return updateConditionUsecase
                .execute(new UpdateConditionUsecase.Input(id, condition))
                .thenApply(UpdateConditionUsecase.Output::condition)
                .exceptionally(throwable -> {
                    throw new RuntimeException("Failed to update Condition", throwable);
                });
    }

    @GetMapping("/search")
    public CompletableFuture<List<Condition>> search(
            @RequestParam(required = false) String subjectRef,
            @RequestParam(required = false) String from,
            @RequestParam(required = false) String to,
            @RequestParam(required = false) String clinicalStatus) {
        LocalDateTime fromDate = from == null || from.isBlank() ? null : LocalDateTime.parse(from);
        LocalDateTime toDate = to == null || to.isBlank() ? null : LocalDateTime.parse(to);

        return searchConditionUsecase
                .execute(new SearchConditionUsecase.Input(subjectRef, fromDate, toDate, clinicalStatus))
                .thenApply(SearchConditionUsecase.Output::conditions)
                .exceptionally(throwable -> {
                    throw new RuntimeException("Failed to search Conditions", throwable);
                });
    }
}
