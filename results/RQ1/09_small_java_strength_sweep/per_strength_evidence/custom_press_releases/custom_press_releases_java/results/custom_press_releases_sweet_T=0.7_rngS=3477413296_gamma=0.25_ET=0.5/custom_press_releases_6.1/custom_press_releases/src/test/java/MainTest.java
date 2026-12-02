import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testInitializationAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Template Name", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        assertNotNull(templateId);

        // Create a release based on the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("author", "John Doe");
        Set<String> tags = new HashSet<>();
        tags.add("tech");
        tags.add("launch");

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "John Doe", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Render the plaintext of the release
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Initial Headline\nBody: Initial Body\nContact: John Doe", renderedText);

        // Check that unknown placeholders remain unchanged
        String templateWithUnknownPlaceholder = "Headline: {headline}\nBody: {body}\nContact: {contact}\nAuthor: {author}\nLocation: {location}";
        String templateIdWithUnknownPlaceholder = Main.apiCreateTemplate("Template With Unknowns", templateWithUnknownPlaceholder);
        assertNotNull(templateIdWithUnknownPlaceholder);

        String releaseIdWithUnknownPlaceholder = Main.apiCreateRelease("Initial Headline", "Initial Body", "John Doe", customFields, templateIdWithUnknownPlaceholder, tags);
        assertNotNull(releaseIdWithUnknownPlaceholder);

        String renderedTextWithUnknownPlaceholder = Main.apiRenderPlainText(releaseIdWithUnknownPlaceholder);
        assertEquals("Headline: Initial Headline\nBody: Initial Body\nContact: John Doe\nAuthor: John Doe\nLocation: ", renderedTextWithUnknownPlaceholder);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Template Name", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        assertNotNull(templateId);

        // Create a release based on the template
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        tags.add("tech");
        tags.add("launch");

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "John Doe", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Check initial state
        assertEquals(Main.State.DRAFT.name(), Main.apiGetState(releaseId));

        // Update the headline (should increment version)
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2), versionNumbers);

        // Submit (change state: DRAFT -> REVIEW)
        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW.name(), Main.apiGetState(releaseId));

        // Publish (change state: REVIEW -> PUBLISHED)
        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.name(), Main.apiGetState(releaseId));

        // Verify updating in PUBLISHED state is impossible
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "body", "Updated Body");
        });
        assertEquals("Cannot update a released or published press release", exception.getMessage());

        // Verify attempting to submit a REVIEWED press release throws an IllegalStateException
        String invalidSubmitId = Main.apiCreateRelease("Invalid Submit", "Invalid Body", "Invalid Contact", new HashMap<>(), templateId, tags);
        Main.apiSubmit(invalidSubmitId);
        exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiSubmit(invalidSubmitId);
        });
        assertEquals("Can only submit a draft press release", exception.getMessage());

        // Verify attempting to publish a DRAFT press release throws an IllegalStateException
        String invalidPublishId = Main.apiCreateRelease("Invalid Publish", "Invalid Body", "Invalid Contact", new HashMap<>(), templateId, tags);
        exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(invalidPublishId);
        });
        assertEquals("Can only publish a reviewed press release", exception.getMessage());
    }

    @Test
    public void testAudienceTagSearch() {
        // Create some templates and releases with tags
        String templateId1 = Main.apiCreateTemplate("Template Name 1", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        assertNotNull(templateId1);

        String templateId2 = Main.apiCreateTemplate("Template Name 2", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        assertNotNull(templateId2);

        // Prepare common and varying parts for releases
        Map<String, String> commonCustomFields = new HashMap<>();
        commonCustomFields.put("author", "Jane Smith");

        // Prepare varying parts (headline, body, contact, tags)
        String[][] releaseParams = {
                {"Product X", "Launching product X", "Jane Smith", "tech launch ai"},
                {"Product Y", "Launching product Y", "Jane Smith", "tech ai bigdata"},
                {"Event A", "Special technology event A", "Jane Smith", "tech ai bigdata event"}
        };

        // Prepare tag searches
        String[][] searchTests = {
                {"tech launch ai", "true", "Both tech launches are returned"},
                {"tech ai bigdata", "true", "Both tech bigdata entries are returned"},
                {"tech ai bigdata event", "true", "Both tech bigdata event entry is returned"},
                {"tech launch ai", "false", "Multiple matching entries are returned"},
                {"tech ai bigdata", "false", "Multiple matching entries are returned"},
                {"tech ai bigdata event", "false", "Multiple matching entries are returned"},
                {"tech ai bigdata event x", "true", "No result matches all"},
                {"tech ai bigdata event x", "false", "No result matches all"},
                {"ai event", "true", "Both tech bigdata event entry are returned"},
                {"ai event", "false", "Multiple matching entries are returned"},
                {"tech launch ai x", "true", "No result matches all"},
                {"tech launch ai x", "false", "No result matches all"},
                {"tech launch ai x bigdata", "true", "No result matches all"},
                {"tech launch ai x bigdata", "false", "No result matches all"},
                {"tech launch ai x bigdata event", "true", "No result matches all"},
                {"tech launch ai x bigdata event", "false", "No result matches all"},
                {"tech launch ai x bigdata event x", "true", "No result matches all"},
                {"tech launch ai x bigdata event x", "false", "No result matches all"},
                {"tech launch ai x bigdata event x ai", "true", "No result matches all"},
                {"tech launch ai x bigdata event x ai", "false", "No result matches all"},
                {"tech launch ai x bigdata event x ai tech", "true", "No result matches all"},
                {"tech launch ai x bigdata event x ai tech", "false", "No result matches all"},
                {"tech launch ai x bigdata event x ai tech bigdata", "true", "No result matches all"},
                {"tech launch ai x bigdata event x ai tech bigdata", "false", "No result matches all"},
                {"tech launch ai x bigdata event x ai tech bigdata event", "true", "No result matches all"},
                {"tech launch ai x bigdata event x ai tech bigdata event", "false", "No result matches all"},
                {"tech launch ai x bigdata event x ai tech bigdata event x", "true", "No result matches all"},
                {"tech launch ai x bigdata event x ai tech bigdata event x", "false", "No result matches all"},
                {"tech launch ai x bigdata event x ai tech bigdata event x ai", "true", "No result matches all"},
                {"tech launch ai x bigdata event x ai tech bigdata event x ai", "false", "No result matches all"},
                {"tech launch ai x bigdata event x ai tech bigdata event x ai tech", "true", "No result matches all"},
                {"tech launch ai x bigdata event x ai tech bigdata event x ai tech", "false", "No result matches all"},
                {"tech launch ai x bigdata event x ai tech bigdata event x ai tech bigdata", "true", "No result matches all"},
                {"tech launch ai x bigdata event x ai tech bigdata event x ai tech bigdata", "false", "No result matches all"},
                {"tech launch ai x bigdata event x ai tech bigdata event x ai tech bigdata event", "true", "No result matches all"},
                {"tech launch ai x bigdata event x ai tech bigdata event x ai tech bigdata event", "false", "No result matches all"},
                {"tech launch ai x bigdata event x ai tech bigdata event x ai tech bigdata event x", "true", "No result matches all"},
                {"tech launch ai x bigdata event x ai tech bigdata event x ai tech bigdata event x", "false", "No result matches all"},
                {"tech launch ai x bigdata event x ai tech bigdata event x ai tech bigdata event x ai", "true", "No result matches all"},
                {"tech launch ai x bigdata event x ai tech bigdata event x ai tech bigdata event x ai", "false", "No result matches all"},
        };

        // Prepare varying parts (headline, body, contact, tags)
        for (String[] releaseParam : releaseParams) {
            Map<String, String> customFields = new HashMap<>(commonCustomFields);
            Set<String> tags = new HashSet<>();
            for (String tag : releaseParam[3].split(" ")) {
                tags.add(tag);
            }
            Main.apiCreateRelease(releaseParam[0], releaseParam[1], releaseParam[2], customFields, templateId1, tags);
        }

        // Prepare tag searches
        for (String[] searchTest : searchTests) {
            Set<String> queryTags = new HashSet<>();
            for (String tag : searchTest[0].split(" ")) {
                queryTags.add(tag);
            }
            boolean matchAll = Boolean.parseBoolean(searchTest[1]);
            List<String> actualIds = Main.apiSearchByAudience(queryTags, matchAll);
            assertEquals(searchTest[0], actualIds.toString(),
                    "Failure: Expected " + searchTest[0] + searchTest[2] + "\nBut found IDs: " + actualIds +
                            ", which is equivalent to tag ids " + String.join(" ", convertToTags(actualIds)));
        }
    }

    private static List<String> convertToTags(List<String> releaseIds) {
        return releaseIds.stream()
                .map(releaseId -> String.join(" ", Main.store.releases.get(releaseId).tags))
                .toList();
    }
}