package cesim.codesystems.infrastructure.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.rest.core.annotation.RestResource;
import org.springframework.stereotype.Repository;

import cesim.codesystems.infrastructure.models.CodeSystemModel;
import io.swagger.v3.oas.annotations.tags.Tag;


@Repository
public interface CodeSystemRepository extends CrudRepository<CodeSystemModel, String>, PagingAndSortingRepository<CodeSystemModel, String> {
    @RestResource(exported = true)
    Page<CodeSystemModel> findAll(Specification<CodeSystemModel> spec, Pageable pageable);
}
