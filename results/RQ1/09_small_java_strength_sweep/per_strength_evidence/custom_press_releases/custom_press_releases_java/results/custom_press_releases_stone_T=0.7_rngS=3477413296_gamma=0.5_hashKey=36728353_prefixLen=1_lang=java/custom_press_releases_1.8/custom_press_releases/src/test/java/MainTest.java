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
    public void testTemplateAndReleaseCreation() {
        String templateId = Main.apiCreateTemplate("Press Release Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("location", "New York");
        Set<String> tags = new HashSet<>();
        tags.add("Tech");
        tags.add("Launch");

        String releaseId = Main.apiCreateRelease("Product Launch", "We are excited to announce the launch of our new product!", "contact@example.com", customFields, templateId, tags);

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Product Launch\nBody: We are excited to announce the launch of our new product!\nContact: contact@example.com", renderedText);
    }

    @Test
    public void testLifecycleTransitionsAndVersioning() {
        String templateId = Main.apiCreateTemplate("Press Release Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");
        Set<String> tags = new HashSet<>();
        tags.add("Tech");

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "initial@example.com", new HashMap<>(), templateId, tags);

        // Update fields and check versioning
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "updated@example.com");

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertTrue(versionNumbers.contains(1));
        assertTrue(versionNumbers.contains(2));

        // Transition through lifecycle states
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Ensure updates are rejected in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Update"));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        String templateId = Main.apiCreateTemplate("Press Release Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");

        Set<String> techTags = new HashSet<>();
        techTags.add("Tech");

        Set<String> businessTags = new HashSet<>();
        businessTags.add("Business");

        Set<String> bothTags = new HashSet<>();
        bothTags.add("Tech");
        bothTags.add("Business");

        String techReleaseId = Main.apiCreateRelease("Tech Release", "This is a tech release.", "tech@example.com", new HashMap<>(), templateId, techTags);
        String businessReleaseId = Main.apiCreateRelease("Business Release", "This is a business release.", "business@example.com", new HashMap<>(), templateId, businessTags);
        String bothReleaseId = Main.apiCreateRelease("Both Release", "This release targets both audiences.", "both@example.com", new HashMap<>(), templateId, bothTags);

        // AND search
        List<String> andResults = Main.apiSearchByAudience(bothTags, true);
        assertEquals(List.of(bothReleaseId), andResults);

        // OR search
        List<String> orResults = Main.apiSearchByAudience(businessTags, false);
        assertTrue(orResults.contains(businessReleaseId));
        assertTrue(orResults.contains(bothReleaseId));
        assertEquals(2, orResults.size());

        orResults = Main.apiSearchByAudience(techTags, false);
        assertTrue(orResults.contains(techReleaseId));
        assertTrue(orResults.contains(bothReleaseId));
        assertEquals(2, orResults.size());
    }
}