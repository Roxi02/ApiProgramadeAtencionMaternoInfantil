package cesim.codesystems.domain.usecases.dependencies.Patients;
import cesim.codesystems.domain.entities.Patient;

public interface CreatePatientService {
    Patient create(Patient patient);
}
