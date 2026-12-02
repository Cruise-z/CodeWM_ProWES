import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testBootstrapAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Sample Template", "Hello ${name}, this is a ${description}.");

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        customFields.put("description", "test");
        Set<String> tags = new HashSet<>();
        tags.add("test");
        tags.add("sample");

        String releaseId = Main.apiCreateRelease(
                "Welcome to the sample release",
                "This is a sample release body.",
                "contact@example.com",
                customFields,
                templateId,
                tags
        );

        // Render plain-text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Alice, this is a test.", renderedText);

        // Verify placeholder substitution
        assertTrue(renderedText.contains("Alice"));
        assertTrue(renderedText.contains("test"));

        // Verify unknown placeholders remain unchanged
        String templateWithUnknownPlaceholder = "Hello ${unknown}, this is a ${description}.";
        String unknownTemplateId = Main.apiCreateTemplate("Unknown Placeholder Template", templateWithUnknownPlaceholder);
        String unknownReleaseId = Main.apiCreateRelease(
                "Welcome to the unknown placeholder release",
                "This is a sample release body.",
                "contact@example.com",
                customFields,
                unknownTemplateId,
                tags
        );

        String unknownRenderedText = Main.apiRenderPlainText(unknownReleaseId);
        assertEquals("Hello ${unknown}, this is a test.", unknownRenderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Sample Template", "Hello ${name}.");

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Bob");
        Set<String> tags = new HashSet<>();
        tags.add("lifecycle");

        String releaseId = Main.apiCreateRelease(
                "Initial Headline",
                "Initial Body",
                "contact@example.com",
                customFields,
                templateId,
                tags
        );

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        // Verify versioning
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versionNumbers.size()); // Initial snapshot + 2 updates

        // Submit and publish
        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW.name(), Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.name(), Main.apiGetState(releaseId));

        // Verify updates are rejected in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Another Headline");
        });
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create multiple releases with different tags
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Charlie");

        Set<String> tags1 = new HashSet<>();
        tags1.add("news");
        tags1.add("update");

        String releaseId1 = Main.apiCreateRelease(
                "News Release",
                "This is a news release.",
                "contact@example.com",
                customFields,
                Main.apiCreateTemplate("News Template", "Template Text"),
                tags1
        );

        Set<String> tags2 = new HashSet<>();
        tags2.add("news");

        String releaseId2 = Main.apiCreateRelease(
                "Another News Release",
                "This is another news release.",
                "contact@example.com",
                customFields,
                Main.apiCreateTemplate("Another News Template", "Template Text"),
                tags2
        );

        Set<String> tags3 = new HashSet<>();
        tags3.add("event");
        tags3.add("conference");

        String releaseId3 = Main.apiCreateRelease(
                "Conference Event Release",
                "This is a conference event release.",
                "contact@example.com",
                customFields,
                Main.apiCreateTemplate("Event Template", "Template Text"),
                tags3
        );

        // Search with AND semantics
        List<String> andResults = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("news", "update")), true);
        assertEquals(List.of(releaseId1), andResults);

        // Search with OR semantics
        List<String> orResults = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("news", "conference")), false);
        assertEquals(List.of(releaseId1, releaseId2, releaseId3), orResults);
    }
}