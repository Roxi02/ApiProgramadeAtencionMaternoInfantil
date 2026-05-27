package cesim.codesystems.domain.usecases;

import java.util.concurrent.CompletableFuture;

import cesim.codesystems.domain.usecases.dependencies.DeleteCodeSystemService;

public class DeleteCodeSystemUsecase implements Usecase<DeleteCodeSystemUsecase.Input, DeleteCodeSystemUsecase.Output> {
    final DeleteCodeSystemService codeSystemService;

    public DeleteCodeSystemUsecase(DeleteCodeSystemService codeSystemService) {
        this.codeSystemService = codeSystemService;
    }

    @Override
    public CompletableFuture<DeleteCodeSystemUsecase.Output> execute(DeleteCodeSystemUsecase.Input request) {
        return CompletableFuture.runAsync(() -> codeSystemService.delete(request.id()))
                .thenApply(v -> new Output("CodeSystem with ID " + request.id() + " deleted successfully."));
    }

    public static record Input(String id) {
    }

    public static record Output(String message) {
    }
}