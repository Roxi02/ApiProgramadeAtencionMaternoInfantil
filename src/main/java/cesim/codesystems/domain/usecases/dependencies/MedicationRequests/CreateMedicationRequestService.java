package cesim.codesystems.domain.usecases.dependencies.MedicationRequests;

import cesim.codesystems.domain.entities.MedicationRequest;

public interface CreateMedicationRequestService {
    MedicationRequest create(MedicationRequest medicationRequest);
}
