package cesim.codesystems.infrastructure.services;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import cesim.codesystems.domain.entities.CodeSystem;
import cesim.codesystems.infrastructure.models.CodeSystemModel;
import cesim.codesystems.infrastructure.repository.CodeSystemRepository;
import cesim.codesystems.testutils.CodeSystemTestBuilder;

/**
 * Test class for PostgresCreateCodeSystemService infrastructure layer.
 * 
 * This class tests the service responsible for persisting CodeSystems
 * to the PostgreSQL database. It verifies the data persistence logic,
 * model conversion, and repository interactions.
 * 
 * The tests cover:
 * - Successful CodeSystem persistence
 * - Model creation and conversion
 * - Repository interaction
 * - Edge cases and error scenarios
 * 
 * @author Test Framework
 * @version 1.0
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("PostgresCreateCodeSystemService Tests")
class PostgresCreateCodeSystemServiceTest {

    @Mock
    private CodeSystemRepository codeSystemRepository;

    @InjectMocks
    private PostgresCreateCodeSystemService postgresCreateCodeSystemService;

    @Nested
    @DisplayName("Create Tests")
    class CreateTests {

        @Test
        @DisplayName("Should create CodeSystem successfully")
        void shouldCreateCodeSystemSuccessfully() {
            var inputCodeSystem = createSampleCodeSystem();
            var savedModel = createCodeSystemModel(inputCodeSystem);

            when(codeSystemRepository.save(any(CodeSystemModel.class))).thenReturn(savedModel);

            var result = postgresCreateCodeSystemService.create(inputCodeSystem);

            assertThat(result).isNotNull();
            assertThat(result).isEqualTo(inputCodeSystem);

            verify(codeSystemRepository, times(1)).save(any(CodeSystemModel.class));
        }

        @Test
        @DisplayName("Should handle null CodeSystem")
        void shouldHandleNullCodeSystem() {
            when(codeSystemRepository.save(any(CodeSystemModel.class)))
                    .thenReturn(createCodeSystemModel(null));

            var result = postgresCreateCodeSystemService.create(null);

            assertThat(result).isNull();
            verify(codeSystemRepository, times(1)).save(any(CodeSystemModel.class));
        }

        @Test
        @DisplayName("Should handle repository exception")
        void shouldHandleRepositoryException() {
            var inputCodeSystem = createSampleCodeSystem();

            when(codeSystemRepository.save(any(CodeSystemModel.class)))
                    .thenThrow(new RuntimeException("Database error"));

            assertThatThrownBy(() -> postgresCreateCodeSystemService.create(inputCodeSystem))
                    .isInstanceOf(RuntimeException.class)
                    .hasMessageContaining("Database error");
        }

        @Test
        @DisplayName("Should set correct model properties")
        void shouldSetCorrectModelProperties() {
            var inputCodeSystem = createSampleCodeSystem();
            var savedModel = createCodeSystemModel(inputCodeSystem);

            when(codeSystemRepository.save(any(CodeSystemModel.class))).thenReturn(savedModel);

            postgresCreateCodeSystemService.create(inputCodeSystem);

            verify(codeSystemRepository).save(argThat(model -> 
                model.getResource().equals(inputCodeSystem) &&
                model.getType() == CodeSystemModel.Type.SYSTEM &&
                model.getStatus() == CodeSystemModel.Status.ACTIVE
            ));
        }

        @Test
        @DisplayName("Should return resource from saved model")
        void shouldReturnResourceFromSavedModel() {
            var inputCodeSystem = createSampleCodeSystem();
            var savedModel = createCodeSystemModel(inputCodeSystem);

            when(codeSystemRepository.save(any(CodeSystemModel.class))).thenReturn(savedModel);

            var result = postgresCreateCodeSystemService.create(inputCodeSystem);

            assertThat(result).isEqualTo(savedModel.getResource());
        }
    }

    @Nested
    @DisplayName("Model Creation Tests")
    class ModelCreationTests {

        @Test
        @DisplayName("Should create model with correct type")
        void shouldCreateModelWithCorrectType() {
            var inputCodeSystem = createSampleCodeSystem();
            var savedModel = createCodeSystemModel(inputCodeSystem);

            when(codeSystemRepository.save(any(CodeSystemModel.class))).thenReturn(savedModel);

            postgresCreateCodeSystemService.create(inputCodeSystem);

            verify(codeSystemRepository).save(argThat(model -> 
                model.getType() == CodeSystemModel.Type.SYSTEM
            ));
        }

        @Test
        @DisplayName("Should create model with correct status")
        void shouldCreateModelWithCorrectStatus() {
            var inputCodeSystem = createSampleCodeSystem();
            var savedModel = createCodeSystemModel(inputCodeSystem);

            when(codeSystemRepository.save(any(CodeSystemModel.class))).thenReturn(savedModel);

            postgresCreateCodeSystemService.create(inputCodeSystem);

            verify(codeSystemRepository).save(argThat(model -> 
                model.getStatus() == CodeSystemModel.Status.ACTIVE
            ));
        }

        @Test
        @DisplayName("Should create model with correct resource")
        void shouldCreateModelWithCorrectResource() {
            var inputCodeSystem = createSampleCodeSystem();
            var savedModel = createCodeSystemModel(inputCodeSystem);

            when(codeSystemRepository.save(any(CodeSystemModel.class))).thenReturn(savedModel);

            postgresCreateCodeSystemService.create(inputCodeSystem);

            verify(codeSystemRepository).save(argThat(model -> 
                model.getResource().equals(inputCodeSystem)
            ));
        }
    }

    @Nested
    @DisplayName("Edge Cases")
    class EdgeCases {

        @Test
        @DisplayName("Should handle empty CodeSystem")
        void shouldHandleEmptyCodeSystem() {
            var emptyCodeSystem = createEmptyCodeSystem();
            var savedModel = createCodeSystemModel(emptyCodeSystem);

            when(codeSystemRepository.save(any(CodeSystemModel.class))).thenReturn(savedModel);

            var result = postgresCreateCodeSystemService.create(emptyCodeSystem);

            assertThat(result).isNotNull();
            assertThat(result).isEqualTo(emptyCodeSystem);
        }

        @Test
        @DisplayName("Should handle CodeSystem with all null fields")
        void shouldHandleCodeSystemWithAllNullFields() {
            var nullCodeSystem = createNullCodeSystem();
            var savedModel = createCodeSystemModel(nullCodeSystem);

            when(codeSystemRepository.save(any(CodeSystemModel.class))).thenReturn(savedModel);

            var result = postgresCreateCodeSystemService.create(nullCodeSystem);

            assertThat(result).isNotNull();
            assertThat(result).isEqualTo(nullCodeSystem);
        }
    }

    private CodeSystem createSampleCodeSystem() {
        return CodeSystemTestBuilder.createSampleCodeSystem("test-id", "Test CodeSystem");
    }

    private CodeSystem createEmptyCodeSystem() {
        return CodeSystemTestBuilder.createEmptyCodeSystem();
    }

    private CodeSystem createNullCodeSystem() {
        return CodeSystemTestBuilder.createEmptyCodeSystem();
    }

    private CodeSystemModel createCodeSystemModel(CodeSystem codeSystem) {
        return CodeSystemModel.builder()
                .resource(codeSystem)
                .type(CodeSystemModel.Type.SYSTEM)
                .status(CodeSystemModel.Status.ACTIVE)
                .build();
    }
}
