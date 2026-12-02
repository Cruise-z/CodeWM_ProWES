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
        String templateId = Main.apiCreateTemplate("Default Template", "Hello ${HEADLINE}. ${BODY} Contact us at: ${CONTACT}.");

        // Validate template creation
        assertNotNull(templateId);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("CUSTOM_FIELD", "Some Value");

        String releaseId = Main.apiCreateRelease(
                "Sample Headline",
                "Sample Body Content",
                "sample.contact@example.com",
                customFields,
                templateId,
                new HashSet<>(Arrays.asList("audienceA"))
        );

        // Validate release creation
        assertNotNull(releaseId);

        // Render the release
        String plainText = Main.apiRenderPlainText(releaseId);

        // Validate the rendering
        assertEquals(
                "Hello Sample Headline. Sample Body Content Contact us at: sample.contact@example.com.",
                plainText
        );
    }

    @Test
    public void testLifecycle_TransitionsAndUpdates() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Default Template", "${HEADLINE} ${BODY}");

        // Validate template creation
        assertNotNull(templateId);

        // Create a release
        Map<String, String> customFields = new HashMap<>();

        String releaseId = Main.apiCreateRelease(
                "Initial Headline",
                "Initial Body Content",
                "initial.contact@example.com",
                customFields,
                templateId,
                new HashSet<>(Arrays.asList("audienceA"))
        );

        // Validate release creation
        assertNotNull(releaseId);

        // Verify initial state
        assertEquals(Main.apiGetState(releaseId), "DRAFT");

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body Content");
        Main.apiUpdateField(releaseId, "CUSTOM_FIELD", "Updated Value");

        // Verify version history
        List<Integer> versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(versions.size(), 3);

        // Transition to REVIEW
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        // Transition to PUBLISHED
        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        // Verify updates are rejected in PUBLISHED state
        assertThrows(
                IllegalStateException.class,
                () -> Main.apiUpdateField(releaseId, "headline", "Should fail")
        );
    }

    @Test
    public void testSearch_AudienceTags() {
        // Create two templates
        String templateIdA = Main.apiCreateTemplate("Template A", "${HEADLINE} - ${BODY}");
        String templateIdB = Main.apiCreateTemplate("Template B", "${HEADLINE} - ${BODY}");

        assertNotNull(templateIdA);
        assertNotNull(templateIdB);

        // Create releases with different tags
        Map<String, String> customFields = new HashMap<>();

        String releaseIdA1 = Main.apiCreateRelease(
                "Headline A1",
                "Body A1",
                "a1_contact@example.com",
                new HashMap<>(),
                templateIdA,
                new HashSet<>(Arrays.asList("audienceA"))
        );
        String releaseIdA2 = Main.apiCreateRelease(
                "Headline A2",
                "Body A2",
                "a2_contact@example.com",
                new HashMap<>(),
                templateIdA,
                new HashSet<>(Arrays.asList("audienceA", "audienceB"))
        );
        String releaseIdB = Main.apiCreateRelease(
                "Headline B1",
                "Body B1",
                "b1_contact@example.com",
                new HashMap<>(),
                templateIdB,
                new HashSet<>(Arrays.asList("audienceB"))
        );

        assertNotNull(releaseIdA1);
        assertNotNull(releaseIdA2);
        assertNotNull(releaseIdB);

        // Search for releases with tag "audienceA"
        List<String> searchOrResult = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("audienceA")), false);
        List<String> searchAndResult = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("audienceA")), true);
        List<String> searchMultipleOrResult = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("audienceA", "audienceB")), false);

        // Validate OR results
        assertTrue(searchOrResult.contains(releaseIdA1));
        assertTrue(searchOrResult.contains(releaseIdA2));
        assertFalse(searchOrResult.contains(releaseIdB));

        // Validate AND results
        assertFalse(searchAndResult.contains(releaseIdA1));
        assertTrue(searchAndResult.contains(releaseIdA2));
        assertFalse(searchAndResult.contains(releaseIdB));

        // Validate multiple OR results
        assertTrue(searchMultipleOrResult.contains(releaseIdA1));
        assertTrue(searchMultipleOrResult.contains(releaseIdA2));
        assertTrue(searchMultipleOrResult.contains(releaseIdB));
    }
}