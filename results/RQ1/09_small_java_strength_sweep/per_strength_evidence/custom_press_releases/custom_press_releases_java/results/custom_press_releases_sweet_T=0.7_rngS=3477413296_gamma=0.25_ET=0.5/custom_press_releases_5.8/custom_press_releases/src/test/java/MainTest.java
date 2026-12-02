import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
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
    public void testApiCreateTemplateAndRelease() {
        String templateId = Main.apiCreateTemplate("Template Name", "Headline: {{headline}}\nBody: {{body}}\nContact: {{contact}}");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "Initial Contact", new HashMap<>(), templateId, Set.of("tech", "news"));

        assertEquals(Main.Release.State.DRAFT.toString(), Main.apiGetState(releaseId));
    }

    @Test
    public void testApiUpdateField() {
        String templateId = Main.apiCreateTemplate("Template Name", "Headline: {{headline}}\nBody: {{body}}\nContact: {{contact}}");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "Initial Contact", new HashMap<>(), templateId, Set.of("tech", "news"));

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "Updated Contact");

        String renderedText = Main.apiRenderPlainText(releaseId);
        String expectedText = "Headline: Updated Headline\nBody: Updated Body\nContact: Updated Contact";
        assertEquals(expectedText, renderedText);
    }

    @Test
    public void testApiLifecyclesAndStates() {
        String templateId = Main.apiCreateTemplate("Template Name", "Headline: {{headline}}\nBody: {{body}}\nContact: {{contact}}");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "Initial Contact", new HashMap<>(), templateId, Set.of("tech", "news"));

        Main.apiSubmit(releaseId);
        assertEquals(Main.Release.State.REVIEW.toString(), Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals(Main.Release.State.PUBLISHED.toString(), Main.apiGetState(releaseId));

        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Update"));
    }

    @Test
    public void testApiVersionNumbers() {
        String templateId = Main.apiCreateTemplate("Template Name", "Headline: {{headline}}\nBody: {{body}}\nContact: {{contact}}");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "Initial Contact", new HashMap<>(), templateId, Set.of("tech", "news"));

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertTrue(versionNumbers.contains(1));
        assertTrue(versionNumbers.contains(2));
        assertTrue(versionNumbers.contains(3));
    }

    @Test
    public void testApiSearchByAudience() {
        String templateId = Main.apiCreateTemplate("Template Name", "Headline: {{headline}}\nBody: {{body}}\nContact: {{contact}}");

        String releaseId1 = Main.apiCreateRelease("Initial Headline1", "Initial Body1", "Initial Contact1", new HashMap<>(), templateId, Set.of("tech", "news"));
        String releaseId2 = Main.apiCreateRelease("Initial Headline2", "Initial Body2", "Initial Contact2", new HashMap<>(), templateId, Set.of("tech"));
        String releaseId3 = Main.apiCreateRelease("Initial Headline3", "Initial Body3", "Initial Contact3", new HashMap<>(), templateId, Set.of("entertainment"));

        List<String> matchesAnyTechOrNews = Main.apiSearchByAudience(Set.of("tech", "news"), false);
        assertTrue(matchesAnyTechOrNews.contains(releaseId1));
        assertTrue(matchesAnyTechOrNews.contains(releaseId2));
        assertFalse(matchesAnyTechOrNews.contains(releaseId3));

        List<String> matchesAllTechAndNews = Main.apiSearchByAudience(Set.of("tech", "news"), true);
        assertTrue(matchesAllTechAndNews.contains(releaseId1));
        assertFalse(matchesAllTechAndNews.contains(releaseId2));
        assertFalse(matchesAllTechAndNews.contains(releaseId3));
    }
}