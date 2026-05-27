package cesim.codesystems.domain.usecases.dependencies.DiagnosticReports;

import cesim.codesystems.domain.entities.DiagnosticReport;

public interface CreateDiagnosticReportService {
    DiagnosticReport create(DiagnosticReport diagnosticReport);
}
