package cesim.codesystems.domain.usecases.MedicationRequests;

import cesim.codesystems.domain.entities.MedicationRequest;
import cesim.codesystems.domain.usecases.Usecase;
import cesim.codesystems.domain.usecases.dependencies.MedicationRequests.SearchMedicationRequestService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class SearchMedicationRequestUsecase implements Usecase<SearchMedicationRequestUsecase.Input, SearchMedicationRequestUsecase.Output> {
    final SearchMedicationRequestService searchMedicationRequestService;

    public SearchMedicationRequestUsecase(SearchMedicationRequestService searchMedicationRequestService) {
        this.searchMedicationRequestService = searchMedicationRequestService;
    }

    @Override
    public CompletableFuture<SearchMedicationRequestUsecase.Output> execute(SearchMedicationRequestUsecase.Input request) {
        return CompletableFuture.supplyAsync(() -> new Output(
                searchMedicationRequestService.search(request.subjectRef(), request.from(), request.to(), request.status())
        ));
    }

    public static record Input(String subjectRef, LocalDateTime from, LocalDateTime to, String status) {
    }

    public static record Output(List<MedicationRequest> medicationRequests) {
    }
}
