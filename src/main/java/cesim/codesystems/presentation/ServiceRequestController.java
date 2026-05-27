package cesim.codesystems.presentation;

import cesim.codesystems.domain.entities.ServiceRequest;
import cesim.codesystems.domain.usecases.ServiceRequests.CreateServiceRequestUsecase;
import cesim.codesystems.domain.usecases.ServiceRequests.GetServiceRequestByIdUseCase;
import cesim.codesystems.domain.usecases.ServiceRequests.SearchServiceRequestUsecase;
import cesim.codesystems.domain.usecases.ServiceRequests.UpdateServiceRequestUsecase;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@Tag(
        name = "cesim/codesystems/infrastructure/services/ServiceRequests",
        description = "The service request related service",
        externalDocs = @io.swagger.v3.oas.annotations.ExternalDocumentation(
                description = "FHIR ServiceRequest Documentation",
                url = "https://www.hl7.org/fhir/servicerequest.html"
        )
)
@RequestMapping("/api/v1/servicerequests")
@RequiredArgsConstructor
public class ServiceRequestController {
    private final CreateServiceRequestUsecase createServiceRequestUsecase;
    private final GetServiceRequestByIdUseCase getServiceRequestByIdUseCase;
    private final UpdateServiceRequestUsecase updateServiceRequestUsecase;
    private final SearchServiceRequestUsecase searchServiceRequestUsecase;

    @PostMapping("/")
    public CompletableFuture<ServiceRequest> create(@RequestBody CreateServiceRequestUsecase.Input input) {
        return createServiceRequestUsecase.execute(input).thenApply(CreateServiceRequestUsecase.Output::serviceRequest);
    }

    @GetMapping("/{id}")
    public CompletableFuture<ServiceRequest> getById(@PathVariable String id) {
        return getServiceRequestByIdUseCase.execute(new GetServiceRequestByIdUseCase.Input(id))
                .thenApply(GetServiceRequestByIdUseCase.Output::serviceRequest);
    }

    @PatchMapping("/{id}")
    public CompletableFuture<ServiceRequest> update(@PathVariable String id, @RequestBody ServiceRequest serviceRequest) {
        return updateServiceRequestUsecase.execute(new UpdateServiceRequestUsecase.Input(id, serviceRequest))
                .thenApply(UpdateServiceRequestUsecase.Output::serviceRequest);
    }

    @GetMapping("/search")
    public CompletableFuture<List<ServiceRequest>> search(
            @RequestParam(required = false) String subjectRef,
            @RequestParam(required = false) String from,
            @RequestParam(required = false) String to,
            @RequestParam(required = false) String status) {
        LocalDateTime fromDate = from == null || from.isBlank() ? null : LocalDateTime.parse(from);
        LocalDateTime toDate = to == null || to.isBlank() ? null : LocalDateTime.parse(to);
        return searchServiceRequestUsecase.execute(new SearchServiceRequestUsecase.Input(subjectRef, fromDate, toDate, status))
                .thenApply(SearchServiceRequestUsecase.Output::serviceRequests);
    }
}
