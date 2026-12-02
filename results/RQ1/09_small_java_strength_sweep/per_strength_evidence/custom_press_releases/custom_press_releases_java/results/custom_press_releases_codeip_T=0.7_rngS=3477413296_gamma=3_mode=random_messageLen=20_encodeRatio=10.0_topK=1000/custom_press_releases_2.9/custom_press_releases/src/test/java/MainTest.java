import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private static final String TEMPLATE_NAME = "Test Template";
    private static final String TEMPLATE_TEXT = "Hello ${headline}, here is the ${body} and contact ${contact}";
    private static final String HEADLINE = "Important Update";
    private static final String BODY = "Please see the details below";
    private static final String CONTACT = "contact@example.com";
    private static final String CUSTOM_FIELD_KEY = "location";
    private static final String CUSTOM_FIELD_VALUE = "New York";
    private static final String TAG = "important";
    private static final String UPDATED_HEADLINE = "Urgent Update";

    private String templateId;
    private String releaseId;

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
        templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);

        Map<String, String> customFields = new HashMap<>();
        customFields.put(CUSTOM_FIELD_KEY, CUSTOM_FIELD_VALUE);

        Set<String> tags = new HashSet<>();
        tags.add(TAG);

        releaseId = Main.apiCreateRelease(
                HEADLINE,
                BODY,
                CONTACT,
                customFields,
                templateId,
                tags);
    }

    @Test
    public void testBootstrapAndRendering() {
        assertEquals(State.DRAFT.toString(), Main.apiGetState(releaseId));
        assertEquals(List.of(1), Main.apiGetVersionNumbers(releaseId));

        String expectedRenderedText = String.format(
                TEMPLATE_TEXT.replaceAll("\\$\\{headline\\}", HEADLINE)
                        .replaceAll("\\$\\{body\\}", BODY)
                        .replaceAll("\\$\\{contact\\}", CONTACT),
                CUSTOM_FIELD_VALUE);

        assertEquals(expectedRenderedText, Main.apiRenderPlainText(releaseId));
    }

    @Test
    public void testLifecycleAndVersioning() {
        Main.apiUpdateField(releaseId, "headline", UPDATED_HEADLINE);
        assertEquals(List.of(1, 2), Main.apiGetVersionNumbers(releaseId));
        assertEquals(State.DRAFT.toString(), Main.apiGetState(releaseId));

        Main.apiSubmit(releaseId);
        assertEquals(State.REVIEW.toString(), Main.apiGetState(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", HEADLINE));

        Main.apiPublish(releaseId);
        assertEquals(State.PUBLISHED.toString(), Main.apiGetState(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
    }

    @Test
    public void testTagSearchSemantics() {
        // Create another release with different tags for testing search
        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("location", "San Francisco");

        Set<String> tags2 = new HashSet<>();
        tags2.add("urgent");

        String releaseId2 = Main.apiCreateRelease(
                "Another Release",
                "More information",
                "contact@anotherexample.com",
                customFields2,
                templateId,
                tags2);

        // AND search
        Set<String> andSearchTags = new HashSet<>();
        andSearchTags.add(TAG);
        andSearchTags.add("urgent");

        assertTrue(Main.apiSearchByAudience(andSearchTags, true).isEmpty());

        // OR search
        Set<String> orSearchTags = new HashSet<>();
        orSearchTags.add(TAG);
        orSearchTags.add("urgent");

        assertEquals(Set.of(releaseId, releaseId2), new HashSet<>(Main.apiSearchByAudience(orSearchTags, false)));
    }
}