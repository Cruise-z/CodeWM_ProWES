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
    private static final String TEMPLATE_TEXT = "Hello, {name}! Contact us at {contact}.";
    private static final String HEADLINE = "Test Headline";
    private static final String BODY = "This is a test body.";
    private static final String CONTACT = "test@example.com";
    private static final String FIELD_KEY = "name";
    private static final String NEW_VALUE = "John Doe";

    private String templateId;
    private String releaseId;

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
        templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        Map<String, String> customFields = new HashMap<>();
        customFields.put(FIELD_KEY, "Jane Doe");
        Set<String> tags = new HashSet<>();
        tags.add("test");
        tags.add("example");
        releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields, templateId, tags);
    }

    @Test
    public void testRenderPlainText() {
        String expectedOutput = "Hello, Jane Doe! Contact us at test@example.com.";
        String actualOutput = Main.apiRenderPlainText(releaseId);
        assertEquals(expectedOutput, actualOutput);
    }

    @Test
    public void testUpdateField() {
        Main.apiUpdateField(releaseId, FIELD_KEY, NEW_VALUE);
        String expectedOutput = "Hello, John Doe! Contact us at test@example.com.";
        String actualOutput = Main.apiRenderPlainText(releaseId);
        assertEquals(expectedOutput, actualOutput);

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size()); // Initial snapshot + updated snapshot
    }

    @Test
    public void testLifecycleTransitions() {
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, FIELD_KEY, NEW_VALUE));
    }

    @Test
    public void testSearchByAudience() {
        Set<String> searchTags = new HashSet<>();
        searchTags.add("test");

        List<String> matchingReleases = Main.apiSearchByAudience(searchTags, false);
        assertEquals(1, matchingReleases.size());
        assertTrue(matchingReleases.contains(releaseId));

        matchingReleases = Main.apiSearchByAudience(searchTags, true);
        assertEquals(1, matchingReleases.size());
        assertTrue(matchingReleases.contains(releaseId));

        searchTags.add("nonexistent");
        matchingReleases = Main.apiSearchByAudience(searchTags, true);
        assertEquals(0, matchingReleases.size());

        matchingReleases = Main.apiSearchByAudience(searchTags, false);
        assertEquals(0, matchingReleases.size());
    }
}