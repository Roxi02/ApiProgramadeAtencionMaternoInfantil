package cesim.codesystems.infrastructure.services.Observations;

import cesim.codesystems.domain.entities.Observation;
import cesim.codesystems.domain.usecases.dependencies.Observations.GetObservationByIdService;
import cesim.codesystems.infrastructure.models.ObservationModel;
import cesim.codesystems.infrastructure.repository.ObservationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PostgresGetObservation implements GetObservationByIdService {
    private final ObservationRepository observationRepository;

    public Observation getById(String id) {
        ObservationModel model = observationRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Observation not found with id: " + id));
        return model.getResource();
    }
}
