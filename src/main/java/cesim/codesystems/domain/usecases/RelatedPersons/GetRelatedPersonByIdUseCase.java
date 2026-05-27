package cesim.codesystems.domain.usecases.RelatedPersons;

import cesim.codesystems.domain.entities.RelatedPerson;
import cesim.codesystems.domain.usecases.Usecase;
import cesim.codesystems.domain.usecases.dependencies.RelatedPersons.GetRelatedPersonByIdService;

import java.util.concurrent.CompletableFuture;

public class GetRelatedPersonByIdUseCase implements Usecase<GetRelatedPersonByIdUseCase.Input, GetRelatedPersonByIdUseCase.Output> {
    private final GetRelatedPersonByIdService getRelatedPersonByIdService;

    public GetRelatedPersonByIdUseCase(GetRelatedPersonByIdService getRelatedPersonByIdService) {
        this.getRelatedPersonByIdService = getRelatedPersonByIdService;
    }

    @Override
    public CompletableFuture<GetRelatedPersonByIdUseCase.Output> execute(GetRelatedPersonByIdUseCase.Input request) {
        return CompletableFuture.supplyAsync(() -> {
            RelatedPerson relatedPerson = getRelatedPersonByIdService.getById(request.id());
            return new Output(relatedPerson);
        });
    }

    public static record Input(String id) {
    }

    public static record Output(RelatedPerson relatedPerson) {
    }
}
