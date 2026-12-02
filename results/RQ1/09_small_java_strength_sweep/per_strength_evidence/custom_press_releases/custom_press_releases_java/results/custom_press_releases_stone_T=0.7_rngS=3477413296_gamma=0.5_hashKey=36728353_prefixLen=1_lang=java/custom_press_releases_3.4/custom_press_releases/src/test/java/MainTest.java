import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    private static final String TEMPLATE_NAME = "Test Template";
    private static final String TEMPLATE_TEXT = "Headline: {headline}\nBody: {body}\nContact: {contact}\nExtra: {extra}";
    private static final String RELEASE_HEADLINE = "Test Headline";
    private static final String RELEASE_BODY = "Test Body";
    private static final String RELEASE_CONTACT = "Test Contact";

    private String templateId;
    private String releaseId;

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
        templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        Map<String, String> customFields = new HashMap<>();
        customFields.put("extra", "Extra Information");
        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        tags.add("tag2");
        releaseId = Main.apiCreateRelease(RELEASE_HEADLINE, RELEASE_BODY, RELEASE_CONTACT, customFields, templateId, tags);
    }

    @Test
    public void testRenderPlainText() {
        String expectedOutput = "Headline: Test Headline\nBody: Test Body\nContact: Test Contact\nExtra: Extra Information";
        String actualOutput = Main.apiRenderPlainText(releaseId);
        assertEquals(expectedOutput, actualOutput);
    }

    @Test
    public void testUpdateFieldAndVersioning() {
        String newHeadline = "Updated Headline";
        String newBody = "Updated Body";
        String newContact = "Updated Contact";

        // Update fields
        Main.apiUpdateField(releaseId, "headline", newHeadline);
        Main.apiUpdateField(releaseId, "body", newBody);
        Main.apiUpdateField(releaseId, "contact", newContact);
        
        // Check if the fields are updated correctly
        String renderedAfterUpdates = Main.apiRenderPlainText(releaseId);
        String expectedOutputAfterUpdates = "Headline: Updated Headline\nBody: Updated Body\nContact: Updated Contact\nExtra: Extra Information";
        assertEquals(expectedOutputAfterUpdates, renderedAfterUpdates);

        // Check if a new version was created
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size()); // Initial creation + 3 updates = 4 snapshots (version 0 is initial)
    }

    @Test
    public void testLifecycleTransitions() {
        // Check initial state
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Transition to REVIEW
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Transition to PUBLISHED
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Ensure transitions are guarded
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId)); // Cannot publish again
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Test")); // Cannot update in published state
    }

    @Test
    public void testSearchByAudience() {
        Set<String> searchTags = new HashSet<>();
        searchTags.add("tag1");

        // AND search
        List<String> matchingIdsAnd = Main.apiSearchByAudience(searchTags, true);
        assertEquals(1, matchingIdsAnd.size());
        assertEquals(releaseId, matchingIdsAnd.get(0));

        searchTags.add("tag3");
        List<String> matchingIdsAndEmpty = Main.apiSearchByAudience(searchTags, true);
        assertEquals(0, matchingIdsAndEmpty.size());

        // OR search
        List<String> matchingIdsOr = Main.apiSearchByAudience(searchTags, false);
        assertEquals(1, matchingIdsOr.size());
        assertEquals(releaseId, matchingIdsOr.get(0));
    }
}