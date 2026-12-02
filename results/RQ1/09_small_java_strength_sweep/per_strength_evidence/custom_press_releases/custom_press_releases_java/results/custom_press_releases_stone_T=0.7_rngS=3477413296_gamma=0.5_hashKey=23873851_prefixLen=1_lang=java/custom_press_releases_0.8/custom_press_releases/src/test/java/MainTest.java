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
    public void testBootstrapAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}\nCustom: {customField}");
        
        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "Custom Value");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, templateId, Set.of("audience1", "audience2"));
        
        // Render plain-text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Test Headline\nTest Body\nContact: Test Contact\nCustom: Custom Value", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        
        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "Initial Value");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "Initial Contact", customFields, templateId, Set.of("audience1"));
        
        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "customField", "Updated Value");
        
        // Submit and Publish
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);
        
        // Verify state transitions
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));
        
        // Verify versioning
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3), versionNumbers);
        
        // Attempt to update a published release
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline"));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create templates and releases
        String templateId1 = Main.apiCreateTemplate("Template 1", "");
        String templateId2 = Main.apiCreateTemplate("Template 2", "");
        
        Map<String, String> customFields1 = new HashMap<>();
        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "Contact 1", customFields1, templateId1, Set.of("tagA", "tagB"));
        
        Map<String, String> customFields2 = new HashMap<>();
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "Contact 2", customFields2, templateId2, Set.of("tagB", "tagC"));
        
        Map<String, String> customFields3 = new HashMap<>();
        String releaseId3 = Main.apiCreateRelease("Headline 3", "Body 3", "Contact 3", customFields3, templateId2, Set.of("tagA", "tagC"));
        
        // Search with AND semantics
        Set<String> andTags = Set.of("tagA", "tagB");
        List<String> andResults = Main.apiSearchByAudience(andTags, true);
        assertEquals(List.of(releaseId1), andResults);
        
        // Search with OR semantics
        Set<String> orTags = Set.of("tagB", "tagC");
        List<String> orResults = Main.apiSearchByAudience(orTags, false);
        assertEquals(List.of(releaseId1, releaseId2, releaseId3), orResults);
    }
}