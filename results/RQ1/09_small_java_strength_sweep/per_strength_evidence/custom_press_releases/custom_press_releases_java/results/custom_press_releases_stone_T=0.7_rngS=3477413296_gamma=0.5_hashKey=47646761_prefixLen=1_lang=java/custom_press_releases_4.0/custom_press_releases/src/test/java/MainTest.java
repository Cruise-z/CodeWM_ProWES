import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testInitialization() {
        String templateId = Main.apiCreateTemplate("Template Name", "{headline} - {body} - {contact} - {unknown}");
        assertNotNull(templateId);

        String releaseId = Main.apiCreateRelease("Sample Headline", "Sample Body", "Sample Contact", Map.of(), templateId, new HashSet<>());
        assertNotNull(releaseId);

        assertEquals(0, Main.apiGetVersionNumbers(releaseId).size());
    }

    @Test
    public void testLifecycleTransitions() {
        String releaseId = Main.apiCreateRelease("h", "b", "c", Map.of(), "t", new HashSet<>());

        Executable illegalPublishFromDraft = () -> Main.apiPublish(releaseId);
        assertThrowsExactly(IllegalStateException.class, illegalPublishFromDraft, "Cannot publish from DRAFT state.");

        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        Executable illegalUpdateInPublished = () -> Main.apiUpdateField(releaseId, "headline", "New Headline");
        assertThrowsExactly(IllegalStateException.class, illegalUpdateInPublished, "Cannot update fields in a PUBLISHED state.");
    }

    @Test
    public void testVersionHistoryAndUpdates() {
        String releaseId = Main.apiCreateRelease("h", "b", "c", Map.of(), "t", new HashSet<>());
        assertEquals(List.of(1), Main.apiGetVersionNumbers(releaseId));

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals(List.of(1, 2), Main.apiGetVersionNumbers(releaseId));

        Main.apiUpdateField(releaseId, "contact", "Updated Contact");
        assertEquals(List.of(1, 2, 3), Main.apiGetVersionNumbers(releaseId));
    }

    @Test
    public void testRenderingWithPlaceholders() {
        String templateId = Main.apiCreateTemplate("Template Name", "{headline} - {body} - {contact} - {unknown}");
        String releaseId = Main.apiCreateRelease("Sample Headline", "Sample Body", "Sample Contact", Map.of(), templateId, new HashSet<>());

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Sample Headline - Sample Body - Sample Contact - {unknown}", renderedText);
    }

    @Test
    public void testSearchByAudience() {
        String r1 = Main.apiCreateRelease("h", "b1", "c", Map.of(), "t", Set.of("A", "B", "C"));
        String r2 = Main.apiCreateRelease("h", "b2", "c", Map.of(), "t", Set.of("A", "B", "D"));
        String r3 = Main.apiCreateRelease("h", "b3", "c", Map.of(), "t", Set.of("A", "E"));

        List<String> matchesAnyTag = Main.apiSearchByAudience(Collections.singleton("A"), false);
        assertEquals(List.of(r1, r2, r3), matchesAnyTag);

        List<String> matchesAllTags = Main.apiSearchByAudience(Set.of("A", "B"), true);
        assertEquals(List.of(r1, r2), matchesAllTags);
    }
}