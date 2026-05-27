package cesim.codesystems.domain.usecases.ServiceRequests;

import cesim.codesystems.domain.entities.ServiceRequest;
import cesim.codesystems.domain.usecases.Usecase;
import cesim.codesystems.domain.usecases.dependencies.ServiceRequests.SearchServiceRequestService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class SearchServiceRequestUsecase implements Usecase<SearchServiceRequestUsecase.Input, SearchServiceRequestUsecase.Output> {
    final SearchServiceRequestService searchServiceRequestService;

    public SearchServiceRequestUsecase(SearchServiceRequestService searchServiceRequestService) {
        this.searchServiceRequestService = searchServiceRequestService;
    }

    @Override
    public CompletableFuture<SearchServiceRequestUsecase.Output> execute(SearchServiceRequestUsecase.Input request) {
        return CompletableFuture.supplyAsync(() -> new Output(
                searchServiceRequestService.search(request.subjectRef(), request.from(), request.to(), request.status())
        ));
    }

    public static record Input(String subjectRef, LocalDateTime from, LocalDateTime to, String status) {
    }

    public static record Output(List<ServiceRequest> serviceRequests) {
    }
}
