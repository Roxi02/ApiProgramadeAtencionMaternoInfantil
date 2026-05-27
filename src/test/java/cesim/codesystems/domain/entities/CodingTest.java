package cesim.codesystems.domain.entities;

import static org.assertj.core.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * Test class for Coding domain entity.
 * 
 * This class tests the domain entity that represents a FHIR Coding element.
 * It verifies the entity's structure, behavior, and business rules including
 * constructor validation, equality comparisons, and string representations.
 * 
 * The tests cover:
 * - Constructor functionality with various field combinations
 * - Equality and hashCode behavior
 * - toString method output
 * - Edge cases and validation scenarios
 * 
 * @author Test Framework
 * @version 1.0
 */
@DisplayName("Coding Entity Tests")
class CodingTest {

    @Nested
    @DisplayName("Constructor Tests")
    class ConstructorTests {

        @Test
        @DisplayName("Should create Coding with all fields")
        void shouldCreateCodingWithAllFields() {
            var coding = new Coding("system", "version", "code", "display", true);

            assertThat(coding.system()).isEqualTo("system");
            assertThat(coding.version()).isEqualTo("version");
            assertThat(coding.code()).isEqualTo("code");
            assertThat(coding.display()).isEqualTo("display");
            assertThat(coding.userSelected()).isTrue();
        }

        @Test
        @DisplayName("Should create Coding with minimal fields")
        void shouldCreateCodingWithMinimalFields() {
            var coding = new Coding(null, null, null, null, null);

            assertThat(coding.system()).isNull();
            assertThat(coding.version()).isNull();
            assertThat(coding.code()).isNull();
            assertThat(coding.display()).isNull();
            assertThat(coding.userSelected()).isNull();
        }

        @Test
        @DisplayName("Should create Coding with boolean false")
        void shouldCreateCodingWithBooleanFalse() {
            var coding = new Coding("system", "version", "code", "display", false);

            assertThat(coding.userSelected()).isFalse();
        }
    }

    @Nested
    @DisplayName("Equality Tests")
    class EqualityTests {

        @Test
        @DisplayName("Should be equal when all fields are same")
        void shouldBeEqualWhenAllFieldsAreSame() {
            var coding1 = new Coding("system", "version", "code", "display", true);
            var coding2 = new Coding("system", "version", "code", "display", true);

            assertThat(coding1).isEqualTo(coding2);
            assertThat(coding1.hashCode()).isEqualTo(coding2.hashCode());
        }

        @Test
        @DisplayName("Should not be equal when system differs")
        void shouldNotBeEqualWhenSystemDiffers() {
            var coding1 = new Coding("system1", "version", "code", "display", true);
            var coding2 = new Coding("system2", "version", "code", "display", true);

            assertThat(coding1).isNotEqualTo(coding2);
        }

        @Test
        @DisplayName("Should not be equal when version differs")
        void shouldNotBeEqualWhenVersionDiffers() {
            var coding1 = new Coding("system", "version1", "code", "display", true);
            var coding2 = new Coding("system", "version2", "code", "display", true);

            assertThat(coding1).isNotEqualTo(coding2);
        }

        @Test
        @DisplayName("Should not be equal when code differs")
        void shouldNotBeEqualWhenCodeDiffers() {
            var coding1 = new Coding("system", "version", "code1", "display", true);
            var coding2 = new Coding("system", "version", "code2", "display", true);

            assertThat(coding1).isNotEqualTo(coding2);
        }

        @Test
        @DisplayName("Should not be equal when display differs")
        void shouldNotBeEqualWhenDisplayDiffers() {
            var coding1 = new Coding("system", "version", "code", "display1", true);
            var coding2 = new Coding("system", "version", "code", "display2", true);

            assertThat(coding1).isNotEqualTo(coding2);
        }

        @Test
        @DisplayName("Should not be equal when userSelected differs")
        void shouldNotBeEqualWhenUserSelectedDiffers() {
            var coding1 = new Coding("system", "version", "code", "display", true);
            var coding2 = new Coding("system", "version", "code", "display", false);

            assertThat(coding1).isNotEqualTo(coding2);
        }
    }

    @Nested
    @DisplayName("ToString Tests")
    class ToStringTests {

        @Test
        @DisplayName("Should include all fields in toString")
        void shouldIncludeAllFieldsInToString() {
            var coding = new Coding("system", "version", "code", "display", true);

            var toString = coding.toString();

            assertThat(toString).contains("system=system");
            assertThat(toString).contains("version=version");
            assertThat(toString).contains("code=code");
            assertThat(toString).contains("display=display");
            assertThat(toString).contains("userSelected=true");
        }
    }

    @Nested
    @DisplayName("Edge Cases")
    class EdgeCases {

        @ParameterizedTest
        @ValueSource(strings = {"", " ", "  "})
        @DisplayName("Should handle empty and whitespace strings")
        void shouldHandleEmptyAndWhitespaceStrings(String value) {
            var coding = new Coding(value, value, value, value, true);

            assertThat(coding.system()).isEqualTo(value);
            assertThat(coding.version()).isEqualTo(value);
            assertThat(coding.code()).isEqualTo(value);
            assertThat(coding.display()).isEqualTo(value);
        }

        @Test
        @DisplayName("Should handle null boolean")
        void shouldHandleNullBoolean() {
            var coding = new Coding("system", "version", "code", "display", null);

            assertThat(coding.userSelected()).isNull();
        }
    }
}
