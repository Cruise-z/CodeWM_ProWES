
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private static final String TEMPLATE_NAME = "Test Template";
    private static final String TEMPLATE_TEXT = "Hello, {{name}}! This is a {{type}} press release.";
    private static final String HEADLINE = "Important Announcement";
    private static final String BODY = "Details of the announcement.";
    private static final String CONTACT = "contact@example.com";
    private static final String FIELD_KEY = "type";
    private static final String NEW_VALUE = "special";

    private String templateId;
    private String releaseId;

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
        templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);

        Map<String, String> customFields = new HashMap<>();
        customFields.put(FIELD_KEY, "general");

        Set<String> tags = new HashSet<>();
        tags.add("announcements");
        tags.add("important");

        releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields, templateId, tags);
    }

    @Test
    public void testResetInMemoryStore() {
        Main.resetInMemoryStore();
        assertNull(Main.store.getTemplateById(templateId));
        assertNull(Main.store.getReleaseById(releaseId));
    }

    @Test
    public void testApiCreateTemplate() {
        assertNotNull(templateId);
        assertEquals(templateId, Main.store.getTemplateById(templateId).id);
    }

    @Test
    public void testApiCreateRelease() {
        assertNotNull(releaseId);
        Release release = Main.store.getReleaseById(releaseId);
        assertEquals(releaseId, release.id);
        assertEquals(templateId, release.templateId);
        assertEquals(HEADLINE, release.versions.get(0).headline);
        assertEquals(BODY, release.versions.get(0).body);
        assertEquals(CONTACT, release.versions.get(0).contact);
        assertEquals("general", release.custom.get(FIELD_KEY));
        assertTrue(release.tags.containsAll(Set.of("announcements", "important")));
    }

    @Test
    public void testApiRenderPlainText() {
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello, {{name}}! This is a general press release.", renderedText);
    }

    @Test
    public void testApiUpdateField() {
        Main.apiUpdateField(releaseId, FIELD_KEY, NEW_VALUE);
        Release release = Main.store.getReleaseById(releaseId);
        assertEquals(NEW_VALUE, release.custom.get(FIELD_KEY));
        assertEquals(2, release.versions.size()); // Original snapshot + new snapshot after update
    }

    @Test
    public void testApiSubmitAndPublish() {
        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW.toString(), Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.toString(), Main.apiGetState(releaseId));
    }

    @Test
    public void testApiGetVersionNumbers() {
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1), versionNumbers);

        Main.apiUpdateField(releaseId, FIELD_KEY, NEW_VALUE);
        versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2), versionNumbers);
    }

    @Test
    public void testApiSearchByAudience() {
        Set<String> searchTags = new HashSet<>();
        searchTags.add("announcements");

        List<String> matchingReleases = Main.apiSearchByAudience(searchTags, false);
        assertEquals(List.of(releaseId), matchingReleases);

        searchTags.add("important");
        matchingReleases = Main.apiSearchByAudience(searchTags, true);
        assertEquals(List.of(releaseId), matchingReleases);
    }

    @Test
    public void testInvalidStateTransitions() {
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
        Main.apiSubmit(releaseId);
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        Main.apiPublish(releaseId);
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, FIELD_KEY, NEW_VALUE));
    }
}