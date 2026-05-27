package cesim.codesystems.infrastructure.services.DiagnosticReports;

import cesim.codesystems.domain.entities.DiagnosticReport;
import cesim.codesystems.domain.usecases.dependencies.DiagnosticReports.CreateDiagnosticReportService;
import cesim.codesystems.infrastructure.models.DiagnosticReportModel;
import cesim.codesystems.infrastructure.repository.DiagnosticReportRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PostgresCreateDiagnosticReport implements CreateDiagnosticReportService {
    final DiagnosticReportRepository diagnosticReportRepository;

    @Override
    public DiagnosticReport create(DiagnosticReport diagnosticReport) {
        DiagnosticReportModel model = DiagnosticReportModel.builder().resource(diagnosticReport).build();
        return diagnosticReportRepository.save(model).getResource();
    }
}
