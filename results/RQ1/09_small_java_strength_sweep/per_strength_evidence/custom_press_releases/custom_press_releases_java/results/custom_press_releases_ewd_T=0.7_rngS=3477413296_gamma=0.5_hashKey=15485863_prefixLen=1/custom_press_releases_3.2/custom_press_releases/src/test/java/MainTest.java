import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.HashSet;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testBootstrapAndRendering() {
        // Create template
        String templateId = Main.apiCreateTemplate("Default Template", "${headline}\n${body}\nContact: ${contact}\nCustomField: ${customField}");
        
        // Create release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "ExampleValue");
        Set<String> tags = new HashSet<>();
        tags.add("tech");
        tags.add("innovation");

        String releaseId = Main.apiCreateRelease("Sample Headline", "This is a sample body.", "contact@example.com", customFields, templateId, tags);

        // Render plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        String expectedText = "Sample Headline\nThis is a sample body.\nContact: contact@example.com\nCustomField: ExampleValue";
        Assertions.assertEquals(expectedText, renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create template
        String templateId = Main.apiCreateTemplate("Default Template", "${headline}\n${body}\nContact: ${contact}");
        
        // Create release
        Set<String> tags = new HashSet<>();
        tags.add("tech");

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body.", "initial_contact@example.com", new HashMap<>(), templateId, tags);

        // Update release fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body.");

        // Validate versioning
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        Assertions.assertEquals(2, versionNumbers.size());  // Initial and updated version
        Assertions.assertTrue(versionNumbers.contains(1));
        Assertions.assertTrue(versionNumbers.contains(2));

        // Attempt to update after submission (should succeed)
        Main.apiSubmit(releaseId);
        Main.apiUpdateField(releaseId, "contact", "updated_contact@example.com");

        // Attempt to update after publishing (should fail)
        Main.apiPublish(releaseId);
        Exception exception = Assertions.assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Should Not Update");
        });
        Assertions.assertEquals("Cannot update released press release", exception.getMessage());

        // Validate final state
        Assertions.assertEquals("PUBLISHED", Main.apiGetState(releaseId));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create templates and releases with various tags
        Set<String> tagsTech = new HashSet<>();
        tagsTech.add("tech");

        Set<String> tagsInnovationTech = new HashSet<>();
        tagsInnovationTech.add("tech");
        tagsInnovationTech.add("innovation");

        Set<String> tagsFinance = new HashSet<>();
        tagsFinance.add("finance");

        Set<String> tagsGeneralTechInnovationFinance = new HashSet<>();
        tagsGeneralTechInnovationFinance.add("tech");
        tagsGeneralTechInnovationFinance.add("innovation");
        tagsGeneralTechInnovationFinance.add("finance");

        String templateId1 = Main.apiCreateTemplate("Tech Template", "${headline}");
        String releaseId1 = Main.apiCreateRelease("Tech Headline", "", "", new HashMap<>(), templateId1, tagsTech);

        String templateId2 = Main.apiCreateTemplate("Tech-Innovation Template", "${headline}");
        String releaseId2 = Main.apiCreateRelease("Tech-Innovation Headline", "", "", new HashMap<>(), templateId2, tagsInnovationTech);

        String templateId3 = Main.apiCreateTemplate("Finance Template", "${headline}");
        String releaseId3 = Main.apiCreateRelease("Finance Headline", "", "", new HashMap<>(), templateId3, tagsFinance);

        String templateId4 = Main.apiCreateTemplate("General Template", "${headline}");
        String releaseId4 = Main.apiCreateRelease("General Headline", "", "", new HashMap<>(), templateId4, tagsGeneralTechInnovationFinance);

        // Search for tech-only releases (OR semantics)
        List<String> matchingReleaseIdsTechOr = Main.apiSearchByAudience(tagsTech, false);
        Assertions.assertTrue(matchingReleaseIdsTechOr.contains(releaseId1));
        Assertions.assertTrue(matchingReleaseIdsTechOr.contains(releaseId2));
        Assertions.assertTrue(matchingReleaseIdsTechOr.contains(releaseId4));
        Assertions.assertEquals(3, matchingReleaseIdsTechOr.size());

        // Search for tech-only releases (AND semantics)
        List<String> matchingReleaseIdsTechAnd = Main.apiSearchByAudience(tagsTech, true);
        Assertions.assertTrue(matchingReleaseIdsTechAnd.contains(releaseId1));
        Assertions.assertTrue(matchingReleaseIdsTechAnd.contains(releaseId2));
        Assertions.assertTrue(matchingReleaseIdsTechAnd.contains(releaseId4));
        Assertions.assertEquals(3, matchingReleaseIdsTechAnd.size());

        // Search for tech and innovation releases (AND semantics)
        List<String> matchingReleaseIdsTechInnovationAnd = Main.apiSearchByAudience(tagsInnovationTech, true);
        Assertions.assertTrue(matchingReleaseIdsTechInnovationAnd.contains(releaseId2));
        Assertions.assertTrue(matchingReleaseIdsTechInnovationAnd.contains(releaseId4));
        Assertions.assertEquals(2, matchingReleaseIdsTechInnovationAnd.size());

        // Search for tech and finance releases (AND semantics)
        List<String> matchingReleaseIdsTechFinanceAnd = Main.apiSearchByAudience(tagsGeneralTechInnovationFinance, true);
        Assertions.assertTrue(matchingReleaseIdsTechFinanceAnd.contains(releaseId4));
        Assertions.assertEquals(1, matchingReleaseIdsTechFinanceAnd.size());
    }
}