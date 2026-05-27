package cesim.codesystems.domain.usecases.Compositions;

import cesim.codesystems.domain.entities.Composition;
import cesim.codesystems.domain.usecases.Usecase;
import cesim.codesystems.domain.usecases.dependencies.Compositions.GetCompositionByIdService;

import java.util.concurrent.CompletableFuture;

public class GetCompositionByIdUseCase implements Usecase<GetCompositionByIdUseCase.Input, GetCompositionByIdUseCase.Output> {
    private final GetCompositionByIdService getCompositionByIdService;

    public GetCompositionByIdUseCase(GetCompositionByIdService getCompositionByIdService) {
        this.getCompositionByIdService = getCompositionByIdService;
    }

    @Override
    public CompletableFuture<GetCompositionByIdUseCase.Output> execute(GetCompositionByIdUseCase.Input request) {
        return CompletableFuture.supplyAsync(() -> new Output(getCompositionByIdService.getById(request.id())));
    }

    public static record Input(String id) {
    }

    public static record Output(Composition composition) {
    }
}
