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
    private static final String TEMPLATE_TEXT = "This is a ${placeholder} test.";
    private static final String HEADLINE = "Test Headline";
    private static final String BODY = "Test Body";
    private static final String CONTACT = "Test Contact";
    private static final String FIELD_KEY = "placeholder";
    private static final String FIELD_VALUE = "real";

    private String templateId;
    private String releaseId;

    @BeforeEach
    public void setup() {
        Main.resetInMemoryStore();
        templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        Map<String, String> customFields = new HashMap<>();
        customFields.put(FIELD_KEY, FIELD_VALUE);
        Set<String> tags = new HashSet<>();
        tags.add("test");
        releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields, templateId, tags);
    }

    @Test
    public void testDeterministicInitialization() {
        assertEquals(State.DRAFT.toString(), Main.apiGetState(releaseId));
        assertEquals(List.of(1), Main.apiGetVersionNumbers(releaseId));
        assertTrue(Main.apiSearchByAudience(Set.of("test"), true).contains(releaseId));
        assertTrue(Main.apiSearchByAudience(Set.of("nonexistent"), false).isEmpty());
    }

    @Test
    public void testValidationAndPlaceholderSubstitution() {
        assertThrows(IllegalArgumentException.class, () ->
                Main.apiCreateRelease("", BODY, CONTACT, new HashMap<>(), templateId, Set.of()));
        assertThrows(IllegalArgumentException.class, () ->
                Main.apiCreateRelease(HEADLINE, "", CONTACT, new HashMap<>(), templateId, Set.of()));
        assertThrows(IllegalArgumentException.class, () ->
                Main.apiCreateRelease(HEADLINE, BODY, "", new HashMap<>(), templateId, Set.of()));

        assertEquals("This is a real test.", Main.apiRenderPlainText(releaseId));
        Main.apiUpdateField(releaseId, FIELD_KEY, "updated");
        assertEquals("This is a updated test.", Main.apiRenderPlainText(releaseId));
        assertEquals(List.of(1, 2), Main.apiGetVersionNumbers(releaseId));
    }

    @Test
    public void testLifecycleTransitionsAndVersioningBehavior() {
        Main.apiSubmit(releaseId);
        assertEquals(State.REVIEW.toString(), Main.apiGetState(releaseId));
        Main.apiPublish(releaseId);
        assertEquals(State.PUBLISHED.toString(), Main.apiGetState(releaseId));

        assertThrows(IllegalArgumentException.class, () ->
                Main.apiSubmit(releaseId));
        assertThrows(IllegalArgumentException.class, () ->
                Main.apiPublish(releaseId));
        assertThrows(IllegalArgumentException.class, () ->
                Main.apiUpdateField(releaseId, FIELD_KEY, "shouldFail"));
        assertEquals(List.of(1, 2, 3), Main.apiGetVersionNumbers(releaseId));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        String anotherReleaseId = Main.apiCreateRelease(
                "Another Headline",
                "Another Body",
                "Another Contact",
                Map.of("anotherPlaceholder", "anotherValue"),
                templateId,
                Set.of("test", "anotherTag"));

        assertTrue(Main.apiSearchByAudience(Set.of("test"), true).contains(releaseId));
        assertTrue(Main.apiSearchByAudience(Set.of("test"), true).contains(anotherReleaseId));
        assertTrue(Main.apiSearchByAudience(Set.of("test", "anotherTag"), true).contains(anotherReleaseId));
        assertFalse(Main.apiSearchByAudience(Set.of("test", "anotherTag"), true).contains(releaseId));
        assertTrue(Main.apiSearchByAudience(Set.of("nonexistent"), false).isEmpty());
        assertTrue(Main.apiSearchByAudience(Set.of("test"), false).contains(releaseId));
        assertTrue(Main.apiSearchByAudience(Set.of("test"), false).contains(anotherReleaseId));
        assertTrue(Main.apiSearchByAudience(Set.of("test", "anotherTag"), false).contains(releaseId));
        assertTrue(Main.apiSearchByAudience(Set.of("test", "anotherTag"), false).contains(anotherReleaseId));
    }
}