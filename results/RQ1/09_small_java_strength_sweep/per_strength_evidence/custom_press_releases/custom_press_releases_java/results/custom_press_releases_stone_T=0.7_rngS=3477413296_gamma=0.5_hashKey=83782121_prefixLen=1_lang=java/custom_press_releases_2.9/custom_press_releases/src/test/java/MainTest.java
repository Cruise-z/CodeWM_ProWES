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
    private static final String TEMPLATE_TEXT = "Dear ${customer},\n" +
            "We are excited to announce the launch of ${productName}!\n" +
            "For more information, contact us at ${contact}.";

    private static final String HEADLINE = "New Product Launch!";
    private static final String BODY = "Discover our newest product today.";
    private static final String CONTACT = "info@example.com";

    private static final String CUSTOM_FIELD_KEY = "customer";
    private static final String CUSTOM_FIELD_VALUE = "Jane Doe";

    private static final String PRODUCT_NAME_CUSTOM_FIELD_KEY = "productName";
    private static final String PRODUCT_NAME_CUSTOM_FIELD_VALUE = "Super Widget";

    private static final String TEMPLATE_ID = "1";
    private static final String RELEASE_ID = "1";

    private static final Set<String> TAGS = new HashSet<>(Set.of("launch", "new product"));

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        assertEquals(TEMPLATE_ID, templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put(CUSTOM_FIELD_KEY, CUSTOM_FIELD_VALUE);
        customFields.put(PRODUCT_NAME_CUSTOM_FIELD_KEY, PRODUCT_NAME_CUSTOM_FIELD_VALUE);

        String releaseId = Main.apiCreateRelease(
                HEADLINE, BODY, CONTACT, customFields, templateId, TAGS);
        assertEquals(RELEASE_ID, releaseId);
    }

    @Test
    public void testDeterministicInitialization() {
        assertNotNull(Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT));
        assertNotNull(Main.apiCreateRelease(
                HEADLINE, BODY, CONTACT, new HashMap<>(), TEMPLATE_ID, TAGS));
    }

    @Test
    public void testValidationAndPlaceholderSubstitution() {
        assertThrows(IllegalArgumentException.class, () ->
                Main.apiCreateRelease("", BODY, CONTACT, new HashMap<>(), TEMPLATE_ID, TAGS));

        assertThrows(IllegalArgumentException.class, () ->
                Main.apiCreateRelease(HEADLINE, "", CONTACT, new HashMap<>(), TEMPLATE_ID, TAGS));

        assertThrows(IllegalArgumentException.class, () ->
                Main.apiCreateRelease(HEADLINE, BODY, "", new HashMap<>(), TEMPLATE_ID, TAGS));

        String renderedText = Main.apiRenderPlainText(RELEASE_ID);
        assertEquals(String.format("Dear %s,\n" +
                "We are excited to announce the launch of %s!\n" +
                "For more information, contact us at %s.", 
                CUSTOM_FIELD_VALUE, PRODUCT_NAME_CUSTOM_FIELD_VALUE, CONTACT), 
                renderedText);
    }

    @Test
    public void testLifecycleTransitionsAndVersioningBehavior() {
        Main.apiSubmit(RELEASE_ID);
        assertEquals("REVIEW", Main.apiGetState(RELEASE_ID));

        Main.apiPublish(RELEASE_ID);
        assertEquals("PUBLISHED", Main.apiGetState(RELEASE_ID));

        assertThrows(IllegalArgumentException.class, () -> 
                Main.apiSubmit(RELEASE_ID));

        assertThrows(IllegalArgumentException.class, () -> 
                Main.apiPublish(RELEASE_ID));

        assertThrows(IllegalArgumentException.class, () -> 
                Main.apiUpdateField(RELEASE_ID, "headline", "Updated Headline"));

        Main.resetInMemoryStore();
        TEMPLATE_ID = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        RELEASE_ID = Main.apiCreateRelease(
                HEADLINE, BODY, CONTACT, new HashMap<>(), TEMPLATE_ID, TAGS);

        Main.apiUpdateField(RELEASE_ID, "headline", "Updated Headline");
        Main.apiSubmit(RELEASE_ID);
        Main.apiPublish(RELEASE_ID);

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(RELEASE_ID);
        assertEquals(3, versionNumbers.size());
        assertTrue(versionNumbers.contains(1));
        assertTrue(versionNumbers.contains(2));
        assertTrue(versionNumbers.contains(3));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        String anotherTemplateId = Main.apiCreateTemplate("Another Template", "Another template text.");
        assertEquals("2", anotherTemplateId);

        String anotherReleaseId = Main.apiCreateRelease(
                "Another Headline", "Another Body", "another_contact@example.com", new HashMap<>(), anotherTemplateId, Set.of("event", "product"));
        assertEquals("2", anotherReleaseId);

        Set<String> searchTags = new HashSet<>(Set.of("product"));
        List<String> matchingReleasesOr = Main.apiSearchByAudience(searchTags, false);
        assertEquals(2, matchingReleasesOr.size());

        List<String> matchingReleasesAnd = Main.apiSearchByAudience(searchTags, true);
        assertEquals(1, matchingReleasesAnd.size());

        searchTags = new HashSet<>(Set.of("launch", "product"));
        matchingReleasesAnd = Main.apiSearchByAudience(searchTags, true);
        assertEquals(1, matchingReleasesAnd.size());

        searchTags = new HashSet<>(Set.of("launch", "event"));
        matchingReleasesAnd = Main.apiSearchByAudience(searchTags, true);
        assertEquals(0, matchingReleasesAnd.size());

        searchTags = new HashSet<>(Set.of("nonexistent"));
        matchingReleasesOr = Main.apiSearchByAudience(searchTags, false);
        assertEquals(0, matchingReleasesOr.size());

        matchingReleasesAnd = Main.apiSearchByAudience(searchTags, true);
        assertEquals(0, matchingReleasesAnd.size());
    }
}