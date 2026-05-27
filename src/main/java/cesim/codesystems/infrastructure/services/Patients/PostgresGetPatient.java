package cesim.codesystems.infrastructure.services.Patients;

import cesim.codesystems.domain.entities.Patient;
import cesim.codesystems.domain.usecases.dependencies.Patients.GetPatientByIdService;
import cesim.codesystems.infrastructure.models.PatientModel;
import cesim.codesystems.infrastructure.repository.PatientRepository;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PostgresGetPatient implements GetPatientByIdService {
    private final PatientRepository PatientRepository;

    public Patient getById(String id) {
        PatientModel model = PatientRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Patient not found with id: " + id));
        return model.getResource();
    }
}
