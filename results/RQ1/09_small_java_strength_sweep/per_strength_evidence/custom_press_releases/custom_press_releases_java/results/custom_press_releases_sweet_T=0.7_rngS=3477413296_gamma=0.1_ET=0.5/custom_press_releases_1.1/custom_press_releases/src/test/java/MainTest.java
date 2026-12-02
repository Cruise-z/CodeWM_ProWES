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
    private static final String TEMPLATE_TEXT = "Headline: {{headline}}, Body: {{body}}, Contact: {{contact}}, Custom: {{customField}}";
    private static final String HEADLINE = "Test Headline";
    private static final String BODY = "Test Body";
    private static final String CONTACT = "Test Contact";
    private static final String CUSTOM_FIELD_KEY = "customField";
    private static final String CUSTOM_FIELD_VALUE = "Custom Value";

    private String templateId;
    private String releaseId;

    @BeforeEach
    public void setUp() {
        Main.main(new String[0]);
        templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        Map<String, String> customFields = new HashMap<>();
        customFields.put(CUSTOM_FIELD_KEY, CUSTOM_FIELD_VALUE);
        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        tags.add("tag2");
        releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields, templateId, tags);
    }

    @Test
    public void testCreateTemplate() {
        assertNotNull(templateId);
        assertTrue(templateId.startsWith("T"));
    }

    @Test
    public void testCreateRelease() {
        assertNotNull(releaseId);
        assertTrue(releaseId.startsWith("R"));
    }

    @Test
    public void testRenderPlainText() {
        String expectedOutput = "Headline: Test Headline, Body: Test Body, Contact: Test Contact, Custom: Custom Value";
        String actualOutput = Main.apiRenderPlainText(releaseId);
        assertEquals(expectedOutput, actualOutput);
    }

    @Test
    public void testUpdateField() {
        String newHeadline = "Updated Headline";
        Main.apiUpdateField(releaseId, "headline", newHeadline);
        assertEquals(newHeadline, Main.apiRenderPlainText(releaseId));

        String newState = Main.apiGetState(releaseId);
        assertEquals(State.DRAFT.name(), newState);

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());
        assertEquals(1, versionNumbers.get(0).intValue());
        assertEquals(2, versionNumbers.get(1).intValue());
    }

    @Test
    public void testLifecycleTransitions() {
        Main.apiSubmit(releaseId);
        assertEquals(State.REVIEW.name(), Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals(State.PUBLISHED.name(), Main.apiGetState(releaseId));

        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Should Fail"));
    }

    @Test
    public void testSearchByAudience() {
        Set<String> searchTags = new HashSet<>();
        searchTags.add("tag1");

        List<String> matchingReleases = Main.apiSearchByAudience(searchTags, false);
        assertEquals(1, matchingReleases.size());

        matchingReleases = Main.apiSearchByAudience(searchTags, true);
        assertEquals(1, matchingReleases.size());

        searchTags.add("nonexistentTag");
        matchingReleases = Main.apiSearchByAudience(searchTags, true);
        assertEquals(0, matchingReleases.size());

        matchingReleases = Main.apiSearchByAudience(searchTags, false);
        assertEquals(1, matchingReleases.size());
    }
}