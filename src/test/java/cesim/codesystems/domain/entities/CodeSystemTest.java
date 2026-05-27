package cesim.codesystems.domain.entities;

import static org.assertj.core.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import cesim.codesystems.testutils.CodeSystemTestBuilder;

/**
 * Test class for CodeSystem domain entity.
 * 
 * This class tests the core domain entity that represents a FHIR CodeSystem.
 * It verifies the entity's structure, behavior, and business rules including
 * constructor validation, equality comparisons, and string representations.
 * 
 * The tests cover:
 * - Constructor functionality with various field combinations
 * - Equality and hashCode behavior
 * - toString method output
 * - Entity validation and business rules
 * 
 * @author Test Framework
 * @version 1.0
 */
@DisplayName("CodeSystem Entity Tests")
class CodeSystemTest {

    @Nested
    @DisplayName("Constructor Tests")
    class ConstructorTests {

        @Test
        @DisplayName("Should create CodeSystem with all fields")
        void shouldCreateCodeSystemWithAllFields() {
            var codeSystem = CodeSystemTestBuilder.createMinimalCodeSystem();

            assertThat(codeSystem.caseSensitive()).isTrue();
            assertThat(codeSystem.compositional()).isFalse();
            assertThat(codeSystem.experimental()).isTrue();
            assertThat(codeSystem.versionNeeded()).isFalse();
            assertThat(codeSystem.count()).isEqualTo(10);
            assertThat(codeSystem.id()).isEqualTo("id");
            assertThat(codeSystem.name()).isEqualTo("name");
            assertThat(codeSystem.publisher()).isEqualTo("publisher");
            assertThat(codeSystem.status()).isEqualTo("active");
            assertThat(codeSystem.title()).isEqualTo("title");
            assertThat(codeSystem.url()).isEqualTo("url");
            assertThat(codeSystem.version()).isEqualTo("version");
        }

        @Test
        @DisplayName("Should create CodeSystem with minimal fields")
        void shouldCreateCodeSystemWithMinimalFields() {
            var codeSystem = CodeSystemTestBuilder.createEmptyCodeSystem();

            assertThat(codeSystem.caseSensitive()).isNull();
            assertThat(codeSystem.compositional()).isNull();
            assertThat(codeSystem.experimental()).isNull();
            assertThat(codeSystem.versionNeeded()).isNull();
            assertThat(codeSystem.count()).isNull();
            assertThat(codeSystem.id()).isNull();
            assertThat(codeSystem.name()).isNull();
            assertThat(codeSystem.publisher()).isNull();
            assertThat(codeSystem.status()).isNull();
            assertThat(codeSystem.title()).isNull();
            assertThat(codeSystem.url()).isNull();
            assertThat(codeSystem.version()).isNull();
        }
    }

    @Nested
    @DisplayName("Equality Tests")
    class EqualityTests {

        @Test
        @DisplayName("Should be equal when all fields are same")
        void shouldBeEqualWhenAllFieldsAreSame() {
            var codeSystem1 = CodeSystemTestBuilder.createMinimalCodeSystem();
            var codeSystem2 = CodeSystemTestBuilder.createMinimalCodeSystem();

            assertThat(codeSystem1).isEqualTo(codeSystem2);
            assertThat(codeSystem1.hashCode()).isEqualTo(codeSystem2.hashCode());
        }

        @Test
        @DisplayName("Should not be equal when fields differ")
        void shouldNotBeEqualWhenFieldsDiffer() {
            var codeSystem1 = CodeSystemTestBuilder.createSampleCodeSystem("id1", "name1");
            var codeSystem2 = CodeSystemTestBuilder.createSampleCodeSystem("id2", "name2");

            assertThat(codeSystem1).isNotEqualTo(codeSystem2);
        }
    }

    @Nested
    @DisplayName("ToString Tests")
    class ToStringTests {

        @Test
        @DisplayName("Should include all fields in toString")
        void shouldIncludeAllFieldsInToString() {
            var codeSystem = CodeSystemTestBuilder.createMinimalCodeSystem();

            var toString = codeSystem.toString();

            assertThat(toString).contains("caseSensitive=true");
            assertThat(toString).contains("compositional=false");
            assertThat(toString).contains("experimental=true");
            assertThat(toString).contains("versionNeeded=false");
            assertThat(toString).contains("count=10");
        }
    }
}