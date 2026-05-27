package cesim.codesystems.infrastructure.services.Patients;

import cesim.codesystems.domain.entities.HumanName;
import cesim.codesystems.domain.entities.Identifier;
import cesim.codesystems.domain.entities.Patient;
import cesim.codesystems.domain.usecases.dependencies.Patients.SearchPatientService;
import cesim.codesystems.infrastructure.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.StreamSupport;

@Service
@RequiredArgsConstructor
public class PostgresSearchPatient implements SearchPatientService {
    private final PatientRepository patientRepository;

    @Override
    public List<Patient> search(String identifier, String name, Boolean active) {
        return StreamSupport.stream(patientRepository.findAll().spliterator(), false)
                .map(model -> model.getResource())
                .filter(patient -> active == null || active.equals(patient.active()))
                .filter(patient -> {
                    if (identifier == null || identifier.isBlank()) {
                        return true;
                    }
                    List<Identifier> identifiers = patient.identifier();
                    if (identifiers == null) {
                        return false;
                    }
                    return identifiers.stream().anyMatch(id ->
                            id != null && id.value() != null && id.value().equalsIgnoreCase(identifier));
                })
                .filter(patient -> {
                    if (name == null || name.isBlank()) {
                        return true;
                    }
                    List<HumanName> names = patient.name();
                    if (names == null) {
                        return false;
                    }
                    String query = name.toLowerCase();
                    return names.stream().anyMatch(n -> {
                        if (n == null) {
                            return false;
                        }
                        if (n.text() != null && n.text().toLowerCase().contains(query)) {
                            return true;
                        }
                        if (n.family() != null && n.family().toLowerCase().contains(query)) {
                            return true;
                        }
                        return n.given() != null && n.given().stream().anyMatch(g -> g != null && g.toLowerCase().contains(query));
                    });
                })
                .toList();
    }
}
