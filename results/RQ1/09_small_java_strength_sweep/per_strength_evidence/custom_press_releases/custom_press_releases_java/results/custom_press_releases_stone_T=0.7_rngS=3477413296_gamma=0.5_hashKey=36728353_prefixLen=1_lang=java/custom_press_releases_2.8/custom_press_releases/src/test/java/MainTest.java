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
        String templateId = Main.apiCreateTemplate("Example Template", "This is the {{body}} of the release.");
        assertEquals("1", templateId);
    }

    @Test
    public void testApiCreateRelease() {
        String templateId = Main.apiCreateTemplate("Example Template", "This is the {{body}} of the release.");
        String releaseId = Main.apiCreateRelease("Release Headline", "Release Body Text", "Contact Information", new HashMap<>(), templateId, new HashSet<>());
        assertEquals("1", releaseId);
    }

    @Test
    public void testApiRenderPlainText() {
        String templateId = Main.apiCreateTemplate("Example Template", "This is the {{body}} of the release.");
        String releaseId = Main.apiCreateRelease("Release Headline", "Release Body Text", "Contact Information", new HashMap<>(), templateId, new HashSet<>());

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("This is the Release Body Text of the release.", renderedText);
    }

    @Test
    public void testApiUpdateField() {
        String templateId = Main.apiCreateTemplate("Example Template", "This is the {{body}} of the release.");
        String releaseId = Main.apiCreateRelease("Release Headline", "Release Body Text", "Contact Information", new HashMap<>(), templateId, new HashSet<>());

        Main.apiUpdateField(releaseId, "body", "Updated Body Text");
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("This is the Updated Body Text of the release.", renderedText);

        assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(releaseId);
            Main.apiUpdateField(releaseId, "body", "Another Update"); // Should throw since release is published
        });
    }

    @Test
    public void testLifecycleAndVersioning() {
        String templateId = Main.apiCreateTemplate("Example Template", "This is the {{body}} of the release.");
        String releaseId = Main.apiCreateRelease("Release Headline", "Release Body Text", "Contact Information", new HashMap<>(), templateId, new HashSet<>());

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(1, versionNumbers.size());

        Main.apiUpdateField(releaseId, "body", "Updated Body Text");
        versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());

        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);
        versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());

        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "body", "Another Update")); // Update should fail after publish
    }

    @Test
    public void testApiSearchByAudience() {
        String templateId = Main.apiCreateTemplate("Example Template", "This is the {{body}} of the release.");
        
        Set<String> tags1 = new HashSet<>();
        tags1.add("tagA");
        tags1.add("tagB");

        Set<String> tags2 = new HashSet<>();
        tags2.add("tagB");
        tags2.add("tagC");

        String releaseId1 = Main.apiCreateRelease("Release Headline 1", "Release Body Text 1", "Contact Information 1", new HashMap<>(), templateId, tags1);
        String releaseId2 = Main.apiCreateRelease("Release Headline 2", "Release Body Text 2", "Contact Information 2", new HashMap<>(), templateId, tags2);

        List<String> matchingReleaseIds = Main.apiSearchByAudience(tags2, false);
        assertTrue(matchingReleaseIds.contains(releaseId1));
        assertTrue(matchingReleaseIds.contains(releaseId2));

        matchingReleaseIds = Main.apiSearchByAudience(tags2, true);
        assertTrue(matchingReleaseIds.contains(releaseId2));
        assertFalse(matchingReleaseIds.contains(releaseId1));
    }

    @Test
    public void testInvalidTransitions() {
        String templateId = Main.apiCreateTemplate("Example Template", "This is the {{body}} of the release.");
        String releaseId = Main.apiCreateRelease("Release Headline", "Release Body Text", "Contact Information", new HashMap<>(), templateId, new HashSet<>());

        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId)); // Cannot publish from DRAFT

        Main.apiSubmit(releaseId);
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId)); // Cannot submit from REVIEW

        Main.apiPublish(releaseId);
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId)); // Already in PUBLISHED
    }
}