package cesim.codesystems.domain.usecases;

import java.util.concurrent.CompletableFuture;

import cesim.codesystems.domain.usecases.dependencies.CreateCodeSystemService;
import cesim.codesystems.domain.entities.CodeSystem;

public class CreateCodeSystemUsecase implements Usecase<CreateCodeSystemUsecase.Input, CreateCodeSystemUsecase.Output> {
    final CreateCodeSystemService codeSystemService;

    public CreateCodeSystemUsecase (CreateCodeSystemService codeSystemService) {
        this.codeSystemService = codeSystemService;
    }

    @Override
    public CompletableFuture<CreateCodeSystemUsecase.Output> execute(CreateCodeSystemUsecase.Input request) {
        return CompletableFuture.supplyAsync(() -> {
            CodeSystem createdCodeSystem = codeSystemService.create(request.codeSystem());
            return new Output(createdCodeSystem);
        });
    }

    public static record Input(CodeSystem codeSystem) {
    }

    public static record Output(CodeSystem codeSystem) {
    }
}
