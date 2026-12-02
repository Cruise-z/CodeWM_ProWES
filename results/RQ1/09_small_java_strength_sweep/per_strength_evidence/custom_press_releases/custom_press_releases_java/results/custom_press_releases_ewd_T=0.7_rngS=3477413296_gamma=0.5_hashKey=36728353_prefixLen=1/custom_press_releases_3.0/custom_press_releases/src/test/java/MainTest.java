import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class MainTest {

    private final String TEMPLATE_NAME = "Test Template";
    private final String TEMPLATE_TEXT = "Headline: {{headline}}\nBody: {{body}}\nContact: {{contact}}\nCustom: {{custom}}";
    private final String RELEASE_HEADLINE = "Test Headline";
    private final String RELEASE_BODY = "Test Body";
    private final String RELEASE_CONTACT = "Test Contact";
    private final String CUSTOM_FIELD_KEY = "custom";
    private final String CUSTOM_FIELD_VALUE = "Custom Value";
    private final String TEMPLATE_ID = "template_1";
    private final String RELEASE_ID = "release_1";

    private final Set<String> TAGS = new HashSet<>();
    private final Map<String, String> CUSTOM_FIELDS = new HashMap<>();

    @BeforeEach
    public void setUp() {
        TAGS.add("tag1");
        TAGS.add("tag2");
        CUSTOM_FIELDS.put(CUSTOM_FIELD_KEY, CUSTOM_FIELD_VALUE);
    }

    @Test
    public void testInitializationAndRendering() {
        Main.main(new String[]{});
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        String releaseId = Main.apiCreateRelease(RELEASE_HEADLINE, RELEASE_BODY, RELEASE_CONTACT, CUSTOM_FIELDS, templateId, TAGS);

        assertEquals(TEMPLATE_ID, templateId);
        assertEquals(RELEASE_ID, releaseId);

        String renderedText = Main.apiRenderPlainText(releaseId);
        String expectedOutput = String.format("Headline: %s\nBody: %s\nContact: %s\nCustom: %s",
                                             RELEASE_HEADLINE, RELEASE_BODY, RELEASE_CONTACT, CUSTOM_FIELD_VALUE);

        assertEquals(expectedOutput, renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        Main.main(new String[]{});
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        String releaseId = Main.apiCreateRelease(RELEASE_HEADLINE, RELEASE_BODY, RELEASE_CONTACT, CUSTOM_FIELDS, templateId, TAGS);

        // Update fields
        String newHeadline = "Updated Headline";
        String newBody = "Updated Body";
        String newContact = "Updated Contact";

        Main.apiUpdateField(releaseId, "headline", newHeadline);
        Main.apiUpdateField(releaseId, "body", newBody);
        Main.apiUpdateField(releaseId, "contact", newContact);
        Main.apiUpdateField(releaseId, CUSTOM_FIELD_KEY, "Updated Custom Value");

        List<Integer> versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versions.size()); // Initial + 3 updates

        // Check if state transitions work correctly
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Ensure that updates are rejected after publishing
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Another New Headline");
        });

        assertTrue(exception.getMessage().contains("Cannot update fields for a published release"));

        exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(releaseId);
        });

        assertTrue(exception.getMessage().contains("Cannot publish a release that is not in REVIEW state"));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        Main.main(new String[]{});

        Set<String> tags1 = new HashSet<>();
        tags1.add("tagA");
        tags1.add("tagB");

        Set<String> tags2 = new HashSet<>();
        tags2.add("tagB");
        tags2.add("tagC");

        Set<String> tags3 = new HashSet<>();
        tags3.add("tagA");

        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        
        String releaseId1 = Main.apiCreateRelease(RELEASE_HEADLINE, RELEASE_BODY, RELEASE_CONTACT, CUSTOM_FIELDS, templateId, tags1);
        String releaseId2 = Main.apiCreateRelease(RELEASE_HEADLINE, RELEASE_BODY, RELEASE_CONTACT, CUSTOM_FIELDS, templateId, tags2);
        String releaseId3 = Main.apiCreateRelease(RELEASE_HEADLINE, RELEASE_BODY, RELEASE_CONTACT, CUSTOM_FIELDS, templateId, tags3);

        List<String> matchedReleasesOr = Main.apiSearchByAudience(tags2, false);
        assertTrue(matchedReleasesOr.containsAll(List.of(releaseId1, releaseId2))); // Matches both with tagB

        List<String> matchedReleasesAnd = Main.apiSearchByAudience(tags2, true);
        assertTrue(matchedReleasesAnd.containsAll(List.of(releaseId2))); // Matches only the release with both tagB and tagC
    }
}