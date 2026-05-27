package cesim.codesystems.domain.usecases.Encounters;

import cesim.codesystems.domain.entities.Encounter;
import cesim.codesystems.domain.usecases.Usecase;
import cesim.codesystems.domain.usecases.dependencies.Encounters.CreateEncounterService;

import java.util.concurrent.CompletableFuture;

public class CreateEncounterUsecase implements Usecase<CreateEncounterUsecase.Input, CreateEncounterUsecase.Output> {
    final CreateEncounterService createEncounterService;

    public CreateEncounterUsecase(CreateEncounterService createEncounterService) {
        this.createEncounterService = createEncounterService;
    }

    @Override
    public CompletableFuture<CreateEncounterUsecase.Output> execute(CreateEncounterUsecase.Input request) {
        return CompletableFuture.supplyAsync(() -> {
            Encounter createdEncounter = createEncounterService.create(request.encounter());
            return new Output(createdEncounter);
        });
    }

    public static record Input(Encounter encounter) {
    }

    public static record Output(Encounter encounter) {
    }
}
