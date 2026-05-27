package cesim.codesystems.domain.usecases.dependencies.DiagnosticReports;

import cesim.codesystems.domain.entities.DiagnosticReport;

public interface GetDiagnosticReportByIdService {
    DiagnosticReport getById(String id);
}
