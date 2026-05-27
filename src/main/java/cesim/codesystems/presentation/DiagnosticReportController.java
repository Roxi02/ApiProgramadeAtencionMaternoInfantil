package cesim.codesystems.presentation;

import cesim.codesystems.domain.entities.DiagnosticReport;
import cesim.codesystems.domain.usecases.DiagnosticReports.CreateDiagnosticReportUsecase;
import cesim.codesystems.domain.usecases.DiagnosticReports.GetDiagnosticReportByIdUseCase;
import cesim.codesystems.domain.usecases.DiagnosticReports.SearchDiagnosticReportUsecase;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@Tag(
        name = "cesim/codesystems/infrastructure/services/DiagnosticReports",
        description = "The diagnostic report related service",
        externalDocs = @io.swagger.v3.oas.annotations.ExternalDocumentation(
                description = "FHIR DiagnosticReport Documentation",
                url = "https://www.hl7.org/fhir/diagnosticreport.html"
        )
)
@RequestMapping("/api/v1/diagnosticreports")
@RequiredArgsConstructor
public class DiagnosticReportController {
    private final CreateDiagnosticReportUsecase createDiagnosticReportUsecase;
    private final GetDiagnosticReportByIdUseCase getDiagnosticReportByIdUseCase;
    private final SearchDiagnosticReportUsecase searchDiagnosticReportUsecase;

    @PostMapping("/")
    public CompletableFuture<DiagnosticReport> create(@RequestBody CreateDiagnosticReportUsecase.Input input) {
        return createDiagnosticReportUsecase.execute(input).thenApply(CreateDiagnosticReportUsecase.Output::diagnosticReport);
    }

    @GetMapping("/{id}")
    public CompletableFuture<DiagnosticReport> getById(@PathVariable String id) {
        return getDiagnosticReportByIdUseCase.execute(new GetDiagnosticReportByIdUseCase.Input(id))
                .thenApply(GetDiagnosticReportByIdUseCase.Output::diagnosticReport);
    }

    @GetMapping("/search")
    public CompletableFuture<List<DiagnosticReport>> search(
            @RequestParam(required = false) String subjectRef,
            @RequestParam(required = false) String from,
            @RequestParam(required = false) String to,
            @RequestParam(required = false) String status) {
        LocalDateTime fromDate = from == null || from.isBlank() ? null : LocalDateTime.parse(from);
        LocalDateTime toDate = to == null || to.isBlank() ? null : LocalDateTime.parse(to);
        return searchDiagnosticReportUsecase.execute(new SearchDiagnosticReportUsecase.Input(subjectRef, fromDate, toDate, status))
                .thenApply(SearchDiagnosticReportUsecase.Output::diagnosticReports);
    }
}
