import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static java.util.Collections.emptyMap;
import static java.util.Collections.emptySet;
import static java.util.Collections.singleton;
import static java.util.Collections.singletonMap;
import static java.util.Collections.singletonList;
import static java.util.Arrays.asSet;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    private final String TEMPLATE_NAME = "Sample Template";
    private final String TEMPLATE_TEXT = "Hello {{name}}, {{content}}. Contact: {{contact}}";
    private final String HEADLINE = "Press Release Headline";
    private final String BODY = "This is the body of the press release.";
    private final String CONTACT = "contact@example.com";

    private final String TEMPLATE_ID;
    private final String RELEASE_ID;

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
        TEMPLATE_ID = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        RELEASE_ID = Main.apiCreateRelease(
                HEADLINE, BODY, CONTACT, emptyMap(), TEMPLATE_ID, emptySet()
        );
    }

    @Test
    public void testInitializationAndRendering() {
        String renderedText = Main.apiRenderPlainText(RELEASE_ID);
        String expectedOutput = String.format("Hello %s, %s. Contact: %s", "", BODY, CONTACT);
        assertEquals(expectedOutput, renderedText);

        String newTemplateName = "Another Template";
        String newTemplateText = "Welcome {{name}}, {{content}}. Call us: {{contact}}";
        String newTemplateId = Main.apiCreateTemplate(newTemplateName, newTemplateText);

        String newReleaseId = Main.apiCreateRelease(
                HEADLINE, BODY, CONTACT, emptyMap(), newTemplateId, emptySet()
        );

        String newRenderedText = Main.apiRenderPlainText(newReleaseId);
        String newExpectedOutput = String.format("Welcome %s, %s. Call us: %s", "", BODY, CONTACT);
        assertEquals(newExpectedOutput, newRenderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        String initialHeadline = "Initial Headline";
        String updatedHeadline = "Updated Headline";

        String newReleaseId = Main.apiCreateRelease(
                initialHeadline, BODY, CONTACT, emptyMap(), TEMPLATE_ID, emptySet()
        );

        assertEquals("DRAFT", Main.apiGetState(newReleaseId));
        List<Integer> versions = Main.apiGetVersionNumbers(newReleaseId);
        assertEquals(1, versions.size());

        Main.apiUpdateField(newReleaseId, "headline", updatedHeadline);
        versions = Main.apiGetVersionNumbers(newReleaseId);
        assertEquals(2, versions.size());

        Main.apiSubmit(newReleaseId);
        assertEquals("REVIEW", Main.apiGetState(newReleaseId));

        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(newReleaseId, "body", BODY));

        Main.apiPublish(newReleaseId);
        assertEquals("PUBLISHED", Main.apiGetState(newReleaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(newReleaseId, "headline", BODY));

        versions = Main.apiGetVersionNumbers(newReleaseId);
        assertEquals(2, versions.size());

        List<Integer> expectedVersions = singletonList(2);
        assertEquals(expectedVersions, versions.subList(versions.size() - 1, versions.size()));
    }

    @Test
    public void testTagSearchSemantics() {
        Set<String> tags1 = singleton("tagA");
        Set<String> tags2 = singleton("tagB");
        Set<String> tags3 = asSet("tagA", "tagB");

        String releaseIdWithTags1 = Main.apiCreateRelease(
                HEADLINE, BODY, CONTACT, emptyMap(), TEMPLATE_ID, tags1
        );

        String releaseIdWithTags2 = Main.apiCreateRelease(
                HEADLINE, BODY, CONTACT, emptyMap(), TEMPLATE_ID, tags2
        );

        String releaseIdWithTags3 = Main.apiCreateRelease(
                HEADLINE, BODY, CONTACT, emptyMap(), TEMPLATE_ID, tags3
        );

        List<String> matchingReleaseIds = Main.apiSearchByAudience(asSet("tagA"), true);
        List<String> expectedReleaseIds = singleton(releaseIdWithTags1);
        assertEquals(expectedReleaseIds, matchingReleaseIds);

        List<String> matchingReleaseIdsOr = Main.apiSearchByAudience(asSet("tagA"), false);
        List<String> expectedReleaseIdsOr = Arrays.asList(releaseIdWithTags1, releaseIdWithTags3);
        assertEquals(expectedReleaseIdsOr, matchingReleaseIdsOr);

        List<String> matchingReleaseIdsAnd = Main.apiSearchByAudience(asSet("tagA", "tagB"), true);
        List<String> expectedReleaseIdsAnd = singleton(releaseIdWithTags3);
        assertEquals(expectedReleaseIdsAnd, matchingReleaseIdsAnd);
    }

    @Test
    public void testValidationRules() {
        String invalidHeadline = "Invalid headline!@#";
        String invalidBody = "Invalid body!".repeat(1000);
        String invalidContact = "Invalid @contact.com";

        Set<String> validTags = singleton("valid");

        assertThrows(IllegalArgumentException.class, () ->
                Main.apiCreateRelease(invalidHeadline, BODY, CONTACT, emptyMap(), TEMPLATE_ID, validTags)
        );

        assertThrows(IllegalArgumentException.class, () ->
                Main.apiCreateRelease(HEADLINE, invalidBody, CONTACT, emptyMap(), TEMPLATE_ID, validTags)
        );

        assertThrows(IllegalArgumentException.class, () ->
                Main.apiCreateRelease(HEADLINE, BODY, invalidContact, emptyMap(), TEMPLATE_ID, validTags)
        );

        String newReleaseId = Main.apiCreateRelease(
                HEADLINE, BODY, CONTACT, emptyMap(), TEMPLATE_ID, validTags
        );

        assertThrows(IllegalArgumentException.class, () ->
                Main.apiUpdateField(newReleaseId, "headline", invalidHeadline)
        );

        assertThrows(IllegalArgumentException.class, () ->
                Main.apiUpdateField(newReleaseId, "body", invalidBody)
        );

        assertThrows(IllegalArgumentException.class, () ->
                Main.apiUpdateField(newReleaseId, "contact", invalidContact)
        );

        String customFieldInvalid = invalidBody.substring(0, 50);
        String customFieldKey = "customKey";
        String customFieldVal = "customVal";

        Map<String, String> validCustomFields = singletonMap(customFieldKey, customFieldVal);
        Map<String, String> invalidCustomFieldSize = singletonMap("customKey", customFieldInvalid);
        Map<String, String> invalidCustomFieldContent = singletonMap("customKey", invalidContact);

        String newReleaseId2 = Main.apiCreateRelease(
                HEADLINE, BODY, CONTACT, validCustomFields, TEMPLATE_ID, validTags
        );

        String newReleaseId3 = Main.apiCreateRelease(
                HEADLINE, BODY, CONTACT, invalidCustomFieldSize, TEMPLATE_ID, validTags
        );

        String newReleaseId4 = Main.apiCreateRelease(
                HEADLINE, BODY, CONTACT, invalidCustomFieldContent, TEMPLATE_ID, validTags
        );

        List<String> expectedReleaseIds = singleton(newReleaseId2);
        List<String> matchingReleaseIds = Main.apiSearchByAudience(emptySet(), true);
        assertEquals(expectedReleaseIds, matchingReleaseIds);
    }
}