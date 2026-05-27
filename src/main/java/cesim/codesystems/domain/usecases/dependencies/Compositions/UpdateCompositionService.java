package cesim.codesystems.domain.usecases.dependencies.Compositions;

import cesim.codesystems.domain.entities.Composition;

public interface UpdateCompositionService {
    Composition update(String id, Composition composition);
}
