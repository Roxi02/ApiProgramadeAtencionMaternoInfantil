package cesim.codesystems.infrastructure.services.DiagnosticReports;

import cesim.codesystems.domain.entities.DiagnosticReport;
import cesim.codesystems.domain.usecases.dependencies.DiagnosticReports.GetDiagnosticReportByIdService;
import cesim.codesystems.infrastructure.models.DiagnosticReportModel;
import cesim.codesystems.infrastructure.repository.DiagnosticReportRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PostgresGetDiagnosticReport implements GetDiagnosticReportByIdService {
    private final DiagnosticReportRepository diagnosticReportRepository;

    public DiagnosticReport getById(String id) {
        DiagnosticReportModel model = diagnosticReportRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("DiagnosticReport not found with id: " + id));
        return model.getResource();
    }
}
