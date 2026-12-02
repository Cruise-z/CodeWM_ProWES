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
    public void testAudienceTagSearchSemantics() {
        // Create another release with different tag
        Set<String> differentTags = new HashSet<>();
        differentTags.add("urgent");

        Main.apiCreateRelease(
                "Different Headline",
                "Different Body",
                "different@example.com",
                new HashMap<>(),
                templateId,
                differentTags);

        // AND search
        assertEquals(List.of(releaseId), Main.apiSearchByAudience(Set.of(TAG, "nonexistent"), true));
        assertEquals(List.of(releaseId), Main.apiSearchByAudience(Set.of(TAG), true));
        assertTrue(Main.apiSearchByAudience(Set.of(TAG, "urgent"), true).isEmpty());

        // OR search
        assertEquals(List.of(releaseId), Main.apiSearchByAudience(Set.of(TAG, "nonexistent"), false));
        assertEquals(List.of(releaseId), Main.apiSearchByAudience(Set.of(TAG), false));
        assertEquals(List.of(2), Main.apiSearchByAudience(Set.of("urgent"), false));
    }
}