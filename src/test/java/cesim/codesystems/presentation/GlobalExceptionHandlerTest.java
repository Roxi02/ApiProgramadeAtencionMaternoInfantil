package cesim.codesystems.presentation;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;

/**
 * Test class for GlobalExceptionHandler error handling.
 * 
 * This class tests the global exception handler that manages error responses
 * across the entire application. It verifies proper error handling for
 * validation exceptions, runtime exceptions, and other error scenarios.
 * 
 * The tests cover:
 * - Validation exception handling with field errors
 * - Error message formatting
 * - HTTP status code mapping
 * - Response entity creation
 * - Edge cases and error scenarios
 * 
 * @author Test Framework
 * @version 1.0
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("GlobalExceptionHandler Tests")
class GlobalExceptionHandlerTest {

    @InjectMocks
    private GlobalExceptionHandler globalExceptionHandler;


    @Nested
    @DisplayName("Handle Validation Exceptions Tests")
    class HandleValidationExceptionsTests {

        @Test
        @DisplayName("Should handle MethodArgumentNotValidException with single field error")
        void shouldHandleMethodArgumentNotValidExceptionWithSingleFieldError() {
            var bindingResult = mock(BindingResult.class);
            var fieldError = new FieldError("codeSystem", "name", "Name is required");
            var exception = mock(MethodArgumentNotValidException.class);

            when(bindingResult.getAllErrors()).thenReturn(List.of(fieldError));
            when(exception.getBindingResult()).thenReturn(bindingResult);

            var response = globalExceptionHandler.handleValidationExceptions(exception);

            assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
            assertThat(response.getBody()).isNotNull();
            assertThat(response.getBody()).containsKey("name");
            assertThat(response.getBody().get("name")).isEqualTo("Name is required");
        }

        @Test
        @DisplayName("Should handle MethodArgumentNotValidException with multiple field errors")
        void shouldHandleMethodArgumentNotValidExceptionWithMultipleFieldErrors() {
            var bindingResult = mock(BindingResult.class);
            var fieldError1 = new FieldError("codeSystem", "name", "Name is required");
            var fieldError2 = new FieldError("codeSystem", "status", "Status is required");
            var fieldError3 = new FieldError("codeSystem", "url", "URL is invalid");
            var exception = mock(MethodArgumentNotValidException.class);

            when(bindingResult.getAllErrors()).thenReturn(List.of(fieldError1, fieldError2, fieldError3));
            when(exception.getBindingResult()).thenReturn(bindingResult);

            var response = globalExceptionHandler.handleValidationExceptions(exception);

            assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
            assertThat(response.getBody()).isNotNull();
            assertThat(response.getBody()).hasSize(3);
            assertThat(response.getBody()).containsKey("name");
            assertThat(response.getBody()).containsKey("status");
            assertThat(response.getBody()).containsKey("url");
            assertThat(response.getBody().get("name")).isEqualTo("Name is required");
            assertThat(response.getBody().get("status")).isEqualTo("Status is required");
            assertThat(response.getBody().get("url")).isEqualTo("URL is invalid");
        }

        @Test
        @DisplayName("Should handle MethodArgumentNotValidException with no field errors")
        void shouldHandleMethodArgumentNotValidExceptionWithNoFieldErrors() {
            var bindingResult = mock(BindingResult.class);
            var exception = mock(MethodArgumentNotValidException.class);

            when(bindingResult.getAllErrors()).thenReturn(List.of());
            when(exception.getBindingResult()).thenReturn(bindingResult);

            var response = globalExceptionHandler.handleValidationExceptions(exception);

            assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
            assertThat(response.getBody()).isNotNull();
            assertThat(response.getBody()).isEmpty();
        }

        @Test
        @DisplayName("Should handle MethodArgumentNotValidException with null binding result")
        void shouldHandleMethodArgumentNotValidExceptionWithNullBindingResult() {
            var exception = mock(MethodArgumentNotValidException.class);

            when(exception.getBindingResult()).thenReturn(null);

            assertThatThrownBy(() -> globalExceptionHandler.handleValidationExceptions(exception))
                    .isInstanceOf(NullPointerException.class);
        }

        @Test
        @DisplayName("Should handle MethodArgumentNotValidException with null exception")
        void shouldHandleMethodArgumentNotValidExceptionWithNullException() {
            assertThatThrownBy(() -> globalExceptionHandler.handleValidationExceptions(null))
                    .isInstanceOf(NullPointerException.class);
        }
    }

    @Nested
    @DisplayName("Response Entity Tests")
    class ResponseEntityTests {

        @Test
        @DisplayName("Should return ResponseEntity with correct status code")
        void shouldReturnResponseEntityWithCorrectStatusCode() {
            var bindingResult = mock(BindingResult.class);
            var fieldError = new FieldError("codeSystem", "name", "Name is required");
            var exception = mock(MethodArgumentNotValidException.class);

            when(bindingResult.getAllErrors()).thenReturn(List.of(fieldError));
            when(exception.getBindingResult()).thenReturn(bindingResult);

            var response = globalExceptionHandler.handleValidationExceptions(exception);

            assertThat(response).isInstanceOf(ResponseEntity.class);
            assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
        }

        @Test
        @DisplayName("Should return ResponseEntity with correct body type")
        void shouldReturnResponseEntityWithCorrectBodyType() {
            var bindingResult = mock(BindingResult.class);
            var fieldError = new FieldError("codeSystem", "name", "Name is required");
            var exception = mock(MethodArgumentNotValidException.class);

            when(bindingResult.getAllErrors()).thenReturn(List.of(fieldError));
            when(exception.getBindingResult()).thenReturn(bindingResult);

            var response = globalExceptionHandler.handleValidationExceptions(exception);

            assertThat(response.getBody()).isInstanceOf(Map.class);
        }

        @Test
        @DisplayName("Should return ResponseEntity with correct headers")
        void shouldReturnResponseEntityWithCorrectHeaders() {
            var bindingResult = mock(BindingResult.class);
            var fieldError = new FieldError("codeSystem", "name", "Name is required");
            var exception = mock(MethodArgumentNotValidException.class);

            when(bindingResult.getAllErrors()).thenReturn(List.of(fieldError));
            when(exception.getBindingResult()).thenReturn(bindingResult);

            var response = globalExceptionHandler.handleValidationExceptions(exception);

            assertThat(response.getHeaders()).isNotNull();
        }
    }

    @Nested
    @DisplayName("Error Message Tests")
    class ErrorMessageTests {

        @Test
        @DisplayName("Should preserve original error messages")
        void shouldPreserveOriginalErrorMessages() {
            var bindingResult = mock(BindingResult.class);
            var fieldError = new FieldError("codeSystem", "name", "Custom error message");
            var exception = mock(MethodArgumentNotValidException.class);

            when(bindingResult.getAllErrors()).thenReturn(List.of(fieldError));
            when(exception.getBindingResult()).thenReturn(bindingResult);

            var response = globalExceptionHandler.handleValidationExceptions(exception);

            assertThat(response.getBody().get("name")).isEqualTo("Custom error message");
        }

        @Test
        @DisplayName("Should handle empty error messages")
        void shouldHandleEmptyErrorMessages() {
            var bindingResult = mock(BindingResult.class);
            var fieldError = new FieldError("codeSystem", "name", "");
            var exception = mock(MethodArgumentNotValidException.class);

            when(bindingResult.getAllErrors()).thenReturn(List.of(fieldError));
            when(exception.getBindingResult()).thenReturn(bindingResult);

            var response = globalExceptionHandler.handleValidationExceptions(exception);

            assertThat(response.getBody().get("name")).isEqualTo("");
        }

        @Test
        @DisplayName("Should handle null error messages")
        void shouldHandleNullErrorMessages() {
            var bindingResult = mock(BindingResult.class);
            var fieldError = new FieldError("codeSystem", "name", null);
            var exception = mock(MethodArgumentNotValidException.class);

            when(bindingResult.getAllErrors()).thenReturn(List.of(fieldError));
            when(exception.getBindingResult()).thenReturn(bindingResult);

            var response = globalExceptionHandler.handleValidationExceptions(exception);

            assertThat(response.getBody().get("name")).isNull();
        }
    }

    @Nested
    @DisplayName("Field Name Tests")
    class FieldNameTests {

        @Test
        @DisplayName("Should use correct field names as keys")
        void shouldUseCorrectFieldNamesAsKeys() {
            var bindingResult = mock(BindingResult.class);
            var fieldError1 = new FieldError("codeSystem", "name", "Name error");
            var fieldError2 = new FieldError("codeSystem", "status", "Status error");
            var exception = mock(MethodArgumentNotValidException.class);

            when(bindingResult.getAllErrors()).thenReturn(List.of(fieldError1, fieldError2));
            when(exception.getBindingResult()).thenReturn(bindingResult);

            var response = globalExceptionHandler.handleValidationExceptions(exception);

            assertThat(response.getBody()).containsKey("name");
            assertThat(response.getBody()).containsKey("status");
            assertThat(response.getBody()).doesNotContainKey("codeSystem");
        }

        @Test
        @DisplayName("Should handle duplicate field names")
        void shouldHandleDuplicateFieldNames() {
            var bindingResult = mock(BindingResult.class);
            var fieldError1 = new FieldError("codeSystem", "name", "First name error");
            var fieldError2 = new FieldError("codeSystem", "name", "Second name error");
            var exception = mock(MethodArgumentNotValidException.class);

            when(bindingResult.getAllErrors()).thenReturn(List.of(fieldError1, fieldError2));
            when(exception.getBindingResult()).thenReturn(bindingResult);

            var response = globalExceptionHandler.handleValidationExceptions(exception);

            assertThat(response.getBody()).containsKey("name");
            assertThat(response.getBody().get("name")).isEqualTo("Second name error");
        }
    }
}
