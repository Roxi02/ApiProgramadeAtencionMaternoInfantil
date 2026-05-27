package cesim.codesystems.domain.usecases.DiagnosticReports;

import cesim.codesystems.domain.entities.DiagnosticReport;
import cesim.codesystems.domain.usecases.Usecase;
import cesim.codesystems.domain.usecases.dependencies.DiagnosticReports.GetDiagnosticReportByIdService;

import java.util.concurrent.CompletableFuture;

public class GetDiagnosticReportByIdUseCase implements Usecase<GetDiagnosticReportByIdUseCase.Input, GetDiagnosticReportByIdUseCase.Output> {
    private final GetDiagnosticReportByIdService getDiagnosticReportByIdService;

    public GetDiagnosticReportByIdUseCase(GetDiagnosticReportByIdService getDiagnosticReportByIdService) {
        this.getDiagnosticReportByIdService = getDiagnosticReportByIdService;
    }

    @Override
    public CompletableFuture<GetDiagnosticReportByIdUseCase.Output> execute(GetDiagnosticReportByIdUseCase.Input request) {
        return CompletableFuture.supplyAsync(() -> new Output(getDiagnosticReportByIdService.getById(request.id())));
    }

    public static record Input(String id) {
    }

    public static record Output(DiagnosticReport diagnosticReport) {
    }
}
