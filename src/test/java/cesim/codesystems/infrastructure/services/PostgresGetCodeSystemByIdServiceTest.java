package cesim.codesystems.infrastructure.services;

import static org.assertj.core.api.Assertions.*;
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
 * Test class for PostgresGetCodeSystemByIdService infrastructure layer.
 * 
 * This class tests the service responsible for retrieving CodeSystems
 * by their unique identifier from the PostgreSQL database. It verifies
 * the retrieval logic, model conversion, and repository interactions.
 * 
 * The tests cover:
 * - Successful CodeSystem retrieval by ID
 * - Model to domain entity conversion
 * - Repository interaction
 * - Non-existent ID handling
 * - Edge cases and error scenarios
 * 
 * @author Test Framework
 * @version 1.0
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("PostgresGetCodeSystemByIdService Tests")
class PostgresGetCodeSystemByIdServiceTest {

    @Mock
    private CodeSystemRepository codeSystemRepository;

    @InjectMocks
    private PostgresGetCodeSystemByIdService postgresGetCodeSystemByIdService;

    @Nested
    @DisplayName("GetById Tests")
    class GetByIdTests {

        @Test
        @DisplayName("Should get CodeSystem by id successfully")
        void shouldGetCodeSystemByIdSuccessfully() {
            var id = "test-id";
            var codeSystem = createSampleCodeSystem();
            var model = createCodeSystemModel(codeSystem);

            when(codeSystemRepository.findById(id)).thenReturn(Optional.of(model));

            var result = postgresGetCodeSystemByIdService.getById(id);

            assertThat(result).isNotNull();
            assertThat(result).isEqualTo(codeSystem);
            assertThat(result.id()).isEqualTo("test-id");
            assertThat(result.name()).isEqualTo("Test CodeSystem");

            verify(codeSystemRepository, times(1)).findById(id);
        }

        @Test
        @DisplayName("Should throw exception when CodeSystem not found")
        void shouldThrowExceptionWhenCodeSystemNotFound() {
            var id = "non-existent-id";

            when(codeSystemRepository.findById(id)).thenReturn(Optional.empty());

            assertThatThrownBy(() -> postgresGetCodeSystemByIdService.getById(id))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("CodeSystem not found with id: " + id);

            verify(codeSystemRepository, times(1)).findById(id);
        }

        @Test
        @DisplayName("Should handle null id")
        void shouldHandleNullId() {
            when(codeSystemRepository.findById(null)).thenReturn(Optional.empty());

            assertThatThrownBy(() -> postgresGetCodeSystemByIdService.getById(null))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("CodeSystem not found with id: null");

            verify(codeSystemRepository, times(1)).findById(null);
        }

        @Test
        @DisplayName("Should handle empty id")
        void shouldHandleEmptyId() {
            when(codeSystemRepository.findById("")).thenReturn(Optional.empty());

            assertThatThrownBy(() -> postgresGetCodeSystemByIdService.getById(""))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("CodeSystem not found with id: ");

            verify(codeSystemRepository, times(1)).findById("");
        }

        @Test
        @DisplayName("Should handle repository exception")
        void shouldHandleRepositoryException() {
            var id = "test-id";

            when(codeSystemRepository.findById(id))
                    .thenThrow(new RuntimeException("Database connection error"));

            assertThatThrownBy(() -> postgresGetCodeSystemByIdService.getById(id))
                    .isInstanceOf(RuntimeException.class)
                    .hasMessageContaining("Database connection error");

            verify(codeSystemRepository, times(1)).findById(id);
        }

        @Test
        @DisplayName("Should return resource from model")
        void shouldReturnResourceFromModel() {
            var id = "test-id";
            var codeSystem = createSampleCodeSystem();
            var model = createCodeSystemModel(codeSystem);

            when(codeSystemRepository.findById(id)).thenReturn(Optional.of(model));

            var result = postgresGetCodeSystemByIdService.getById(id);

            assertThat(result).isEqualTo(model.getResource());
        }
    }

    @Nested
    @DisplayName("Edge Cases")
    class EdgeCases {

        @Test
        @DisplayName("Should handle whitespace id")
        void shouldHandleWhitespaceId() {
            when(codeSystemRepository.findById("   ")).thenReturn(Optional.empty());

            assertThatThrownBy(() -> postgresGetCodeSystemByIdService.getById("   "))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("CodeSystem not found with id:    ");

            verify(codeSystemRepository, times(1)).findById("   ");
        }

        @Test
        @DisplayName("Should handle very long id")
        void shouldHandleVeryLongId() {
            var longId = "a".repeat(1000);
            var codeSystem = createSampleCodeSystem();
            var model = createCodeSystemModel(codeSystem);

            when(codeSystemRepository.findById(longId)).thenReturn(Optional.of(model));

            var result = postgresGetCodeSystemByIdService.getById(longId);

            assertThat(result).isNotNull();
            assertThat(result).isEqualTo(codeSystem);
            verify(codeSystemRepository, times(1)).findById(longId);
        }

        @Test
        @DisplayName("Should handle special characters in id")
        void shouldHandleSpecialCharactersInId() {
            var specialId = "test-id-with-special-chars!@#$%^&*()";
            var codeSystem = createSampleCodeSystem();
            var model = createCodeSystemModel(codeSystem);

            when(codeSystemRepository.findById(specialId)).thenReturn(Optional.of(model));

            var result = postgresGetCodeSystemByIdService.getById(specialId);

            assertThat(result).isNotNull();
            assertThat(result).isEqualTo(codeSystem);
            verify(codeSystemRepository, times(1)).findById(specialId);
        }

        @Test
        @DisplayName("Should handle model with null resource")
        void shouldHandleModelWithNullResource() {
            var id = "test-id";
            var model = createCodeSystemModel(null);

            when(codeSystemRepository.findById(id)).thenReturn(Optional.of(model));

            var result = postgresGetCodeSystemByIdService.getById(id);

            assertThat(result).isNull();
            verify(codeSystemRepository, times(1)).findById(id);
        }
    }

    @Nested
    @DisplayName("Repository Interaction Tests")
    class RepositoryInteractionTests {

        @Test
        @DisplayName("Should call findById only once")
        void shouldCallFindByIdOnlyOnce() {
            var id = "test-id";
            var codeSystem = createSampleCodeSystem();
            var model = createCodeSystemModel(codeSystem);

            when(codeSystemRepository.findById(id)).thenReturn(Optional.of(model));

            postgresGetCodeSystemByIdService.getById(id);

            verify(codeSystemRepository, times(1)).findById(id);
        }

        @Test
        @DisplayName("Should not call other repository methods")
        void shouldNotCallOtherRepositoryMethods() {
            var id = "test-id";
            var codeSystem = createSampleCodeSystem();
            var model = createCodeSystemModel(codeSystem);

            when(codeSystemRepository.findById(id)).thenReturn(Optional.of(model));

            postgresGetCodeSystemByIdService.getById(id);

            verify(codeSystemRepository, only()).findById(id);
        }
    }

    private CodeSystem createSampleCodeSystem() {
        return CodeSystemTestBuilder.createSampleCodeSystem("test-id", "Test CodeSystem");
    }

    private CodeSystemModel createCodeSystemModel(CodeSystem codeSystem) {
        return CodeSystemModel.builder()
                .resource(codeSystem)
                .type(CodeSystemModel.Type.SYSTEM)
                .status(CodeSystemModel.Status.ACTIVE)
                .build();
    }
}
