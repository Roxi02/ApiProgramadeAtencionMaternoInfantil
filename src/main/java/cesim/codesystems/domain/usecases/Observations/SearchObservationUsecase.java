package cesim.codesystems.domain.usecases.Observations;

import cesim.codesystems.domain.entities.Observation;
import cesim.codesystems.domain.usecases.Usecase;
import cesim.codesystems.domain.usecases.dependencies.Observations.SearchObservationService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class SearchObservationUsecase implements Usecase<SearchObservationUsecase.Input, SearchObservationUsecase.Output> {
    final SearchObservationService searchObservationService;

    public SearchObservationUsecase(SearchObservationService searchObservationService) {
        this.searchObservationService = searchObservationService;
    }

    @Override
    public CompletableFuture<SearchObservationUsecase.Output> execute(SearchObservationUsecase.Input request) {
        return CompletableFuture.supplyAsync(() -> {
            List<Observation> results = searchObservationService.search(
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

    public static record Output(List<Observation> observations) {
    }
}
