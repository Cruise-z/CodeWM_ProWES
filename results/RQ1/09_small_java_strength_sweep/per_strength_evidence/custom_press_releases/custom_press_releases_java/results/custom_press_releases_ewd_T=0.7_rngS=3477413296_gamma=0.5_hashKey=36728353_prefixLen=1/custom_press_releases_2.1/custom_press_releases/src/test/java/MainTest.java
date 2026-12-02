import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    private final String TEMPLATE_NAME = "Test Template";
    private final String TEMPLATE_TEXT = "Hello, ${headline}! This is ${body}. Contact us at ${contact}.";

    private final String RELEASE_HEADLINE = "Test Headline";
    private final String RELEASE_BODY = "Test Body";
    private final String RELEASE_CONTACT = "Test Contact";

    private final Map<String, String> CUSTOM_FIELDS = new HashMap<>();

    private final Set<String> TAGS = Set.of("tag1", "tag2");

    private String templateId;
    private String releaseId;

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
        templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        CUSTOM_FIELDS.clear();
        CUSTOM_FIELDS.put("headline", RELEASE_HEADLINE);
        CUSTOM_FIELDS.put("body", RELEASE_BODY);
        CUSTOM_FIELDS.put("contact", RELEASE_CONTACT);
        releaseId = Main.apiCreateRelease(RELEASE_HEADLINE, RELEASE_BODY, RELEASE_CONTACT, CUSTOM_FIELDS, templateId, TAGS);
    }

    @Test
    public void testRenderPlainText() {
        String expectedOutput = "Hello, Test Headline! This is Test Body. Contact us at Test Contact.";
        String actualOutput = Main.apiRenderPlainText(releaseId);
        assertEquals(expectedOutput, actualOutput);
    }

    @Test
    public void testUpdateField() {
        String newHeadline = "Updated Headline";
        String newBody = "Updated Body";
        String newContact = "Updated Contact";

        Main.apiUpdateField(releaseId, "headline", newHeadline);
        Main.apiUpdateField(releaseId, "body", newBody);
        Main.apiUpdateField(releaseId, "contact", newContact);

        String expectedOutput = "Hello, Updated Headline! This is Updated Body. Contact us at Updated Contact.";
        String actualOutput = Main.apiRenderPlainText(releaseId);
        assertEquals(expectedOutput, actualOutput);
    }

    @Test
    public void testLifecycleTransitions() {
        // Initial state
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Submit from DRAFT to REVIEW
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish from REVIEW to PUBLISHED
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Ensure no further updates allowed
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Should Fail"));
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testVersioning() {
        List<Integer> versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(1, versions.size());

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versions.size());

        Main.apiUpdateField(releaseId, "body", "Updated Body");
        versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versions.size());

        Main.apiUpdateField(releaseId, "contact", "Updated Contact");
        versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(4, versions.size());
    }

    @Test
    public void testSearchByAudience() {
        String anotherTemplateId = Main.apiCreateTemplate("Another Template", "Another template text.");
        String anotherReleaseId = Main.apiCreateRelease("Another Headline", "Another Body", "Another Contact", new HashMap<>(), anotherTemplateId, Set.of("tag2", "tag3"));

        List<String> matchingIds = Main.apiSearchByAudience(TAGS, false);
        assertEquals(2, matchingIds.size());

        List<String> matchingIdsAll = Main.apiSearchByAudience(TAGS, true);
        assertEquals(1, matchingIdsAll.size());
        assertEquals(releaseId, matchingIdsAll.get(0));
    }
}