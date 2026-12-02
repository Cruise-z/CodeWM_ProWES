import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testInitializationAndRendering() {
        String templateId = Main.apiCreateTemplate("DefaultTemplate", "Hello {{name}}, this is {{contact}}. {{message}}");
        String releaseId = Main.apiCreateRelease(
                "Initial Headline",
                "Initial Body",
                "Initial Contact",
                Collections.singletonMap("name", "Alice"),
                templateId,
                Collections.emptySet()
        );

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Alice, this is Initial Contact. {{message}}", renderedText);

        Main.apiUpdateField(releaseId, "name", "Bob");
        renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Bob, this is Initial Contact. {{message}}", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        String templateId = Main.apiCreateTemplate("DefaultTemplate", "Hello {{name}}, this is {{contact}}. {{message}}");
        String releaseId = Main.apiCreateRelease(
                "Initial Headline",
                "Initial Body",
                "Initial Contact",
                Collections.emptyMap(),
                templateId,
                Collections.emptySet()
        );

        List<Integer> versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(1, versions.size());

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versions.size());

        Main.apiSubmit(releaseId);
        String state = Main.apiGetState(releaseId);
        assertEquals("REVIEW", state);

        Main.apiPublish(releaseId);
        state = Main.apiGetState(releaseId);
        assertEquals("PUBLISHED", state);

        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "body", "Should Fail"));

        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId)); // Already in PUBLISHED state
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        String templateId = Main.apiCreateTemplate("DefaultTemplate", "Hello {{name}}, this is {{contact}}. {{message}}");
        String releaseId1 = Main.apiCreateRelease(
                "Headline 1",
                "Body 1",
                "Contact 1",
                Collections.emptyMap(),
                templateId,
                Collections.emptySet()
        );

        String releaseId2 = Main.apiCreateRelease(
                "Headline 2",
                "Body 2",
                "Contact 2",
                Collections.emptyMap(),
                templateId,
                Collections.singleton("tagA")
        );

        String releaseId3 = Main.apiCreateRelease(
                "Headline 3",
                "Body 3",
                "Contact 3",
                Collections.emptyMap(),
                templateId,
                Collections.singleton("tagB")
        );

        String releaseId4 = Main.apiCreateRelease(
                "Headline 4",
                "Body 4",
                "Contact 4",
                Collections.emptyMap(),
                templateId,
                new HashSet<>(Arrays.asList("tagA", "tagB"))
        );

        List<String> matchingReleasesOr = Main.apiSearchByAudience(Collections.singleton("tagA"), false);
        List<String> matchingReleasesAnd = Main.apiSearchByAudience(Collections.singleton("tagA"), true);

        Set<String> expectedOr = new HashSet<>(Arrays.asList(releaseId2, releaseId4));
        Set<String> expectedAnd = new HashSet<>(Collections.singletonList(releaseId4));

        Set<String> actualOr = new HashSet<>(matchingReleasesOr);
        Set<String> actualAnd = new HashSet<>(matchingReleasesAnd);

        assertEquals(expectedOr, actualOr);
        assertEquals(expectedAnd, actualAnd);
    }
}