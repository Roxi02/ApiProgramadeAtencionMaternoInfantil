package cesim.codesystems.infrastructure.services.Patients;

import cesim.codesystems.domain.entities.Patient;
import cesim.codesystems.domain.usecases.dependencies.Patients.UpdatePatientService;
import cesim.codesystems.infrastructure.models.PatientModel;
import cesim.codesystems.infrastructure.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PostgresUpdatePatient implements UpdatePatientService {
    private final PatientRepository patientRepository;

    @Override
    public Patient update(String id, Patient patient) {
        PatientModel existing = patientRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Patient not found with id: " + id));

        existing.setResource(patient);
        PatientModel updated = patientRepository.save(existing);
        return updated.getResource();
    }
}
