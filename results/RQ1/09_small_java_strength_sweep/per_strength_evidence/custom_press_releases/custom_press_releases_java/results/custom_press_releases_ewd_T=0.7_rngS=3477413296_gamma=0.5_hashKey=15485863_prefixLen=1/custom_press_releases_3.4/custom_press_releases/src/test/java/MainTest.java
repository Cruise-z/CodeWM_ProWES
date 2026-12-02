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
    public void testBasicLifecycleAndRendering() {
        // Create template
        String templateId = Main.apiCreateTemplate("DefaultTemplate", "${headline}\n${body}\nContact: ${contact}\nField1: ${field1}");

        // Create release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("field1", "value1");
        Set<String> tags = new HashSet<>();
        tags.add("tag1");

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "contact@info.com", customFields, templateId, tags);

        // Render initial state
        String rendered = Main.apiRenderPlainText(releaseId);
        Assertions.assertEquals("Initial Headline\nInitial Body\nContact: contact@info.com\nField1: value1", rendered);

        // Update release
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        rendered = Main.apiRenderPlainText(releaseId);
        Assertions.assertEquals("Updated Headline\nInitial Body\nContact: contact@info.com\nField1: value1", rendered);

        // Validate versioning
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        Assertions.assertEquals(2, versionNumbers.size());
        Assertions.assertEquals(Integer.valueOf(1), versionNumbers.get(0));
        Assertions.assertEquals(Integer.valueOf(2), versionNumbers.get(1));

        // Submit and publish
        Main.apiSubmit(releaseId);
        Assertions.assertEquals("REVIEW", Main.apiGetState(releaseId));
        Main.apiPublish(releaseId);
        Assertions.assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Attempting further modifications should fail
        Exception exception = Assertions.assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Should Fail"));
        Assertions.assertEquals("Cannot update released press release with ID: " + releaseId, exception.getMessage());

        // Search for audience tags
        List<String> matchingReleaseIds = Main.apiSearchByAudience(new HashSet<>(List.of("tag1")), true);
        Assertions.assertEquals(1, matchingReleaseIds.size());
        Assertions.assertEquals(releaseId, matchingReleaseIds.get(0));

        matchingReleaseIds = Main.apiSearchByAudience(new HashSet<>(List.of("tag1", "tag2")), false);
        Assertions.assertEquals(1, matchingReleaseIds.size());
        Assertions.assertEquals(releaseId, matchingReleaseIds.get(0));

        matchingReleaseIds = Main.apiSearchByAudience(new HashSet<>(List.of("tag1", "tag2")), true);
        Assertions.assertEquals(0, matchingReleaseIds.size());
    }

    @Test
    public void testLifecycleTransitions() {
        // Create template
        String templateId = Main.apiCreateTemplate("DefaultTemplate", "${headline}\n${body}\nContact: ${contact}");

        // Create release
        Set<String> tags = new HashSet<>();
        tags.add("tag1");

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "contact@info.com", new HashMap<>(), templateId, tags);

        // Initial state
        Assertions.assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Transition from DRAFT to REVIEW
        Main.apiSubmit(releaseId);
        Assertions.assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Transition from REVIEW to PUBLISHED
        Main.apiPublish(releaseId);
        Assertions.assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Attempting transitions in wrong state
        Exception submitException = Assertions.assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        Assertions.assertEquals("Cannot submit from state: PUBLISHED", submitException.getMessage());

        Exception publishException = Assertions.assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
        Assertions.assertEquals("Cannot publish from state: PUBLISHED", publishException.getMessage());
    }

    @Test
    public void testVersionHistory() {
        // Create template
        String templateId = Main.apiCreateTemplate("DefaultTemplate", "${headline}\n${body}\nContact: ${contact}\nField1: ${field1}");

        // Create release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("field1", "value1");
        Set<String> tags = new HashSet<>();
        tags.add("tag1");

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "contact@info.com", customFields, templateId, tags);

        // Initial version
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        Assertions.assertEquals(1, versionNumbers.size());
        Assertions.assertEquals(Integer.valueOf(1), versionNumbers.get(0));

        // Update and check second version
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        versionNumbers = Main.apiGetVersionNumbers(releaseId);
        Assertions.assertEquals(2, versionNumbers.size());
        Assertions.assertEquals(Integer.valueOf(2), versionNumbers.get(1));

        // Update and check third version
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        versionNumbers = Main.apiGetVersionNumbers(releaseId);
        Assertions.assertEquals(3, versionNumbers.size());
        Assertions.assertEquals(Integer.valueOf(3), versionNumbers.get(2));
    }

    @Test
    public void testAudienceTagSearch() {
        // Create template
        String templateId1 = Main.apiCreateTemplate("DefaultTemplate1", "${headline}\n${body}\nContact: ${contact}");
        String templateId2 = Main.apiCreateTemplate("DefaultTemplate2", "${headline}\n${body}\nContact: ${contact}");
        String templateId3 = Main.apiCreateTemplate("DefaultTemplate3", "${headline}\n${body}\nContact: ${contact}");

        // Create releases with various tags
        Set<String> tags1 = new HashSet<>(List.of("tag1", "tag2"));
        Set<String> tags2 = new HashSet<>(List.of("tag2", "tag3"));
        Set<String> tags3 = new HashSet<>(List.of("tag1", "tag3"));

        String releaseId1 = Main.apiCreateRelease("Headline1", "Body1", "contact1@info.com", new HashMap<>(), templateId1, tags1);
        String releaseId2 = Main.apiCreateRelease("Headline2", "Body2", "contact2@info.com", new HashMap<>(), templateId2, tags2);
        String releaseId3 = Main.apiCreateRelease("Headline3", "Body3", "contact3@info.com", new HashMap<>(), templateId3, tags3);

        // Search for tag2
        List<String> matchingReleaseIds = Main.apiSearchByAudience(new HashSet<>(List.of("tag2")), true);
        Assertions.assertEquals(1, matchingReleaseIds.size());
        Assertions.assertEquals(releaseId1, matchingReleaseIds.get(0));

        matchingReleaseIds = Main.apiSearchByAudience(new HashSet<>(List.of("tag2")), false);
        Assertions.assertEquals(2, matchingReleaseIds.size());
        Assertions.assertTrue(matchingReleaseIds.contains(releaseId1));
        Assertions.assertTrue(matchingReleaseIds.contains(releaseId2));

        // Search for tag2 AND tag3
        matchingReleaseIds = Main.apiSearchByAudience(new HashSet<>(List.of("tag2", "tag3")), true);
        Assertions.assertEquals(1, matchingReleaseIds.size());
        Assertions.assertEquals(releaseId2, matchingReleaseIds.get(0));

        // Search for tag2 OR tag3
        matchingReleaseIds = Main.apiSearchByAudience(new HashSet<>(List.of("tag2", "tag3")), false);
        Assertions.assertEquals(3, matchingReleaseIds.size());
        Assertions.assertTrue(matchingReleaseIds.contains(releaseId1));
        Assertions.assertTrue(matchingReleaseIds.contains(releaseId2));
        Assertions.assertTrue(matchingReleaseIds.contains(releaseId3));
    }

    @Test
    public void testUnknownPlaceholders() {
        // Create template
        String templateId = Main.apiCreateTemplate("DefaultTemplate", "${known}\n${unknown}");

        // Create release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("known", "known_value");
        Set<String> tags = new HashSet<>();
        tags.add("tag1");

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "contact@info.com", customFields, templateId, tags);

        // Render initial state
        String rendered = Main.apiRenderPlainText(releaseId);
        Assertions.assertEquals("known_value\n${unknown}", rendered);
    }

    @Test
    public void testValidation() {
        // Attempt creation with empty values
        Exception headlineEmptyException = Assertions.assertThrows(IllegalArgumentException.class, 
            () -> Main.apiCreateRelease("", "Body", "contact@info.com", new HashMap<>(), "templateId", new HashSet<>()));
        Assertions.assertEquals("Headline cannot be null or empty", headlineEmptyException.getMessage());

        Exception bodyEmptyException = Assertions.assertThrows(IllegalArgumentException.class, 
            () -> Main.apiCreateRelease("Headline", "", "contact@info.com", new HashMap<>(), "templateId", new HashSet<>()));
        Assertions.assertEquals("Body cannot be null or empty", bodyEmptyException.getMessage());

        Exception contactEmptyException = Assertions.assertThrows(IllegalArgumentException.class, 
            () -> Main.apiCreateRelease("Headline", "Body", "", new HashMap<>(), "templateId", new HashSet<>()));
        Assertions.assertEquals("Contact cannot be null or empty", contactEmptyException.getMessage());
    }
}