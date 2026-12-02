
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

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals("Updated Headline", Main.apiRenderPlainText(releaseId));
        assertEquals(List.of(1, 2), Main.apiGetVersionNumbers(releaseId));
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Should Not Change"));
        assertEquals("Updated Headline", Main.apiRenderPlainText(releaseId));
        assertEquals(List.of(1, 2), Main.apiGetVersionNumbers(releaseId));
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));
    }

    @Test
    void testAudienceTagSearch() {
        Main.main(new String[]{});
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}");
        assertNotNull(templateId);

        Set<String> tags1 = new HashSet<>(Arrays.asList("tagA", "tagB"));
        Set<String> tags2 = new HashSet<>(Arrays.asList("tagA", "tagC"));

        String releaseId1 = Main.apiCreateRelease("Release 1", "", "contact1@example.com", new HashMap<>(), templateId, tags1);
        assertNotNull(releaseId1);
        String releaseId2 = Main.apiCreateRelease("Release 2", "", "contact2@example.com", new HashMap<>(), templateId, tags2);
        assertNotNull(releaseId2);
        String releaseId3 = Main.apiCreateRelease("Release 3", "", "contact3@example.com", new HashMap<>(), templateId, new HashSet<>());
        assertNotNull(releaseId3);

        assertEquals(Arrays.asList(releaseId1, releaseId2), Main.apiSearchByAudience(Collections.singleton("tagA"), false));
        assertEquals(Arrays.asList(), Main.apiSearchByAudience(Collections.singleton("tagA"), true));

        assertEquals(Arrays.asList(), Main.apiSearchByAudience(Collections.singleton("nonExistent"), true));
        assertEquals(Arrays.asList(), Main.apiSearchByAudience(Collections.singleton("nonExistent"), false));

        assertEquals(Arrays.asList(releaseId1), Main.apiSearchByAudience(tags1, true));

        assertEquals(Arrays.asList(releaseId1, releaseId2), Main.apiSearchByAudience(tags2, false));
        assertEquals(Arrays.asList(), Main.apiSearchByAudience(tags2, true));

        assertEquals(Arrays.asList(), Main.apiSearchByAudience(Collections.emptySet(), true));
        assertEquals(Arrays.asList(releaseId1, releaseId2, releaseId3), Main.apiSearchByAudience(Collections.emptySet(), false));
    }
}