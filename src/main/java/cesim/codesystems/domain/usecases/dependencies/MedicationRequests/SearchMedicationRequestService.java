package cesim.codesystems.domain.usecases.dependencies.MedicationRequests;

import cesim.codesystems.domain.entities.MedicationRequest;

import java.time.LocalDateTime;
import java.util.List;

public interface SearchMedicationRequestService {
    List<MedicationRequest> search(String subjectRef, LocalDateTime from, LocalDateTime to, String status);
}
