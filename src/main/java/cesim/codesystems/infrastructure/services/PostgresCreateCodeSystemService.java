package cesim.codesystems.infrastructure.services;

import org.springframework.stereotype.Service;

import cesim.codesystems.domain.entities.CodeSystem;
import cesim.codesystems.domain.usecases.dependencies.CreateCodeSystemService;
import cesim.codesystems.infrastructure.repository.CodeSystemRepository;
import cesim.codesystems.infrastructure.models.CodeSystemModel;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PostgresCreateCodeSystemService implements CreateCodeSystemService {
    final CodeSystemRepository codeSystemRepository;

    @Override
    public CodeSystem create(CodeSystem codeSystem) {
        CodeSystemModel model = CodeSystemModel.builder()
                .resource(codeSystem)
                .type(CodeSystemModel.Type.SYSTEM)
                .status(CodeSystemModel.Status.ACTIVE) 
                .build();
        CodeSystemModel savedModel = codeSystemRepository.save(model);
        return savedModel.getResource();
    }
}
