package cesim.codesystems.infrastructure.repository;

import cesim.codesystems.infrastructure.models.RelatedPersonModel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.rest.core.annotation.RestResource;
import org.springframework.stereotype.Repository;

@Repository
public interface RelatedPersonRepository extends CrudRepository<RelatedPersonModel, String>, PagingAndSortingRepository<RelatedPersonModel, String> {
    @RestResource(exported = true)
    Page<RelatedPersonModel> findAll(Specification<RelatedPersonModel> spec, Pageable pageable);
}
