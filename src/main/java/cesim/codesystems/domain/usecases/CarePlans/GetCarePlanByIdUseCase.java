package cesim.codesystems.domain.usecases.CarePlans;

import cesim.codesystems.domain.entities.CarePlan;
import cesim.codesystems.domain.usecases.Usecase;
import cesim.codesystems.domain.usecases.dependencies.CarePlans.GetCarePlanByIdService;

import java.util.concurrent.CompletableFuture;

public class GetCarePlanByIdUseCase implements Usecase<GetCarePlanByIdUseCase.Input, GetCarePlanByIdUseCase.Output> {
    private final GetCarePlanByIdService getCarePlanByIdService;

    public GetCarePlanByIdUseCase(GetCarePlanByIdService getCarePlanByIdService) {
        this.getCarePlanByIdService = getCarePlanByIdService;
    }

    @Override
    public CompletableFuture<GetCarePlanByIdUseCase.Output> execute(GetCarePlanByIdUseCase.Input request) {
        return CompletableFuture.supplyAsync(() -> {
            CarePlan carePlan = getCarePlanByIdService.getById(request.id());
            return new Output(carePlan);
        });
    }

    public static record Input(String id) {
    }

    public static record Output(CarePlan carePlan) {
    }
}
