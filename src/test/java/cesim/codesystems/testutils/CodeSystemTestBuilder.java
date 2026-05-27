package cesim.codesystems.testutils;

import cesim.codesystems.domain.entities.CodeSystem;

public class CodeSystemTestBuilder {

    public static CodeSystem createSampleCodeSystem() {
        return new CodeSystem(
                true, false, true, false, null, 10,
                null, null, null, null, null, null,
                null, null, null, null, null, null,
                null, null, null, null, null, "content",
                "copyright", "copyrightLabel", "description", "hierarchyMeaning",
                "test-id", "Test CodeSystem", "publisher", "purpose", "active",
                "supplements", "title", "url", "valueSet", "version", "versionAlgorithm"
        );
    }

    public static CodeSystem createSampleCodeSystem(String id) {
        return new CodeSystem(
                true, false, true, false, null, 10,
                null, null, null, null, null, null,
                null, null, null, null, null, null,
                null, null, null, null, null, "content",
                "copyright", "copyrightLabel", "description", "hierarchyMeaning",
                id, "Test CodeSystem " + id, "publisher", "purpose", "active",
                "supplements", "title", "url", "valueSet", "version", "versionAlgorithm"
        );
    }

    public static CodeSystem createSampleCodeSystem(String id, String name) {
        return new CodeSystem(
                true, false, true, false, null, 10,
                null, null, null, null, null, null,
                null, null, null, null, null, null,
                null, null, null, null, null, "content",
                "copyright", "copyrightLabel", "description", "hierarchyMeaning",
                id, name, "publisher", "purpose", "active",
                "supplements", "title", "url", "valueSet", "version", "versionAlgorithm"
        );
    }

    public static CodeSystem createEmptyCodeSystem() {
        return new CodeSystem(
                null, null, null, null, null, null,
                null, null, null, null, null, null,
                null, null, null, null, null, null,
                null, null, null, null, null, null,
                null, null, null, null, null, null,
                null, null, null, null, null, null,
                null, null, null
        );
    }

    public static CodeSystem createMinimalCodeSystem() {
        return new CodeSystem(
                true, false, true, false, null, 10,
                null, null, null, null, null, null,
                null, null, null, null, null, null,
                null, null, null, null, null, "content",
                "copyright", "copyrightLabel", "description", "hierarchyMeaning",
                "id", "name", "publisher", "purpose", "active",
                "supplements", "title", "url", "valueSet", "version", "versionAlgorithm"
        );
    }
}
