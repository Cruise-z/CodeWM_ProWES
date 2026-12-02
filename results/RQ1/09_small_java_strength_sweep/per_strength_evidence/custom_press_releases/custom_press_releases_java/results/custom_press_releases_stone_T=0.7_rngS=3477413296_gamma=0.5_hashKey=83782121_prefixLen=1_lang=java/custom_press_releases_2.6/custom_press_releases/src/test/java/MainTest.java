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
    private static final String BODY = "Our new product, SuperWidget, is now available.";
    private static final String CONTACT = "info@example.com";

    private static final String CUSTOM_FIELD_KEY = "customer";
    private static final String CUSTOM_FIELD_VALUE = "Jane Doe";
    private static final String UPDATED_CUSTOM_FIELD_VALUE = "John Doe";

    private static final String PRODUCT_NAME_KEY = "productName";
    private static final String PRODUCT_NAME_VALUE = "SuperWidget";

    private static final String TEMPLATE_ID = "1";
    private static final String RELEASE_ID = "1";

    private static final Set<String> TAGS = new HashSet<>(Set.of("new", "product", "launch"));
    private static final Set<String> MATCH_ALL_TAGS = new HashSet<>(Set.of("new", "product"));
    private static final Set<String> MATCH_ANY_TAGS = new HashSet<>(Set.of("new", "event"));

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testCreateTemplateAndRelease() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put(CUSTOM_FIELD_KEY, CUSTOM_FIELD_VALUE);
        customFields.put(PRODUCT_NAME_KEY, PRODUCT_NAME_VALUE);

        String releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields, templateId, TAGS);
        assertNotNull(releaseId);
    }

    @Test
    public void testRenderPlainText() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put(CUSTOM_FIELD_KEY, CUSTOM_FIELD_VALUE);
        customFields.put(PRODUCT_NAME_KEY, PRODUCT_NAME_VALUE);

        String releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields, templateId, TAGS);
        assertNotNull(releaseId);

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Dear Jane Doe,\n" +
                "We are excited to announce the launch of SuperWidget!\n" +
                "For more information, contact us at info@example.com.", renderedText);
    }

    @Test
    public void testUpdateField() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put(CUSTOM_FIELD_KEY, CUSTOM_FIELD_VALUE);
        customFields.put(PRODUCT_NAME_KEY, PRODUCT_NAME_VALUE);

        String releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields, templateId, TAGS);
        assertNotNull(releaseId);

        Main.apiUpdateField(releaseId, CUSTOM_FIELD_KEY, UPDATED_CUSTOM_FIELD_VALUE);
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Dear John Doe,\n" +
                "We are excited to announce the launch of SuperWidget!\n" +
                "For more information, contact us at info@example.com.", renderedText);
    }

    @Test
    public void testLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put(CUSTOM_FIELD_KEY, CUSTOM_FIELD_VALUE);
        customFields.put(PRODUCT_NAME_KEY, PRODUCT_NAME_VALUE);

        String releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields, templateId, TAGS);
        assertNotNull(releaseId);

        assertEquals("DRAFT", Main.apiGetState(releaseId));
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        assertThrows(IllegalArgumentException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(releaseId));
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, CUSTOM_FIELD_KEY, UPDATED_CUSTOM_FIELD_VALUE));
    }

    @Test
    public void testVersionHistory() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put(CUSTOM_FIELD_KEY, CUSTOM_FIELD_VALUE);
        customFields.put(PRODUCT_NAME_KEY, PRODUCT_NAME_VALUE);

        String releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields, templateId, TAGS);
        assertNotNull(releaseId);

        Main.apiUpdateField(releaseId, CUSTOM_FIELD_KEY, UPDATED_CUSTOM_FIELD_VALUE);
        Main.apiUpdateField(releaseId, PRODUCT_NAME_KEY, "GigaWidget");

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versionNumbers.size());
        assertEquals(List.of(1, 2, 3), versionNumbers);
    }

    @Test
    public void testAudienceTagSearch() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put(CUSTOM_FIELD_KEY, CUSTOM_FIELD_VALUE);
        customFields.put(PRODUCT_NAME_KEY, PRODUCT_NAME_VALUE);

        String releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields, templateId, TAGS);
        assertNotNull(releaseId);

        String anotherReleaseId = Main.apiCreateRelease(
                "Event Update", "Annual event details will be shared soon.", "events@example.com",
                Map.of(), templateId, Set.of("event", "annual")
        );
        assertNotNull(anotherReleaseId);

        List<String> matchingReleases = Main.apiSearchByAudience(MATCH_ALL_TAGS, true);
        assertEquals(1, matchingReleases.size());
        assertTrue(matchingReleases.contains(releaseId));
        assertFalse(matchingReleases.contains(anotherReleaseId));

        matchingReleases = Main.apiSearchByAudience(MATCH_ANY_TAGS, false);
        assertEquals(2, matchingReleases.size());
        assertTrue(matchingReleases.contains(releaseId));
        assertTrue(matchingReleases.contains(anotherReleaseId));
    }
}