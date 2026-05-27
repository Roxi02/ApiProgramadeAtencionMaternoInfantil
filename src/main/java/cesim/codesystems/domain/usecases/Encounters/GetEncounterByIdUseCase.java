package cesim.codesystems.domain.usecases.Encounters;

import cesim.codesystems.domain.entities.Encounter;
import cesim.codesystems.domain.usecases.Usecase;
import cesim.codesystems.domain.usecases.dependencies.Encounters.GetEncounterByIdService;

import java.util.concurrent.CompletableFuture;

public class GetEncounterByIdUseCase implements Usecase<GetEncounterByIdUseCase.Input, GetEncounterByIdUseCase.Output> {
    private final GetEncounterByIdService getEncounterByIdService;

    public GetEncounterByIdUseCase(GetEncounterByIdService getEncounterByIdService) {
        this.getEncounterByIdService = getEncounterByIdService;
    }

    @Override
    public CompletableFuture<GetEncounterByIdUseCase.Output> execute(GetEncounterByIdUseCase.Input request) {
        return CompletableFuture.supplyAsync(() -> {
            Encounter encounter = getEncounterByIdService.getById(request.id());
            return new Output(encounter);
        });
    }

    public static record Input(String id) {
    }

    public static record Output(Encounter encounter) {
    }
}
