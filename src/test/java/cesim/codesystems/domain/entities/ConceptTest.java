package cesim.codesystems.domain.entities;

import static org.assertj.core.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * Test class for Concept domain entity.
 * 
 * This class tests the domain entity that represents a FHIR Concept element
 * within a CodeSystem. It verifies the entity's structure, behavior, and
 * business rules including constructor validation, equality comparisons,
 * and string representations.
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
@DisplayName("Concept Entity Tests")
class ConceptTest {

    @Nested
    @DisplayName("Constructor Tests")
    class ConstructorTests {

        @Test
        @DisplayName("Should create Concept with all fields")
        void shouldCreateConceptWithAllFields() {
            var designation = new Designation("language", null, List.of(), "value");
            var concept = new Concept("code", "display", "definition", List.of(designation));

            assertThat(concept.code()).isEqualTo("code");
            assertThat(concept.display()).isEqualTo("display");
            assertThat(concept.definition()).isEqualTo("definition");
            assertThat(concept.designation()).hasSize(1);
            assertThat(concept.designation().get(0)).isEqualTo(designation);
        }

        @Test
        @DisplayName("Should create Concept with minimal fields")
        void shouldCreateConceptWithMinimalFields() {
            var concept = new Concept(null, null, null, null);

            assertThat(concept.code()).isNull();
            assertThat(concept.display()).isNull();
            assertThat(concept.definition()).isNull();
            assertThat(concept.designation()).isNull();
        }

        @Test
        @DisplayName("Should create Concept with empty designation list")
        void shouldCreateConceptWithEmptyDesignationList() {
            var concept = new Concept("code", "display", "definition", List.of());

            assertThat(concept.code()).isEqualTo("code");
            assertThat(concept.display()).isEqualTo("display");
            assertThat(concept.definition()).isEqualTo("definition");
            assertThat(concept.designation()).isEmpty();
        }
    }

    @Nested
    @DisplayName("Equality Tests")
    class EqualityTests {

        @Test
        @DisplayName("Should be equal when all fields are same")
        void shouldBeEqualWhenAllFieldsAreSame() {
            var designation = new Designation("language", null, List.of(), "value");
            var concept1 = new Concept("code", "display", "definition", List.of(designation));
            var concept2 = new Concept("code", "display", "definition", List.of(designation));

            assertThat(concept1).isEqualTo(concept2);
            assertThat(concept1.hashCode()).isEqualTo(concept2.hashCode());
        }

        @Test
        @DisplayName("Should not be equal when code differs")
        void shouldNotBeEqualWhenCodeDiffers() {
            var designation = new Designation("language", null, List.of(), "value");
            var concept1 = new Concept("code1", "display", "definition", List.of(designation));
            var concept2 = new Concept("code2", "display", "definition", List.of(designation));

            assertThat(concept1).isNotEqualTo(concept2);
        }

        @Test
        @DisplayName("Should not be equal when display differs")
        void shouldNotBeEqualWhenDisplayDiffers() {
            var designation = new Designation("language", null, List.of(), "value");
            var concept1 = new Concept("code", "display1", "definition", List.of(designation));
            var concept2 = new Concept("code", "display2", "definition", List.of(designation));

            assertThat(concept1).isNotEqualTo(concept2);
        }

        @Test
        @DisplayName("Should not be equal when definition differs")
        void shouldNotBeEqualWhenDefinitionDiffers() {
            var designation = new Designation("language", null, List.of(), "value");
            var concept1 = new Concept("code", "display", "definition1", List.of(designation));
            var concept2 = new Concept("code", "display", "definition2", List.of(designation));

            assertThat(concept1).isNotEqualTo(concept2);
        }

        @Test
        @DisplayName("Should not be equal when designation differs")
        void shouldNotBeEqualWhenDesignationDiffers() {
            var designation1 = new Designation("language1", null, List.of(), "value");
            var designation2 = new Designation("language2", null, List.of(), "value");
            var concept1 = new Concept("code", "display", "definition", List.of(designation1));
            var concept2 = new Concept("code", "display", "definition", List.of(designation2));

            assertThat(concept1).isNotEqualTo(concept2);
        }
    }

    @Nested
    @DisplayName("ToString Tests")
    class ToStringTests {

        @Test
        @DisplayName("Should include all fields in toString")
        void shouldIncludeAllFieldsInToString() {
            var designation = new Designation("language", null, List.of(), "value");
            var concept = new Concept("code", "display", "definition", List.of(designation));

            var toString = concept.toString();

            assertThat(toString).contains("code=code");
            assertThat(toString).contains("display=display");
            assertThat(toString).contains("definition=definition");
            assertThat(toString).contains("designation=");
        }
    }

    @Nested
    @DisplayName("Edge Cases")
    class EdgeCases {

        @ParameterizedTest
        @ValueSource(strings = {"", " ", "  "})
        @DisplayName("Should handle empty and whitespace strings")
        void shouldHandleEmptyAndWhitespaceStrings(String value) {
            var concept = new Concept(value, value, value, List.of());

            assertThat(concept.code()).isEqualTo(value);
            assertThat(concept.display()).isEqualTo(value);
            assertThat(concept.definition()).isEqualTo(value);
        }

        @Test
        @DisplayName("Should handle null designation list")
        void shouldHandleNullDesignationList() {
            var concept = new Concept("code", "display", "definition", null);

            assertThat(concept.designation()).isNull();
        }
    }
}
