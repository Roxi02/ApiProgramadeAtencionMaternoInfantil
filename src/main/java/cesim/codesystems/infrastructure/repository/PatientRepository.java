package cesim.codesystems.infrastructure.repository;

import cesim.codesystems.infrastructure.models.PatientModel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.rest.core.annotation.RestResource;
import org.springframework.stereotype.Repository;


@Repository
public interface PatientRepository extends CrudRepository<PatientModel, String>, PagingAndSortingRepository<PatientModel, String> {
    @RestResource(exported = true)
    Page<PatientModel> findAll(Specification<PatientModel> spec, Pageable pageable);
}
