package cesim.codesystems.domain.usecases.dependencies;

import cesim.codesystems.domain.entities.CodeSystem;

public interface UpdateCodeSystemService {
    CodeSystem update(String id, CodeSystem codeSystem);
}
