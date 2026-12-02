import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private static final String TEMPLATE_NAME = "Test Template";
    private static final String TEMPLATE_TEXT = "{headline}\n{body}\nContact: {contact}";
    private static final String HEADLINE = "Test Headline";
    private static final String BODY = "Test Body";
    private static final String CONTACT = "Test Contact";
    private static final String CUSTOM_FIELD_KEY = "customKey";
    private static final String CUSTOM_FIELD_VALUE = "customValue";

    private String templateId;
    private String releaseId;

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
        templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        Map<String, String> customFields = new HashMap<>();
        customFields.put(CUSTOM_FIELD_KEY, CUSTOM_FIELD_VALUE);
        Set<String> tags = new HashSet<>();
        tags.add("testTag");
        releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields, templateId, tags);
    }

    @Test
    public void testBootstrapAndRendering() {
        String expectedOutput = HEADLINE + "\n" + BODY + "\nContact: " + CONTACT;
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals(expectedOutput, renderedText);

        // Update a field and check if the rendered text changes accordingly
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        expectedOutput = "Updated Headline\n" + BODY + "\nContact: " + CONTACT;
        renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals(expectedOutput, renderedText);

        // Ensure unknown placeholders remain unchanged
        String templateWithUnknownPlaceholder = "{unknown}\n{headline}\n{body}\nContact: {contact}";
        templateId = Main.apiCreateTemplate("Template With Unknown Placeholder", templateWithUnknownPlaceholder);
        releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, new HashMap<>(), templateId, new HashSet<>());
        String renderedWithUnknownPlaceholder = Main.apiRenderPlainText(releaseId);
        assertEquals("{unknown}\n" + HEADLINE + "\n" + BODY + "\nContact: " + CONTACT, renderedWithUnknownPlaceholder);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Initial state should be DRAFT
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Submitting the release should change the state to REVIEW
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publishing the release should change the state to PUBLISHED
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Updating fields in a PUBLISHED release should throw an exception
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "Should Fail"));

        // Versioning should work correctly
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1), versionNumbers);

        // Update fields and check versioning again
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2), versionNumbers);
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        Set<String> tagsForSearch = new HashSet<>();
        tagsForSearch.add("testTag");

        // Searching with matchAll=false should return the release
        List<String> results = Main.apiSearchByAudience(tagsForSearch, false);
        assertEquals(List.of(releaseId), results);

        // Searching with matchAll=true should also return the release
        results = Main.apiSearchByAudience(tagsForSearch, true);
        assertEquals(List.of(releaseId), results);

        // Adding another tag and searching with matchAll=true should not return the release
        Set<String> additionalTags = new HashSet<>();
        additionalTags.add("testTag");
        additionalTags.add("anotherTag");
        results = Main.apiSearchByAudience(additionalTags, true);
        assertTrue(results.isEmpty());

        // Creating another release with both tags and searching with matchAll=true should return both releases
        Map<String, String> customFields = new HashMap<>();
        customFields.put(CUSTOM_FIELD_KEY, CUSTOM_FIELD_VALUE);
        Set<String> anotherReleaseTags = new HashSet<>();
        anotherReleaseTags.add("testTag");
        anotherReleaseTags.add("anotherTag");
        String anotherReleaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields, templateId, anotherReleaseTags);
        results = Main.apiSearchByAudience(additionalTags, true);
        assertEquals(List.of(releaseId, anotherReleaseId), results);
    }
}