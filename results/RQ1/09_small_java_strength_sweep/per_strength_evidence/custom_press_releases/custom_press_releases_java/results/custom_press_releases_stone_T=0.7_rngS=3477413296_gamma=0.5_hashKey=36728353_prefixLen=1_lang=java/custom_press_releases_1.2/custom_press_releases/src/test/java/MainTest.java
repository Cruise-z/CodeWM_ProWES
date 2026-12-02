import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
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
    public void testTemplateCreation() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        assertEquals("TEMPLATE-1", templateId);
    }

    @Test
    public void testReleaseCreation() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", Map.of(), templateId, Set.of("tag1", "tag2"));
        assertEquals("RELEASE-1", releaseId);
    }

    @Test
    public void testFieldUpdateAndVersioning() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "Initial Contact", Map.of(), templateId, Set.of("tag1", "tag2"));

        // Update headline
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());

        // Update body
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versionNumbers.size());

        // Update contact
        Main.apiUpdateField(releaseId, "contact", "Updated Contact");
        versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(4, versionNumbers.size());

        // Update custom field
        Main.apiUpdateField(releaseId, "customField", "Custom Value");
        versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(5, versionNumbers.size());
    }

    @Test
    public void testLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", Map.of(), templateId, Set.of("tag1", "tag2"));

        // Submit from DRAFT to REVIEW
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish from REVIEW to PUBLISHED
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Attempt to update in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "New Headline"));

        // Attempt to submit from PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));

        // Attempt to publish from DRAFT state
        String anotherReleaseId = Main.apiCreateRelease("Another Headline", "Another Body", "Another Contact", Map.of(), templateId, Set.of("tag3"));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(anotherReleaseId));
    }

    @Test
    public void testRendering() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}\nCustom: {customField}");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", Map.of("customField", "Custom Value"), templateId, Set.of("tag1", "tag2"));

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Test Headline\nTest Body\nContact: Test Contact\nCustom: Custom Value", renderedText);
    }

    @Test
    public void testTagSearch() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");

        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "Contact 1", Map.of(), templateId, Set.of("tag1", "tag2"));
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "Contact 2", Map.of(), templateId, Set.of("tag2", "tag3"));
        String releaseId3 = Main.apiCreateRelease("Headline 3", "Body 3", "Contact 3", Map.of(), templateId, Set.of("tag3", "tag4"));

        // OR search
        List<String> searchResultsOr = Main.apiSearchByAudience(new HashSet<>(Set.of("tag2", "tag4")), false);
        assertTrue(searchResultsOr.contains(releaseId1));
        assertTrue(searchResultsOr.contains(releaseId2));
        assertTrue(searchResultsOr.contains(releaseId3));
        assertEquals(3, searchResultsOr.size());

        // AND search
        List<String> searchResultsAnd = Main.apiSearchByAudience(new HashSet<>(Set.of("tag2", "tag3")), true);
        assertTrue(searchResultsAnd.contains(releaseId2));
        assertEquals(1, searchResultsAnd.size());
    }

    @Test
    public void testValidation() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");

        // Valid release creation
        assertDoesNotThrow(() -> Main.apiCreateRelease("Valid Headline", "Valid Body", "Valid Contact", Map.of(), templateId, Set.of("tag1")));

        // Invalid headline
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease("", "Valid Body", "Valid Contact", Map.of(), templateId, Set.of("tag1")));

        // Invalid body
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease("Valid Headline", "", "Valid Contact", Map.of(), templateId, Set.of("tag1")));

        // Invalid contact
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease("Valid Headline", "Valid Body", "", Map.of(), templateId, Set.of("tag1")));
    }
}