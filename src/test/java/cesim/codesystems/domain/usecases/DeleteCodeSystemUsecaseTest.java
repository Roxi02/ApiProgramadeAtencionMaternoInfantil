package cesim.codesystems.domain.usecases;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import cesim.codesystems.domain.usecases.dependencies.DeleteCodeSystemService;

/**
 * Test class for DeleteCodeSystemUsecase business logic.
 * 
 * This class tests the use case responsible for deleting CodeSystems
 * by their unique identifier. It verifies the business logic, input validation,
 * and interaction with the service layer through mocked dependencies.
 * 
 * The tests cover:
 * - Successful CodeSystem deletion
 * - Exception handling for service errors
 * - Null input validation
 * - Asynchronous execution behavior
 * - Input and Output record functionality
 * 
 * @author Test Framework
 * @version 1.0
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("DeleteCodeSystemUsecase Tests")
class DeleteCodeSystemUsecaseTest {

    @Mock
    private DeleteCodeSystemService deleteCodeSystemService;

    @InjectMocks
    private DeleteCodeSystemUsecase deleteCodeSystemUsecase;

    @Nested
    @DisplayName("Execute Tests")
    class ExecuteTests {

        @Test
        @DisplayName("Should delete CodeSystem successfully")
        void shouldDeleteCodeSystemSuccessfully() throws ExecutionException, InterruptedException {
            var input = new DeleteCodeSystemUsecase.Input("test-id");

            doNothing().when(deleteCodeSystemService).delete(anyString());

            var result = deleteCodeSystemUsecase.execute(input);

            assertThat(result).isNotNull();
            var output = result.get();
            assertThat(output.message()).isEqualTo("CodeSystem with ID test-id deleted successfully.");

            verify(deleteCodeSystemService, times(1)).delete("test-id");
        }

        @Test
        @DisplayName("Should handle service exception")
        void shouldHandleServiceException() {
            var input = new DeleteCodeSystemUsecase.Input("test-id");

            doThrow(new RuntimeException("Service error"))
                    .when(deleteCodeSystemService).delete(anyString());

            var result = deleteCodeSystemUsecase.execute(input);

            assertThatThrownBy(result::get)
                    .isInstanceOf(ExecutionException.class)
                    .hasCauseInstanceOf(RuntimeException.class)
                    .hasMessageContaining("Service error");
        }

        @Test
        @DisplayName("Should handle null id")
        void shouldHandleNullId() {
            var input = new DeleteCodeSystemUsecase.Input(null);

            doThrow(new IllegalArgumentException("ID cannot be null"))
                    .when(deleteCodeSystemService).delete(null);

            var result = deleteCodeSystemUsecase.execute(input);

            assertThatThrownBy(result::get)
                    .isInstanceOf(ExecutionException.class)
                    .hasCauseInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("ID cannot be null");
        }

        @Test
        @DisplayName("Should handle empty id")
        void shouldHandleEmptyId() {
            var input = new DeleteCodeSystemUsecase.Input("");

            doThrow(new IllegalArgumentException("ID cannot be empty"))
                    .when(deleteCodeSystemService).delete("");

            var result = deleteCodeSystemUsecase.execute(input);

            assertThatThrownBy(result::get)
                    .isInstanceOf(ExecutionException.class)
                    .hasCauseInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("ID cannot be empty");
        }

        @Test
        @DisplayName("Should execute asynchronously")
        void shouldExecuteAsynchronously() throws ExecutionException, InterruptedException {
            var input = new DeleteCodeSystemUsecase.Input("test-id");

            doNothing().when(deleteCodeSystemService).delete(anyString());

            var startTime = System.currentTimeMillis();
            var result = deleteCodeSystemUsecase.execute(input);
            var endTime = System.currentTimeMillis();

            assertThat(endTime - startTime).isLessThan(100);
            assertThat(result).isInstanceOf(CompletableFuture.class);
            assertThat(result.isDone()).isFalse();

            var output = result.get();
            assertThat(output.message()).isEqualTo("CodeSystem with ID test-id deleted successfully.");
        }

        @Test
        @DisplayName("Should handle CodeSystem not found")
        void shouldHandleCodeSystemNotFound() {
            var input = new DeleteCodeSystemUsecase.Input("non-existent-id");

            doThrow(new RuntimeException("CodeSystem not found"))
                    .when(deleteCodeSystemService).delete("non-existent-id");

            var result = deleteCodeSystemUsecase.execute(input);

            assertThatThrownBy(result::get)
                    .isInstanceOf(ExecutionException.class)
                    .hasCauseInstanceOf(RuntimeException.class)
                    .hasMessageContaining("CodeSystem not found");
        }
    }

    @Nested
    @DisplayName("Input Record Tests")
    class InputRecordTests {

        @Test
        @DisplayName("Should create Input with id")
        void shouldCreateInputWithId() {
            var input = new DeleteCodeSystemUsecase.Input("test-id");

            assertThat(input.id()).isEqualTo("test-id");
        }

        @Test
        @DisplayName("Should create Input with null id")
        void shouldCreateInputWithNullId() {
            var input = new DeleteCodeSystemUsecase.Input(null);

            assertThat(input.id()).isNull();
        }

        @Test
        @DisplayName("Should be equal when id is same")
        void shouldBeEqualWhenIdIsSame() {
            var input1 = new DeleteCodeSystemUsecase.Input("test-id");
            var input2 = new DeleteCodeSystemUsecase.Input("test-id");

            assertThat(input1).isEqualTo(input2);
            assertThat(input1.hashCode()).isEqualTo(input2.hashCode());
        }
    }

    @Nested
    @DisplayName("Output Record Tests")
    class OutputRecordTests {

        @Test
        @DisplayName("Should create Output with message")
        void shouldCreateOutputWithMessage() {
            var output = new DeleteCodeSystemUsecase.Output("Test message");

            assertThat(output.message()).isEqualTo("Test message");
        }

        @Test
        @DisplayName("Should create Output with null message")
        void shouldCreateOutputWithNullMessage() {
            var output = new DeleteCodeSystemUsecase.Output(null);

            assertThat(output.message()).isNull();
        }

        @Test
        @DisplayName("Should be equal when message is same")
        void shouldBeEqualWhenMessageIsSame() {
            var output1 = new DeleteCodeSystemUsecase.Output("Test message");
            var output2 = new DeleteCodeSystemUsecase.Output("Test message");

            assertThat(output1).isEqualTo(output2);
            assertThat(output1.hashCode()).isEqualTo(output2.hashCode());
        }

        @Test
        @DisplayName("Should include id in message")
        void shouldIncludeIdInMessage() {
            var output = new DeleteCodeSystemUsecase.Output("CodeSystem with ID test-id deleted successfully.");

            assertThat(output.message()).contains("test-id");
            assertThat(output.message()).contains("deleted successfully");
        }
    }
}
