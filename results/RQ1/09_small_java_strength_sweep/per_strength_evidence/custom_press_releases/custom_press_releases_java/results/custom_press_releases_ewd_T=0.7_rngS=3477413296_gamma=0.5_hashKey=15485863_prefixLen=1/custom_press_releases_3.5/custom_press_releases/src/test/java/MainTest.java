import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.HashSet;

public class MainTest {
    private static final String TEST_TEMPLATE_NAME = "Test Template";
    private static final String TEST_TEMPLATE_TEXT = "Headline: {headline}\nBody: {body}\nContact: {contact}";
    private static final String TEST_RELEASE_HEADLINE = "Test Headline";
    private static final String TEST_RELEASE_BODY = "Test Body";
    private static final String TEST_RELEASE_CONTACT = "Test Contact";
    private static final Map<String, String> EMPTY_CUSTOM_FIELDS = new HashMap<>();
    private static final Set<String> TEST_TAGS = new HashSet<>();

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
        TEST_TAGS.add("tag1");
        TEST_TAGS.add("tag2");
    }

    @Test
    public void testBootstrapAndRendering() {
        // Create template
        String templateId = Main.apiCreateTemplate(TEST_TEMPLATE_NAME, TEST_TEMPLATE_TEXT);

        // Create release
        String releaseId = Main.apiCreateRelease(TEST_RELEASE_HEADLINE, TEST_RELEASE_BODY, TEST_RELEASE_CONTACT, EMPTY_CUSTOM_FIELDS, templateId, TEST_TAGS);

        // Render plain text
        String renderedText = Main.apiRenderPlainText(releaseId);

        // Verify placeholder substitution and unknown placeholders
        Assertions.assertEquals("Headline: Test Headline\nBody: Test Body\nContact: Test Contact", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create template
        String templateId = Main.apiCreateTemplate(TEST_TEMPLATE_NAME, TEST_TEMPLATE_TEXT);

        // Create release
        String releaseId = Main.apiCreateRelease(TEST_RELEASE_HEADLINE, TEST_RELEASE_BODY, TEST_RELEASE_CONTACT, EMPTY_CUSTOM_FIELDS, templateId, TEST_TAGS);

        // Update release
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Assertions.assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Submit release
        Main.apiSubmit(releaseId);
        Assertions.assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish release
        Main.apiPublish(releaseId);
        Assertions.assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Attempt update after publishing
        try {
            Main.apiUpdateField(releaseId, "headline", "Should not work");
            Assertions.fail("Expected exception not thrown");
        } catch (IllegalStateException e) {
            Assertions.assertEquals("Cannot update release in PUBLISHED", e.getMessage());
        }

        // Attempt submit from PUBLISHED state
        try {
            Main.apiSubmit(releaseId);
            Assertions.fail("Expected exception not thrown");
        } catch (IllegalStateException e) {
            Assertions.assertEquals("Cannot submit from PUBLISHED", e.getMessage());
        }

        // Attempt publish from PUBLISHED state
        try {
            Main.apiPublish(releaseId);
            Assertions.fail("Expected exception not thrown");
        } catch (IllegalStateException e) {
            Assertions.assertEquals("Cannot publish from PUBLISHED", e.getMessage());
        }

        // Verify versioning
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        Assertions.assertEquals(2, versionNumbers.size());
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create template
        String templateId1 = Main.apiCreateTemplate("Template 1", TEST_TEMPLATE_TEXT);
        String templateId2 = Main.apiCreateTemplate("Template 2", TEST_TEMPLATE_TEXT);

        // Create releases with various tags
        Set<String> tags1 = new HashSet<>();
        tags1.add("tag1");

        Set<String> tags2 = new HashSet<>();
        tags2.add("tag2");

        Set<String> tags3 = new HashSet<>();
        tags3.add("tag1");
        tags3.add("tag2");

        String releaseId1 = Main.apiCreateRelease(TEST_RELEASE_HEADLINE, TEST_RELEASE_BODY, TEST_RELEASE_CONTACT, EMPTY_CUSTOM_FIELDS, templateId1, tags1);
        String releaseId2 = Main.apiCreateRelease(TEST_RELEASE_HEADLINE, TEST_RELEASE_BODY, TEST_RELEASE_CONTACT, EMPTY_CUSTOM_FIELDS, templateId1, tags2);
        String releaseId3 = Main.apiCreateRelease(TEST_RELEASE_HEADLINE, TEST_RELEASE_BODY, TEST_RELEASE_CONTACT, EMPTY_CUSTOM_FIELDS, templateId1, tags3);

        // Search for any tag
        List<String> matchingReleaseIdsOr = Main.apiSearchByAudience(TEST_TAGS, false);
        Assertions.assertEquals(3, matchingReleaseIdsOr.size());
        Assertions.assertTrue(matchingReleaseIdsOr.contains(releaseId1));
        Assertions.assertTrue(matchingReleaseIdsOr.contains(releaseId2));
        Assertions.assertTrue(matchingReleaseIdsOr.contains(releaseId3));

        // Search for both tags
        List<String> matchingReleaseIdsAnd = Main.apiSearchByAudience(TEST_TAGS, true);
        Assertions.assertEquals(1, matchingReleaseIdsAnd.size());
        Assertions.assertTrue(matchingReleaseIdsAnd.contains(releaseId3));
    }
}