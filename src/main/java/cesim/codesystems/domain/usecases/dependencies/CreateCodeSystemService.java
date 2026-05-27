package cesim.codesystems.domain.usecases.dependencies;

import cesim.codesystems.domain.entities.CodeSystem;

public interface  CreateCodeSystemService {
    CodeSystem create(CodeSystem codeSystem);  
}
