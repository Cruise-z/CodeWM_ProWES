import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setup() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testDeterministicInitialization() {
        Main.resetInMemoryStore();
        assertEquals(0, Main.STORE.templates.size());
        assertEquals(0, Main.STORE.releases.size());

        String templateId = Main.apiCreateTemplate("Template Name", "This is a ${placeholder} template.");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("placeholder", "test");

        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "Test Body",
                "Test Contact",
                customFields,
                templateId,
                Set.of("Tag1")
        );
        assertNotNull(releaseId);

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("This is a test template.", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        String templateId = Main.apiCreateTemplate("Template Name", "This is a ${placeholder} template.");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("placeholder", "test");

        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "Test Body",
                "Test Contact",
                customFields,
                templateId,
                Set.of("Tag1")
        );
        assertNotNull(releaseId);

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiSubmit(releaseId);

        assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(releaseId));
        Main.apiPublish(releaseId);

        assertThrows(IllegalArgumentException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(releaseId));
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "New Headline"));

        assertEquals(State.PUBLISHED, State.valueOf(Main.apiGetState(releaseId)));

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(Arrays.asList(1, 2, 3), versionNumbers);

        Main.resetInMemoryStore();
        assertEquals(0, Main.STORE.templates.size());
        assertEquals(0, Main.STORE.releases.size());
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        String templateId = Main.apiCreateTemplate("Template Name", "This is a ${placeholder} template.");
        assertNotNull(templateId);

        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("placeholder", "test");

        String releaseId1 = Main.apiCreateRelease(
                "Test Headline 1",
                "Test Body 1",
                "Test Contact 1",
                customFields1,
                templateId,
                Set.of("Tag1")
        );

        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("placeholder", "test");

        String releaseId2 = Main.apiCreateRelease(
                "Test Headline 2",
                "Test Body 2",
                "Test Contact 2",
                customFields2,
                templateId,
                Set.of("Tag1", "Tag2", "Tag3")
        );

        Map<String, String> customFields3 = new HashMap<>();
        customFields3.put("placeholder", "test");

        String releaseId3 = Main.apiCreateRelease(
                "Test Headline 3",
                "Test Body 3",
                "Test Contact 3",
                customFields3,
                templateId,
                Set.of("Tag3")
        );

        List<String> resultsOR = Main.apiSearchByAudience(Set.of("Tag1"), false);
        assertTrue(resultsOR.contains(releaseId1));
        assertTrue(resultsOR.contains(releaseId2));

        List<String> resultsAND = Main.apiSearchByAudience(Set.of("Tag1", "Tag3"), true);
        assertTrue(resultsAND.contains(releaseId2));

        assertFalse(Main.apiSearchByAudience(Set.of("Tag4"), true).isEmpty());

        Main.resetInMemoryStore();
        assertEquals(0, Main.STORE.templates.size());
        assertEquals(0, Main.STORE.releases.size());
    }
}