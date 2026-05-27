package cesim.codesystems.domain.usecases.CarePlans;

import cesim.codesystems.domain.entities.CarePlan;
import cesim.codesystems.domain.usecases.Usecase;
import cesim.codesystems.domain.usecases.dependencies.CarePlans.CreateCarePlanService;

import java.util.concurrent.CompletableFuture;

public class CreateCarePlanUsecase implements Usecase<CreateCarePlanUsecase.Input, CreateCarePlanUsecase.Output> {
    final CreateCarePlanService createCarePlanService;

    public CreateCarePlanUsecase(CreateCarePlanService createCarePlanService) {
        this.createCarePlanService = createCarePlanService;
    }

    @Override
    public CompletableFuture<CreateCarePlanUsecase.Output> execute(CreateCarePlanUsecase.Input request) {
        return CompletableFuture.supplyAsync(() -> {
            CarePlan createdCarePlan = createCarePlanService.create(request.carePlan());
            return new Output(createdCarePlan);
        });
    }

    public static record Input(CarePlan carePlan) {
    }

    public static record Output(CarePlan carePlan) {
    }
}
