package cesim.codesystems.application.config;

import cesim.codesystems.domain.usecases.*;
import cesim.codesystems.domain.usecases.CarePlans.*;
import cesim.codesystems.domain.usecases.Compositions.*;
import cesim.codesystems.domain.usecases.Conditions.*;
import cesim.codesystems.domain.usecases.DiagnosticReports.*;
import cesim.codesystems.domain.usecases.Encounters.*;
import cesim.codesystems.domain.usecases.MedicationRequests.*;
import cesim.codesystems.domain.usecases.Observations.*;
import cesim.codesystems.domain.usecases.Patients.*;
import cesim.codesystems.domain.usecases.RelatedPersons.*;
import cesim.codesystems.domain.usecases.ServiceRequests.*;
import cesim.codesystems.domain.usecases.dependencies.*;
import cesim.codesystems.domain.usecases.dependencies.CarePlans.*;
import cesim.codesystems.domain.usecases.dependencies.Compositions.*;
import cesim.codesystems.domain.usecases.dependencies.Conditions.*;
import cesim.codesystems.domain.usecases.dependencies.DiagnosticReports.*;
import cesim.codesystems.domain.usecases.dependencies.Encounters.*;
import cesim.codesystems.domain.usecases.dependencies.MedicationRequests.*;
import cesim.codesystems.domain.usecases.dependencies.Observations.*;
import cesim.codesystems.domain.usecases.dependencies.Patients.*;
import cesim.codesystems.domain.usecases.dependencies.RelatedPersons.*;
import cesim.codesystems.domain.usecases.dependencies.ServiceRequests.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
class UsecaseConfiguration {
    @Bean
    SearchCodeSystemUsecase searchCodeSystemUsecase(SearchCodeSystemService service) {
        return new SearchCodeSystemUsecase(service);
    }

    @Bean
    CreateCodeSystemUsecase createCodeSystemUsecase(CreateCodeSystemService service) {
        return new CreateCodeSystemUsecase(service);
    }

    @Bean
    UpdateCodeSystemUsecase updateCodeSystemUsecase(UpdateCodeSystemService service) {
        return new UpdateCodeSystemUsecase(service);
    }

    @Bean
    GetCodeSystemByIdUsecase getCodeSystemByIdUsecase(GetCodeSystemByIdService service) {
        return new GetCodeSystemByIdUsecase(service);
    }

    @Bean
    DeleteCodeSystemUsecase deleteCodeSystemUsecase(DeleteCodeSystemService service) {
        return new DeleteCodeSystemUsecase(service);
    }

    @Bean
    CreatePatientUsecase createPatientUsecase(CreatePatientService service) {
        return new CreatePatientUsecase(service);
    }

    @Bean
    GetPatientByIdUseCase getPatientByIdUseCase(GetPatientByIdService service) {
        return new GetPatientByIdUseCase(service);
    }

    @Bean
    UpdatePatientUsecase updatePatientUsecase(UpdatePatientService service) {
        return new UpdatePatientUsecase(service);
    }

    @Bean
    SearchPatientUsecase searchPatientUsecase(SearchPatientService service) {
        return new SearchPatientUsecase(service);
    }

    @Bean
    CreateObservationUsecase createObservationUsecase(CreateObservationService service) {
        return new CreateObservationUsecase(service);
    }

    @Bean
    GetObservationByIdUseCase getObservationByIdUseCase(GetObservationByIdService service) {
        return new GetObservationByIdUseCase(service);
    }

    @Bean
    SearchObservationUsecase searchObservationUsecase(SearchObservationService service) {
        return new SearchObservationUsecase(service);
    }

    @Bean
    CreateEncounterUsecase createEncounterUsecase(CreateEncounterService service) {
        return new CreateEncounterUsecase(service);
    }

    @Bean
    GetEncounterByIdUseCase getEncounterByIdUseCase(GetEncounterByIdService service) {
        return new GetEncounterByIdUseCase(service);
    }

    @Bean
    SearchEncounterUsecase searchEncounterUsecase(SearchEncounterService service) {
        return new SearchEncounterUsecase(service);
    }

    @Bean
    CreateConditionUsecase createConditionUsecase(CreateConditionService service) {
        return new CreateConditionUsecase(service);
    }

    @Bean
    GetConditionByIdUseCase getConditionByIdUseCase(GetConditionByIdService service) {
        return new GetConditionByIdUseCase(service);
    }

    @Bean
    SearchConditionUsecase searchConditionUsecase(SearchConditionService service) {
        return new SearchConditionUsecase(service);
    }

    @Bean
    UpdateConditionUsecase updateConditionUsecase(UpdateConditionService service) {
        return new UpdateConditionUsecase(service);
    }

    @Bean
    CreateCarePlanUsecase createCarePlanUsecase(CreateCarePlanService service) {
        return new CreateCarePlanUsecase(service);
    }

    @Bean
    GetCarePlanByIdUseCase getCarePlanByIdUseCase(GetCarePlanByIdService service) {
        return new GetCarePlanByIdUseCase(service);
    }

    @Bean
    SearchCarePlanUsecase searchCarePlanUsecase(SearchCarePlanService service) {
        return new SearchCarePlanUsecase(service);
    }

    @Bean
    UpdateCarePlanUsecase updateCarePlanUsecase(UpdateCarePlanService service) {
        return new UpdateCarePlanUsecase(service);
    }

    @Bean
    CreateRelatedPersonUsecase createRelatedPersonUsecase(CreateRelatedPersonService service) {
        return new CreateRelatedPersonUsecase(service);
    }

    @Bean
    GetRelatedPersonByIdUseCase getRelatedPersonByIdUseCase(GetRelatedPersonByIdService service) {
        return new GetRelatedPersonByIdUseCase(service);
    }

    @Bean
    CreateServiceRequestUsecase createServiceRequestUsecase(CreateServiceRequestService service) {
        return new CreateServiceRequestUsecase(service);
    }

    @Bean
    GetServiceRequestByIdUseCase getServiceRequestByIdUseCase(GetServiceRequestByIdService service) {
        return new GetServiceRequestByIdUseCase(service);
    }

    @Bean
    UpdateServiceRequestUsecase updateServiceRequestUsecase(UpdateServiceRequestService service) {
        return new UpdateServiceRequestUsecase(service);
    }

    @Bean
    SearchServiceRequestUsecase searchServiceRequestUsecase(SearchServiceRequestService service) {
        return new SearchServiceRequestUsecase(service);
    }

    @Bean
    CreateMedicationRequestUsecase createMedicationRequestUsecase(CreateMedicationRequestService service) {
        return new CreateMedicationRequestUsecase(service);
    }

    @Bean
    GetMedicationRequestByIdUseCase getMedicationRequestByIdUseCase(GetMedicationRequestByIdService service) {
        return new GetMedicationRequestByIdUseCase(service);
    }

    @Bean
    SearchMedicationRequestUsecase searchMedicationRequestUsecase(SearchMedicationRequestService service) {
        return new SearchMedicationRequestUsecase(service);
    }

    @Bean
    CreateDiagnosticReportUsecase createDiagnosticReportUsecase(CreateDiagnosticReportService service) {
        return new CreateDiagnosticReportUsecase(service);
    }

    @Bean
    GetDiagnosticReportByIdUseCase getDiagnosticReportByIdUseCase(GetDiagnosticReportByIdService service) {
        return new GetDiagnosticReportByIdUseCase(service);
    }

    @Bean
    SearchDiagnosticReportUsecase searchDiagnosticReportUsecase(SearchDiagnosticReportService service) {
        return new SearchDiagnosticReportUsecase(service);
    }

    @Bean
    CreateCompositionUsecase createCompositionUsecase(CreateCompositionService service) {
        return new CreateCompositionUsecase(service);
    }

    @Bean
    GetCompositionByIdUseCase getCompositionByIdUseCase(GetCompositionByIdService service) {
        return new GetCompositionByIdUseCase(service);
    }

    @Bean
    UpdateCompositionUsecase updateCompositionUsecase(UpdateCompositionService service) {
        return new UpdateCompositionUsecase(service);
    }

    @Bean
    SearchCompositionUsecase searchCompositionUsecase(SearchCompositionService service) {
        return new SearchCompositionUsecase(service);
    }
}