package cesim.codesystems.domain.usecases.DiagnosticReports;

import cesim.codesystems.domain.entities.DiagnosticReport;
import cesim.codesystems.domain.usecases.Usecase;
import cesim.codesystems.domain.usecases.dependencies.DiagnosticReports.CreateDiagnosticReportService;

import java.util.concurrent.CompletableFuture;

public class CreateDiagnosticReportUsecase implements Usecase<CreateDiagnosticReportUsecase.Input, CreateDiagnosticReportUsecase.Output> {
    final CreateDiagnosticReportService createDiagnosticReportService;

    public CreateDiagnosticReportUsecase(CreateDiagnosticReportService createDiagnosticReportService) {
        this.createDiagnosticReportService = createDiagnosticReportService;
    }

    @Override
    public CompletableFuture<CreateDiagnosticReportUsecase.Output> execute(CreateDiagnosticReportUsecase.Input request) {
        return CompletableFuture.supplyAsync(() -> new Output(createDiagnosticReportService.create(request.diagnosticReport())));
    }

    public static record Input(DiagnosticReport diagnosticReport) {
    }

    public static record Output(DiagnosticReport diagnosticReport) {
    }
}
