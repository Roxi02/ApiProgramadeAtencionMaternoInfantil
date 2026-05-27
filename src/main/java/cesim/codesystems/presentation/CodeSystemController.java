package cesim.codesystems.presentation;

import java.util.concurrent.CompletableFuture;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import cesim.codesystems.domain.entities.CodeSystem;
import cesim.codesystems.domain.usecases.CreateCodeSystemUsecase;
import cesim.codesystems.domain.usecases.DeleteCodeSystemUsecase;
import cesim.codesystems.domain.usecases.GetCodeSystemByIdUsecase;
import cesim.codesystems.domain.usecases.SearchCodeSystemUsecase;
import cesim.codesystems.domain.usecases.UpdateCodeSystemUsecase;
import cesim.codesystems.domain.utils.Page;
import cesim.codesystems.domain.utils.Pageable;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;



@RestController
@Tag(
    name = "Code System", 
    description = "The code system related service", 
    externalDocs = @io.swagger.v3.oas.annotations.ExternalDocumentation(
        description = "FHIR Code System Documentation",
        url = "https://www.hl7.org/fhir/codesystem.html"
    )
)
@RequestMapping("/api/v1/codesystems")
@RequiredArgsConstructor
public class CodeSystemController {
    private final SearchCodeSystemUsecase searchCodeSystemUsecase;
    private final CreateCodeSystemUsecase createCodeSystemUsecase;
    private final UpdateCodeSystemUsecase updateCodeSystemUsecase;
    private final GetCodeSystemByIdUsecase getCodeSystemByIdUsecase;
    private final DeleteCodeSystemUsecase deleteCodeSystemUsecase;

    @GetMapping("/search")
    public CompletableFuture<Page<CodeSystem>> getMethodName(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "asc") String sortDirection,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "") String search) {
        return searchCodeSystemUsecase
                .execute(new SearchCodeSystemUsecase.Input(new Pageable(page, size, sortBy, sortDirection), search))
                .thenApply(SearchCodeSystemUsecase.Output::page)
                .exceptionally(throwable -> {
                    throw new RuntimeException("Failed to search CodeSystems", throwable);
                });
    }

    @PostMapping("/")
    public CompletableFuture<CodeSystem> createCodeSystem(@RequestBody CreateCodeSystemUsecase.Input input) {
        return createCodeSystemUsecase
                .execute(input)
                .thenApply(CreateCodeSystemUsecase.Output::codeSystem)
                .exceptionally(throwable -> {
                    throw new RuntimeException("Failed to create CodeSystem", throwable);
                });
    }

    @PatchMapping("/{id}")
    public CompletableFuture<CodeSystem> updateCodeSystem(@RequestBody UpdateCodeSystemUsecase.Input input) {
        return updateCodeSystemUsecase
                .execute(input)
                .thenApply(UpdateCodeSystemUsecase.Output::codeSystem)
                .exceptionally(throwable -> {
                    throw new RuntimeException("Failed to update CodeSystem", throwable);
                });
    }

    @GetMapping("/{id}")
    public CompletableFuture<CodeSystem> getCodeSystemById(@PathVariable String id) {
        return getCodeSystemByIdUsecase
                .execute(new GetCodeSystemByIdUsecase.Input(id))
                .thenApply(GetCodeSystemByIdUsecase.Output::codeSystem)
                .exceptionally(throwable -> {
                    throw new RuntimeException("Failed to get CodeSystem", throwable);
                });
    }

    @DeleteMapping("/{id}")
    public CompletableFuture<String> deleteCodeSystem(@PathVariable String id) {
        return deleteCodeSystemUsecase
                .execute(new DeleteCodeSystemUsecase.Input(id))
                .thenApply(DeleteCodeSystemUsecase.Output::message)
                .exceptionally(throwable -> {
                    throw new RuntimeException("Failed to delete CodeSystem", throwable);
                });
    }
}
