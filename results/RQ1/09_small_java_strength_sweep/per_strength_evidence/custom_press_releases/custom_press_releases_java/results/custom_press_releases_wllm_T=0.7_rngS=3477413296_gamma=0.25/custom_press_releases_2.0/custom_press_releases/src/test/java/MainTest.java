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
    private static final String TEMPLATE_TEXT = "Headline: {headline}\nBody: {body}\nContact: {contact}";
    private static final String HEADLINE = "Test Headline";
    private static final String BODY = "Test Body";
    private static final String CONTACT = "Test Contact";
    private static final Set<String> TAGS = new HashSet<>(List.of("tag1", "tag2"));
    private static final Map<String, String> CUSTOM_FIELDS = new HashMap<>();

    private String templateId;
    private String releaseId;

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
        templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, CUSTOM_FIELDS, templateId, TAGS);
    }

    @Test
    public void testInitializationAndRendering() {
        String renderedText = Main.apiRenderPlainText(releaseId);
        String expectedText = "Headline: Test Headline\nBody: Test Body\nContact: Test Contact";
        assertEquals(expectedText, renderedText);

        // Verify placeholders remain unchanged for unknown keys
        String templateWithUnknownPlaceholder = "Unknown: {unknown}";
        String templateIdWithUnknownPlaceholder = Main.apiCreateTemplate("Unknown Placeholder Template", templateWithUnknownPlaceholder);
        String releaseIdWithUnknownPlaceholder = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, CUSTOM_FIELDS, templateIdWithUnknownPlaceholder, TAGS);
        String renderedTextWithUnknownPlaceholder = Main.apiRenderPlainText(releaseIdWithUnknownPlaceholder);
        String expectedTextWithUnknownPlaceholder = "Unknown: {unknown}";
        assertEquals(expectedTextWithUnknownPlaceholder, renderedTextWithUnknownPlaceholder);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Initial state is DRAFT
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Update fields should create a new version
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "Updated Contact");
        Main.apiUpdateField(releaseId, "customField", "customValue");

        // Verify versions
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3, 4, 5), versionNumbers);

        // Submit to REVIEW
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish to PUBLISHED
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Verify that further updates are rejected in PUBLISHED state
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Update"));

        // Verify invalid transitions
        assertThrows(IllegalArgumentException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        String anotherReleaseId = Main.apiCreateRelease("Another Headline", "Another Body", "Another Contact", CUSTOM_FIELDS, templateId, Set.of("tag2", "tag3"));

        // Search with OR (matchAll=false)
        List<String> orSearchResults = Main.apiSearchByAudience(Set.of("tag1", "tag3"), false);
        assertTrue(orSearchResults.contains(releaseId));
        assertTrue(orSearchResults.contains(anotherReleaseId));
        assertEquals(2, orSearchResults.size());

        // Search with AND (matchAll=true)
        List<String> andSearchResults = Main.apiSearchByAudience(Set.of("tag1", "tag2"), true);
        assertTrue(andSearchResults.contains(releaseId));
        assertFalse(andSearchResults.contains(anotherReleaseId));
        assertEquals(1, andSearchResults.size());

        // Search with non-existing tag
        List<String> nonExistingTagResults = Main.apiSearchByAudience(Set.of("nonExistingTag"), false);
        assertTrue(nonExistingTagResults.isEmpty());
    }
}