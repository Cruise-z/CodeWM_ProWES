import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @AfterEach
    public void tearDown() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testBasicFlow_CreateAndRender() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Default Template", "Hello ${headline}, ${body}. Contact us: ${contact}.");

        // Define a custom field and release fields
        Map<String, String> customFields = new HashMap<>();
        customFields.put("greeting", "Hi");

        // Create a release
        String headline = "Welcome";
        String body = "We are thrilled.";
        String contact = "info@example.com";
        Set<String> tags = new HashSet<>(Arrays.asList("news", "launch"));

        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Render the release
        String expectedText = "Hello Welcome, We are thrilled. Contact us: info@example.com.";
        String actualText = Main.apiRenderPlainText(releaseId);

        assertEquals(expectedText, actualText);
    }

    @Test
    public void testLifecycle_TransitionsAndUpdates() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Default Template", "${headline}");

        // Define a custom field and release fields
        Map<String, String> customFields = new HashMap<>();

        // Create a release
        String headline = "Initial Headline";
        String body = "Initial body";
        String contact = "initial@example.com";
        Set<String> tags = new HashSet<>(Arrays.asList("news", "launch"));

        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Verify initial state
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated body");
        Main.apiUpdateField(releaseId, "contact", "updated@example.com");

        // Verify version numbers after updates
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versionNumbers.size());
        assertTrue(versionNumbers.contains(1));  // initial snapshot
        assertTrue(versionNumbers.contains(2));  // first update
        assertTrue(versionNumbers.contains(3));  // second update

        // Transition to REVIEW
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Transition to PUBLISHED
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Verify updates are rejected in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Should not update");
        });

        // Verify invalid transitions throw exceptions
        assertThrows(IllegalStateException.class, () -> {
            Main.updateState(releaseId, State.REVIEW);
        });

        assertThrows(IllegalStateException.class, () -> {
            Main.updateState(releaseId, State.DRAFT);
        });
    }

    @Test
    public void testAudienceSearch_OrAndSemantic() {
        // Create multiple templates
        String templateId = Main.apiCreateTemplate("Default Template", "");

        // Define a custom field and release fields
        Map<String, String> customFields = new HashMap<>();

        // Create releases with different tags
        String headline = "First Press";
        String body = "First body";
        String contact = "first@example.com";
        Set<String> tags = new HashSet<>(Arrays.asList("news", "launch"));
        String rel1 = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        headline = "Second Press";
        body = "Second body";
        contact = "second@example.com";
        tags = new HashSet<>(Arrays.asList("news", "finance"));
        String rel2 = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        headline = "Third Press";
        body = "Third body";
        contact = "third@example.com";
        tags = new HashSet<>(Arrays.asList("sports"));
        String rel3 = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Search with AND semantics
        List<String> andSearch = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("news", "launch")), true);
        assertEquals(1, andSearch.size());
        assertTrue(andSearch.contains(rel1));

        // Search with OR semantics
        List<String> orSearch = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("news", "finance", "technology")), false);
        assertEquals(2, orSearch.size());
        assertTrue(orSearch.contains(rel1));
        assertTrue(orSearch.contains(rel2));
    }
}