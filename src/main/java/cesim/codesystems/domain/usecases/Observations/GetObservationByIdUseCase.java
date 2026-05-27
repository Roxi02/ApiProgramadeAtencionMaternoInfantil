package cesim.codesystems.domain.usecases.Observations;

import cesim.codesystems.domain.entities.Observation;
import cesim.codesystems.domain.usecases.Usecase;
import cesim.codesystems.domain.usecases.dependencies.Observations.GetObservationByIdService;

import java.util.concurrent.CompletableFuture;

public class GetObservationByIdUseCase implements Usecase<GetObservationByIdUseCase.Input, GetObservationByIdUseCase.Output> {
    private final GetObservationByIdService getObservationByIdService;

    public GetObservationByIdUseCase(GetObservationByIdService getObservationByIdService) {
        this.getObservationByIdService = getObservationByIdService;
    }

    @Override
    public CompletableFuture<GetObservationByIdUseCase.Output> execute(GetObservationByIdUseCase.Input request) {
        return CompletableFuture.supplyAsync(() -> {
            Observation observation = getObservationByIdService.getById(request.id());
            return new Output(observation);
        });
    }

    public static record Input(String id) {
    }

    public static record Output(Observation observation) {
    }
}
