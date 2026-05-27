package cesim.codesystems.domain.usecases;

import java.util.concurrent.CompletableFuture;
import cesim.codesystems.domain.entities.CodeSystem;
import cesim.codesystems.domain.usecases.dependencies.SearchCodeSystemService;
import cesim.codesystems.domain.utils.Pageable;
import cesim.codesystems.domain.utils.Page;

public class SearchCodeSystemUsecase implements Usecase<SearchCodeSystemUsecase.Input, SearchCodeSystemUsecase.Output> {
    final SearchCodeSystemService codeSystemService;

    public SearchCodeSystemUsecase(SearchCodeSystemService codeSystemService) {
        this.codeSystemService = codeSystemService;
    }
    
    @Override
    public CompletableFuture<SearchCodeSystemUsecase.Output> execute(SearchCodeSystemUsecase.Input request) {
        return CompletableFuture.supplyAsync(() -> {
            Page<CodeSystem> page = codeSystemService.search(request.pageable(), request.query());
            return new Output(page);
        });
    }

    public static record Input(
            Pageable pageable,
            String query) {
    }

    public static record Output( 
            Page<CodeSystem> page) {
    }
}
