import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private static final String TEMPLATE_NAME = "Test Template";
    private static final String TEMPLATE_TEXT = "Hello ${headline}, here is ${body}. Contact us at ${contact} or via ${email}";
    private static final String HEADLINE = "Test Headline";
    private static final String BODY = "Test Body";
    private static final String CONTACT = "Test Contact";
    private static final String EMAIL = "test@example.com";
    private static final Set<String> TAGS = Set.of("test", "example");

    private String templateId;
    private String releaseId;

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
        templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        Map<String, String> customFields = Map.of("email", EMAIL);
        releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields, templateId, TAGS);
    }

    @AfterEach
    public void tearDown() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testDeterministicInitializationAndRendering() {
        Main.resetInMemoryStore();
        String templateId = Main.apiCreateTemplate("New Template", "Welcome ${greeting}");
        Map<String, String> customFields = Map.of("greeting", "everyone");
        String releaseId = Main.apiCreateRelease("Welcome", "Welcome message body", "Support", customFields, templateId, Set.of("welcome", "announcement"));

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Welcome everyone, here is Welcome message body. Contact us at Support or via everyone", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        List<Integer> versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versions.size()); // Initial + 2 updates
        assertTrue(versions.contains(1)); // initial snapshot
        assertTrue(versions.contains(2)); // first update
        assertTrue(versions.contains(3)); // second update

        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);

        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Should Fail"));
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        assertThrows(IllegalStateException.class, () -> Main.apiPublish("nonexistent"));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        String secondTemplateId = Main.apiCreateTemplate("Second Template", "Second Template Text");
        Map<String, String> secondCustomFields = Map.of("email", "second@exmaple.com");
        String secondReleaseId = Main.apiCreateRelease("Second Headline", "Second Body", "Second Contact", secondCustomFields, secondTemplateId, Set.of("test", "news"));

        List<String> searchResultsOr = Main.apiSearchByAudience(Set.of("test", "news"), false);
        assertTrue(searchResultsOr.contains(releaseId));
        assertTrue(searchResultsOr.contains(secondReleaseId));
        assertEquals(2, searchResultsOr.size());

        List<String> searchResultsAnd = Main.apiSearchByAudience(Set.of("test", "news"), true);
        assertFalse(searchResultsAnd.contains(releaseId));
        assertTrue(searchResultsAnd.contains(secondReleaseId));
        assertEquals(1, searchResultsAnd.size());
    }
}