import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static java.util.Collections.emptyMap;
import static java.util.Collections.singleton;
import static java.util.Collections.singletonMap;
import static java.util.Collections.unmodifiableSet;
import static java.util.Arrays.asList;
import static java.util.Collections.emptySet;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    private String templateId;
    private String releaseId;

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
        templateId = Main.apiCreateTemplate("Default Template", "{{headline}}\n\n{{body}}\n\n{{contact}}");
        String headline = "Initial Headline";
        String body = "Initial Body";
        String contact = "Initial Contact";
        Map<String, String> customFields = singletonMap("customKey", "customValue");
        Set<String> tags = unmodifiableSet(asList("tag1", "tag2"));
        releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);
    }

    @Test
    public void testRenderPlainText() {
        String expectedOutput = "Initial Headline\n\nInitial Body\n\nInitial Contact";
        String result = Main.apiRenderPlainText(releaseId);
        assertEquals(expectedOutput, result);
    }

    @Test
    public void testLifecycleAndVersioning() {
        String newHeadline = "Updated Headline";
        String newBody = "Updated Body";
        String newContact = "Updated Contact";

        Main.apiUpdateField(releaseId, "headline", newHeadline);
        Main.apiUpdateField(releaseId, "body", newBody);
        Main.apiUpdateField(releaseId, "contact", newContact);
        List<Integer> versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(asList(1, 2, 3), versions);

        Main.apiSubmit(releaseId);
        String stateAfterSubmit = Main.apiGetState(releaseId);
        assertEquals("REVIEW", stateAfterSubmit);

        Main.apiPublish(releaseId);
        String stateAfterPublish = Main.apiGetState(releaseId);
        assertEquals("PUBLISHED", stateAfterPublish);

        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", newHeadline));

        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        String anotherTemplateId = Main.apiCreateTemplate("Another Template", "{{headline}}\n\n{{body}}\n\n{{contact}}");
        String anotherReleaseId = Main.apiCreateRelease("Another Headline", "Another Body", "Another Contact", emptyMap(), anotherTemplateId, unmodifiableSet(asList("tag2", "tag3")));

        List<String> searchResultOr = Main.apiSearchByAudience(singleton("tag2"), false);
        List<String> searchResultAnd = Main.apiSearchByAudience(asList("tag2", "tag3"), true);

        assertEquals(unmodifiableSet(asList(releaseId, anotherReleaseId)), new HashSet<>(searchResultOr));
        assertEquals(unmodifiableSet(singleton(anotherReleaseId)), new HashSet<>(searchResultAnd));
    }

    @Test
    public void testValidation() {
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease(null, "Valid Body", "Valid Contact", emptyMap(), templateId, emptySet()));
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease("Valid Headline", null, "Valid Contact", emptyMap(), templateId, emptySet()));
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease("Valid Headline", "Valid Body", null, emptyMap(), templateId, emptySet()));
    }
}