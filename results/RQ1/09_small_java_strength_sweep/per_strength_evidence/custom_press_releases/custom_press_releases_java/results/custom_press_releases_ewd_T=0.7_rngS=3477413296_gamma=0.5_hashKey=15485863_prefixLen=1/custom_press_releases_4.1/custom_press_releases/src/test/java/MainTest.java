// src/test/java/MainTest.java
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class MainTest {
    // Initialize the store for each test
    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    // Test deterministic bootstrap and rendering
    @Test
    public void testBootstrapAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Sample Template", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        
        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("extraField", "Extra Info");
        Set<String> tags = new HashSet<>();
        tags.add("tech");
        tags.add("announcement");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "contact@example.com", customFields, templateId, tags);

        // Render the plain text and check placeholders are correctly replaced
        String renderedText = Main.apiRenderPlainText(releaseId);
        Assertions.assertEquals("Headline: Initial Headline\nBody: Initial Body\nContact: contact@example.com", renderedText);

        // Update some fields and check placeholders are updated in rendered output
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        renderedText = Main.apiRenderPlainText(releaseId);
        Assertions.assertEquals("Headline: Updated Headline\nBody: Initial Body\nContact: contact@example.com", renderedText);
    }

    // Test lifecycle and versioning transitions
    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Sample Template", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        
        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        tags.add("tech");
        tags.add("announcement");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "contact@example.com", customFields, templateId, tags);

        // Initial state is DRAFT
        Assertions.assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Update some fields and check that a snapshot is created
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        Assertions.assertEquals(Arrays.asList(1, 2), versionNumbers);

        // Attempting an illegal transition should fail
        Assertions.assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));

        // Transition from DRAFT -> REVIEW and check that a snapshot is created
        Main.apiSubmit(releaseId);
        Assertions.assertEquals("REVIEW", Main.apiGetState(releaseId));
        versionNumbers = Main.apiGetVersionNumbers(releaseId);
        Assertions.assertEquals(Arrays.asList(1, 2), versionNumbers); // No change, since submit doesn't modify fields

        // Transition from REVIEW -> PUBLISHED and check that a snapshot is created
        Main.apiPublish(releaseId);
        Assertions.assertEquals("PUBLISHED", Main.apiGetState(releaseId));
        versionNumbers = Main.apiGetVersionNumbers(releaseId);
        Assertions.assertEquals(Arrays.asList(1, 2), versionNumbers); // Again, no fields modified, so no snapshot

        // Attempting an illegal transition should fail
        Assertions.assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId)); 
        Assertions.assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId)); 

        // Attempting an illegal modification in PUBLISHED state
        Assertions.assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Should Not Work"));
    }

    // Test audience tag search
    @Test
    public void testAudienceTagSearch() {
        // Create multiple releases with various tags
        String templateId1 = Main.apiCreateTemplate("Tech Release 1", "{headline}\n{body}\n{contact}");
        Set<String> tags1 = new HashSet<>();
        tags1.add("tech");
        tags1.add("announcement");
        String releaseId1 = Main.apiCreateRelease("Tech Headline", "Tech Body", "contact1@example.com", new HashMap<>(), templateId1, tags1);

        String templateId2 = Main.apiCreateTemplate("Tech Release 2", "{headline}\n{body}\n{contact}");
        Set<String> tags2 = new HashSet<>();
        tags2.add("tech");
        tags2.add("product");
        tags2.add("update");
        String releaseId2 = Main.apiCreateRelease("Product Update", "Tech Update", "contact2@example.com", new HashMap<>(), templateId2, tags2);

        String templateId3 = Main.apiCreateTemplate("Community Announcement", "{headline}\n{body}\n{contact}");
        Set<String> tags3 = new HashSet<>();
        tags3.add("community");
        tags3.add("announcement");
        tags3.add("volunteer");
        String releaseId3 = Main.apiCreateRelease("Community Call", "Join us for a community call", "contact3@example.com", new HashMap<>(), templateId3, tags3);

        // Search for tech releases using OR semantics
        Set<String> tagsOr = new HashSet<>();
        tagsOr.add("tech");
        List<String> resultsOr = Main.apiSearchByAudience(tagsOr, false);
        Assertions.assertTrue(resultsOr.containsAll(Arrays.asList(releaseId1, releaseId2)));
        Assertions.assertEquals(2, resultsOr.size());  // Expect both tech releases

        // Search for tech releases using AND semantics, expecting none as there's no intersection other than 'tech'
        Set<String> tagsAnd = new HashSet<>();
        tagsAnd.add("tech");
        tagsAnd.add("product");
        List<String> resultsAnd = Main.apiSearchByAudience(tagsAnd, true);
        Assertions.assertEquals(1, resultsAnd.size());  // Expect product update only, since it's tagged with both

        // Search for tech and community releases using OR semantics, expecting two results
        Set<String> tagsOrMultiple = new HashSet<>();
        tagsOrMultiple.add("tech");
        tagsOrMultiple.add("community");
        List<String> resultsOrMultiple = Main.apiSearchByAudience(tagsOrMultiple, false);
        Assertions.assertTrue(resultsOrMultiple.containsAll(Arrays.asList(releaseId1, releaseId2, releaseId3)));
        Assertions.assertEquals(3, resultsOrMultiple.size());  // Expect all

        // Search for tech and community releases using AND semantics, expecting no results since there's no intersection
        List<String> resultsAndMultiple = Main.apiSearchByAudience(tagsOrMultiple, true);
        Assertions.assertEquals(0, resultsAndMultiple.size());  // Expect nothing, since there's no intersection among these sets of tags

        // Search for announcement with AND semantics, expecting two results since both have 'announcement'
        Set<String> tagsAndAnnouncement = new HashSet<>();
        tagsAndAnnouncement.add("announcement");
        List<String> resultsAndAnnouncement = Main.apiSearchByAudience(tagsAndAnnouncement, true);
        Assertions.assertTrue(resultsAndAnnouncement.containsAll(Arrays.asList(releaseId1, releaseId3)));  // Expect both
        Assertions.assertEquals(2, resultsAndAnnouncement.size());  // Expect both
    }
}