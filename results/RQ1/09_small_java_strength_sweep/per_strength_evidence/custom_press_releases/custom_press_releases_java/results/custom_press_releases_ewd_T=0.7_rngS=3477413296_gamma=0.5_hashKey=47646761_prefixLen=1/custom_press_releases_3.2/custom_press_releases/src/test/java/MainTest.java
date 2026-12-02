
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testDeterministicBootstrapAndRendering() {
        Main.main(new String[]{});
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n\n{body}\n\nContact us: {contact}\n\n{customField}");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "Special Value");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "contact@example.com", customFields, templateId, new HashSet<>());
        assertNotNull(releaseId);

        assertEquals("Test Headline\n\nTest Body\n\nContact us: contact@example.com\n\nSpecial Value", Main.apiRenderPlainText(releaseId));
    }

    @Test
    void testLifecycleAndVersioning() {
        Main.main(new String[]{});
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n\n{body}");
        assertNotNull(templateId);

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "contact@example.com", new HashMap<>(), templateId, new HashSet<>());
        assertNotNull(releaseId);

        assertEquals("Initial Headline", Main.apiRenderPlainText(releaseId));
        assertEquals(List.of(1), Main.apiGetVersionNumbers(releaseId));
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Updated Headline"));

        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Updated Headline"));
    }

    @Test
    void testAudienceTagSearchSemantics() {
        Main.main(new String[]{});
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n\n{body}");
        assertNotNull(templateId);

        Set<String> tagsRelease1 = new HashSet<>(Arrays.asList("TagA", "TagB"));
        String release1Id = Main.apiCreateRelease("Release1 Headline", "Release1 Body", "contact1@example.com", new HashMap<>(), templateId, tagsRelease1);
        assertNotNull(release1Id);

        Set<String> tagsRelease2 = new HashSet<>(Arrays.asList("TagA", "TagC"));
        String release2Id = Main.apiCreateRelease("Release2 Headline", "Release2 Body", "contact2@example.com", new HashMap<>(), templateId, tagsRelease2);
        assertNotNull(release2Id);

        assertEquals(List.of(release1Id, release2Id), Main.apiSearchByAudience(Collections.singleton("TagA"), false));
        assertEquals(List.of(release1Id), Main.apiSearchByAudience(tagsRelease1, true));
        assertEquals(List.of(release1Id, release2Id), Main.apiSearchByAudience(tagsRelease1, false));
        assertEquals(List.of(), Main.apiSearchByAudience(Collections.singleton("TagX"), true));
    }
}