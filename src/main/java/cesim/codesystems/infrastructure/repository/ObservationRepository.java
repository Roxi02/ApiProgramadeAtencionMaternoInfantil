package cesim.codesystems.infrastructure.repository;

import cesim.codesystems.infrastructure.models.ObservationModel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.rest.core.annotation.RestResource;
import org.springframework.stereotype.Repository;

@Repository
public interface ObservationRepository extends CrudRepository<ObservationModel, String>, PagingAndSortingRepository<ObservationModel, String> {
    @RestResource(exported = true)
    Page<ObservationModel> findAll(Specification<ObservationModel> spec, Pageable pageable);
}
