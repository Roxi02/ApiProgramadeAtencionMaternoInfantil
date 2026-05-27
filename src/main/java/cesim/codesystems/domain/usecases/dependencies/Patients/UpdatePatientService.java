package cesim.codesystems.domain.usecases.dependencies.Patients;

import cesim.codesystems.domain.entities.Patient;

public interface UpdatePatientService {
    Patient update(String id, Patient patient);
}
