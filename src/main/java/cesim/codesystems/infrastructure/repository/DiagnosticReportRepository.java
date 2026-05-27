package cesim.codesystems.infrastructure.repository;

import cesim.codesystems.infrastructure.models.DiagnosticReportModel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.rest.core.annotation.RestResource;
import org.springframework.stereotype.Repository;

@Repository
public interface DiagnosticReportRepository extends CrudRepository<DiagnosticReportModel, String>, PagingAndSortingRepository<DiagnosticReportModel, String> {
    @RestResource(exported = true)
    Page<DiagnosticReportModel> findAll(Specification<DiagnosticReportModel> spec, Pageable pageable);
}
