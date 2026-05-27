package cesim.codesystems.domain.usecases.Patients;

import cesim.codesystems.domain.entities.*;
import cesim.codesystems.domain.usecases.dependencies.Patients.CreatePatientService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CreatePatientUsecaseTest {

    @Mock
    private CreatePatientService createPatientService;

    @InjectMocks
    private CreatePatientUsecase createPatientUsecase;

    // ================== CONSTRUCTOR DE PACIENTE CON DATOS REALES ==================
    private Patient crearPacienteReal() {
        // 1. Crear Identifier (carné)
        Identifier ci = new Identifier(
                Identifier.Use.OFFICIAL, null, "http://hl7.org/fhir/sid/ci", "95041567890", null, null
        );

        // 2. Crear HumanName (nombre)
        HumanName nombre = new HumanName(
                HumanName.Use.OFFICIAL, null, "Martinez Diaz", List.of("Laura"), null, null, null
        );

        // 3. Crear Patient con los 26 parámetros EN EL ORDEN EXACTO
        return new Patient(
                null,                           // meta
                null,                           // implicitRules
                null,                           // language
                null,                           // text
                null,                           // contained (List<Resource>)
                null,                           // extension
                null,                           // modifierExtension
                "Patient",                      // resourceType
                List.of(ci),                    // identifier
                null,                           // active
                List.of(nombre),                // name
                null,                           // telecom
                null,                           // gender
                null,                           // birthDate
                null,                           // deceasedBoolean
                null,                           // deceasedDateTime
                null,                           // address
                null,                           // maritalStatus
                null,                           // multipleBirthBoolean
                null,                           // multipleBirthInteger
                null,                           // photo
                null,                           // contact
                null,                           // communication
                null,                           // generalPractitioner
                null,                           // managingOrganization
                null                            // link
        );
    }

    // ================== PRUEBA PRINCIPAL: CREAR PACIENTE CORRECTAMENTE ==================
    @Test
    void shouldCreatePatientSuccessfully() throws Exception {
        Patient inputPatient = crearPacienteReal();
        Patient savedPatient = crearPacienteReal(); // El servicio devuelve el mismo (asignaría ID)

        when(createPatientService.create(any(Patient.class))).thenReturn(savedPatient);

        CompletableFuture<CreatePatientUsecase.Output> future =
                createPatientUsecase.execute(new CreatePatientUsecase.Input(inputPatient));
        CreatePatientUsecase.Output output = future.get();

        assertThat(output.patient()).isEqualTo(savedPatient);
        verify(createPatientService, times(1)).create(any(Patient.class));
    }

    // ================== PRUEBA DE ERROR ==================
    @Test
    void shouldPropagateExceptionWhenServiceFails() {
        Patient inputPatient = crearPacienteReal();
        when(createPatientService.create(any(Patient.class)))
                .thenThrow(new RuntimeException("Error de base de datos"));

        CompletableFuture<CreatePatientUsecase.Output> future =
                createPatientUsecase.execute(new CreatePatientUsecase.Input(inputPatient));

        ExecutionException exception = assertThrows(ExecutionException.class, future::get);
        assertThat(exception.getCause()).isInstanceOf(RuntimeException.class);
        assertThat(exception.getCause()).hasMessage("Error de base de datos");
    }

    // ================== PRUEBA DE ASINCRONÍA ==================
    @Test
    void shouldExecuteAsynchronously() {
        when(createPatientService.create(any(Patient.class))).thenAnswer(invocation -> {
            try { Thread.sleep(50); } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            return crearPacienteReal();
        });

        CompletableFuture<CreatePatientUsecase.Output> future =
                createPatientUsecase.execute(new CreatePatientUsecase.Input(crearPacienteReal()));

        assertThat(future.isDone()).isFalse();
        future.join();
    }
}