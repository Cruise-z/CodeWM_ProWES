import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testCreateTemplateAndRenderPlainText() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}! This is ${body}. Contact us at ${contact}.");
        String releaseId = Main.apiCreateRelease(
                "Welcome",
                "Our new service launch",
                "support@example.com",
                new HashMap<>(),
                templateId,
                Set.of("announcement")
        );

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Welcome! This is Our new service launch. Contact us at support@example.com.", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        String templateId = Main.apiCreateTemplate("Test Template", "${headline} ${body}");
        String releaseId = Main.apiCreateRelease(
                "Initial Headline",
                "Initial Body",
                "contact@example.com",
                new HashMap<>(),
                templateId,
                Set.of("initial")
        );

        // Update fields and check versioning
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versionNumbers.size()); // Initial + 2 updates

        // Transition states
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Ensure further updates are not allowed in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline"));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        String templateId = Main.apiCreateTemplate("Test Template", "${headline} ${body}");

        String releaseId1 = Main.apiCreateRelease(
                "Headline 1",
                "Body 1",
                "contact1@example.com",
                new HashMap<>(),
                templateId,
                Set.of("tagA", "tagB")
        );

        String releaseId2 = Main.apiCreateRelease(
                "Headline 2",
                "Body 2",
                "contact2@example.com",
                new HashMap<>(),
                templateId,
                Set.of("tagB", "tagC")
        );

        String releaseId3 = Main.apiCreateRelease(
                "Headline 3",
                "Body 3",
                "contact3@example.com",
                new HashMap<>(),
                templateId,
                Set.of("tagA", "tagC")
        );

        // AND search (matchAll=true)
        List<String> andResult = Main.apiSearchByAudience(Set.of("tagA", "tagB"), true);
        assertEquals(1, andResult.size());
        assertEquals(releaseId1, andResult.get(0));

        // OR search (matchAll=false)
        List<String> orResult = Main.apiSearchByAudience(Set.of("tagB", "tagC"), false);
        assertEquals(3, orResult.size());
        assertTrue(orResult.containsAll(List.of(releaseId1, releaseId2, releaseId3)));
    }

    private void assertTrue(boolean condition) {
        if (!condition) {
            throw new AssertionError("Assertion failed");
        }
    }
}