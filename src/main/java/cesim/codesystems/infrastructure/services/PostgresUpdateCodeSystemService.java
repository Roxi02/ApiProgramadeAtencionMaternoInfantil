package cesim.codesystems.infrastructure.services;

import org.springframework.stereotype.Service;

import cesim.codesystems.domain.entities.CodeSystem;
import cesim.codesystems.domain.usecases.dependencies.UpdateCodeSystemService;
import cesim.codesystems.infrastructure.repository.CodeSystemRepository;
import cesim.codesystems.infrastructure.models.CodeSystemModel;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PostgresUpdateCodeSystemService implements UpdateCodeSystemService {
    private final CodeSystemRepository codeSystemRepository;

    @Override
    public CodeSystem update(String id, CodeSystem codeSystem) {
        CodeSystemModel existingModel = codeSystemRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("CodeSystem not found with id: " + id));

        existingModel.setResource(codeSystem);
        CodeSystemModel updatedModel = codeSystemRepository.save(existingModel);
        return updatedModel.getResource();
    }
}
