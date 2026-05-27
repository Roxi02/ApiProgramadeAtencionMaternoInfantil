package cesim.codesystems.domain.usecases.Encounters;

import cesim.codesystems.domain.entities.Encounter;
import cesim.codesystems.domain.usecases.Usecase;
import cesim.codesystems.domain.usecases.dependencies.Encounters.SearchEncounterService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class SearchEncounterUsecase implements Usecase<SearchEncounterUsecase.Input, SearchEncounterUsecase.Output> {
    final SearchEncounterService searchEncounterService;

    public SearchEncounterUsecase(SearchEncounterService searchEncounterService) {
        this.searchEncounterService = searchEncounterService;
    }

    @Override
    public CompletableFuture<SearchEncounterUsecase.Output> execute(SearchEncounterUsecase.Input request) {
        return CompletableFuture.supplyAsync(() -> {
            List<Encounter> results = searchEncounterService.search(
                    request.subjectRef(),
                    request.from(),
                    request.to(),
                    request.status()
            );
            return new Output(results);
        });
    }

    public static record Input(String subjectRef, LocalDateTime from, LocalDateTime to, String status) {
    }

    public static record Output(List<Encounter> encounters) {
    }
}
