package cesim.codesystems.domain.usecases.DiagnosticReports;

import cesim.codesystems.domain.entities.DiagnosticReport;
import cesim.codesystems.domain.usecases.Usecase;
import cesim.codesystems.domain.usecases.dependencies.DiagnosticReports.SearchDiagnosticReportService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class SearchDiagnosticReportUsecase implements Usecase<SearchDiagnosticReportUsecase.Input, SearchDiagnosticReportUsecase.Output> {
    final SearchDiagnosticReportService searchDiagnosticReportService;

    public SearchDiagnosticReportUsecase(SearchDiagnosticReportService searchDiagnosticReportService) {
        this.searchDiagnosticReportService = searchDiagnosticReportService;
    }

    @Override
    public CompletableFuture<SearchDiagnosticReportUsecase.Output> execute(SearchDiagnosticReportUsecase.Input request) {
        return CompletableFuture.supplyAsync(() -> new Output(
                searchDiagnosticReportService.search(request.subjectRef(), request.from(), request.to(), request.status())
        ));
    }

    public static record Input(String subjectRef, LocalDateTime from, LocalDateTime to, String status) {
    }

    public static record Output(List<DiagnosticReport> diagnosticReports) {
    }
}
