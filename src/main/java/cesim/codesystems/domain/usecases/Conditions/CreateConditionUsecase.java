package cesim.codesystems.domain.usecases.Conditions;

import cesim.codesystems.domain.entities.Condition;
import cesim.codesystems.domain.usecases.Usecase;
import cesim.codesystems.domain.usecases.dependencies.Conditions.CreateConditionService;

import java.util.concurrent.CompletableFuture;

public class CreateConditionUsecase implements Usecase<CreateConditionUsecase.Input, CreateConditionUsecase.Output> {
    final CreateConditionService createConditionService;

    public CreateConditionUsecase(CreateConditionService createConditionService) {
        this.createConditionService = createConditionService;
    }

    @Override
    public CompletableFuture<CreateConditionUsecase.Output> execute(CreateConditionUsecase.Input request) {
        return CompletableFuture.supplyAsync(() -> {
            Condition createdCondition = createConditionService.create(request.condition());
            return new Output(createdCondition);
        });
    }

    public static record Input(Condition condition) {
    }

    public static record Output(Condition condition) {
    }
}
