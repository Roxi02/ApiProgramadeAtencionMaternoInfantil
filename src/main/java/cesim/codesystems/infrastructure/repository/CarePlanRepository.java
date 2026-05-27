package cesim.codesystems.infrastructure.repository;

import cesim.codesystems.infrastructure.models.CarePlanModel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.rest.core.annotation.RestResource;
import org.springframework.stereotype.Repository;

@Repository
public interface CarePlanRepository extends CrudRepository<CarePlanModel, String>, PagingAndSortingRepository<CarePlanModel, String> {
    @RestResource(exported = true)
    Page<CarePlanModel> findAll(Specification<CarePlanModel> spec, Pageable pageable);
}
