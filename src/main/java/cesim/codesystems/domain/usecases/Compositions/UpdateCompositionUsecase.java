package cesim.codesystems.domain.usecases.Compositions;

import cesim.codesystems.domain.entities.Composition;
import cesim.codesystems.domain.usecases.Usecase;
import cesim.codesystems.domain.usecases.dependencies.Compositions.UpdateCompositionService;

import java.util.concurrent.CompletableFuture;

public class UpdateCompositionUsecase implements Usecase<UpdateCompositionUsecase.Input, UpdateCompositionUsecase.Output> {
    final UpdateCompositionService updateCompositionService;

    public UpdateCompositionUsecase(UpdateCompositionService updateCompositionService) {
        this.updateCompositionService = updateCompositionService;
    }

    @Override
    public CompletableFuture<UpdateCompositionUsecase.Output> execute(UpdateCompositionUsecase.Input request) {
        return CompletableFuture.supplyAsync(() -> new Output(updateCompositionService.update(request.id(), request.composition())));
    }

    public static record Input(String id, Composition composition) {
    }

    public static record Output(Composition composition) {
    }
}
