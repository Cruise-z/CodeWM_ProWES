import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        // Reset the in-memory store before each test
        Main.resetInMemoryStore();
    }

    @Test
    public void testTemplateAndReleaseCreation() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}\nExtra: {extra}");
        assertNotNull(templateId);

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("extra", "Extra Info");
        Set<String> tags = new HashSet<>(Arrays.asList("news", "announcement"));
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Verify the release was created correctly
        assertEquals("DRAFT", Main.apiGetState(releaseId));
        assertEquals(Arrays.asList(1), Main.apiGetVersionNumbers(releaseId));
    }

    @Test
    public void testLifecycleTransitionsAndVersioning() {
        // Create a template and a release
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        assertNotNull(templateId);
        Set<String> tags = new HashSet<>(Arrays.asList("news"));
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "initial@example.com", new HashMap<>(), templateId, tags);
        assertNotNull(releaseId);

        // Update the release and verify a new version is created
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals(Arrays.asList(1, 2), Main.apiGetVersionNumbers(releaseId));

        // Submit and publish the release, verifying state changes
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Ensure further updates are rejected in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Update"));
    }

    @Test
    public void testRenderingAndUnknownPlaceholders() {
        // Create a template and a release
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}\nUnknown: {unknown}");
        assertNotNull(templateId);
        Set<String> tags = new HashSet<>(Arrays.asList("event"));
        String releaseId = Main.apiCreateRelease("Event Headline", "Event Body", "event@example.com", new HashMap<>(), templateId, tags);
        assertNotNull(releaseId);

        // Render the release and verify placeholder substitution
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Event Headline\nEvent Body\nContact: event@example.com\nUnknown: {unknown}", renderedText);
    }

    @Test
    public void testAudienceTagSearch() {
        // Create several releases with different tags
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        assertNotNull(templateId);

        Set<String> tags1 = new HashSet<>(Arrays.asList("news", "announcement"));
        String releaseId1 = Main.apiCreateRelease("News Headline", "News Body", "news@example.com", new HashMap<>(), templateId, tags1);
        assertNotNull(releaseId1);

        Set<String> tags2 = new HashSet<>(Arrays.asList("event", "news"));
        String releaseId2 = Main.apiCreateRelease("Event Headline", "Event Body", "event@example.com", new HashMap<>(), templateId, tags2);
        assertNotNull(releaseId2);

        Set<String> tags3 = new HashSet<>(Arrays.asList("event"));
        String releaseId3 = Main.apiCreateRelease("Other Event Headline", "Other Event Body", "other@example.com", new HashMap<>(), templateId, tags3);
        assertNotNull(releaseId3);

        // Perform an OR search (matchAll=false)
        List<String> matchingReleasesOr = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("news", "event")), false);
        assertEquals(3, matchingReleasesOr.size());
        assertTrue(matchingReleasesOr.contains(releaseId1));
        assertTrue(matchingReleasesOr.contains(releaseId2));
        assertTrue(matchingReleasesOr.contains(releaseId3));

        // Perform an AND search (matchAll=true)
        List<String> matchingReleasesAnd = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("news", "event")), true);
        assertEquals(1, matchingReleasesAnd.size());
        assertEquals(releaseId2, matchingReleasesAnd.get(0));
    }
}