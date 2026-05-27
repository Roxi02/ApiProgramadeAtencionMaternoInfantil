package cesim.codesystems.domain.usecases.CarePlans;

import cesim.codesystems.domain.entities.CarePlan;
import cesim.codesystems.domain.usecases.Usecase;
import cesim.codesystems.domain.usecases.dependencies.CarePlans.UpdateCarePlanService;

import java.util.concurrent.CompletableFuture;

public class UpdateCarePlanUsecase implements Usecase<UpdateCarePlanUsecase.Input, UpdateCarePlanUsecase.Output> {
    final UpdateCarePlanService updateCarePlanService;

    public UpdateCarePlanUsecase(UpdateCarePlanService updateCarePlanService) {
        this.updateCarePlanService = updateCarePlanService;
    }

    @Override
    public CompletableFuture<UpdateCarePlanUsecase.Output> execute(UpdateCarePlanUsecase.Input request) {
        return CompletableFuture.supplyAsync(() -> new Output(updateCarePlanService.update(request.id(), request.carePlan())));
    }

    public static record Input(String id, CarePlan carePlan) {
    }

    public static record Output(CarePlan carePlan) {
    }
}
