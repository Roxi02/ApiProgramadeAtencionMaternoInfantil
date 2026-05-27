package cesim.codesystems.infrastructure.services.MedicationRequests;

import cesim.codesystems.domain.entities.MedicationRequest;
import cesim.codesystems.domain.usecases.dependencies.MedicationRequests.GetMedicationRequestByIdService;
import cesim.codesystems.infrastructure.models.MedicationRequestModel;
import cesim.codesystems.infrastructure.repository.MedicationRequestRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PostgresGetMedicationRequest implements GetMedicationRequestByIdService {
    private final MedicationRequestRepository medicationRequestRepository;

    public MedicationRequest getById(String id) {
        MedicationRequestModel model = medicationRequestRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("MedicationRequest not found with id: " + id));
        return model.getResource();
    }
}
