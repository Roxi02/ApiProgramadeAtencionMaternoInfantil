package cesim.codesystems.domain.usecases.CarePlans;

import cesim.codesystems.domain.entities.CarePlan;
import cesim.codesystems.domain.usecases.Usecase;
import cesim.codesystems.domain.usecases.dependencies.CarePlans.SearchCarePlanService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class SearchCarePlanUsecase implements Usecase<SearchCarePlanUsecase.Input, SearchCarePlanUsecase.Output> {
    final SearchCarePlanService searchCarePlanService;

    public SearchCarePlanUsecase(SearchCarePlanService searchCarePlanService) {
        this.searchCarePlanService = searchCarePlanService;
    }

    @Override
    public CompletableFuture<SearchCarePlanUsecase.Output> execute(SearchCarePlanUsecase.Input request) {
        return CompletableFuture.supplyAsync(() -> {
            List<CarePlan> results = searchCarePlanService.search(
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

    public static record Output(List<CarePlan> carePlans) {
    }
}
