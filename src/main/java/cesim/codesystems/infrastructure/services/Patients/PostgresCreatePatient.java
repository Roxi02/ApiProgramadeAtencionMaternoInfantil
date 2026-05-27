package cesim.codesystems.infrastructure.services.Patients;

import cesim.codesystems.domain.entities.Patient;
import cesim.codesystems.domain.usecases.dependencies.Patients.CreatePatientService;
import cesim.codesystems.infrastructure.models.PatientModel;
import cesim.codesystems.infrastructure.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PostgresCreatePatient implements CreatePatientService {
    final PatientRepository patientRepository;

    @Override
    public Patient create(Patient patient) {
        try{
            PatientModel model = PatientModel.builder()
                    .resource(patient)
                    .build();
            PatientModel savedModel = patientRepository.save(model);
            return savedModel.getResource();
        } catch (Exception e) {
            throw new RuntimeException("Error: ", e);
        }
    }
}

