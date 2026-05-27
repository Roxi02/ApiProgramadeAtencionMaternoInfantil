package cesim.codesystems.domain.usecases.dependencies;

import cesim.codesystems.domain.utils.Pageable;
import cesim.codesystems.domain.utils.Page;
import cesim.codesystems.domain.entities.CodeSystem;

public interface SearchCodeSystemService {
    Page<CodeSystem> search(Pageable pageable, String query);
}
