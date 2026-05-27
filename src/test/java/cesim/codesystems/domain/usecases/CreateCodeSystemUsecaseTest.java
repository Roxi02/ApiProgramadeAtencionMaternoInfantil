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
import cesim.codesystems.domain.usecases.dependencies.CreateCodeSystemService;
import cesim.codesystems.testutils.CodeSystemTestBuilder;

/**
 * Test class for CreateCodeSystemUsecase business logic.
 * 
 * This class tests the use case responsible for creating new CodeSystems
 * in the domain layer. It verifies the business logic, input validation,
 * and interaction with the service layer through mocked dependencies.
 * 
 * The tests cover:
 * - Successful CodeSystem creation
 * - Exception handling for service errors
 * - Null input validation
 * - Asynchronous execution behavior
 * - Input and Output record functionality
 * 
 * @author Test Framework
 * @version 1.0
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("CreateCodeSystemUsecase Tests")
class CreateCodeSystemUsecaseTest {

    @Mock
    private CreateCodeSystemService codeSystemService;

    @InjectMocks
    private CreateCodeSystemUsecase createCodeSystemUsecase;

    /**
     * Test class for the main execution logic of CreateCodeSystemUsecase.
     * 
     * Tests the core business logic including successful creation,
     * error handling, and asynchronous execution behavior.
     */
    @Nested
    @DisplayName("Execute Tests")
    class ExecuteTests {

        @Test
        @DisplayName("Should create CodeSystem successfully")
        void shouldCreateCodeSystemSuccessfully() throws ExecutionException, InterruptedException {
            var inputCodeSystem = createSampleCodeSystem();
            var expectedCodeSystem = createSampleCodeSystemWithId();
            var input = new CreateCodeSystemUsecase.Input(inputCodeSystem);

            when(codeSystemService.create(any(CodeSystem.class))).thenReturn(expectedCodeSystem);

            var result = createCodeSystemUsecase.execute(input);

            assertThat(result).isNotNull();
            var output = result.get();
            assertThat(output.codeSystem()).isEqualTo(expectedCodeSystem);
            assertThat(output.codeSystem().id()).isEqualTo("test-id");
            assertThat(output.codeSystem().name()).isEqualTo("Test CodeSystem");
            assertThat(output.codeSystem().status()).isEqualTo("active");

            verify(codeSystemService, times(1)).create(inputCodeSystem);
        }

        @Test
        @DisplayName("Should handle service exception")
        void shouldHandleServiceException() {
            var inputCodeSystem = createSampleCodeSystem();
            var input = new CreateCodeSystemUsecase.Input(inputCodeSystem);

            when(codeSystemService.create(any(CodeSystem.class)))
                    .thenThrow(new RuntimeException("Service error"));

            var result = createCodeSystemUsecase.execute(input);

            assertThatThrownBy(result::get)
                    .isInstanceOf(ExecutionException.class)
                    .hasCauseInstanceOf(RuntimeException.class)
                    .hasMessageContaining("Service error");
        }

        @Test
        @DisplayName("Should handle null input")
        void shouldHandleNullInput() {
            var input = new CreateCodeSystemUsecase.Input(null);

            when(codeSystemService.create(null)).thenThrow(new IllegalArgumentException("CodeSystem cannot be null"));

            var result = createCodeSystemUsecase.execute(input);

            assertThat(result).isNotNull();
            assertThatThrownBy(result::get)
                    .isInstanceOf(ExecutionException.class)
                    .hasCauseInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("CodeSystem cannot be null");
        }

        @Test
        @DisplayName("Should execute asynchronously")
        void shouldExecuteAsynchronously() throws ExecutionException, InterruptedException {
            var inputCodeSystem = createSampleCodeSystem();
            var expectedCodeSystem = createSampleCodeSystemWithId();
            var input = new CreateCodeSystemUsecase.Input(inputCodeSystem);

            when(codeSystemService.create(any(CodeSystem.class))).thenReturn(expectedCodeSystem);

            var startTime = System.currentTimeMillis();
            var result = createCodeSystemUsecase.execute(input);
            var endTime = System.currentTimeMillis();

            assertThat(endTime - startTime).isLessThan(100);
            assertThat(result).isInstanceOf(CompletableFuture.class);
            
            var output = result.get();
            assertThat(output.codeSystem()).isEqualTo(expectedCodeSystem);
        }
    }

    /**
     * Test class for CreateCodeSystemUsecase.Input record functionality.
     * 
     * Tests the input record structure, validation, and behavior
     * including null handling and equality comparisons.
     */
    @Nested
    @DisplayName("Input Record Tests")
    class InputRecordTests {

        @Test
        @DisplayName("Should create Input with CodeSystem")
        void shouldCreateInputWithCodeSystem() {
            var codeSystem = createSampleCodeSystem();
            var input = new CreateCodeSystemUsecase.Input(codeSystem);

            assertThat(input.codeSystem()).isEqualTo(codeSystem);
        }

        @Test
        @DisplayName("Should create Input with null CodeSystem")
        void shouldCreateInputWithNullCodeSystem() {
            var input = new CreateCodeSystemUsecase.Input(null);

            assertThat(input.codeSystem()).isNull();
        }

        @Test
        @DisplayName("Should be equal when CodeSystem is same")
        void shouldBeEqualWhenCodeSystemIsSame() {
            var codeSystem = createSampleCodeSystem();
            var input1 = new CreateCodeSystemUsecase.Input(codeSystem);
            var input2 = new CreateCodeSystemUsecase.Input(codeSystem);

            assertThat(input1).isEqualTo(input2);
            assertThat(input1.hashCode()).isEqualTo(input2.hashCode());
        }
    }

    /**
     * Test class for CreateCodeSystemUsecase.Output record functionality.
     * 
     * Tests the output record structure, validation, and behavior
     * including null handling and equality comparisons.
     */
    @Nested
    @DisplayName("Output Record Tests")
    class OutputRecordTests {

        @Test
        @DisplayName("Should create Output with CodeSystem")
        void shouldCreateOutputWithCodeSystem() {
            var codeSystem = createSampleCodeSystemWithId();
            var output = new CreateCodeSystemUsecase.Output(codeSystem);

            assertThat(output.codeSystem()).isEqualTo(codeSystem);
        }

        @Test
        @DisplayName("Should create Output with null CodeSystem")
        void shouldCreateOutputWithNullCodeSystem() {
            var output = new CreateCodeSystemUsecase.Output(null);

            assertThat(output.codeSystem()).isNull();
        }

        @Test
        @DisplayName("Should be equal when CodeSystem is same")
        void shouldBeEqualWhenCodeSystemIsSame() {
            var codeSystem = createSampleCodeSystemWithId();
            var output1 = new CreateCodeSystemUsecase.Output(codeSystem);
            var output2 = new CreateCodeSystemUsecase.Output(codeSystem);

            assertThat(output1).isEqualTo(output2);
            assertThat(output1.hashCode()).isEqualTo(output2.hashCode());
        }
    }

    private CodeSystem createSampleCodeSystem() {
        return CodeSystemTestBuilder.createEmptyCodeSystem();
    }

    private CodeSystem createSampleCodeSystemWithId() {
        return CodeSystemTestBuilder.createSampleCodeSystem("test-id", "Test CodeSystem");
    }
}
