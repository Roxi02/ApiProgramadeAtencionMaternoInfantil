package cesim.codesystems.infrastructure.services.MedicationRequests;

import cesim.codesystems.domain.entities.MedicationRequest;
import cesim.codesystems.domain.usecases.dependencies.MedicationRequests.CreateMedicationRequestService;
import cesim.codesystems.infrastructure.models.MedicationRequestModel;
import cesim.codesystems.infrastructure.repository.MedicationRequestRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PostgresCreateMedicationRequest implements CreateMedicationRequestService {
    final MedicationRequestRepository medicationRequestRepository;

    @Override
    public MedicationRequest create(MedicationRequest medicationRequest) {
        MedicationRequestModel model = MedicationRequestModel.builder().resource(medicationRequest).build();
        return medicationRequestRepository.save(model).getResource();
    }
}
