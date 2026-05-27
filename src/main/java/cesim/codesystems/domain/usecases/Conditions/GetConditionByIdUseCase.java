package cesim.codesystems.domain.usecases.Conditions;

import cesim.codesystems.domain.entities.Condition;
import cesim.codesystems.domain.usecases.Usecase;
import cesim.codesystems.domain.usecases.dependencies.Conditions.GetConditionByIdService;

import java.util.concurrent.CompletableFuture;

public class GetConditionByIdUseCase implements Usecase<GetConditionByIdUseCase.Input, GetConditionByIdUseCase.Output> {
    private final GetConditionByIdService getConditionByIdService;

    public GetConditionByIdUseCase(GetConditionByIdService getConditionByIdService) {
        this.getConditionByIdService = getConditionByIdService;
    }

    @Override
    public CompletableFuture<GetConditionByIdUseCase.Output> execute(GetConditionByIdUseCase.Input request) {
        return CompletableFuture.supplyAsync(() -> {
            Condition condition = getConditionByIdService.getById(request.id());
            return new Output(condition);
        });
    }

    public static record Input(String id) {
    }

    public static record Output(Condition condition) {
    }
}
