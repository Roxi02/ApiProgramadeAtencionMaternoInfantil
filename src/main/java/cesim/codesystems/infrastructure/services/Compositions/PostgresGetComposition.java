package cesim.codesystems.infrastructure.services.Compositions;

import cesim.codesystems.domain.entities.Composition;
import cesim.codesystems.domain.usecases.dependencies.Compositions.GetCompositionByIdService;
import cesim.codesystems.infrastructure.models.CompositionModel;
import cesim.codesystems.infrastructure.repository.CompositionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PostgresGetComposition implements GetCompositionByIdService {
    private final CompositionRepository compositionRepository;

    public Composition getById(String id) {
        CompositionModel model = compositionRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Composition not found with id: " + id));
        return model.getResource();
    }
}
