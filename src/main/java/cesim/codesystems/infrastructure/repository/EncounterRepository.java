package cesim.codesystems.infrastructure.repository;

import cesim.codesystems.infrastructure.models.EncounterModel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.rest.core.annotation.RestResource;
import org.springframework.stereotype.Repository;

@Repository
public interface EncounterRepository extends CrudRepository<EncounterModel, String>, PagingAndSortingRepository<EncounterModel, String> {
    @RestResource(exported = true)
    Page<EncounterModel> findAll(Specification<EncounterModel> spec, Pageable pageable);
}
