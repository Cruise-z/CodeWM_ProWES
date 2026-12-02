import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {
    @Test
    void testBootstrapAndRendering() {
        Main.main(new String[]{});
        String templateId = Main.apiCreateTemplate("Test Template", "{{headline}} - {{body}} - Contact: {{contact}}");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", Map.of("extraField", "Extra Value"),
                templateId, Set.of("Tag1", "Tag2"));
        String result = Main.apiRenderPlainText(releaseId);
        assertEquals("Test Headline - Test Body - Contact: Test Contact", result);

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.toString(), Main.apiGetState(releaseId));
    }

    @Test
    void testLifecycleAndVersioning() {
        Main.main(new String[]{});
        String templateId = Main.apiCreateTemplate("Test Template", "{{headline}} - {{body}} - Contact: {{contact}}");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", Map.of(),
                templateId, Set.of("Tag1"));

        Main.apiUpdateField(releaseId, "body", "Updated Body");
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());

        Main.apiSubmit(releaseId);
        Exception submitException = assertThrows(IllegalArgumentException.class, () -> Main.apiSubmit(releaseId));
        assertNotNull(submitException.getMessage());

        Exception updateException = assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "contact", "Updated Contact"));
        assertNotNull(updateException.getMessage());

        Main.apiPublish(releaseId);
        Exception publishException = assertThrows(IllegalArgumentException.class, () -> Main.apiSubmit(releaseId));
        assertNotNull(publishException.getMessage());
    }

    @Test
    void testAudienceTagSearchSemantics() {
        Main.main(new String[]{});
        String templateId = Main.apiCreateTemplate("Test Template", "{{headline}} - {{body}} - Contact: {{contact}}");
        String releaseId1 = Main.apiCreateRelease("Test Headline", "Test Body 1", "Test Contact 1", Map.of(),
                templateId, Set.of("Tag1", "Tag2"));
        String releaseId2 = Main.apiCreateRelease("Test Headline", "Test Body 2", "Test Contact 2", Map.of(),
                templateId, Set.of("Tag2", "Tag3"));
        String releaseId3 = Main.apiCreateRelease("Test Headline", "Test Body 3", "Test Contact 3", Map.of(),
                templateId, Set.of("Tag4", "Tag5"));

        List<String> resultOr = Main.apiSearchByAudience(Set.of("Tag2"), false);
        assertEquals(2, resultOr.size());
        assertTrue(resultOr.contains(releaseId1));
        assertTrue(resultOr.contains(releaseId2));

        List<String> resultAnd = Main.apiSearchByAudience(Set.of("Tag2", "Tag3"), true);
        assertEquals(1, resultAnd.size());
        assertEquals(releaseId2, resultAnd.get(0));
    }

    @Test
    void testInvalidLifecycleTransitions() {
        Main.main(new String[]{});
        String templateId = Main.apiCreateTemplate("Test Template", "{{headline}} - {{body}} - Contact: {{contact}}");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", Map.of(),
                templateId, Set.of("Tag1"));

        Exception publishDirectException = assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(releaseId));
        assertNotNull(publishDirectException.getMessage());

        Main.apiSubmit(releaseId);
        Exception draftAfterPublishException = assertThrows(IllegalArgumentException.class, () -> Main.apiSubmit(releaseId));
        assertNotNull(draftAfterPublishException.getMessage());

        Main.apiPublish(releaseId);
        Exception submitAfterPublishException = assertThrows(IllegalArgumentException.class, () -> Main.apiSubmit(releaseId));
        assertNotNull(submitAfterPublishException.getMessage());

        Exception draftAfterFinalException = assertThrows(IllegalArgumentException.class, () -> Main.apiSubmit(releaseId));
        assertNotNull(draftAfterFinalException.getMessage());
    }

    @Test
    void testPlaceholderSubstitutionWithUnknownPlaceholders() {
        Main.main(new String[]{});
        String templateId = Main.apiCreateTemplate("Test Template", "{{knownPlaceholder}} - {{unknownPlaceholder}}");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", Map.of("knownPlaceholder", "KnownValue"),
                templateId, Set.of("Tag1"));

        String result = Main.apiRenderPlainText(releaseId);
        assertEquals("KnownValue - {{unknownPlaceholder}}", result);
    }

    @Test
    void testResetFunctionality() {
        Main.main(new String[]{});
        String templateId = Main.apiCreateTemplate("Test Template", "{{headline}} - {{body}} - Contact: {{contact}}");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", Map.of(),
                templateId, Set.of("Tag1"));

        Main.resetInMemoryStore();

        Exception templateNotFoundException = assertThrows(IllegalArgumentException.class, 
                () -> Main.apiCreateRelease("Another Headline", "Another Body", "Another Contact", Map.of(),
                "NON_EXISTENT_TEMPLATE_ID", Set.of("Tag2")));
        assertNotNull(templateNotFoundException.getMessage());

        Exception releaseNotFoundException = assertThrows(IllegalArgumentException.class, 
                () -> Main.apiRenderPlainText(releaseId));
        assertNotNull(releaseNotFoundException.getMessage());
    }

    @Test
    void testUpdateFieldsInPublishedState() {
        Main.main(new String[]{});
        String templateId = Main.apiCreateTemplate("Test Template", "{{headline}} - {{body}} - Contact: {{contact}}");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", Map.of(),
                templateId, Set.of("Tag1"));

        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);

        Exception updateAfterPublishException = assertThrows(IllegalArgumentException.class, 
                () -> Main.apiUpdateField(releaseId, "body", "Updated Body After Publishing"));
        assertNotNull(updateAfterPublishException.getMessage());

        Exception submitAgainException = assertThrows(IllegalArgumentException.class, 
                () -> Main.apiSubmit(releaseId));
        assertNotNull(submitAgainException.getMessage());

        Exception publishAgainException = assertThrows(IllegalArgumentException.class, 
                () -> Main.apiPublish(releaseId));
        assertNotNull(publishAgainException.getMessage());
    }
}