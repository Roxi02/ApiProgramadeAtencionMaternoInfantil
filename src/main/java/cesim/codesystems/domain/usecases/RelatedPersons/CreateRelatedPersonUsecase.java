package cesim.codesystems.domain.usecases.RelatedPersons;

import cesim.codesystems.domain.entities.RelatedPerson;
import cesim.codesystems.domain.usecases.Usecase;
import cesim.codesystems.domain.usecases.dependencies.RelatedPersons.CreateRelatedPersonService;

import java.util.concurrent.CompletableFuture;

public class CreateRelatedPersonUsecase implements Usecase<CreateRelatedPersonUsecase.Input, CreateRelatedPersonUsecase.Output> {
    final CreateRelatedPersonService createRelatedPersonService;

    public CreateRelatedPersonUsecase(CreateRelatedPersonService createRelatedPersonService) {
        this.createRelatedPersonService = createRelatedPersonService;
    }

    @Override
    public CompletableFuture<CreateRelatedPersonUsecase.Output> execute(CreateRelatedPersonUsecase.Input request) {
        return CompletableFuture.supplyAsync(() -> {
            RelatedPerson created = createRelatedPersonService.create(request.relatedPerson());
            return new Output(created);
        });
    }

    public static record Input(RelatedPerson relatedPerson) {
    }

    public static record Output(RelatedPerson relatedPerson) {
    }
}
