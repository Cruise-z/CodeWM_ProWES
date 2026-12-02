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
                new HashMap<>(), templateId, new HashSet<>(Set.of("tag1")));
        assertEquals("1", releaseId);
    }

    @Test
    public void testApiRenderPlainText() {
        String templateId = Main.apiCreateTemplate("Example Template", "{headline}\n{body}\nContact: {contact}");
        String releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "example@example.com",
                new HashMap<>(), templateId, new HashSet<>(Set.of("tag1")));
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Example Headline\nExample Body\nContact: example@example.com", renderedText);
    }

    @Test
    public void testApiUpdateField() {
        String templateId = Main.apiCreateTemplate("Example Template", "{headline}\n{body}\nContact: {contact}");
        String releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "example@example.com",
                new HashMap<>(), templateId, new HashSet<>(Set.of("tag1")));
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Updated Headline\nExample Body\nContact: example@example.com", renderedText);
    }

    @Test
    public void testApiSubmit() {
        String templateId = Main.apiCreateTemplate("Example Template", "{headline}\n{body}\nContact: {contact}");
        String releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "example@example.com",
                new HashMap<>(), templateId, new HashSet<>(Set.of("tag1")));
        Main.apiSubmit(releaseId);
        String state = Main.apiGetState(releaseId);
        assertEquals("REVIEW", state);
    }

    @Test
    public void testApiPublish() {
        String templateId = Main.apiCreateTemplate("Example Template", "{headline}\n{body}\nContact: {contact}");
        String releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "example@example.com",
                new HashMap<>(), templateId, new HashSet<>(Set.of("tag1")));
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);
        String state = Main.apiGetState(releaseId);
        assertEquals("PUBLISHED", state);
    }

    @Test
    public void testApiGetVersionNumbers() {
        String templateId = Main.apiCreateTemplate("Example Template", "{headline}\n{body}\nContact: {contact}");
        String releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "example@example.com",
                new HashMap<>(), templateId, new HashSet<>(Set.of("tag1")));
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertTrue(versionNumbers.contains(1));
        assertTrue(versionNumbers.contains(2));
    }

    @Test
    public void testApiSearchByAudience() {
        String templateId = Main.apiCreateTemplate("Example Template", "{headline}\n{body}\nContact: {contact}");
        String releaseId1 = Main.apiCreateRelease("Example Headline 1", "Example Body 1", "example1@example.com",
                new HashMap<>(), templateId, new HashSet<>(Set.of("tag1")));
        String releaseId2 = Main.apiCreateRelease("Example Headline 2", "Example Body 2", "example2@example.com",
                new HashMap<>(), templateId, new HashSet<>(Set.of("tag2")));
        String releaseId3 = Main.apiCreateRelease("Example Headline 3", "Example Body 3", "example3@example.com",
                new HashMap<>(), templateId, new HashSet<>(Set.of("tag1", "tag2")));

        List<String> matchingReleaseIdsAnd = Main.apiSearchByAudience(new HashSet<>(Set.of("tag1", "tag2")), true);
        assertEquals(1, matchingReleaseIdsAnd.size());
        assertTrue(matchingReleaseIdsAnd.contains(releaseId3));

        List<String> matchingReleaseIdsOr = Main.apiSearchByAudience(new HashSet<>(Set.of("tag1", "tag2")), false);
        assertEquals(3, matchingReleaseIdsOr.size());
        assertTrue(matchingReleaseIdsOr.contains(releaseId1));
        assertTrue(matchingReleaseIdsOr.contains(releaseId2));
        assertTrue(matchingReleaseIdsOr.contains(releaseId3));
    }

    @Test
    public void testInvalidTransitions() {
        String templateId = Main.apiCreateTemplate("Example Template", "{headline}\n{body}\nContact: {contact}");
        String releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "example@example.com",
                new HashMap<>(), templateId, new HashSet<>(Set.of("tag1")));

        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));

        Main.apiSubmit(releaseId);
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));

        Main.apiPublish(releaseId);
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "New Headline"));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testValidation() {
        String templateId = Main.apiCreateTemplate("Example Template", "{headline}\n{body}\nContact: {contact}");

        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease(null, "Example Body", "example@example.com",
                new HashMap<>(), templateId, new HashSet<>(Set.of("tag1"))));

        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease("Example Headline", null, "example@example.com",
                new HashMap<>(), templateId, new HashSet<>(Set.of("tag1"))));

        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease("Example Headline", "Example Body", null,
                new HashMap<>(), templateId, new HashSet<>(Set.of("tag1"))));
    }
}