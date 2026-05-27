package cesim.codesystems.domain.usecases;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import java.util.List;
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
import cesim.codesystems.domain.usecases.dependencies.SearchCodeSystemService;
import cesim.codesystems.domain.utils.Page;
import cesim.codesystems.domain.utils.Pageable;
import cesim.codesystems.testutils.CodeSystemTestBuilder;

/**
 * Test class for SearchCodeSystemUsecase business logic.
 * 
 * This class tests the use case responsible for searching and retrieving
 * CodeSystems with pagination and filtering capabilities. It verifies the
 * business logic, input validation, and interaction with the service layer.
 * 
 * The tests cover:
 * - Successful CodeSystem search with pagination
 * - Search with custom parameters (page, size, sorting)
 * - Empty and null query handling
 * - Exception handling for service errors
 * - Asynchronous execution behavior
 * - Input and Output record functionality
 * 
 * @author Test Framework
 * @version 1.0
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("SearchCodeSystemUsecase Tests")
class SearchCodeSystemUsecaseTest {

    @Mock
    private SearchCodeSystemService searchCodeSystemService;

    @InjectMocks
    private SearchCodeSystemUsecase searchCodeSystemUsecase;

    /**
     * Test class for the main execution logic of SearchCodeSystemUsecase.
     * 
     * Tests the core business logic including successful search operations,
     * pagination handling, error scenarios, and asynchronous execution behavior.
     */
    @Nested
    @DisplayName("Execute Tests")
    class ExecuteTests {

        @Test
        @DisplayName("Should search CodeSystems successfully")
        void shouldSearchCodeSystemsSuccessfully() throws ExecutionException, InterruptedException {
            var pageable = new Pageable(0, 10, "id", "asc");
            var query = "test query";
            var codeSystems = List.of(createSampleCodeSystem("1"), createSampleCodeSystem("2"));
            var page = new Page<>(0, 10, 1, codeSystems);
            var input = new SearchCodeSystemUsecase.Input(pageable, query);

            when(searchCodeSystemService.search(any(Pageable.class), anyString())).thenReturn(page);

            var result = searchCodeSystemUsecase.execute(input);

            assertThat(result).isNotNull();
            var output = result.get();
            assertThat(output.page()).isEqualTo(page);
            assertThat(output.page().items()).hasSize(2);
            assertThat(output.page().pageNumber()).isEqualTo(0);
            assertThat(output.page().pageSize()).isEqualTo(10);
            assertThat(output.page().totalPages()).isEqualTo(1);

            verify(searchCodeSystemService, times(1)).search(pageable, query);
        }

        @Test
        @DisplayName("Should search CodeSystems with empty query")
        void shouldSearchCodeSystemsWithEmptyQuery() throws ExecutionException, InterruptedException {
            var pageable = new Pageable(0, 10, "id", "asc");
            var query = "";
            var codeSystems = List.of(createSampleCodeSystem("1"), createSampleCodeSystem("2"));
            var page = new Page<>(0, 10, 1, codeSystems);
            var input = new SearchCodeSystemUsecase.Input(pageable, query);

            when(searchCodeSystemService.search(any(Pageable.class), anyString())).thenReturn(page);

            var result = searchCodeSystemUsecase.execute(input);

            assertThat(result).isNotNull();
            var output = result.get();
            assertThat(output.page()).isEqualTo(page);

            verify(searchCodeSystemService, times(1)).search(pageable, query);
        }

        @Test
        @DisplayName("Should search CodeSystems with null query")
        void shouldSearchCodeSystemsWithNullQuery() throws ExecutionException, InterruptedException {
            var pageable = new Pageable(0, 10, "id", "asc");
            String query = null;
            var codeSystems = List.of(createSampleCodeSystem("1"), createSampleCodeSystem("2"));
            var page = new Page<>(0, 10, 1, codeSystems);
            var input = new SearchCodeSystemUsecase.Input(pageable, query);

            when(searchCodeSystemService.search(any(Pageable.class), any())).thenReturn(page);

            var result = searchCodeSystemUsecase.execute(input);

            assertThat(result).isNotNull();
            var output = result.get();
            assertThat(output.page()).isEqualTo(page);

            verify(searchCodeSystemService, times(1)).search(pageable, query);
        }

        @Test
        @DisplayName("Should handle service exception")
        void shouldHandleServiceException() {
            var pageable = new Pageable(0, 10, "id", "asc");
            var query = "test query";
            var input = new SearchCodeSystemUsecase.Input(pageable, query);

            when(searchCodeSystemService.search(any(Pageable.class), anyString()))
                    .thenThrow(new RuntimeException("Service error"));

            var result = searchCodeSystemUsecase.execute(input);

            assertThatThrownBy(result::get)
                    .isInstanceOf(ExecutionException.class)
                    .hasCauseInstanceOf(RuntimeException.class)
                    .hasMessageContaining("Service error");
        }

        @Test
        @DisplayName("Should handle null pageable")
        void shouldHandleNullPageable() {
            Pageable pageable = null;
            var query = "test query";
            var input = new SearchCodeSystemUsecase.Input(pageable, query);

            when(searchCodeSystemService.search(eq(null), anyString()))
                    .thenThrow(new IllegalArgumentException("Pageable cannot be null"));

            var result = searchCodeSystemUsecase.execute(input);

            assertThatThrownBy(result::get)
                    .isInstanceOf(ExecutionException.class)
                    .hasCauseInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("Pageable cannot be null");
        }

        @Test
        @DisplayName("Should execute asynchronously")
        void shouldExecuteAsynchronously() throws ExecutionException, InterruptedException {
            var pageable = new Pageable(0, 10, "id", "asc");
            var query = "test query";
            var codeSystems = List.of(createSampleCodeSystem("1"));
            var page = new Page<>(0, 10, 1, codeSystems);
            var input = new SearchCodeSystemUsecase.Input(pageable, query);

            when(searchCodeSystemService.search(any(Pageable.class), anyString())).thenReturn(page);

            var startTime = System.currentTimeMillis();
            var result = searchCodeSystemUsecase.execute(input);
            var endTime = System.currentTimeMillis();

            assertThat(endTime - startTime).isLessThan(100);
            assertThat(result).isInstanceOf(CompletableFuture.class);
            assertThat(result.isDone()).isFalse();

            var output = result.get();
            assertThat(output.page()).isEqualTo(page);
        }

        @Test
        @DisplayName("Should return empty page when no results")
        void shouldReturnEmptyPageWhenNoResults() throws ExecutionException, InterruptedException {
            var pageable = new Pageable(0, 10, "id", "asc");
            var query = "non-existent";
            var page = new Page<CodeSystem>(0, 10, 0, List.of());
            var input = new SearchCodeSystemUsecase.Input(pageable, query);

            when(searchCodeSystemService.search(any(Pageable.class), anyString())).thenReturn(page);

            var result = searchCodeSystemUsecase.execute(input);

            var output = result.get();
            assertThat(output.page().items()).isEmpty();
            assertThat(output.page().totalPages()).isEqualTo(0);
        }
    }

    @Nested
    @DisplayName("Input Record Tests")
    class InputRecordTests {

        @Test
        @DisplayName("Should create Input with pageable and query")
        void shouldCreateInputWithPageableAndQuery() {
            var pageable = new Pageable(0, 10, "id", "asc");
            var query = "test query";
            var input = new SearchCodeSystemUsecase.Input(pageable, query);

            assertThat(input.pageable()).isEqualTo(pageable);
            assertThat(input.query()).isEqualTo(query);
        }

        @Test
        @DisplayName("Should create Input with null values")
        void shouldCreateInputWithNullValues() {
            var input = new SearchCodeSystemUsecase.Input(null, null);

            assertThat(input.pageable()).isNull();
            assertThat(input.query()).isNull();
        }

        @Test
        @DisplayName("Should be equal when pageable and query are same")
        void shouldBeEqualWhenPageableAndQueryAreSame() {
            var pageable = new Pageable(0, 10, "id", "asc");
            var query = "test query";
            var input1 = new SearchCodeSystemUsecase.Input(pageable, query);
            var input2 = new SearchCodeSystemUsecase.Input(pageable, query);

            assertThat(input1).isEqualTo(input2);
            assertThat(input1.hashCode()).isEqualTo(input2.hashCode());
        }
    }

    @Nested
    @DisplayName("Output Record Tests")
    class OutputRecordTests {

        @Test
        @DisplayName("Should create Output with page")
        void shouldCreateOutputWithPage() {
            var codeSystems = List.of(createSampleCodeSystem("1"));
            var page = new Page<>(0, 10, 1, codeSystems);
            var output = new SearchCodeSystemUsecase.Output(page);

            assertThat(output.page()).isEqualTo(page);
        }

        @Test
        @DisplayName("Should create Output with null page")
        void shouldCreateOutputWithNullPage() {
            var output = new SearchCodeSystemUsecase.Output(null);

            assertThat(output.page()).isNull();
        }

        @Test
        @DisplayName("Should be equal when page is same")
        void shouldBeEqualWhenPageIsSame() {
            var codeSystems = List.of(createSampleCodeSystem("1"));
            var page = new Page<>(0, 10, 1, codeSystems);
            var output1 = new SearchCodeSystemUsecase.Output(page);
            var output2 = new SearchCodeSystemUsecase.Output(page);

            assertThat(output1).isEqualTo(output2);
            assertThat(output1.hashCode()).isEqualTo(output2.hashCode());
        }
    }

    private CodeSystem createSampleCodeSystem(String id) {
        return CodeSystemTestBuilder.createSampleCodeSystem(id);
    }
}
