package cesim.codesystems.domain.usecases.Observations;

import cesim.codesystems.domain.entities.Observation;
import cesim.codesystems.domain.usecases.Usecase;
import cesim.codesystems.domain.usecases.dependencies.Observations.CreateObservationService;

import java.util.concurrent.CompletableFuture;

public class CreateObservationUsecase implements Usecase<CreateObservationUsecase.Input, CreateObservationUsecase.Output> {
    final CreateObservationService createObservationService;

    public CreateObservationUsecase(CreateObservationService createObservationService) {
        this.createObservationService = createObservationService;
    }

    @Override
    public CompletableFuture<CreateObservationUsecase.Output> execute(CreateObservationUsecase.Input request) {
        return CompletableFuture.supplyAsync(() -> {
            Observation createdObservation = createObservationService.create(request.observation());
            return new Output(createdObservation);
        });
    }

    public static record Input(Observation observation) {
    }

    public static record Output(Observation observation) {
    }
}
