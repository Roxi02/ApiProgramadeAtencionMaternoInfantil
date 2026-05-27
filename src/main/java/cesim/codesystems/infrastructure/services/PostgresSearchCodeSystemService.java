package cesim.codesystems.infrastructure.services;

import cesim.codesystems.domain.usecases.dependencies.SearchCodeSystemService;

import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import cesim.codesystems.domain.entities.CodeSystem;
import cesim.codesystems.domain.utils.Page;
import cesim.codesystems.domain.utils.Pageable;
import cesim.codesystems.infrastructure.repository.CodeSystemRepository;
import cesim.codesystems.infrastructure.models.CodeSystemModel;
import cesim.codesystems.infrastructure.repository.rsql.CustomRsqlVisitor;
import cz.jirutka.rsql.parser.RSQLParser;
import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.PageRequest;

@Service
@RequiredArgsConstructor
public class PostgresSearchCodeSystemService implements SearchCodeSystemService {
    final CodeSystemRepository codeSystemRepository;

    @Override
    public Page<CodeSystem> search(Pageable pageable, String query) {

        // Create base specification
        Specification<CodeSystemModel> spec = Specification.where(null);

        // Add RSQL filter if present
        if (query != null && !query.isEmpty()) {
            var rootNode = new RSQLParser().parse(query);
            spec = rootNode.accept(new CustomRsqlVisitor<CodeSystemModel>());
        }
        var sort = Sort.by(
                pageable.sortDirection().equals("asc") ? Sort.Direction.ASC : Sort.Direction.DESC,
                pageable.sortBy());

        var results = codeSystemRepository.findAll(spec, PageRequest.of(
                pageable.page(),
                pageable.size(),
                sort));

        return new Page<>(results.getNumber(), results.getSize(), results.getTotalPages(),
                results.toList().stream().map(
                        csm -> csm.getResource()).toList());
    }

}
