package cesim.codesystems.infrastructure.repository;

import cesim.codesystems.infrastructure.models.MedicationRequestModel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.rest.core.annotation.RestResource;
import org.springframework.stereotype.Repository;

@Repository
public interface MedicationRequestRepository extends CrudRepository<MedicationRequestModel, String>, PagingAndSortingRepository<MedicationRequestModel, String> {
    @RestResource(exported = true)
    Page<MedicationRequestModel> findAll(Specification<MedicationRequestModel> spec, Pageable pageable);
}
