import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {
    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testDeterministicInitializationAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact us: {contact}");

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("field1", "value1");

        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "Test Body",
                "test@example.com",
                customFields,
                templateId,
                Set.of("audience1", "audience2")
        );

        // Render plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Test Headline\nTest Body\nContact us: test@example.com", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact us: {contact}");

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("field1", "value1");

        String releaseId = Main.apiCreateRelease(
                "Initial Headline",
                "Initial Body",
                "initial@example.com",
                customFields,
                templateId,
                Set.of("audience1", "audience2")
        );

        // Verify initial state and version
        assertEquals(Main.apiGetState(releaseId), Main.State.DRAFT.toString());
        List<Integer> versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(versions.size(), 1);
        assertEquals(versions.get(0), 1);

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        // Verify new versions
        versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(versions.size(), 2);
        assertTrue(versions.contains(1));
        assertTrue(versions.contains(2));

        // Submit release
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), Main.State.REVIEW.toString());

        // Publish release
        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), Main.State.PUBLISHED.toString());

        // Attempt to update released version
        assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Failed Headline Update");
        });

        // Attempt to submit already reviewed version
        assertThrows(IllegalStateException.class, () -> {
            Main.apiSubmit(releaseId);
        });

        // Attempt to publish already published version
        assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(releaseId);
        });
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create multiple releases with different tags
        Map<String, String> customFields = new HashMap<>();

        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact us: {contact}");

        String releaseId1 = Main.apiCreateRelease(
                "Headline1",
                "Body1",
                "contact1@example.com",
                customFields,
                templateId,
                Set.of("tag1", "tag2")
        );

        String releaseId2 = Main.apiCreateRelease(
                "Headline2",
                "Body2",
                "contact2@example.com",
                customFields,
                templateId,
                Set.of("tag1", "tag3")
        );

        String releaseId3 = Main.apiCreateRelease(
                "Headline3",
                "Body3",
                "contact3@example.com",
                customFields,
                templateId,
                Set.of("tag2", "tag3")
        );

        // Search with AND semantics
        List<String> andResults = Main.apiSearchByAudience(Set.of("tag1", "tag3"), true);
        assertEquals(andResults.size(), 1);
        assertTrue(andResults.contains(releaseId2));

        // Search with OR semantics
        List<String> orResults = Main.apiSearchByAudience(Set.of("tag1", "tag3"), false);
        assertEquals(orResults.size(), 3);
        assertTrue(orResults.contains(releaseId1));
        assertTrue(orResults.contains(releaseId2));
        assertTrue(orResults.contains(releaseId3));
    }
}