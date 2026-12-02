import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.HashSet;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testCreateTemplateAndRelease() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${name}, ${headline}!\n${body}\nContact: ${contact}");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "John Doe");

        String releaseId = Main.apiCreateRelease(
                "Welcome to Our Service",
                "We are excited to announce our new service!",
                "support@example.com",
                customFields,
                templateId,
                new HashSet<>(Set.of("announcement", "service"))
        );
        assertNotNull(releaseId);

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello John Doe, Welcome to Our Service!\nWe are excited to announce our new service!\nContact: support@example.com", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        String templateId = Main.apiCreateTemplate("Test Template", "${headline}\n${body}\nContact: ${contact}");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();

        String releaseId = Main.apiCreateRelease(
                "Initial Headline",
                "Initial Body",
                "initial@contact.com",
                customFields,
                templateId,
                new HashSet<>(Set.of("initial"))
        );
        assertNotNull(releaseId);

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "updated@contact.com");

        // Submit
        Main.apiSubmit(releaseId);

        // Publish
        Main.apiPublish(releaseId);

        // Verify state
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Verify versioning
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versionNumbers.size()); // Initial + 2 updates
        assertTrue(versionNumbers.contains(1));
        assertTrue(versionNumbers.contains(2));
        assertTrue(versionNumbers.contains(3));
    }

    @Test
    public void testAudienceTagSearch() {
        String templateId = Main.apiCreateTemplate("Test Template", "${headline}\n${body}\nContact: ${contact}");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();

        String releaseId1 = Main.apiCreateRelease(
                "Headline 1",
                "Body 1",
                "contact1@example.com",
                customFields,
                templateId,
                new HashSet<>(Set.of("tag1", "tag2"))
        );
        assertNotNull(releaseId1);

        String releaseId2 = Main.apiCreateRelease(
                "Headline 2",
                "Body 2",
                "contact2@example.com",
                customFields,
                templateId,
                new HashSet<>(Set.of("tag2", "tag3"))
        );
        assertNotNull(releaseId2);

        String releaseId3 = Main.apiCreateRelease(
                "Headline 3",
                "Body 3",
                "contact3@example.com",
                customFields,
                templateId,
                new HashSet<>(Set.of("tag3", "tag4"))
        );
        assertNotNull(releaseId3);

        // Search with AND semantics
        List<String> andResults = Main.apiSearchByAudience(new HashSet<>(Set.of("tag2", "tag3")), true);
        assertEquals(1, andResults.size());
        assertTrue(andResults.contains(releaseId2));

        // Search with OR semantics
        List<String> orResults = Main.apiSearchByAudience(new HashSet<>(Set.of("tag1", "tag3")), false);
        assertEquals(3, orResults.size());
        assertTrue(orResults.contains(releaseId1));
        assertTrue(orResults.contains(releaseId2));
        assertTrue(orResults.contains(releaseId3));
    }
}