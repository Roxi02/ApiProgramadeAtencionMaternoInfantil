package cesim.codesystems.presentation;

import cesim.codesystems.domain.entities.RelatedPerson;
import cesim.codesystems.domain.usecases.RelatedPersons.CreateRelatedPersonUsecase;
import cesim.codesystems.domain.usecases.RelatedPersons.GetRelatedPersonByIdUseCase;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.concurrent.CompletableFuture;

@RestController
@Tag(
        name = "cesim/codesystems/infrastructure/services/RelatedPersons",
        description = "The related person service",
        externalDocs = @io.swagger.v3.oas.annotations.ExternalDocumentation(
                description = "FHIR RelatedPerson Documentation",
                url = "https://www.hl7.org/fhir/relatedperson.html"
        )
)
@RequestMapping("/api/v1/relatedpersons")
@RequiredArgsConstructor
public class RelatedPersonController {
    private final CreateRelatedPersonUsecase createRelatedPersonUsecase;
    private final GetRelatedPersonByIdUseCase getRelatedPersonByIdUseCase;

    @PostMapping("/")
    public CompletableFuture<RelatedPerson> createRelatedPerson(@RequestBody CreateRelatedPersonUsecase.Input input) {
        return createRelatedPersonUsecase
                .execute(input)
                .thenApply(CreateRelatedPersonUsecase.Output::relatedPerson)
                .exceptionally(throwable -> {
                    throw new RuntimeException("Failed to create RelatedPerson", throwable);
                });
    }

    @GetMapping("/{id}")
    public CompletableFuture<RelatedPerson> getRelatedPersonById(@PathVariable String id) {
        return getRelatedPersonByIdUseCase
                .execute(new GetRelatedPersonByIdUseCase.Input(id))
                .thenApply(GetRelatedPersonByIdUseCase.Output::relatedPerson)
                .exceptionally(throwable -> {
                    throw new RuntimeException("Failed to get RelatedPerson", throwable);
                });
    }
}
