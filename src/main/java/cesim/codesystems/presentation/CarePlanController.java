package cesim.codesystems.presentation;

import cesim.codesystems.domain.entities.CarePlan;
import cesim.codesystems.domain.usecases.CarePlans.CreateCarePlanUsecase;
import cesim.codesystems.domain.usecases.CarePlans.GetCarePlanByIdUseCase;
import cesim.codesystems.domain.usecases.CarePlans.SearchCarePlanUsecase;
import cesim.codesystems.domain.usecases.CarePlans.UpdateCarePlanUsecase;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@Tag(
        name = "cesim/codesystems/infrastructure/services/CarePlans",
        description = "The care plan related service",
        externalDocs = @io.swagger.v3.oas.annotations.ExternalDocumentation(
                description = "FHIR CarePlan Documentation",
                url = "https://www.hl7.org/fhir/careplan.html"
        )
)
@RequestMapping("/api/v1/careplans")
@RequiredArgsConstructor
public class CarePlanController {
    private final CreateCarePlanUsecase createCarePlanUsecase;
    private final GetCarePlanByIdUseCase getCarePlanByIdUseCase;
    private final SearchCarePlanUsecase searchCarePlanUsecase;
    private final UpdateCarePlanUsecase updateCarePlanUsecase;

    @PostMapping("/")
    public CompletableFuture<CarePlan> createCarePlan(@RequestBody CreateCarePlanUsecase.Input input) {
        return createCarePlanUsecase
                .execute(input)
                .thenApply(CreateCarePlanUsecase.Output::carePlan)
                .exceptionally(throwable -> {
                    throw new RuntimeException("Failed to create CarePlan", throwable);
                });
    }

    @GetMapping("/{id}")
    public CompletableFuture<CarePlan> getCarePlanById(@PathVariable String id) {
        return getCarePlanByIdUseCase
                .execute(new GetCarePlanByIdUseCase.Input(id))
                .thenApply(GetCarePlanByIdUseCase.Output::carePlan)
                .exceptionally(throwable -> {
                    throw new RuntimeException("Failed to get CarePlan", throwable);
                });
    }

    @PatchMapping("/{id}")
    public CompletableFuture<CarePlan> updateCarePlan(@PathVariable String id, @RequestBody CarePlan carePlan) {
        return updateCarePlanUsecase
                .execute(new UpdateCarePlanUsecase.Input(id, carePlan))
                .thenApply(UpdateCarePlanUsecase.Output::carePlan)
                .exceptionally(throwable -> {
                    throw new RuntimeException("Failed to update CarePlan", throwable);
                });
    }

    @GetMapping("/search")
    public CompletableFuture<List<CarePlan>> search(
            @RequestParam(required = false) String subjectRef,
            @RequestParam(required = false) String from,
            @RequestParam(required = false) String to,
            @RequestParam(required = false) String status) {
        LocalDateTime fromDate = from == null || from.isBlank() ? null : LocalDateTime.parse(from);
        LocalDateTime toDate = to == null || to.isBlank() ? null : LocalDateTime.parse(to);

        return searchCarePlanUsecase
                .execute(new SearchCarePlanUsecase.Input(subjectRef, fromDate, toDate, status))
                .thenApply(SearchCarePlanUsecase.Output::carePlans)
                .exceptionally(throwable -> {
                    throw new RuntimeException("Failed to search CarePlans", throwable);
                });
    }
}
