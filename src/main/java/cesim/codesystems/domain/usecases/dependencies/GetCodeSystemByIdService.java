package cesim.codesystems.domain.usecases.dependencies;

import cesim.codesystems.domain.entities.CodeSystem;

public interface GetCodeSystemByIdService {
     CodeSystem getById(String id);
}
