package cesim.codesystems.domain.usecases.dependencies.Patients;
import cesim.codesystems.domain.entities.Patient;

public interface GetPatientByIdService {
    Patient getById(String id);
}
