package cesim.codesystems.infrastructure.services.DiagnosticReports;

import cesim.codesystems.domain.entities.DiagnosticReport;
import cesim.codesystems.domain.usecases.dependencies.DiagnosticReports.SearchDiagnosticReportService;
import cesim.codesystems.infrastructure.repository.DiagnosticReportRepository;
import cesim.codesystems.infrastructure.services.search.SearchFilterUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.StreamSupport;

@Service
@RequiredArgsConstructor
public class PostgresSearchDiagnosticReport implements SearchDiagnosticReportService {
    private final DiagnosticReportRepository diagnosticReportRepository;

    @Override
    public List<DiagnosticReport> search(String subjectRef, LocalDateTime from, LocalDateTime to, String status) {
        return StreamSupport.stream(diagnosticReportRepository.findAll().spliterator(), false)
                .map(model -> model.getResource())
                .filter(dr -> SearchFilterUtils.matchesSubject(subjectRef, dr.subject() != null ? dr.subject().reference() : null))
                .filter(dr -> SearchFilterUtils.matchesStatus(status, dr.status()))
                .filter(dr -> SearchFilterUtils.matchesRange(dr.effectiveDateTime(), from, to))
                .toList();
    }
}
