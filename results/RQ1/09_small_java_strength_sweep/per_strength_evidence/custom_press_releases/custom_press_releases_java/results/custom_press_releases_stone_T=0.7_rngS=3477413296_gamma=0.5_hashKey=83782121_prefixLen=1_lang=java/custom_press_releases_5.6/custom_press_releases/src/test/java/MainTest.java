import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    @BeforeEach
    public void setup() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testCreateTemplateAndRelease() {
        String templateId = Main.apiCreateTemplate("Template Name", "This is a ${headline} with ${contact} regarding the ${body}");
        assertEquals(1, templateId.hashCode()); // Since templateSeq starts from 0

        Map<String, String> customFields = new HashMap<>();
        customFields.put("additionalKey", "additionalValue");

        String releaseId = Main.apiCreateRelease(
                "Important Headline",
                "Detailed Body",
                "contact@example.com",
                customFields,
                templateId,
                new TreeSet<>(Arrays.asList("tech", "finance")));

        assertEquals(1, releaseId.hashCode()); // Since releaseSeq starts from 0

        assertEquals(State.DRAFT.toString(), Main.apiGetState(releaseId));
        assertEquals(Arrays.asList(1), Main.apiGetVersionNumbers(releaseId));
        assertEquals(Arrays.asList(templateId), Main.apiSearchByAudience(new TreeMap<>(Map.of("tech", null)), false));

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("This is a Important Headline with contact@example.com regarding the Detailed Body", renderedText);
    }

    @Test
    public void testUpdateFields() {
        String templateId = Main.apiCreateTemplate("Template Name", "This is a ${headline} with ${contact} regarding the ${body} custom: ${customField1}");

        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField1", "InitialValue");

        String releaseId = Main.apiCreateRelease(
                "Initial Headline",
                "Initial Body",
                "initial@example.com",
                customFields,
                templateId,
                new TreeSet<>(Set.of("initialTag")));

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "updated@example.com");
        Main.apiUpdateField(releaseId, "customField1", "UpdatedValue");

        assertEquals(Arrays.asList(1, 2, 3, 4, 5), Main.apiGetVersionNumbers(releaseId));
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("This is a Updated Headline with updated@example.com regarding the Updated Body custom: UpdatedValue", renderedText);
    }

    @Test
    public void testInvalidStateTransitions() {
        String templateId = Main.apiCreateTemplate("Template Name", "This is a ${headline} with ${contact} regarding the ${body} custom: ${customField1}");

        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField1", "InitialValue");

        String releaseId = Main.apiCreateRelease(
                "Initial Headline",
                "Initial Body",
                "initial@example.com",
                customFields,
                templateId,
                new TreeSet<>(Set.of("initialTag")));

        assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(releaseId));
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);

        assertEquals(State.PUBLISHED.toString(), Main.apiGetState(releaseId));
        assertThrows(IllegalArgumentException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(releaseId));
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "Updated Headline"));
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "body", "Updated Body"));
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "contact", "updated@example.com"));
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "customField1", "UpdatedValue"));
        assertThrows(IllegalArgumentException.class, () -> Main.changeState(releaseId, State.DRAFT));
        assertThrows(IllegalArgumentException.class, () -> Main.changeState(releaseId, State.REVIEW));
        assertThrows(IllegalArgumentException.class, () -> Main.changeState(releaseId, null));        
    }

    @Test
    public void testTagSearch() {
        String templateId = Main.apiCreateTemplate("Template Name", "This is a ${headline} with ${contact} regarding the ${body} custom: ${customField1}");

        Map<String, String> customFields1 = new HashMap<>();
        String releaseId1 = Main.apiCreateRelease(
                "Initial Headline",
                "Initial Body",
                "initial@example.com",
                customFields1,
                templateId,
                new TreeSet<>(Set.of("tech", "finance")));

        Map<String, String> customFields2 = new HashMap<>();
        String releaseId2 = Main.apiCreateRelease(
                "Second Headline",
                "Second Body",
                "second@example.com",
                customFields2,
                templateId,
                new TreeSet<>(Set.of("tech")));

        Map<String, String> customFields3 = new HashMap<>();
        String releaseId3 = Main.apiCreateRelease(
                "Third Headline",
                "Third Body",
                "third@example.com",
                customFields3,
                templateId,
                new TreeSet<>(Set.of("sports")));

        assertEquals(Arrays.asList(releaseId1, releaseId2, releaseId3),
                     Main.apiSearchByAudience(new TreeMap<>(Map.of("tech", null)), false));

        assertEquals(Arrays.asList(releaseId1, releaseId2, releaseId3),
                     Main.apiSearchByAudience(new TreeMap<>(Map.of("tech", null, "finance", null, "sports", null)), false));

        assertEquals(Arrays.asList(), Main.apiSearchByAudience(new TreeMap<>(Map.of("nonExistTag", null)), false));

        assertEquals(Arrays.asList(), Main.apiSearchByAudience(new TreeMap<>(Map.of("tech", null, "finance", null, "sports", null)), true));

        assertEquals(Arrays.asList(releaseId1, releaseId2),
                     Main.apiSearchByAudience(new TreeMap<>(Map.of("tech", null, "finance", null)), true));

        assertEquals(Arrays.asList(), Main.apiSearchByAudience(new TreeMap<>(Map.of("tech", null, "finance", null, "nonExistTag", null)), true));

    }
}