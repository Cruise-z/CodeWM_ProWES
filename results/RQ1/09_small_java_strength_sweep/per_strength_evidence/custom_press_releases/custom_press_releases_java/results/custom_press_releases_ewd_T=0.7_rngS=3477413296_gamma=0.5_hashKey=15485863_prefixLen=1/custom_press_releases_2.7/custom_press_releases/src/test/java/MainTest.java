import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

public class MainTest {

    @BeforeEach
    void setup() {
        Main.resetInMemoryStore();
    }

    @Test
    void testBootstrapAndRendering() {
        String templateId = Main.apiCreateTemplate("Sample Template", "{headline}\n{body}\nContact us at {contact}");
        String releaseId = Main.apiCreateRelease("Hello World", "This is a sample release.", "info@example.com", Collections.emptyMap(), templateId, Collections.emptySet());
        Main.apiUpdateField(releaseId, "headline", "Greetings!");
        Main.apiUpdateField(releaseId, "body", "Welcome to the new release!");
        Main.apiUpdateField(releaseId, "contact", "support@example.com");

        String rendered = Main.apiRenderPlainText(releaseId);
        Assertions.assertEquals("Greetings!\nWelcome to the new release!\nContact us at support@example.com", rendered);
    }

    @Test
    void testLifecycleAndVersioning() {
        String templateId = Main.apiCreateTemplate("Sample Template", "{headline}\n{body}\nContact us at {contact}");
        String releaseId = Main.apiCreateRelease("Hello World", "This is a sample release.", "info@example.com", Collections.emptyMap(), templateId, Collections.emptySet());
        
        // Update to create initial version
        Main.apiUpdateField(releaseId, "headline", "Initial Headline");
        Main.apiSubmit(releaseId);
        
        // Update to create second version
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiPublish(releaseId);

        Assertions.assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        Assertions.assertEquals(Arrays.asList(1, 2), versionNumbers);

        Executable publishFromDraft = () -> Main.apiPublish(releaseId);
        Executable updateAfterPublish = () -> Main.apiUpdateField(releaseId, "headline", "Greetings!");
        Executable publishAgain = () -> Main.apiPublish(releaseId);

        Assertions.assertThrows(IllegalStateException.class, publishFromDraft);
        Assertions.assertThrows(IllegalStateException.class, updateAfterPublish);
        Assertions.assertThrows(IllegalStateException.class, publishAgain);
    }

    @Test
    void testAudienceTagSearch() {
        String templateId1 = Main.apiCreateTemplate("Sample Template 1", "{headline}\n{body}\nContact us at {contact}");
        String templateId2 = Main.apiCreateTemplate("Sample Template 2", "{headline}\n{body}\nContact us at {contact}");
        Main.apiCreateRelease("Release 1", "Body 1", "info@example.com", Collections.emptyMap(), templateId1, Set.of("tag1", "tag2"));
        Main.apiCreateRelease("Release 2", "Body 2", "info@example.com", Collections.emptyMap(), templateId1, Set.of("tag2", "tag3"));
        Main.apiCreateRelease("Release 3", "Body 3", "info@example.com", Collections.emptyMap(), templateId2, Set.of("tag1", "tag3"));

        List<String> matchesOr = Main.apiSearchByAudience(Set.of("tag1"), false);
        List<String> matchesAnd = Main.apiSearchByAudience(Set.of("tag1", "tag2"), true);

        Assertions.assertEquals(2, matchesOr.size());
        Assertions.assertEquals(1, matchesAnd.size());
    }
}