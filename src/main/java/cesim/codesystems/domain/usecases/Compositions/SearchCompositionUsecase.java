package cesim.codesystems.domain.usecases.Compositions;

import cesim.codesystems.domain.entities.Composition;
import cesim.codesystems.domain.usecases.Usecase;
import cesim.codesystems.domain.usecases.dependencies.Compositions.SearchCompositionService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class SearchCompositionUsecase implements Usecase<SearchCompositionUsecase.Input, SearchCompositionUsecase.Output> {
    final SearchCompositionService searchCompositionService;

    public SearchCompositionUsecase(SearchCompositionService searchCompositionService) {
        this.searchCompositionService = searchCompositionService;
    }

    @Override
    public CompletableFuture<SearchCompositionUsecase.Output> execute(SearchCompositionUsecase.Input request) {
        return CompletableFuture.supplyAsync(() -> new Output(
                searchCompositionService.search(request.subjectRef(), request.from(), request.to(), request.status())
        ));
    }

    public static record Input(String subjectRef, LocalDateTime from, LocalDateTime to, String status) {
    }

    public static record Output(List<Composition> compositions) {
    }
}
