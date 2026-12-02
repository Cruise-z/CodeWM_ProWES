import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    private final String TEMPLATE_NAME = "Test Template";
    private final String TEMPLATE_TEXT = "Hello ${name}, this is a ${description} release.";
    private final String HEADLINE = "Test Headline";
    private final String BODY = "Test Body";
    private final String CONTACT = "Test Contact";
    private final Map<String, String> CUSTOM_FIELDS = new HashMap<>();
    private final String TEMPLATE_ID = "template-0";
    private final String RELEASE_ID = "release-0";
    private final Set<String> TAGS = new HashSet<>(List.of("tag1", "tag2"));

    @BeforeEach
    public void setUp() {
        CUSTOM_FIELDS.put("name", "John Doe");
        CUSTOM_FIELDS.put("description", "major");

        // Initialize the in-memory store
        Main.resetInMemoryStore();
        Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
    }

    @Test
    public void testBootstrapAndRendering() {
        String releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, CUSTOM_FIELDS, TEMPLATE_ID, TAGS);
        String renderedText = Main.apiRenderPlainText(releaseId);

        assertEquals("Hello John Doe, this is a major release.", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        String releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, CUSTOM_FIELDS, TEMPLATE_ID, TAGS);

        // Initial state is DRAFT
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Update fields and check versioning
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2), versionNumbers);

        // Submit the release
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Try to update in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "body", "Updated Body"));
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "Contact 1", new HashMap<>(), TEMPLATE_ID, new HashSet<>(List.of("tag1")));
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "Contact 2", new HashMap<>(), TEMPLATE_ID, new HashSet<>(List.of("tag2")));
        String releaseId3 = Main.apiCreateRelease("Headline 3", "Body 3", "Contact 3", new HashMap<>(), TEMPLATE_ID, new HashSet<>(List.of("tag1", "tag2")));

        // OR search (matchAll=false)
        List<String> orSearchResults = Main.apiSearchByAudience(new HashSet<>(List.of("tag1")), false);
        assertEquals(List.of(releaseId1, releaseId3), orSearchResults);

        // AND search (matchAll=true)
        List<String> andSearchResults = Main.apiSearchByAudience(new HashSet<>(List.of("tag1", "tag2")), true);
        assertEquals(List.of(releaseId3), andSearchResults);
    }
}