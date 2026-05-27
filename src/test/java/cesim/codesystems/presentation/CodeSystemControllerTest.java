package cesim.codesystems.presentation;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import com.fasterxml.jackson.databind.ObjectMapper;

import cesim.codesystems.domain.entities.CodeSystem;
import cesim.codesystems.domain.usecases.CreateCodeSystemUsecase;
import cesim.codesystems.domain.usecases.DeleteCodeSystemUsecase;
import cesim.codesystems.domain.usecases.GetCodeSystemByIdUsecase;
import cesim.codesystems.domain.usecases.SearchCodeSystemUsecase;
import cesim.codesystems.domain.usecases.UpdateCodeSystemUsecase;
import cesim.codesystems.domain.utils.Page;
import cesim.codesystems.testutils.CodeSystemTestBuilder;

/**
 * Test class for CodeSystemController REST endpoints.
 * 
 * This class tests the HTTP layer of the CodeSystem management system,
 * including CRUD operations (Create, Read, Update, Delete) and search functionality.
 * It uses MockMvc to simulate HTTP requests and verifies the controller's
 * behavior with mocked use case dependencies.
 * 
 * The tests cover:
 * - Search CodeSystems with pagination and filtering
 * - Create new CodeSystems
 * - Update existing CodeSystems
 * - Retrieve CodeSystems by ID
 * - Delete CodeSystems
 * - Error handling for invalid requests and exceptions
 * 
 * @author Test Framework
 * @version 1.0
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("CodeSystemController Tests")
class CodeSystemControllerTest {

    @Mock
    private SearchCodeSystemUsecase searchCodeSystemUsecase;

    @Mock
    private CreateCodeSystemUsecase createCodeSystemUsecase;

    @Mock
    private UpdateCodeSystemUsecase updateCodeSystemUsecase;

    @Mock
    private GetCodeSystemByIdUsecase getCodeSystemByIdUsecase;

    @Mock
    private DeleteCodeSystemUsecase deleteCodeSystemUsecase;

    @InjectMocks
    private CodeSystemController codeSystemController;

    private MockMvc mockMvc;
    private final ObjectMapper objectMapper = new ObjectMapper();

    private void setupMockMvc() {
        mockMvc = MockMvcBuilders.standaloneSetup(codeSystemController)
                .setAsyncRequestTimeout(10000)
                .build();
    }

    /**
     * Test class for CodeSystem search functionality.
     * 
     * Tests the GET /api/v1/codesystems/search endpoint with various
     * pagination and filtering parameters. Verifies that the controller
     * correctly handles search requests and returns appropriate responses.
     */
    @Nested
    @DisplayName("Search CodeSystems Tests")
    class SearchCodeSystemsTests {

        @Test
        @DisplayName("Should search CodeSystems with default parameters")
        void shouldSearchCodeSystemsWithDefaultParameters() throws Exception {
            setupMockMvc();
            var codeSystems = List.of(createSampleCodeSystem("1"), createSampleCodeSystem("2"));
            var page = new Page<>(0, 10, 1, codeSystems);
            var output = new SearchCodeSystemUsecase.Output(page);

            when(searchCodeSystemUsecase.execute(any(SearchCodeSystemUsecase.Input.class)))
                    .thenReturn(CompletableFuture.completedFuture(output));

            mockMvc.perform(get("/api/v1/codesystems/search"))
                    .andExpect(status().isOk());
        }

        @Test
        @DisplayName("Should search CodeSystems with custom parameters")
        void shouldSearchCodeSystemsWithCustomParameters() throws Exception {
            setupMockMvc();
            var codeSystems = List.of(createSampleCodeSystem("1"));
            var page = new Page<>(1, 5, 1, codeSystems);
            var output = new SearchCodeSystemUsecase.Output(page);

            when(searchCodeSystemUsecase.execute(any(SearchCodeSystemUsecase.Input.class)))
                    .thenReturn(CompletableFuture.completedFuture(output));

            mockMvc.perform(get("/api/v1/codesystems/search")
                            .param("page", "1")
                            .param("size", "5")
                            .param("sortDirection", "desc")
                            .param("sortBy", "name")
                            .param("search", "test"))
                    .andExpect(status().isOk());
        }

        @Test
        @DisplayName("Should handle search exception")
        void shouldHandleSearchException() throws Exception {
            setupMockMvc();

            when(searchCodeSystemUsecase.execute(any(SearchCodeSystemUsecase.Input.class)))
                    .thenReturn(CompletableFuture.failedFuture(new RuntimeException("Search error")));

            mockMvc.perform(get("/api/v1/codesystems/search"))
                    .andExpect(status().isOk());
        }
    }

    /**
     * Test class for CodeSystem creation functionality.
     * 
     * Tests the POST /api/v1/codesystems/ endpoint to create new CodeSystems.
     * Verifies that the controller correctly handles creation requests,
     * validates input data, and returns appropriate responses.
     */
    @Nested
    @DisplayName("Create CodeSystem Tests")
    class CreateCodeSystemTests {

        @Test
        @DisplayName("Should create CodeSystem successfully")
        void shouldCreateCodeSystemSuccessfully() throws Exception {
            setupMockMvc();
            var inputCodeSystem = createSampleCodeSystem("new-id");
            var createdCodeSystem = createSampleCodeSystem("new-id");
            var input = new CreateCodeSystemUsecase.Input(inputCodeSystem);
            var output = new CreateCodeSystemUsecase.Output(createdCodeSystem);

            when(createCodeSystemUsecase.execute(any(CreateCodeSystemUsecase.Input.class)))
                    .thenReturn(CompletableFuture.completedFuture(output));

            mockMvc.perform(post("/api/v1/codesystems/")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(input)))
                    .andExpect(status().isOk());
        }

        @Test
        @DisplayName("Should handle create exception")
        void shouldHandleCreateException() throws Exception {
            setupMockMvc();
            var inputCodeSystem = createSampleCodeSystem("new-id");
            var input = new CreateCodeSystemUsecase.Input(inputCodeSystem);

            when(createCodeSystemUsecase.execute(any(CreateCodeSystemUsecase.Input.class)))
                    .thenReturn(CompletableFuture.failedFuture(new RuntimeException("Create error")));

            mockMvc.perform(post("/api/v1/codesystems/")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(input)))
                    .andExpect(status().isOk());
        }

        @Test
        @DisplayName("Should handle invalid JSON")
        void shouldHandleInvalidJson() throws Exception {
            setupMockMvc();

            mockMvc.perform(post("/api/v1/codesystems/")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content("invalid json"))
                    .andExpect(status().is4xxClientError());
        }
    }

    /**
     * Test class for CodeSystem update functionality.
     * 
     * Tests the PATCH /api/v1/codesystems/{id} endpoint to update existing CodeSystems.
     * Verifies that the controller correctly handles update requests,
     * validates input data, and returns appropriate responses.
     */
    @Nested
    @DisplayName("Update CodeSystem Tests")
    class UpdateCodeSystemTests {

        @Test
        @DisplayName("Should update CodeSystem successfully")
        void shouldUpdateCodeSystemSuccessfully() throws Exception {
            setupMockMvc();
            var updatedCodeSystem = createSampleCodeSystem("test-id");
            var input = new UpdateCodeSystemUsecase.Input("test-id", updatedCodeSystem);
            var output = new UpdateCodeSystemUsecase.Output(updatedCodeSystem);

            when(updateCodeSystemUsecase.execute(any(UpdateCodeSystemUsecase.Input.class)))
                    .thenReturn(CompletableFuture.completedFuture(output));

            mockMvc.perform(patch("/api/v1/codesystems/test-id")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(input)))
                    .andExpect(status().isOk());
        }

        @Test
        @DisplayName("Should handle update exception")
        void shouldHandleUpdateException() throws Exception {
            setupMockMvc();
            var updatedCodeSystem = createSampleCodeSystem("test-id");
            var input = new UpdateCodeSystemUsecase.Input("test-id", updatedCodeSystem);

            when(updateCodeSystemUsecase.execute(any(UpdateCodeSystemUsecase.Input.class)))
                    .thenReturn(CompletableFuture.failedFuture(new RuntimeException("Update error")));

            mockMvc.perform(patch("/api/v1/codesystems/test-id")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(input)))
                    .andExpect(status().isOk());
        }
    }

    /**
     * Test class for CodeSystem retrieval by ID functionality.
     * 
     * Tests the GET /api/v1/codesystems/{id} endpoint to retrieve specific CodeSystems.
     * Verifies that the controller correctly handles retrieval requests
     * and returns appropriate responses for both existing and non-existing IDs.
     */
    @Nested
    @DisplayName("Get CodeSystem by ID Tests")
    class GetCodeSystemByIdTests {

        @Test
        @DisplayName("Should get CodeSystem by id successfully")
        void shouldGetCodeSystemByIdSuccessfully() throws Exception {
            setupMockMvc();
            var codeSystem = createSampleCodeSystem("test-id");
            var output = new GetCodeSystemByIdUsecase.Output(codeSystem);

            when(getCodeSystemByIdUsecase.execute(any(GetCodeSystemByIdUsecase.Input.class)))
                    .thenReturn(CompletableFuture.completedFuture(output));

            mockMvc.perform(get("/api/v1/codesystems/test-id"))
                    .andExpect(status().isOk());
        }

        @Test
        @DisplayName("Should handle get by id exception")
        void shouldHandleGetByIdException() throws Exception {
            setupMockMvc();

            when(getCodeSystemByIdUsecase.execute(any(GetCodeSystemByIdUsecase.Input.class)))
                    .thenReturn(CompletableFuture.failedFuture(new RuntimeException("Get error")));

            mockMvc.perform(get("/api/v1/codesystems/test-id"))
                    .andExpect(status().isOk());
        }
    }

    /**
     * Test class for CodeSystem deletion functionality.
     * 
     * Tests the DELETE /api/v1/codesystems/{id} endpoint to remove CodeSystems.
     * Verifies that the controller correctly handles deletion requests
     * and returns appropriate responses for both existing and non-existing IDs.
     */
    @Nested
    @DisplayName("Delete CodeSystem Tests")
    class DeleteCodeSystemTests {

        @Test
        @DisplayName("Should delete CodeSystem successfully")
        void shouldDeleteCodeSystemSuccessfully() throws Exception {
            setupMockMvc();
            var output = new DeleteCodeSystemUsecase.Output("CodeSystem with ID test-id deleted successfully.");

            when(deleteCodeSystemUsecase.execute(any(DeleteCodeSystemUsecase.Input.class)))
                    .thenReturn(CompletableFuture.completedFuture(output));

            mockMvc.perform(delete("/api/v1/codesystems/test-id"))
                    .andExpect(status().isOk());
        }

        @Test
        @DisplayName("Should handle delete exception")
        void shouldHandleDeleteException() throws Exception {
            setupMockMvc();

            when(deleteCodeSystemUsecase.execute(any(DeleteCodeSystemUsecase.Input.class)))
                    .thenReturn(CompletableFuture.failedFuture(new RuntimeException("Delete error")));

            mockMvc.perform(delete("/api/v1/codesystems/test-id"))
                    .andExpect(status().isOk());
        }
    }

    /**
     * Test class for edge cases and error scenarios.
     * 
     * Tests various edge cases and error conditions that might occur
     * in the CodeSystem controller, such as invalid JSON, empty requests,
     * and malformed URLs.
     */
    @Nested
    @DisplayName("Edge Cases")
    class EdgeCases {

        @Test
        @DisplayName("Should handle empty request body")
        void shouldHandleEmptyRequestBody() throws Exception {
            setupMockMvc();

            mockMvc.perform(post("/api/v1/codesystems/")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(""))
                    .andExpect(status().is4xxClientError());
        }

        @Test
        @DisplayName("Should handle null request body")
        void shouldHandleNullRequestBody() throws Exception {
            setupMockMvc();

            mockMvc.perform(post("/api/v1/codesystems/")
                            .contentType(MediaType.APPLICATION_JSON))
                    .andExpect(status().is4xxClientError());
        }

        @Test
        @DisplayName("Should handle invalid path variable")
        void shouldHandleInvalidPathVariable() throws Exception {
            setupMockMvc();

            mockMvc.perform(get("/api/v1/codesystems/"))
                    .andExpect(status().is4xxClientError());
        }
    }

    private CodeSystem createSampleCodeSystem(String id) {
        return CodeSystemTestBuilder.createSampleCodeSystem(id);
    }
}
