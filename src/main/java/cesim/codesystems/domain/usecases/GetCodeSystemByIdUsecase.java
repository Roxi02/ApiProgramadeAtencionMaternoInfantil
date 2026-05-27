package cesim.codesystems.domain.usecases;

import java.util.concurrent.CompletableFuture;

import cesim.codesystems.domain.entities.CodeSystem;
import cesim.codesystems.domain.usecases.dependencies.GetCodeSystemByIdService;

public class GetCodeSystemByIdUsecase implements Usecase<GetCodeSystemByIdUsecase.Input, GetCodeSystemByIdUsecase.Output> {
    final GetCodeSystemByIdService codeSystemService;

    public GetCodeSystemByIdUsecase(GetCodeSystemByIdService codeSystemService) {
        this.codeSystemService = codeSystemService;
    }

    @Override
    public CompletableFuture<GetCodeSystemByIdUsecase.Output> execute(GetCodeSystemByIdUsecase.Input request) {
        return CompletableFuture.supplyAsync(() -> {
            CodeSystem codeSystem = codeSystemService.getById(request.id());
            return new Output(codeSystem);
        });
    }

    public static record Input(String id) {
    }

    public static record Output(CodeSystem codeSystem) {
    }
}
