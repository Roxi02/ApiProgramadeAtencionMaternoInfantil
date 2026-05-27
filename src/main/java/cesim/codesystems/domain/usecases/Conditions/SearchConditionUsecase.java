package cesim.codesystems.domain.usecases.Conditions;

import cesim.codesystems.domain.entities.Condition;
import cesim.codesystems.domain.usecases.Usecase;
import cesim.codesystems.domain.usecases.dependencies.Conditions.SearchConditionService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class SearchConditionUsecase implements Usecase<SearchConditionUsecase.Input, SearchConditionUsecase.Output> {
    final SearchConditionService searchConditionService;

    public SearchConditionUsecase(SearchConditionService searchConditionService) {
        this.searchConditionService = searchConditionService;
    }

    @Override
    public CompletableFuture<SearchConditionUsecase.Output> execute(SearchConditionUsecase.Input request) {
        return CompletableFuture.supplyAsync(() -> {
            List<Condition> results = searchConditionService.search(
                    request.subjectRef(),
                    request.from(),
                    request.to(),
                    request.clinicalStatus()
            );
            return new Output(results);
        });
    }

    public static record Input(String subjectRef, LocalDateTime from, LocalDateTime to, String clinicalStatus) {
    }

    public static record Output(List<Condition> conditions) {
    }
}
