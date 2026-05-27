package cesim.codesystems.infrastructure.services.Compositions;

import cesim.codesystems.domain.entities.Composition;
import cesim.codesystems.domain.usecases.dependencies.Compositions.UpdateCompositionService;
import cesim.codesystems.infrastructure.models.CompositionModel;
import cesim.codesystems.infrastructure.repository.CompositionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PostgresUpdateComposition implements UpdateCompositionService {
    private final CompositionRepository compositionRepository;

    @Override
    public Composition update(String id, Composition composition) {
        CompositionModel existing = compositionRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Composition not found with id: " + id));
        existing.setResource(composition);
        return compositionRepository.save(existing).getResource();
    }
}
