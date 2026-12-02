import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @AfterEach
    public void tearDown() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testBasicFlow_CreateAndRender() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("field1", "value1");

        Set<String> tags = new HashSet<>();
        tags.add("audienceA");

        String releaseId = Main.apiCreateRelease(
                "Initial Headline",
                "Initial body content",
                "initial-contact@example.com",
                customFields,
                templateId,
                tags
        );

        // Render plain text
        String expectedText = "Initial Headline\nInitial body content\nContact: initial-contact@example.com";
        assertEquals(expectedText, Main.apiRenderPlainText(releaseId));
    }

    @Test
    public void testLifecycle_Transitions_and_InvalidUpdates() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}");

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("field1", "value1");

        Set<String> tags = new HashSet<>();
        tags.add("audienceA");

        String releaseId = Main.apiCreateRelease(
                "Initial Headline",
                "Initial body content",
                "initial-contact@example.com",
                customFields,
                templateId,
                tags
        );

        // Check initial state
        assertEquals(Main.apiGetState(releaseId), "DRAFT");

        // Submit release
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        // Publish release
        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        // Verify version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        List<Integer> expectedVersionNumbers = List.of(1, 2, 3);
        assertEquals(expectedVersionNumbers, versionNumbers);

        // Verify that updates are rejected in the PUBLISHED state
        assertThrows(IllegalStateException.class, () ->
                Main.apiUpdateField(releaseId, "headline", "Updated Headline"));

        // Verify that invalid transitions throw exceptions
        assertThrows(IllegalStateException.class, () ->
                Main.updateState(releaseId, Main.State.DRAFT));

        assertThrows(IllegalStateException.class, () ->
                Main.updateState(releaseId, Main.State.REVIEW));
    }

    @Test
    public void testSearch_AudienceTags_AND_OR_Semantics() {
        // Create multiple templates
        String templateIdA = Main.apiCreateTemplate("Test Template A", "{headline}\n{body}");
        String templateIdB = Main.apiCreateTemplate("Test Template B", "{headline}\n{body}");

        // Create releases with different tags
        Map<String, String> customFields = new HashMap<>();

        Set<String> tagsA = new HashSet<>();
        tagsA.add("audienceA");

        Set<String> tagsB = new HashSet<>();
        tagsB.add("audienceB");

        Set<String> tagsC = new HashSet<>();
        tagsC.addAll(tagsA);
        tagsC.addAll(tagsB);

        String releaseIdA = Main.apiCreateRelease(
                "Headline A",
                "Body A",
                "contact@example.com",
                customFields,
                templateIdA,
                tagsA
        );

        String releaseIdB = Main.apiCreateRelease(
                "Headline B",
                "Body B",
                "contact@example.com",
                customFields,
                templateIdB,
                tagsB
        );

        String releaseIdC = Main.apiCreateRelease(
                "Headline C",
                "Body C",
                "contact@example.com",
                customFields,
                templateIdA,
                tagsC
        );

        // Search with AND semantics
        List<String> andResults = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("audienceA", "audienceB")), true);
        List<String> expectedAndResults = List.of(releaseIdC);
        assertEquals(expectedAndResults, andResults);

        // Search with OR semantics
        List<String> orResults = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("audienceA", "audienceB")), false);
        List<String> expectedOrResults = List.of(releaseIdA, releaseIdB, releaseIdC);
        assertEquals(expectedOrResults, orResults);
    }
}