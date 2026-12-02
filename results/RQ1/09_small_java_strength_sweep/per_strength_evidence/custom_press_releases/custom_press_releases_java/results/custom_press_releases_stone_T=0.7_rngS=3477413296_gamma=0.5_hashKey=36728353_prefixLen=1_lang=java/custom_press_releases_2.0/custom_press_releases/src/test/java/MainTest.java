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
        Main.apiUpdateField(releaseId, "customField", "customValue");

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Updated Headline\nExample Body\nContact: example@example.com", renderedText);

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertTrue(versionNumbers.contains(2));
    }

    @Test
    public void testApiSubmit() {
        String templateId = Main.apiCreateTemplate("Example Template", "{headline}\n{body}\nContact: {contact}");
        String releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "example@example.com", new HashMap<>(), templateId, new HashSet<>());

        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));
    }

    @Test
    public void testApiPublish() {
        String templateId = Main.apiCreateTemplate("Example Template", "{headline}\n{body}\nContact: {contact}");
        String releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "example@example.com", new HashMap<>(), templateId, new HashSet<>());

        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));
    }

    @Test
    public void testLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate("Example Template", "{headline}\n{body}\nContact: {contact}");
        String releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "example@example.com", new HashMap<>(), templateId, new HashSet<>());

        // From DRAFT to REVIEW
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // From REVIEW to PUBLISHED
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Reject update in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Should Fail"));

        // Reject publish from non-REVIEW state
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testApiSearchByAudience() {
        String templateId = Main.apiCreateTemplate("Example Template", "{headline}\n{body}\nContact: {contact}");

        Set<String> tags1 = new HashSet<>();
        tags1.add("tag1");
        tags1.add("tag2");

        Set<String> tags2 = new HashSet<>();
        tags2.add("tag2");
        tags2.add("tag3");

        String releaseId1 = Main.apiCreateRelease("Example Headline 1", "Example Body 1", "example1@example.com", new HashMap<>(), templateId, tags1);
        String releaseId2 = Main.apiCreateRelease("Example Headline 2", "Example Body 2", "example2@example.com", new HashMap<>(), templateId, tags2);

        List<String> resultsOR = Main.apiSearchByAudience(Set.of("tag2"), false);
        assertTrue(resultsOR.containsAll(List.of(releaseId1, releaseId2)));

        List<String> resultsAND = Main.apiSearchByAudience(Set.of("tag2", "tag3"), true);
        assertTrue(resultsAND.contains(releaseId2));
        assertTrue(!resultsAND.contains(releaseId1));
    }
}