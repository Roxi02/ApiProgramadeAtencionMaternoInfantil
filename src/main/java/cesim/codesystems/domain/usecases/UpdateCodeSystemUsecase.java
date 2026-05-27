package cesim.codesystems.domain.usecases;

import java.util.concurrent.CompletableFuture;

import cesim.codesystems.domain.entities.CodeSystem;
import cesim.codesystems.domain.usecases.dependencies.UpdateCodeSystemService;

public class UpdateCodeSystemUsecase implements Usecase<UpdateCodeSystemUsecase.Input, UpdateCodeSystemUsecase.Output> {
    final UpdateCodeSystemService codeSystemService;

    public UpdateCodeSystemUsecase(UpdateCodeSystemService codeSystemService) {
        this.codeSystemService = codeSystemService;
    }

    @Override
    public CompletableFuture<UpdateCodeSystemUsecase.Output> execute(UpdateCodeSystemUsecase.Input request) {
        return CompletableFuture.supplyAsync(() -> {
            CodeSystem updatedCodeSystem = codeSystemService.update(request.id(), request.codeSystem());
            return new Output(updatedCodeSystem);
        });
    }

    public static record Input(String id, CodeSystem codeSystem) {
    }

    public static record Output(CodeSystem codeSystem) {
    }
}
