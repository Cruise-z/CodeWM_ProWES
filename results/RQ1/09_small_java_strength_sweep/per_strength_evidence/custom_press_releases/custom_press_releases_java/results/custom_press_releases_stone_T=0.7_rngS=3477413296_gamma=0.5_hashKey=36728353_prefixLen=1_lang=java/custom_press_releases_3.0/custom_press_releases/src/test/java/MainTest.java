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
    public void testApiCreateTemplate() {
        String templateId = Main.apiCreateTemplate("Example Template", "{headline}\n{body}\nContact: {contact}");
        assertEquals("1", templateId);
    }

    @Test
    public void testApiCreateRelease() {
        String templateId = Main.apiCreateTemplate("Example Template", "{headline}\n{body}\nContact: {contact}");
        String releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "example@example.com",
                Map.of("customKey", "customValue"), templateId, Set.of("tag1", "tag2"));
        assertEquals("1", releaseId);
    }

    @Test
    public void testApiRenderPlainText() {
        String templateId = Main.apiCreateTemplate("Example Template", "{headline}\n{body}\nContact: {contact}");
        String releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "example@example.com",
                Map.of("customKey", "customValue"), templateId, Set.of("tag1", "tag2"));
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Example Headline\nExample Body\nContact: example@example.com", renderedText);
    }

    @Test
    public void testApiUpdateField() {
        String templateId = Main.apiCreateTemplate("Example Template", "{headline}\n{body}\nContact: {contact}");
        String releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "example@example.com",
                Map.of("customKey", "customValue"), templateId, Set.of("tag1", "tag2"));
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Updated Headline\nExample Body\nContact: example@example.com", renderedText);
    }

    @Test
    public void testApiSubmit() {
        String templateId = Main.apiCreateTemplate("Example Template", "{headline}\n{body}\nContact: {contact}");
        String releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "example@example.com",
                Map.of("customKey", "customValue"), templateId, Set.of("tag1", "tag2"));
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));
    }

    @Test
    public void testApiPublish() {
        String templateId = Main.apiCreateTemplate("Example Template", "{headline}\n{body}\nContact: {contact}");
        String releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "example@example.com",
                Map.of("customKey", "customValue"), templateId, Set.of("tag1", "tag2"));
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));
    }

    @Test
    public void testApiGetVersionNumbers() {
        String templateId = Main.apiCreateTemplate("Example Template", "{headline}\n{body}\nContact: {contact}");
        String releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "example@example.com",
                Map.of("customKey", "customValue"), templateId, Set.of("tag1", "tag2"));
        List<Integer> versions = Main.apiGetVersionNumbers(releaseId);
        assertTrue(versions.contains(1));
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        versions = Main.apiGetVersionNumbers(releaseId);
        assertTrue(versions.contains(2));
    }

    @Test
    public void testApiSearchByAudience() {
        String templateId = Main.apiCreateTemplate("Example Template", "{headline}\n{body}\nContact: {contact}");
        String releaseId1 = Main.apiCreateRelease("Example Headline 1", "Example Body 1", "example1@example.com",
                Map.of("customKey", "customValue"), templateId, Set.of("tag1", "tag2"));
        String releaseId2 = Main.apiCreateRelease("Example Headline 2", "Example Body 2", "example2@example.com",
                Map.of("customKey", "customValue"), templateId, Set.of("tag2", "tag3"));

        List<String> matchingReleaseIds = Main.apiSearchByAudience(Set.of("tag2"), false);
        assertTrue(matchingReleaseIds.contains(releaseId1));
        assertTrue(matchingReleaseIds.contains(releaseId2));

        matchingReleaseIds = Main.apiSearchByAudience(Set.of("tag2"), true);
        assertTrue(matchingReleaseIds.contains(releaseId1));
        assertTrue(matchingReleaseIds.contains(releaseId2));

        matchingReleaseIds = Main.apiSearchByAudience(Set.of("tag1", "tag3"), true);
        assertTrue(matchingReleaseIds.isEmpty());

        matchingReleaseIds = Main.apiSearchByAudience(Set.of("tag1", "tag3"), false);
        assertTrue(matchingReleaseIds.contains(releaseId1));
        assertTrue(matchingReleaseIds.contains(releaseId2));
    }

    @Test
    public void testInvalidTransitions() {
        String templateId = Main.apiCreateTemplate("Example Template", "{headline}\n{body}\nContact: {contact}");
        String releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "example@example.com",
                Map.of("customKey", "customValue"), templateId, Set.of("tag1", "tag2"));

        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
        Main.apiSubmit(releaseId);
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
    }

    @Test
    public void testUpdatePublishedRelease() {
        String templateId = Main.apiCreateTemplate("Example Template", "{headline}\n{body}\nContact: {contact}");
        String releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "example@example.com",
                Map.of("customKey", "customValue"), templateId, Set.of("tag1", "tag2"));
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);

        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "New Headline"));
    }

    @Test
    public void testUnknownPlaceholdersRemainUnchanged() {
        String templateId = Main.apiCreateTemplate("Example Template", "{headline}\n{body}\nContact: {contact}\n{unknownPlaceholder}");
        String releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "example@example.com",
                Map.of("customKey", "customValue"), templateId, Set.of("tag1", "tag2"));
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Example Headline\nExample Body\nContact: example@example.com\n{unknownPlaceholder}", renderedText);
    }

    @Test
    public void testValidationRules() {
        String templateId = Main.apiCreateTemplate("Example Template", "{headline}\n{body}\nContact: {contact}");

        assertThrows(IllegalArgumentException.class, () ->
                Main.apiCreateRelease("", "Valid Body", "Valid Contact", new HashMap<>(), templateId, new HashSet<>()));
        assertThrows(IllegalArgumentException.class, () ->
                Main.apiCreateRelease("Valid Headline", "", "Valid Contact", new HashMap<>(), templateId, new HashSet<>()));
        assertThrows(IllegalArgumentException.class, () ->
                Main.apiCreateRelease("Valid Headline", "Valid Body", "", new HashMap<>(), templateId, new HashSet<>()));
    }
}