package cesim.codesystems.infrastructure.services;

import org.springframework.stereotype.Service;

import cesim.codesystems.domain.entities.CodeSystem;
import cesim.codesystems.domain.usecases.dependencies.GetCodeSystemByIdService;
import cesim.codesystems.infrastructure.repository.CodeSystemRepository;
import cesim.codesystems.infrastructure.models.CodeSystemModel;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PostgresGetCodeSystemByIdService implements GetCodeSystemByIdService {
    private final CodeSystemRepository codeSystemRepository;

    public CodeSystem getById(String id) {
        CodeSystemModel model = codeSystemRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("CodeSystem not found with id: " + id));
        return model.getResource();
    }
}
