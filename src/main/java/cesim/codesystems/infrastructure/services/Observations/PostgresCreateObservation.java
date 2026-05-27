package cesim.codesystems.infrastructure.services.Observations;

import cesim.codesystems.domain.entities.Observation;
import cesim.codesystems.domain.usecases.dependencies.Observations.CreateObservationService;
import cesim.codesystems.infrastructure.models.ObservationModel;
import cesim.codesystems.infrastructure.repository.ObservationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PostgresCreateObservation implements CreateObservationService {
    final ObservationRepository observationRepository;

    @Override
    public Observation create(Observation observation) {
        try {
            ObservationModel model = ObservationModel.builder()
                    .resource(observation)
                    .build();
            ObservationModel savedModel = observationRepository.save(model);
            return savedModel.getResource();
        } catch (Exception e) {
            throw new RuntimeException("Error: ", e);
        }
    }
}
