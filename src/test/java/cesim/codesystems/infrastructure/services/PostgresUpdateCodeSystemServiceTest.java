package cesim.codesystems.infrastructure.services;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import java.util.Optional;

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
 * Test class for PostgresUpdateCodeSystemService infrastructure layer.
 * 
 * This class tests the service responsible for updating existing CodeSystems
 * in the PostgreSQL database. It verifies the update logic, model conversion,
 * and repository interactions.
 * 
 * The tests cover:
 * - Successful CodeSystem updates
 * - Model creation and conversion
 * - Repository interaction
 * - Non-existent ID handling
 * - Edge cases and error scenarios
 * 
 * @author Test Framework
 * @version 1.0
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("PostgresUpdateCodeSystemService Tests")
class PostgresUpdateCodeSystemServiceTest {

    @Mock
    private CodeSystemRepository codeSystemRepository;

    @InjectMocks
    private PostgresUpdateCodeSystemService postgresUpdateCodeSystemService;

    @Nested
    @DisplayName("Update Tests")
    class UpdateTests {

        @Test
        @DisplayName("Should update CodeSystem successfully")
        void shouldUpdateCodeSystemSuccessfully() {
            var id = "test-id";
            var existingModel = createCodeSystemModel(createSampleCodeSystem());
            var updatedCodeSystem = createUpdatedCodeSystem();
            var savedModel = createCodeSystemModel(updatedCodeSystem);

            when(codeSystemRepository.findById(id)).thenReturn(Optional.of(existingModel));
            when(codeSystemRepository.save(any(CodeSystemModel.class))).thenReturn(savedModel);

            var result = postgresUpdateCodeSystemService.update(id, updatedCodeSystem);

            assertThat(result).isNotNull();
            assertThat(result).isEqualTo(updatedCodeSystem);

            verify(codeSystemRepository, times(1)).findById(id);
            verify(codeSystemRepository, times(1)).save(any(CodeSystemModel.class));
        }

        @Test
        @DisplayName("Should throw exception when CodeSystem not found")
        void shouldThrowExceptionWhenCodeSystemNotFound() {
            var id = "non-existent-id";
            var updatedCodeSystem = createUpdatedCodeSystem();

            when(codeSystemRepository.findById(id)).thenReturn(Optional.empty());

            assertThatThrownBy(() -> postgresUpdateCodeSystemService.update(id, updatedCodeSystem))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("CodeSystem not found with id: " + id);

            verify(codeSystemRepository, times(1)).findById(id);
            verify(codeSystemRepository, never()).save(any(CodeSystemModel.class));
        }

        @Test
        @DisplayName("Should handle null id")
        void shouldHandleNullId() {
            var updatedCodeSystem = createUpdatedCodeSystem();

            when(codeSystemRepository.findById(null)).thenReturn(Optional.empty());

            assertThatThrownBy(() -> postgresUpdateCodeSystemService.update(null, updatedCodeSystem))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("CodeSystem not found with id: null");

            verify(codeSystemRepository, times(1)).findById(null);
        }

        @Test
        @DisplayName("Should handle null CodeSystem")
        void shouldHandleNullCodeSystem() {
            var id = "test-id";
            var existingModel = createCodeSystemModel(createSampleCodeSystem());
            var savedModel = createCodeSystemModel(null);

            when(codeSystemRepository.findById(id)).thenReturn(Optional.of(existingModel));
            when(codeSystemRepository.save(any(CodeSystemModel.class))).thenReturn(savedModel);

            var result = postgresUpdateCodeSystemService.update(id, null);

            assertThat(result).isNull();
            verify(codeSystemRepository, times(1)).findById(id);
            verify(codeSystemRepository, times(1)).save(any(CodeSystemModel.class));
        }

        @Test
        @DisplayName("Should handle repository save exception")
        void shouldHandleRepositorySaveException() {
            var id = "test-id";
            var existingModel = createCodeSystemModel(createSampleCodeSystem());
            var updatedCodeSystem = createUpdatedCodeSystem();

            when(codeSystemRepository.findById(id)).thenReturn(Optional.of(existingModel));
            when(codeSystemRepository.save(any(CodeSystemModel.class)))
                    .thenThrow(new RuntimeException("Database error"));

            assertThatThrownBy(() -> postgresUpdateCodeSystemService.update(id, updatedCodeSystem))
                    .isInstanceOf(RuntimeException.class)
                    .hasMessageContaining("Database error");

            verify(codeSystemRepository, times(1)).findById(id);
            verify(codeSystemRepository, times(1)).save(any(CodeSystemModel.class));
        }

        @Test
        @DisplayName("Should update existing model resource")
        void shouldUpdateExistingModelResource() {
            var id = "test-id";
            var existingModel = createCodeSystemModel(createSampleCodeSystem());
            var updatedCodeSystem = createUpdatedCodeSystem();
            var savedModel = createCodeSystemModel(updatedCodeSystem);

            when(codeSystemRepository.findById(id)).thenReturn(Optional.of(existingModel));
            when(codeSystemRepository.save(any(CodeSystemModel.class))).thenReturn(savedModel);

            postgresUpdateCodeSystemService.update(id, updatedCodeSystem);

            verify(codeSystemRepository).save(argThat(model -> 
                model.getResource().equals(updatedCodeSystem)
            ));
        }
    }

    @Nested
    @DisplayName("Edge Cases")
    class EdgeCases {

        @Test
        @DisplayName("Should handle empty id")
        void shouldHandleEmptyId() {
            var updatedCodeSystem = createUpdatedCodeSystem();

            when(codeSystemRepository.findById("")).thenReturn(Optional.empty());

            assertThatThrownBy(() -> postgresUpdateCodeSystemService.update("", updatedCodeSystem))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("CodeSystem not found with id: ");

            verify(codeSystemRepository, times(1)).findById("");
        }

        @Test
        @DisplayName("Should handle whitespace id")
        void shouldHandleWhitespaceId() {
            var updatedCodeSystem = createUpdatedCodeSystem();

            when(codeSystemRepository.findById("   ")).thenReturn(Optional.empty());

            assertThatThrownBy(() -> postgresUpdateCodeSystemService.update("   ", updatedCodeSystem))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("CodeSystem not found with id:    ");

            verify(codeSystemRepository, times(1)).findById("   ");
        }

        @Test
        @DisplayName("Should handle repository findById exception")
        void shouldHandleRepositoryFindByIdException() {
            var id = "test-id";
            var updatedCodeSystem = createUpdatedCodeSystem();

            when(codeSystemRepository.findById(id))
                    .thenThrow(new RuntimeException("Database connection error"));

            assertThatThrownBy(() -> postgresUpdateCodeSystemService.update(id, updatedCodeSystem))
                    .isInstanceOf(RuntimeException.class)
                    .hasMessageContaining("Database connection error");

            verify(codeSystemRepository, times(1)).findById(id);
            verify(codeSystemRepository, never()).save(any(CodeSystemModel.class));
        }
    }

    private CodeSystem createSampleCodeSystem() {
        return CodeSystemTestBuilder.createSampleCodeSystem("test-id", "Test CodeSystem");
    }

    private CodeSystem createUpdatedCodeSystem() {
        return CodeSystemTestBuilder.createSampleCodeSystem("test-id", "Updated CodeSystem");
    }

    private CodeSystemModel createCodeSystemModel(CodeSystem codeSystem) {
        return CodeSystemModel.builder()
                .resource(codeSystem)
                .type(CodeSystemModel.Type.SYSTEM)
                .status(CodeSystemModel.Status.ACTIVE)
                .build();
    }
}
