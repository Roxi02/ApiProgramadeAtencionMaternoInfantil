package cesim.codesystems.infrastructure.services.Compositions;

import cesim.codesystems.domain.entities.Composition;
import cesim.codesystems.domain.usecases.dependencies.Compositions.CreateCompositionService;
import cesim.codesystems.infrastructure.models.CompositionModel;
import cesim.codesystems.infrastructure.repository.CompositionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PostgresCreateComposition implements CreateCompositionService {
    final CompositionRepository compositionRepository;

    @Override
    public Composition create(Composition composition) {
        CompositionModel model = CompositionModel.builder().resource(composition).build();
        return compositionRepository.save(model).getResource();
    }
}
