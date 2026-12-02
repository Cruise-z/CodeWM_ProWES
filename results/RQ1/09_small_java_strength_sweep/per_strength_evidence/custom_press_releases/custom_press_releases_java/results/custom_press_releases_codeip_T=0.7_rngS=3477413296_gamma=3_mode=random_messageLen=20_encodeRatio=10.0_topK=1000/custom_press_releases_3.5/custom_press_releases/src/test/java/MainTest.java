// src/test/java/MainTest.java

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private static final String VALID_HEADLINE = "Valid Headline";
    private static final String VALID_BODY = "Valid Body";
    private static final String VALID_CONTACT = "Valid Contact";
    private static final String VALID_TEMPLATE_NAME = "Valid Template Name";
    private static final String VALID_TEMPLATE_TEXT = "{headline}\n{body}\nContact: {contact}";
    private static final String CUSTOM_FIELD_KEY = "location";
    private static final String CUSTOM_FIELD_VALUE = "New York";
    private static final String TAG_1 = "audience-tag-1";
    private static final String TAG_2 = "audience-tag-2";
    private static final String UNKNOWN_PLACEHOLDER = "{unknown_placeholder}";

    private String templateId;
    private String releaseId;

    @BeforeEach
    void setUp() {
        Main.resetInMemoryStore();
        // Create a template
        templateId = Main.apiCreateTemplate(VALID_TEMPLATE_NAME, VALID_TEMPLATE_TEXT);
        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put(CUSTOM_FIELD_KEY, CUSTOM_FIELD_VALUE);
        Set<String> tags = new HashSet<>();
        tags.add(TAG_1);
        tags.add(TAG_2);

        releaseId = Main.apiCreateRelease(
            VALID_HEADLINE,
            VALID_BODY,
            VALID_CONTACT,
            customFields,
            templateId,
            tags
        );
    }

    @Test
    void testBootstrapAndRendering() {
        // Verify initial creation of template and release
        assertNotNull(templateId);
        assertNotNull(releaseId);
        assertEquals(Main.State.DRAFT.name(), Main.apiGetState(releaseId));
        
        // Render release using template
        String expectedRenderedText = String.format("%s\n%s\nContact: %s", 
            VALID_HEADLINE, VALID_BODY, VALID_CONTACT);
        assertEquals(expectedRenderedText, Main.apiRenderPlainText(releaseId));
    }

    @Test
    void testLifecycleAndVersioning() {
        // Update release fields and verify snapshots
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "contact", "Updated Contact");

        // Verify version numbers after updates
        assertEquals(List.of(1, 2, 3), Main.apiGetVersionNumbers(releaseId));

        // Transition to REVIEW
        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW.name(), Main.apiGetState(releaseId));
        
        // Transition to PUBLISHED
        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.name(), Main.apiGetState(releaseId));
    }

    @Test
    void testLifecycleGuardedTransitions() {
        // Attempt illegal PUBLISH transition directly from DRAFT should fail
        assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(releaseId);
        });
        assertEquals(Main.State.DRAFT.name(), Main.apiGetState(releaseId));

        // Transition to REVIEW
        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW.name(), Main.apiGetState(releaseId));
        
        // Transition to PUBLISHED
        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.name(), Main.apiGetState(releaseId));
    }

    @Test
    void testLifecycleUpdateRestrictionsInPUBLISHED() {
        // Transition to REVIEW
        Main.apiSubmit(releaseId);
        // Transition to PUBLISHED
        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.name(), Main.apiGetState(releaseId));
    
        // Attempt updating field while in PUBLISHED should fail
        assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Should Fail Headline");
        });
        assertEquals(Main.State.PUBLISHED.name(), Main.apiGetState(releaseId));
    }

    @Test
    void testTagSearchSemantics() {
        // Create another release with different tags for testing search
        Map<String, String> secondCustomFields = new HashMap<>();
        secondCustomFields.put("location", "San Francisco");
        Set<String> secondTags = new HashSet<>();
        secondTags.add(TAG_2);

        String secondReleaseId = Main.apiCreateRelease(
            "Second Headline",
            "Second Body",
            "Second Contact",
            secondCustomFields,
            templateId,
            secondTags
        );

        // Verify AND (matchAll=true) search
        assertEquals(List.of(releaseId), Main.apiSearchByAudience(new HashSet<>(Set.of(TAG_1, TAG_2)), true));

        // Verify OR (matchAll=false) search
        assertEquals(List.of(releaseId, secondReleaseId), Main.apiSearchByAudience(new HashSet<>(Set.of(TAG_2, "non-existent")), false));
    }

    @Test
    void testUnknownPlaceholdersRemainUnchanged() {
        // Update template to include an unknown placeholder
        Main.resetInMemoryStore();
        String templateWithUnknownPlaceholder = String.format("%s%s%s%s",
                VALID_TEMPLATE_TEXT, " ",
                UNKNOWN_PLACEHOLDER, " "
        );
        templateId = Main.apiCreateTemplate("Template With Unknown Placeholder", templateWithUnknownPlaceholder);

        // Create a release with unknown placeholder in template
        releaseId = Main.apiCreateRelease(
            VALID_HEADLINE,
            VALID_BODY,
            VALID_CONTACT,
            Map.of(),
            templateId,
            Set.of()
        );

        // Render release using template with unknown placeholders
        String expectedRenderedText = String.format("%s\n%s\nContact: %s ",
            VALID_HEADLINE, VALID_BODY, VALID_CONTACT);
        assertEquals(expectedRenderedText.concat(String.format("%s ", UNKNOWN_PLACEHOLDER)), Main.apiRenderPlainText(releaseId));
    }
}