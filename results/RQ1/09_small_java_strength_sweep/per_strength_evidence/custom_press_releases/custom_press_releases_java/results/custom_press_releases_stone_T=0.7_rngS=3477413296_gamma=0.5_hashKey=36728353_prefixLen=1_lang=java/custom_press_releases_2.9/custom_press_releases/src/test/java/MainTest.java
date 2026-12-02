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
        String releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "example@example.com", new HashMap<>(), templateId, new HashSet<>());

        assertEquals("1", releaseId);
    }

    @Test
    public void testApiRenderPlainText() {
        String templateId = Main.apiCreateTemplate("Example Template", "{headline}\n{body}\nContact: {contact}");
        String releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "example@example.com", new HashMap<>(), templateId, new HashSet<>());

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Example Headline\nExample Body\nContact: example@example.com", renderedText);
    }

    @Test
    public void testApiUpdateField() {
        String templateId = Main.apiCreateTemplate("Example Template", "{headline}\n{body}\nContact: {contact}");
        String releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "example@example.com", new HashMap<>(), templateId, new HashSet<>());

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "updated@example.com");

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Updated Headline\nUpdated Body\nContact: updated@example.com", renderedText);

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertTrue(versionNumbers.contains(2));
        assertTrue(versionNumbers.contains(3));
    }

    @Test
    public void testApiSubmit() {
        String templateId = Main.apiCreateTemplate("Example Template", "{headline}\n{body}\nContact: {contact}");
        String releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "example@example.com", new HashMap<>(), templateId, new HashSet<>());

        Main.apiSubmit(releaseId);
        String state = Main.apiGetState(releaseId);
        assertEquals("REVIEW", state);

        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
    }

    @Test
    public void testApiPublish() {
        String templateId = Main.apiCreateTemplate("Example Template", "{headline}\n{body}\nContact: {contact}");
        String releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "example@example.com", new HashMap<>(), templateId, new HashSet<>());

        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);
        String state = Main.apiGetState(releaseId);
        assertEquals("PUBLISHED", state);

        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testApiSearchByAudience() {
        String templateId = Main.apiCreateTemplate("Example Template", "{headline}\n{body}\nContact: {contact}");
        Set<String> tags1 = new HashSet<>();
        tags1.add("tagA");
        tags1.add("tagB");

        Set<String> tags2 = new HashSet<>();
        tags2.add("tagB");
        tags2.add("tagC");

        String releaseId1 = Main.apiCreateRelease("Example Headline 1", "Example Body 1", "example1@example.com", new HashMap<>(), templateId, tags1);
        String releaseId2 = Main.apiCreateRelease("Example Headline 2", "Example Body 2", "example2@example.com", new HashMap<>(), templateId, tags2);

        List<String> matchingReleaseIdsAnd = Main.apiSearchByAudience(tags1, true);
        assertTrue(matchingReleaseIdsAnd.contains(releaseId1));
        assertEquals(1, matchingReleaseIdsAnd.size());

        List<String> matchingReleaseIdsOr = Main.apiSearchByAudience(tags2, false);
        assertTrue(matchingReleaseIdsOr.contains(releaseId1));
        assertTrue(matchingReleaseIdsOr.contains(releaseId2));
        assertEquals(2, matchingReleaseIdsOr.size());
    }

    @Test
    public void testValidation() {
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease(null, "Valid Body", "Valid Contact", new HashMap<>(), "1", new HashSet<>()));
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease("Valid Headline", null, "Valid Contact", new HashMap<>(), "1", new HashSet<>()));
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease("Valid Headline", "Valid Body", null, new HashMap<>(), "1", new HashSet<>()));
    }

    @Test
    public void testLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate("Example Template", "{headline}\n{body}\nContact: {contact}");
        String releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "example@example.com", new HashMap<>(), templateId, new HashSet<>());

        Main.apiSubmit(releaseId);
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Updated Headline"));

        Main.apiPublish(releaseId);
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }
}