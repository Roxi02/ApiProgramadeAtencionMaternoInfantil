package cesim.codesystems.infrastructure.repository;

import cesim.codesystems.infrastructure.models.ConditionModel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.rest.core.annotation.RestResource;
import org.springframework.stereotype.Repository;

@Repository
public interface ConditionRepository extends CrudRepository<ConditionModel, String>, PagingAndSortingRepository<ConditionModel, String> {
    @RestResource(exported = true)
    Page<ConditionModel> findAll(Specification<ConditionModel> spec, Pageable pageable);
}
