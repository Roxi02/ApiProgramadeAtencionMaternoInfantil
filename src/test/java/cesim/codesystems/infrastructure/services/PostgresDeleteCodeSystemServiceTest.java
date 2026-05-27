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

import cesim.codesystems.infrastructure.repository.CodeSystemRepository;

/**
 * Test class for PostgresDeleteCodeSystemService infrastructure layer.
 * 
 * This class tests the service responsible for removing CodeSystems
 * from the PostgreSQL database. It verifies the deletion logic,
 * repository interactions, and error handling.
 * 
 * The tests cover:
 * - Successful CodeSystem deletion
 * - Repository interaction
 * - Edge cases and error scenarios
 * - Non-existent ID handling
 * 
 * @author Test Framework
 * @version 1.0
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("PostgresDeleteCodeSystemService Tests")
class PostgresDeleteCodeSystemServiceTest {

    @Mock
    private CodeSystemRepository codeSystemRepository;

    @InjectMocks
    private PostgresDeleteCodeSystemService postgresDeleteCodeSystemService;

    @Nested
    @DisplayName("Delete Tests")
    class DeleteTests {

        @Test
        @DisplayName("Should delete CodeSystem successfully")
        void shouldDeleteCodeSystemSuccessfully() {
            var id = "test-id";

            when(codeSystemRepository.existsById(id)).thenReturn(true);
            doNothing().when(codeSystemRepository).deleteById(id);

            postgresDeleteCodeSystemService.delete(id);

            verify(codeSystemRepository, times(1)).existsById(id);
            verify(codeSystemRepository, times(1)).deleteById(id);
        }

        @Test
        @DisplayName("Should throw exception when CodeSystem not found")
        void shouldThrowExceptionWhenCodeSystemNotFound() {
            var id = "non-existent-id";

            when(codeSystemRepository.existsById(id)).thenReturn(false);

            assertThatThrownBy(() -> postgresDeleteCodeSystemService.delete(id))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("CodeSystem not found with id: " + id);

            verify(codeSystemRepository, times(1)).existsById(id);
            verify(codeSystemRepository, never()).deleteById(anyString());
        }

        @Test
        @DisplayName("Should handle null id")
        void shouldHandleNullId() {
            when(codeSystemRepository.existsById(null)).thenReturn(false);

            assertThatThrownBy(() -> postgresDeleteCodeSystemService.delete(null))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("CodeSystem not found with id: null");

            verify(codeSystemRepository, times(1)).existsById(null);
            verify(codeSystemRepository, never()).deleteById(anyString());
        }

        @Test
        @DisplayName("Should handle empty id")
        void shouldHandleEmptyId() {
            when(codeSystemRepository.existsById("")).thenReturn(false);

            assertThatThrownBy(() -> postgresDeleteCodeSystemService.delete(""))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("CodeSystem not found with id: ");

            verify(codeSystemRepository, times(1)).existsById("");
            verify(codeSystemRepository, never()).deleteById(anyString());
        }

        @Test
        @DisplayName("Should handle repository existsById exception")
        void shouldHandleRepositoryExistsByIdException() {
            var id = "test-id";

            when(codeSystemRepository.existsById(id))
                    .thenThrow(new RuntimeException("Database connection error"));

            assertThatThrownBy(() -> postgresDeleteCodeSystemService.delete(id))
                    .isInstanceOf(RuntimeException.class)
                    .hasMessageContaining("Database connection error");

            verify(codeSystemRepository, times(1)).existsById(id);
            verify(codeSystemRepository, never()).deleteById(anyString());
        }

        @Test
        @DisplayName("Should handle repository deleteById exception")
        void shouldHandleRepositoryDeleteByIdException() {
            var id = "test-id";

            when(codeSystemRepository.existsById(id)).thenReturn(true);
            doThrow(new RuntimeException("Database delete error"))
                    .when(codeSystemRepository).deleteById(id);

            assertThatThrownBy(() -> postgresDeleteCodeSystemService.delete(id))
                    .isInstanceOf(RuntimeException.class)
                    .hasMessageContaining("Database delete error");

            verify(codeSystemRepository, times(1)).existsById(id);
            verify(codeSystemRepository, times(1)).deleteById(id);
        }
    }

    @Nested
    @DisplayName("Edge Cases")
    class EdgeCases {

        @Test
        @DisplayName("Should handle whitespace id")
        void shouldHandleWhitespaceId() {
            when(codeSystemRepository.existsById("   ")).thenReturn(false);

            assertThatThrownBy(() -> postgresDeleteCodeSystemService.delete("   "))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("CodeSystem not found with id:    ");

            verify(codeSystemRepository, times(1)).existsById("   ");
            verify(codeSystemRepository, never()).deleteById(anyString());
        }

        @Test
        @DisplayName("Should handle very long id")
        void shouldHandleVeryLongId() {
            var longId = "a".repeat(1000);

            when(codeSystemRepository.existsById(longId)).thenReturn(true);
            doNothing().when(codeSystemRepository).deleteById(longId);

            postgresDeleteCodeSystemService.delete(longId);

            verify(codeSystemRepository, times(1)).existsById(longId);
            verify(codeSystemRepository, times(1)).deleteById(longId);
        }

        @Test
        @DisplayName("Should handle special characters in id")
        void shouldHandleSpecialCharactersInId() {
            var specialId = "test-id-with-special-chars!@#$%^&*()";

            when(codeSystemRepository.existsById(specialId)).thenReturn(true);
            doNothing().when(codeSystemRepository).deleteById(specialId);

            postgresDeleteCodeSystemService.delete(specialId);

            verify(codeSystemRepository, times(1)).existsById(specialId);
            verify(codeSystemRepository, times(1)).deleteById(specialId);
        }
    }

    @Nested
    @DisplayName("Repository Interaction Tests")
    class RepositoryInteractionTests {

        @Test
        @DisplayName("Should call existsById before deleteById")
        void shouldCallExistsByIdBeforeDeleteById() {
            var id = "test-id";

            when(codeSystemRepository.existsById(id)).thenReturn(true);
            doNothing().when(codeSystemRepository).deleteById(id);

            postgresDeleteCodeSystemService.delete(id);

            var inOrder = inOrder(codeSystemRepository);
            inOrder.verify(codeSystemRepository).existsById(id);
            inOrder.verify(codeSystemRepository).deleteById(id);
        }

        @Test
        @DisplayName("Should not call deleteById when existsById returns false")
        void shouldNotCallDeleteByIdWhenExistsByIdReturnsFalse() {
            var id = "non-existent-id";

            when(codeSystemRepository.existsById(id)).thenReturn(false);

            assertThatThrownBy(() -> postgresDeleteCodeSystemService.delete(id))
                    .isInstanceOf(IllegalArgumentException.class);

            verify(codeSystemRepository, times(1)).existsById(id);
            verify(codeSystemRepository, never()).deleteById(anyString());
        }
    }
}
