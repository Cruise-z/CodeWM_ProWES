// src/test/java/MainTest.java

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private static final String TEMPLATE_NAME = "Announcement";
    private static final String TEMPLATE_TEXT = "Hello {name}, {greeting}!";
    private static final String HEADLINE = "New Release Announced";
    private static final String BODY = "Please see the details below for the new software release.";
    private static final String CONTACT = "contact@example.com";
    private static final Map<String, String> CUSTOM_FIELDS = new HashMap<>();
    private static final Set<String> TAGS = new HashSet<>();

    @BeforeEach
    void setUp() {
        CUSTOM_FIELDS.put("name", "Alice");
        CUSTOM_FIELDS.put("greeting", "welcome to our new version");
        TAGS.add("software");
        TAGS.add("new");
        Main.resetInMemoryStore();
    }

    @Test
    void testTemplateCreationAndUsage() {
        // Create a template
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        assertNotNull(templateId);
        assertEquals("T1", templateId);

        // Create a release using the template
        String releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, CUSTOM_FIELDS, templateId, TAGS);
        assertNotNull(releaseId);
        assertEquals("R1", releaseId);

        // Render the release
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Alice, welcome to our new version!", renderedText);

        // Update a field and create a snapshot
        Main.apiUpdateField(releaseId, "greeting", "welcome to the enhanced version");
        renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Alice, welcome to the enhanced version!", renderedText);

        // Verify version numbers
        assertEquals(List.of(1, 2), Main.apiGetVersionNumbers(releaseId));
    }

    @Test
    void testLifecycleTransitions() {
        // Create a template
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        assertNotNull(templateId);
        assertEquals("T1", templateId);

        // Create a release using the template
        String releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, CUSTOM_FIELDS, templateId, TAGS);
        assertNotNull(releaseId);
        assertEquals("R1", releaseId);
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Transition to REVIEW
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Transition to PUBLISHED
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Attempt illegal transitions
        assertThrows(IllegalArgumentException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    void testTaggedSearch() {
        // Create a template
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        assertNotNull(templateId);
        assertEquals("T1", templateId);

        // Create releases
        String releaseId1 = Main.apiCreateRelease(
            "Release 1 Headline", "Body for release 1", "contact1@example.com",
            Map.of("tag1", "value1"), templateId, Set.of("software", "beta")
        );

        String releaseId2 = Main.apiCreateRelease(
            "Release 2 Headline", "Body for release 2", "contact2@example.com",
            Map.of("tag2", "value2"), templateId, Set.of("software")
        );

        // Search with AND (matchAll=true)
        assertEquals(List.of(), Main.apiSearchByAudience(Set.of("software", "beta"), true));

        // Search with AND (matchAll=true)
        assertEquals(List.of(releaseId2), Main.apiSearchByAudience(Set.of("software"), true));

        // Search with AND (matchAll=true)
        assertEquals(List.of(releaseId2, releaseId1), Main.apiSearchByAudience(Set.of("software"), false));
    }
}