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
    private static final String VALID_TAG1 = "Tag1";
    private static final String VALID_TAG2 = "Tag2";
    
    private String templateId;
    private String releaseId;

    @BeforeEach
    void setup() {
        Main.main(new String[]{});
        Main.resetInMemoryStore();

        // Create a template
        templateId = Main.apiCreateTemplate("Sample Template", "${headline}\n${body}\n${contact}");

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("custom1", "value1");
        customFields.put("custom2", "value2");
        Set<String> tags = new HashSet<>();
        tags.add(VALID_TAG1);
        tags.add(VALID_TAG2);

        releaseId = Main.apiCreateRelease(
                VALID_HEADLINE,
                VALID_BODY,
                VALID_CONTACT,
                customFields,
                templateId,
                tags);
    }

    @Test
    void testResetInMemoryStore() {
        Main.resetInMemoryStore();
        assertThrows(IllegalArgumentException.class, () -> Main.getTemplateById(templateId));
    }

    @Test
    void testApiCreateTemplate() {
        assertNotNull(templateId);
        assertEquals("Sample Template", Main.store.templates.get(templateId).getName());
    }

    @Test
    void testApiCreateRelease() {
        assertNotNull(releaseId);
        assertEquals(VALID_HEADLINE, Main.store.releases.get(releaseId).getHeadline());
        assertEquals(VALID_BODY, Main.store.releases.get(releaseId).getBody());
        assertEquals(VALID_CONTACT, Main.store.releases.get(releaseId).getContact());
        assertTrue(Main.store.releases.get(releaseId).getTags().contains(VALID_TAG1));
        assertTrue(Main.store.releases.get(releaseId).getTags().contains(VALID_TAG2));
    }

    @Test
    void testApiRenderPlainText() {
        String expectedRenderedText = String.format("%s\n%s\n%s", VALID_HEADLINE, VALID_BODY, VALID_CONTACT);
        assertEquals(expectedRenderedText, Main.apiRenderPlainText(releaseId));
    }

    @Test
    void testApiUpdateField() {
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals("Updated Headline", Main.store.releases.get(releaseId).getHeadline());
    }

    @Test
    void testApiUpdateFieldInWrongStateThrows() {
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Should not Update"));
    }

    @Test
    void testApiSubmitAndPublishLifecycleTransitions() {
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));
    }

    @Test
    void testApiGetStateTransitionsThrow() {
        assertThrows(IllegalStateException.class, () -> Main.store.setReleaseState(releaseId, Main.State.REVIEW));
        Main.store.setReleaseState(releaseId, Main.State.REVIEW);
        assertThrows(IllegalStateException.class, () -> Main.store.setReleaseState(releaseId, Main.State.DRAFT));
    }

    @Test
    void testApiGetStateTransitionsFromPublishedRejectsAnyTransitions() {
        Main.store.setReleaseState(releaseId, Main.State.REVIEW);
        Main.store.setReleaseState(releaseId, Main.State.PUBLISHED);
        assertThrows(IllegalStateException.class, () -> Main.store.setReleaseState(releaseId, Main.State.DRAFT));
        assertThrows(IllegalStateException.class, () -> Main.store.setReleaseState(releaseId, Main.State.REVIEW));
    }

    @Test
    void testApiGetStateTransitionsFromDraftAcceptsDraftReviewTransitionsOnly() {
        Main.store.setReleaseState(releaseId, Main.State.DRAFT);
        Main.store.setReleaseState(releaseId, Main.State.REVIEW);
        assertThrows(IllegalStateException.class, () -> Main.store.setReleaseState(releaseId, Main.State.DRAFT));
    }

    @Test
    void testApiGetStateTransitionsFromReviewAcceptsDraftPublishTransitionsOnly() {
        Main.store.setReleaseState(releaseId, Main.State.REVIEW);
        Main.store.setReleaseState(releaseId, Main.State.DRAFT);
        Main.store.setReleaseState(releaseId, Main.State.REVIEW);
        Main.store.setReleaseState(releaseId, Main.State.PUBLISHED);
        assertThrows(IllegalStateException.class, () -> Main.store.setReleaseState(releaseId, Main.State.DRAFT));
    }

    @Test
    void testApiGetVersionNumbersAfterUpdates() {
        Main.apiUpdateField(releaseId, "contact", "New Contact 1");
        Main.apiUpdateField(releaseId, "contact", "New Contact 2");
        Main.apiUpdateField(releaseId, "contact", "New Contact 3");
        assertEquals(List.of(1, 2, 3, 4), Main.apiGetVersionNumbers(releaseId));
    }

    @Test
    void testApiVersionSnapshotsMaintainedAfterFieldUpdate() {
        Main.store.releases.get(releaseId).snapshot(); // Initial snapshot
        Main.apiUpdateField(releaseId, "contact", "New Contact 1"); // Snapshot
        Main.apiUpdateField(releaseId, "contact", "New Contact 2"); // Snapshot
        Main.store.releases.get(releaseId).snapshot(); // Explicit snapshot
        assertEquals(List.of(1, 2, 3, 4), Main.store.releases.get(releaseId).getVersionNumbers());
    }

    @Test
    void testApiSearchByAudienceOr() {
        Main.createReleaseWithTags(releaseId + "or", Set.of(VALID_TAG1, "TagOther"), Main.store.releases);

        List<String> results = Main.apiSearchByAudience(new HashSet<>(Set.of(VALID_TAG1)), false); // matchAny
        assertEquals(List.of(releaseId, releaseId + "or"), results); // Both releases should match
    }

    @Test
    void testApiSearchByAudienceAnd() {
        Main.createReleaseWithTags(releaseId + "and", Set.of(VALID_TAG1, "TagOther"), Main.store.releases);

        List<String> results = Main.apiSearchByAudience(new HashSet<>(Set.of(VALID_TAG1, "TagOther")), true); // matchAll
        assertEquals(List.of(releaseId + "and"), results); // Only this release should match
    }

    private void createReleaseWithTags(String id, Set<String> tags, Map<String, Main.Release> releases) {
        Main.store.releases.put(
            id, 
            new Main.Release(
                "Match All Test", 
                "", 
                "", 
                new HashMap<>(), 
                "", 
                tags));
    }
}