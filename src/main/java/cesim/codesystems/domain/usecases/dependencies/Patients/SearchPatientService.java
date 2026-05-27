package cesim.codesystems.domain.usecases.dependencies.Patients;

import cesim.codesystems.domain.entities.Patient;

import java.util.List;

public interface SearchPatientService {
    List<Patient> search(String identifier, String name, Boolean active);
}
