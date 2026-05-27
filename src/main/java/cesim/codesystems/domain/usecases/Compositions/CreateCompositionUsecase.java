package cesim.codesystems.domain.usecases.Compositions;

import cesim.codesystems.domain.entities.Composition;
import cesim.codesystems.domain.usecases.Usecase;
import cesim.codesystems.domain.usecases.dependencies.Compositions.CreateCompositionService;

import java.util.concurrent.CompletableFuture;

public class CreateCompositionUsecase implements Usecase<CreateCompositionUsecase.Input, CreateCompositionUsecase.Output> {
    final CreateCompositionService createCompositionService;

    public CreateCompositionUsecase(CreateCompositionService createCompositionService) {
        this.createCompositionService = createCompositionService;
    }

    @Override
    public CompletableFuture<CreateCompositionUsecase.Output> execute(CreateCompositionUsecase.Input request) {
        return CompletableFuture.supplyAsync(() -> new Output(createCompositionService.create(request.composition())));
    }

    public static record Input(Composition composition) {
    }

    public static record Output(Composition composition) {
    }
}
