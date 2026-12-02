import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {
    @BeforeEach
    void setUp() {
        Main.resetInMemoryStore(); // Ensure a clean in-memory store for each test.
    }

    @Test
    void testInitializationAndRendering() {
        // Given a template and a corresponding release
        String templateId = Main.apiCreateTemplate("Example Template", "Hello {headline}, {body} - Contact us at {contact}");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("additionalInfo", "More details here.");
        
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "initial@contact.com",
                customFields, templateId, Set.of("tag1", "tag2"));

        // When we render the plain-text for the release
        String renderedText = Main.apiRenderPlainText(releaseId);

        // Then the expected text should be rendered correctly
        assertEquals("Hello Initial Headline, Initial Body - Contact us at initial@contact.com", renderedText);
    }

    @Test
    void testLifecycleAndVersioning() {
        // Given a template and a corresponding release
        String templateId = Main.apiCreateTemplate("Example Template", "Hello {headline}, {body} - Contact us at {contact}");
        Map<String, String> customFields = new HashMap<>();

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "initial@contact.com",
                customFields, templateId, Set.of("tag1", "tag2"));

        // When we update the fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        // Then the state of the release should remain in DRAFT and the versions list should have two entries
        assertEquals(Main.State.DRAFT.name(), Main.apiGetState(releaseId));
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(0, 1), versionNumbers);

        // When we try to publish directly without submission, it should throw an IllegalArgumentException
        assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(releaseId));

        // When we submit the release
        Main.apiSubmit(releaseId);

        // Then the state of the release should be REVIEW
        assertEquals(Main.State.REVIEW.name(), Main.apiGetState(releaseId));

        // When we try to update a field in REVIEW state, it should throw an IllegalArgumentException
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline"));

        // When we publish the release
        Main.apiPublish(releaseId);

        // Then the state of the release should be PUBLISHED
        assertEquals(Main.State.PUBLISHED.name(), Main.apiGetState(releaseId));

        // When we try to update a field in PUBLISHED state, it should throw an IllegalArgumentException
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline"));
    }

    @Test
    void testAudienceTagSearch() {
        // Given three different releases with varied tags
        String templateId1 = Main.apiCreateTemplate("Template 1", "Content for template 1");
        String templateId2 = Main.apiCreateTemplate("Template 2", "Content for template 2");
        String templateId3 = Main.apiCreateTemplate("Template 3", "Content for template 3");

        Map<String, String> customFields = new HashMap<>();

        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "contact1@com", customFields, templateId1, Set.of("tag1", "tag2"));
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "contact2@com", customFields, templateId2, Set.of("tag2", "tag3"));
        String releaseId3 = Main.apiCreateRelease("Headline 3", "Body 3", "contact3@com", customFields, templateId3, Set.of("tag1", "tag3", "tag4"));

        // When searching for tags with matchAll=false
        List<String> resultsOR = Main.apiSearchByAudience(Set.of("tag1", "tag3"), false);

        // Then the result should contain releaseId1, releaseId2, releaseId3 due to the OR condition
        assertEquals(Set.of(releaseId1, releaseId2, releaseId3), new HashSet<>(resultsOR));

        // When searching for tags with matchAll=true
        List<String> resultsAND = Main.apiSearchByAudience(Set.of("tag1", "tag3"), true);

        // Then the result should only contain releaseId3 due to the AND condition
        assertEquals(Set.of(releaseId3), new HashSet<>(resultsAND));

        // When searching for a unique tag not found in any release
        List<String> resultsNotFound = Main.apiSearchByAudience(Set.of("tag5"), false);

        // Then the result should be an empty list
        assertEquals(Set.of(), new HashSet<>(resultsNotFound));
    }
}