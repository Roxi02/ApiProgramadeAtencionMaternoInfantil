package cesim.codesystems.domain.usecases.dependencies.Compositions;

import cesim.codesystems.domain.entities.Composition;

public interface GetCompositionByIdService {
    Composition getById(String id);
}
