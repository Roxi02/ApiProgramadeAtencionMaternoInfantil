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
import cesim.codesystems.domain.usecases.dependencies.GetCodeSystemByIdService;
import cesim.codesystems.testutils.CodeSystemTestBuilder;

/**
 * Test class for GetCodeSystemByIdUsecase business logic.
 * 
 * This class tests the use case responsible for retrieving specific CodeSystems
 * by their unique identifier. It verifies the business logic, input validation,
 * and interaction with the service layer through mocked dependencies.
 * 
 * The tests cover:
 * - Successful CodeSystem retrieval by ID
 * - Exception handling for service errors
 * - Null input validation
 * - Asynchronous execution behavior
 * - Input and Output record functionality
 * 
 * @author Test Framework
 * @version 1.0
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("GetCodeSystemByIdUsecase Tests")
class GetCodeSystemByIdUsecaseTest {

    @Mock
    private GetCodeSystemByIdService getCodeSystemByIdService;

    @InjectMocks
    private GetCodeSystemByIdUsecase getCodeSystemByIdUsecase;

    @Nested
    @DisplayName("Execute Tests")
    class ExecuteTests {

        @Test
        @DisplayName("Should get CodeSystem by id successfully")
        void shouldGetCodeSystemByIdSuccessfully() throws ExecutionException, InterruptedException {
            var expectedCodeSystem = createSampleCodeSystem();
            var input = new GetCodeSystemByIdUsecase.Input("test-id");

            when(getCodeSystemByIdService.getById(anyString())).thenReturn(expectedCodeSystem);

            var result = getCodeSystemByIdUsecase.execute(input);

            assertThat(result).isNotNull();
            var output = result.get();
            assertThat(output.codeSystem()).isEqualTo(expectedCodeSystem);
            assertThat(output.codeSystem().id()).isEqualTo("test-id");
            assertThat(output.codeSystem().name()).isEqualTo("Test CodeSystem");

            verify(getCodeSystemByIdService, times(1)).getById("test-id");
        }

        @Test
        @DisplayName("Should handle service exception")
        void shouldHandleServiceException() {
            var input = new GetCodeSystemByIdUsecase.Input("test-id");

            when(getCodeSystemByIdService.getById(anyString()))
                    .thenThrow(new RuntimeException("Service error"));

            var result = getCodeSystemByIdUsecase.execute(input);

            assertThatThrownBy(result::get)
                    .isInstanceOf(ExecutionException.class)
                    .hasCauseInstanceOf(RuntimeException.class)
                    .hasMessageContaining("Service error");
        }

        @Test
        @DisplayName("Should handle null id")
        void shouldHandleNullId() {
            var input = new GetCodeSystemByIdUsecase.Input(null);

            when(getCodeSystemByIdService.getById(null))
                    .thenThrow(new IllegalArgumentException("ID cannot be null"));

            var result = getCodeSystemByIdUsecase.execute(input);

            assertThatThrownBy(result::get)
                    .isInstanceOf(ExecutionException.class)
                    .hasCauseInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("ID cannot be null");
        }

        @Test
        @DisplayName("Should handle empty id")
        void shouldHandleEmptyId() {
            var input = new GetCodeSystemByIdUsecase.Input("");

            when(getCodeSystemByIdService.getById(""))
                    .thenThrow(new IllegalArgumentException("ID cannot be empty"));

            var result = getCodeSystemByIdUsecase.execute(input);

            assertThatThrownBy(result::get)
                    .isInstanceOf(ExecutionException.class)
                    .hasCauseInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("ID cannot be empty");
        }

        @Test
        @DisplayName("Should handle CodeSystem not found")
        void shouldHandleCodeSystemNotFound() {
            var input = new GetCodeSystemByIdUsecase.Input("non-existent-id");

            when(getCodeSystemByIdService.getById("non-existent-id"))
                    .thenThrow(new RuntimeException("CodeSystem not found"));

            var result = getCodeSystemByIdUsecase.execute(input);

            assertThatThrownBy(result::get)
                    .isInstanceOf(ExecutionException.class)
                    .hasCauseInstanceOf(RuntimeException.class)
                    .hasMessageContaining("CodeSystem not found");
        }

        @Test
        @DisplayName("Should execute asynchronously")
        void shouldExecuteAsynchronously() throws ExecutionException, InterruptedException {
            var expectedCodeSystem = createSampleCodeSystem();
            var input = new GetCodeSystemByIdUsecase.Input("test-id");

            when(getCodeSystemByIdService.getById(anyString())).thenReturn(expectedCodeSystem);

            var startTime = System.currentTimeMillis();
            var result = getCodeSystemByIdUsecase.execute(input);
            var endTime = System.currentTimeMillis();

            assertThat(endTime - startTime).isLessThan(100);
            assertThat(result).isInstanceOf(CompletableFuture.class);
            assertThat(result.isDone()).isFalse();

            var output = result.get();
            assertThat(output.codeSystem()).isEqualTo(expectedCodeSystem);
        }

        @Test
        @DisplayName("Should return null when CodeSystem not found")
        void shouldReturnNullWhenCodeSystemNotFound() throws ExecutionException, InterruptedException {
            var input = new GetCodeSystemByIdUsecase.Input("non-existent-id");

            when(getCodeSystemByIdService.getById("non-existent-id")).thenReturn(null);

            var result = getCodeSystemByIdUsecase.execute(input);

            var output = result.get();
            assertThat(output.codeSystem()).isNull();
        }
    }

    @Nested
    @DisplayName("Input Record Tests")
    class InputRecordTests {

        @Test
        @DisplayName("Should create Input with id")
        void shouldCreateInputWithId() {
            var input = new GetCodeSystemByIdUsecase.Input("test-id");

            assertThat(input.id()).isEqualTo("test-id");
        }

        @Test
        @DisplayName("Should create Input with null id")
        void shouldCreateInputWithNullId() {
            var input = new GetCodeSystemByIdUsecase.Input(null);

            assertThat(input.id()).isNull();
        }

        @Test
        @DisplayName("Should be equal when id is same")
        void shouldBeEqualWhenIdIsSame() {
            var input1 = new GetCodeSystemByIdUsecase.Input("test-id");
            var input2 = new GetCodeSystemByIdUsecase.Input("test-id");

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
            var codeSystem = createSampleCodeSystem();
            var output = new GetCodeSystemByIdUsecase.Output(codeSystem);

            assertThat(output.codeSystem()).isEqualTo(codeSystem);
        }

        @Test
        @DisplayName("Should create Output with null CodeSystem")
        void shouldCreateOutputWithNullCodeSystem() {
            var output = new GetCodeSystemByIdUsecase.Output(null);

            assertThat(output.codeSystem()).isNull();
        }

        @Test
        @DisplayName("Should be equal when CodeSystem is same")
        void shouldBeEqualWhenCodeSystemIsSame() {
            var codeSystem = createSampleCodeSystem();
            var output1 = new GetCodeSystemByIdUsecase.Output(codeSystem);
            var output2 = new GetCodeSystemByIdUsecase.Output(codeSystem);

            assertThat(output1).isEqualTo(output2);
            assertThat(output1.hashCode()).isEqualTo(output2.hashCode());
        }
    }

    private CodeSystem createSampleCodeSystem() {
        return CodeSystemTestBuilder.createSampleCodeSystem("test-id", "Test CodeSystem");
    }
}
