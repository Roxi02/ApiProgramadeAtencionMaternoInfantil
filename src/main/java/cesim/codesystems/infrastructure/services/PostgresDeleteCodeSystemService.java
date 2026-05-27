package cesim.codesystems.infrastructure.services;

import org.springframework.stereotype.Service;

import cesim.codesystems.domain.usecases.dependencies.DeleteCodeSystemService;
import cesim.codesystems.infrastructure.repository.CodeSystemRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PostgresDeleteCodeSystemService implements DeleteCodeSystemService{
    private final CodeSystemRepository codeSystemRepository;

    public void delete(String id) {
        if (!codeSystemRepository.existsById(id)) {
            throw new IllegalArgumentException("CodeSystem not found with id: " + id);
        }
        codeSystemRepository.deleteById(id);
    }
}
