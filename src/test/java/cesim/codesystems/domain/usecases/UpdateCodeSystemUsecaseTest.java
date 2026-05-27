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

import cesim.codesystems.domain.entities.CodeSystem;
import cesim.codesystems.domain.usecases.dependencies.UpdateCodeSystemService;
import cesim.codesystems.testutils.CodeSystemTestBuilder;

/**
 * Test class for UpdateCodeSystemUsecase business logic.
 * 
 * This class tests the use case responsible for updating existing CodeSystems
 * in the domain layer. It verifies the business logic, input validation,
 * and interaction with the service layer through mocked dependencies.
 * 
 * The tests cover:
 * - Successful CodeSystem updates
 * - Exception handling for service errors
 * - Null input validation (ID and CodeSystem)
 * - Asynchronous execution behavior
 * - Input and Output record functionality
 * 
 * @author Test Framework
 * @version 1.0
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("UpdateCodeSystemUsecase Tests")
class UpdateCodeSystemUsecaseTest {

    @Mock
    private UpdateCodeSystemService updateCodeSystemService;

    @InjectMocks
    private UpdateCodeSystemUsecase updateCodeSystemUsecase;

    @Nested
    @DisplayName("Execute Tests")
    class ExecuteTests {

        @Test
        @DisplayName("Should update CodeSystem successfully")
        void shouldUpdateCodeSystemSuccessfully() throws ExecutionException, InterruptedException {
            var inputCodeSystem = createSampleCodeSystem();
            var updatedCodeSystem = createUpdatedCodeSystem();
            var input = new UpdateCodeSystemUsecase.Input("test-id", inputCodeSystem);

            when(updateCodeSystemService.update(anyString(), any(CodeSystem.class)))
                    .thenReturn(updatedCodeSystem);

            var result = updateCodeSystemUsecase.execute(input);

            assertThat(result).isNotNull();
            var output = result.get();
            assertThat(output.codeSystem()).isEqualTo(updatedCodeSystem);
            assertThat(output.codeSystem().id()).isEqualTo("test-id");
            assertThat(output.codeSystem().name()).isEqualTo("Updated CodeSystem");
            assertThat(output.codeSystem().status()).isEqualTo("active");

            verify(updateCodeSystemService, times(1)).update("test-id", inputCodeSystem);
        }

        @Test
        @DisplayName("Should handle service exception")
        void shouldHandleServiceException() {
            var inputCodeSystem = createSampleCodeSystem();
            var input = new UpdateCodeSystemUsecase.Input("test-id", inputCodeSystem);

            when(updateCodeSystemService.update(anyString(), any(CodeSystem.class)))
                    .thenThrow(new RuntimeException("Service error"));

            var result = updateCodeSystemUsecase.execute(input);

            assertThatThrownBy(result::get)
                    .isInstanceOf(ExecutionException.class)
                    .hasCauseInstanceOf(RuntimeException.class)
                    .hasMessageContaining("Service error");
        }

        @Test
        @DisplayName("Should handle null id")
        void shouldHandleNullId() {
            var inputCodeSystem = createSampleCodeSystem();
            var input = new UpdateCodeSystemUsecase.Input(null, inputCodeSystem);

            when(updateCodeSystemService.update(eq(null), any(CodeSystem.class)))
                    .thenThrow(new IllegalArgumentException("ID cannot be null"));

            var result = updateCodeSystemUsecase.execute(input);

            assertThatThrownBy(result::get)
                    .isInstanceOf(ExecutionException.class)
                    .hasCauseInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("ID cannot be null");
        }

        @Test
        @DisplayName("Should handle null CodeSystem")
        void shouldHandleNullCodeSystem() {
            var input = new UpdateCodeSystemUsecase.Input("test-id", null);

            when(updateCodeSystemService.update(anyString(), any()))
                    .thenThrow(new IllegalArgumentException("CodeSystem cannot be null"));

            var result = updateCodeSystemUsecase.execute(input);

            assertThatThrownBy(result::get)
                    .isInstanceOf(ExecutionException.class)
                    .hasCauseInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("CodeSystem cannot be null");
        }

        @Test
        @DisplayName("Should execute asynchronously")
        void shouldExecuteAsynchronously() throws ExecutionException, InterruptedException {
            var inputCodeSystem = createSampleCodeSystem();
            var updatedCodeSystem = createUpdatedCodeSystem();
            var input = new UpdateCodeSystemUsecase.Input("test-id", inputCodeSystem);

            when(updateCodeSystemService.update(anyString(), any(CodeSystem.class)))
                    .thenReturn(updatedCodeSystem);

            var startTime = System.currentTimeMillis();
            var result = updateCodeSystemUsecase.execute(input);
            var endTime = System.currentTimeMillis();

            assertThat(endTime - startTime).isLessThan(100);
            assertThat(result).isInstanceOf(CompletableFuture.class);
            assertThat(result.isDone()).isFalse();

            var output = result.get();
            assertThat(output.codeSystem()).isEqualTo(updatedCodeSystem);
        }
    }

    @Nested
    @DisplayName("Input Record Tests")
    class InputRecordTests {

        @Test
        @DisplayName("Should create Input with id and CodeSystem")
        void shouldCreateInputWithIdAndCodeSystem() {
            var codeSystem = createSampleCodeSystem();
            var input = new UpdateCodeSystemUsecase.Input("test-id", codeSystem);

            assertThat(input.id()).isEqualTo("test-id");
            assertThat(input.codeSystem()).isEqualTo(codeSystem);
        }

        @Test
        @DisplayName("Should create Input with null values")
        void shouldCreateInputWithNullValues() {
            var input = new UpdateCodeSystemUsecase.Input(null, null);

            assertThat(input.id()).isNull();
            assertThat(input.codeSystem()).isNull();
        }

        @Test
        @DisplayName("Should be equal when id and CodeSystem are same")
        void shouldBeEqualWhenIdAndCodeSystemAreSame() {
            var codeSystem = createSampleCodeSystem();
            var input1 = new UpdateCodeSystemUsecase.Input("test-id", codeSystem);
            var input2 = new UpdateCodeSystemUsecase.Input("test-id", codeSystem);

            assertThat(input1).isEqualTo(input2);
            assertThat(input1.hashCode()).isEqualTo(input2.hashCode());
        }
    }

    @Nested
    @DisplayName("Output Record Tests")
    class OutputRecordTests {

        @Test
        @DisplayName("Should create Output with CodeSystem")
        void shouldCreateOutputWithCodeSystem() {
            var codeSystem = createUpdatedCodeSystem();
            var output = new UpdateCodeSystemUsecase.Output(codeSystem);

            assertThat(output.codeSystem()).isEqualTo(codeSystem);
        }

        @Test
        @DisplayName("Should create Output with null CodeSystem")
        void shouldCreateOutputWithNullCodeSystem() {
            var output = new UpdateCodeSystemUsecase.Output(null);

            assertThat(output.codeSystem()).isNull();
        }

        @Test
        @DisplayName("Should be equal when CodeSystem is same")
        void shouldBeEqualWhenCodeSystemIsSame() {
            var codeSystem = createUpdatedCodeSystem();
            var output1 = new UpdateCodeSystemUsecase.Output(codeSystem);
            var output2 = new UpdateCodeSystemUsecase.Output(codeSystem);

            assertThat(output1).isEqualTo(output2);
            assertThat(output1.hashCode()).isEqualTo(output2.hashCode());
        }
    }

    private CodeSystem createSampleCodeSystem() {
        return CodeSystemTestBuilder.createEmptyCodeSystem();
    }

    private CodeSystem createUpdatedCodeSystem() {
        return CodeSystemTestBuilder.createSampleCodeSystem("test-id", "Updated CodeSystem");
    }
}
