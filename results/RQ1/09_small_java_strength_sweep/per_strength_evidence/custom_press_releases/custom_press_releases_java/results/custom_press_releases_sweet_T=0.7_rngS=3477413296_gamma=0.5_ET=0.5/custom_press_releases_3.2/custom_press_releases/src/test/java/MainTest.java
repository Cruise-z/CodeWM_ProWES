import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testDeterministicInitializationAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello {name}, this is your {content}.");
        
        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        customFields.put("content", "notification");
        Set<String> tags = new HashSet<>();
        tags.add("audience1");
        String releaseId = Main.apiCreateRelease("Test Headline", "Sample body", "alice@example.com", customFields, templateId, tags);

        // Render plain-text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Alice, this is your notification.", renderedText);

        // Verify placeholder substitution
        assertTrue(renderedText.contains("Alice"));
        assertTrue(renderedText.contains("notification"));

        // Verify unknown placeholders remain unchanged
        String templateWithUnknownPlaceholder = "Hello {name}, this is your {content}. Contact {unknown}";
        String newTemplateId = Main.apiCreateTemplate("TemplateWithUnknown", templateWithUnknownPlaceholder);
        String newReleaseId = Main.apiCreateRelease("Test Headline", "Sample body", "alice@example.com", customFields, newTemplateId, tags);
        String renderedTextWithUnknown = Main.apiRenderPlainText(newReleaseId);
        assertEquals("Hello Alice, this is your notification. Contact {unknown}", renderedTextWithUnknown);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello {name}, this is your {content}.");
        
        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        customFields.put("content", "notification");
        Set<String> tags = new HashSet<>();
        tags.add("audience1");
        String releaseId = Main.apiCreateRelease("Test Headline", "Sample body", "alice@example.com", customFields, templateId, tags);

        // Verify initial state is DRAFT
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "customField", "customValue");

        // Verify version snapshotting
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versionNumbers.size());

        // Submit to REVIEW
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish to PUBLISHED
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Verify update rejection in PUBLISHED state
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Another Headline");
        });
        assertEquals("Release can only be submitted when it's in DRAFT state.", exception.getMessage());

        // Verify transition rejection
        String invalidSubmitExceptionMessage = "Release can only be submitted when it's in DRAFT state.";
        String invalidPublishExceptionMessage = "Release can only be published when it's in REVIEW state.";

        // Trying to submit a RELEASE from REVIEW
        String newReleaseId = Main.apiCreateRelease("Test Headline", "Sample body", "alice@example.com", customFields, templateId, tags);
        Main.apiSubmit(newReleaseId);
        Main.apiSubmit(newReleaseId);
        assertEquals(invalidSubmitExceptionMessage, assertThrows(IllegalArgumentException.class, () -> Main.apiSubmit(newReleaseId)).getMessage());

        // Trying to publish a RELEASE from DRAFT
        newReleaseId = Main.apiCreateRelease("Test Headline", "Sample body", "alice@example.com", customFields, templateId, tags);
        Main.apiPublish(newReleaseId);
        assertEquals(invalidPublishExceptionMessage, assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(newReleaseId)).getMessage());
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create templates and releases with tags
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        customFields.put("content", "notification");

        Set<String> tags1 = new HashSet<>();
        tags1.add("tag1");
        tags1.add("tag2");
        String releaseId1 = Main.apiCreateRelease("Headline1", "Body1", "alice@example.com", customFields, Main.apiCreateTemplate("Template1", "Hello {name}"), tags1);

        Set<String> tags2 = new HashSet<>();
        tags2.add("tag2");
        tags2.add("tag3");
        String releaseId2 = Main.apiCreateRelease("Headline2", "Body2", "bob@example.com", customFields, Main.apiCreateTemplate("Template2", "Hello {name}"), tags2);

        Set<String> tags3 = new HashSet<>();
        tags3.add("tag1");
        String releaseId3 = Main.apiCreateRelease("Headline3", "Body3", "charlie@example.com", customFields, Main.apiCreateTemplate("Template3", "Hello {name}"), tags3);

        // Search with matchAll=false (OR semantics)
        List<String> orSearchResult = Main.apiSearchByAudience(tags1, false);
        assertEquals(3, orSearchResult.size());

        // Search with matchAll=true (AND semantics)
        List<String> andSearchResult = Main.apiSearchByAudience(tags1, true);
        assertEquals(1, andSearchResult.size());
        assertEquals(releaseId1, andSearchResult.get(0));

        // Search with no matches
        Set<String> nonExistentTags = new HashSet<>();
        nonExistentTags.add("nonExistentTag");
        List<String> noMatchResult = Main.apiSearchByAudience(nonExistentTags, true);
        assertTrue(noMatchResult.isEmpty());

        // Search with matchAll=false and multiple matches
        Set<String> multiMatchTags = new HashSet<>();
        multiMatchTags.add("tag2");
        List<String> multiMatchResult = Main.apiSearchByAudience(multiMatchTags, false);
        assertEquals(2, multiMatchResult.size());

        // Search with matchAll=true and multiple matches
        multiMatchTags.add("tag3");
        List<String> multiMatchAllResult = Main.apiSearchByAudience(multiMatchTags, true);
        assertEquals(1, multiMatchAllResult.size());
        assertEquals(releaseId2, multiMatchAllResult.get(0));
    }
}