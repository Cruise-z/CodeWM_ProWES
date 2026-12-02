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
    public void testDeterministicInitializationAndRendering() {
        Main.resetInMemoryStore();
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${HEADLINE}. ${BODY}. Contact us at: ${CONTACT}.");
        Map<String, String> customFields = Map.of("CUSTOM_FIELD", "Custom Value");

        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "Test Body",
                "test@example.com",
                customFields,
                templateId,
                new HashSet<>(Arrays.asList("audienceA"))
        );

        String plainText = Main.apiRenderPlainText(releaseId);
        assertEquals(
                "Hello Test Headline. Test Body. Contact us at: test@example.com. Custom Value",
                plainText
        );
    }

    @Test
    public void testLifecycleAndVersioning() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${HEADLINE}. ${BODY}. Contact us at: ${CONTACT}.");
        Map<String, String> customFields = Map.of("CUSTOM_FIELD", "Initial Value");

        String releaseId = Main.apiCreateRelease(
                "Initial Headline",
                "Initial Body",
                "initial@example.com",
                customFields,
                templateId,
                new HashSet<>(Arrays.asList("audienceA"))
        );

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        List<Integer> versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3), versions);

        Main.apiUpdateField(releaseId, "CUSTOM_FIELD", "Updated Value");

        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);

        assertThrows(
                UnsupportedOperationException.class,
                () -> Main.apiPublish(releaseId)
        ); // Can't publish from published state
        assertThrows(
                UnsupportedOperationException.class,
                () -> Main.apiUpdateField(releaseId, "headline", "Should not update")
        ); // Can't update from published state
        Main.resetInMemoryStore();
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${HEADLINE}. ${BODY}. Contact us at: ${CONTACT}.");

        Map<String, String> fieldsA = Map.of();
        Map<String, String> fieldsB = Map.of();
        Map<String, String> fieldsC = Map.of();

        String relAId = Main.apiCreateRelease(
                "Headline A",
                "Body A",
                "a@example.com",
                fieldsA,
                templateId,
                new HashSet<>(Arrays.asList("tag1"))
        );
        String relBId = Main.apiCreateRelease(
                "Headline B",
                "Body B",
                "b@example.com",
                fieldsB,
                templateId,
                new HashSet<>(Arrays.asList("tag1", "tag2"))
        );
        String relCId = Main.apiCreateRelease(
                "Headline C",
                "Body C",
                "c@example.com",
                fieldsC,
                templateId,
                new HashSet<>(Arrays.asList("tag3", "tag4"))
        );
        
        List<String> searchOR = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("tag1", "tag4")), false);
        List<String> searchAND = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("tag1", "tag4")), true);
        
        assertEquals(List.of(relAId, relBId, relCId), new ArrayList<>(searchOR));  // OR matches all overlapping tags
        assertTrue(searchAND.isEmpty());  // No release has both tag1 and tag4
        Main.resetInMemoryStore();
    }
}