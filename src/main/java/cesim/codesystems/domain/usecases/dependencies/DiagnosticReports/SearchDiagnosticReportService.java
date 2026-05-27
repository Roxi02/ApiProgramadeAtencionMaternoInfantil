package cesim.codesystems.domain.usecases.dependencies.DiagnosticReports;

import cesim.codesystems.domain.entities.DiagnosticReport;

import java.time.LocalDateTime;
import java.util.List;

public interface SearchDiagnosticReportService {
    List<DiagnosticReport> search(String subjectRef, LocalDateTime from, LocalDateTime to, String status);
}
