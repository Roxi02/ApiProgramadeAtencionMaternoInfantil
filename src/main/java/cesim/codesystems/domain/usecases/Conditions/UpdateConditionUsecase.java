package cesim.codesystems.domain.usecases.Conditions;

import cesim.codesystems.domain.entities.Condition;
import cesim.codesystems.domain.usecases.Usecase;
import cesim.codesystems.domain.usecases.dependencies.Conditions.UpdateConditionService;

import java.util.concurrent.CompletableFuture;

public class UpdateConditionUsecase implements Usecase<UpdateConditionUsecase.Input, UpdateConditionUsecase.Output> {
    final UpdateConditionService updateConditionService;

    public UpdateConditionUsecase(UpdateConditionService updateConditionService) {
        this.updateConditionService = updateConditionService;
    }

    @Override
    public CompletableFuture<UpdateConditionUsecase.Output> execute(UpdateConditionUsecase.Input request) {
        return CompletableFuture.supplyAsync(() -> new Output(updateConditionService.update(request.id(), request.condition())));
    }

    public static record Input(String id, Condition condition) {
    }

    public static record Output(Condition condition) {
    }
}
