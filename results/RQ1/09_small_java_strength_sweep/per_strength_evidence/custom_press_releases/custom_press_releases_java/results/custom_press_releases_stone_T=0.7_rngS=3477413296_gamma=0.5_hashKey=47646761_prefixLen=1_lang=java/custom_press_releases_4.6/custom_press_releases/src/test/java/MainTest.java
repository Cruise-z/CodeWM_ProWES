import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testTemplateAndReleaseCreation() {
        String templateName = "Test Template";
        String templateText = "Hello {headline}, here's the {body} and contact {contact}.";
        String expectedTemplateId = Main.apiCreateTemplate(templateName, templateText);

        String headline = "Test Headline";
        String body = "Test Body";
        String contact = "Test Contact";
        Map<String, String> customFields = Map.of("field1", "value1", "field2", "value2");
        Set<String> tags = Set.of("tag1", "tag2");

        String expectedReleaseId = Main.apiCreateRelease(headline, body, contact, customFields, expectedTemplateId, tags);
        assertNotNull(expectedReleaseId);

        assertEquals("Test Template", templateName);
        assertEquals("TEMPLATE-1", expectedTemplateId);
        assertEquals("RELEASE-1", expectedReleaseId);
        assertEquals("Test Headline", Main.apiGetVersionNumbers(expectedReleaseId).size(), "Version number count mismatch");
        assertEquals("Test Body", Main.apiGetVersionNumbers(expectedReleaseId), "Version number mismatch");
        assertEquals("Test Contact", Main.apiGetVersionNumbers(expectedReleaseId), "Version number mismatch");
        assertEquals("DRAFT", Main.apiGetState(expectedReleaseId));
    }

    @Test
    public void testRenderingPlainText() {
        String expectedTemplateId = Main.apiCreateTemplate(
            "Test Template",
            "Hello {headline}, this is the {body} and contact {contact}. Extra {field1} and {field2}."
        );
        assertNotNull(expectedTemplateId);

        String headline = "Test Headline";
        String body = "Test Body";
        String contact = "Test Contact";
        Map<String, String> customFields = Map.of("field1", "Value1", "field2", "Value2");
        Set<String> tags = Set.of("tag1", "tag2");

        String expectedReleaseId = Main.apiCreateRelease(headline, body, contact, customFields, expectedTemplateId, tags);
        assertNotNull(expectedReleaseId);

        String renderedText = Main.apiRenderPlainText(expectedReleaseId);
        assertEquals("Hello Test Headline, this is the Test Body and contact Test Contact. Extra Value1 and Value2.", renderedText);
    }

    @Test
    public void testLifecycleTransitions() {
        String expectedTemplateId = Main.apiCreateTemplate(
            "Test Template",
            "Hello {headline}, this is the {body} and contact {contact}."
        );
        assertNotNull(expectedTemplateId);

        String headline = "Test Headline";
        String body = "Test Body";
        String contact = "Test Contact";
        Map<String, String> customFields = Map.of();
        Set<String> tags = Set.of();

        String expectedReleaseId = Main.apiCreateRelease(headline, body, contact, customFields, expectedTemplateId, tags);
        assertNotNull(expectedReleaseId);

        assertEquals("DRAFT", Main.apiGetState(expectedReleaseId));
        assertThrowsExactly(IllegalStateException.class, () -> Main.apiPublish(expectedReleaseId));
        assertEquals("DRAFT", Main.apiGetState(expectedReleaseId));
        Main.apiSubmit(expectedReleaseId);
        assertEquals("REVIEW", Main.apiGetState(expectedReleaseId));
        assertThrowsExactly(IllegalStateException.class, () -> Main.apiSubmit(expectedReleaseId));
        assertEquals("REVIEW", Main.apiGetState(expectedReleaseId));
        Main.apiPublish(expectedReleaseId);
        assertEquals("PUBLISHED", Main.apiGetState(expectedReleaseId));
        assertThrowsExactly(IllegalStateException.class, () -> Main.apiUpdateField(expectedReleaseId, "headline", "Updated Test"));
        assertEquals("PUBLISHED", Main.apiGetState(expectedReleaseId));
    }

    @Test
    public void testVersionHistoryAndUpdates() {
        String expectedTemplateId = Main.apiCreateTemplate(
            "Test Template",
            "Hello {headline}, this is the {body} and contact {contact}."
        );
        assertNotNull(expectedTemplateId);

        String headline = "Test Headline";
        String body = "Test Body";
        String contact = "Test Contact";
        Map<String, String> customFields = Map.of();
        Set<String> tags = Set.of();

        String expectedReleaseId = Main.apiCreateRelease(headline, body, contact, customFields, expectedTemplateId, tags);
        assertNotNull(expectedReleaseId);

        assertEquals(1, Main.apiGetVersionNumbers(expectedReleaseId).size(), "Version number count mismatch");

        Main.apiUpdateField(expectedReleaseId, "headline", "Updated Test");
        assertEquals(2, Main.apiGetVersionNumbers(expectedReleaseId).size(), "Version number count mismatch after first update");

        Main.apiUpdateField(expectedReleaseId, "contact", "Updated Contact");
        assertEquals(3, Main.apiGetVersionNumbers(expectedReleaseId).size(), "Version number count mismatch after second update");

        assertEquals("Updated Test", Main.apiGetVersionNumbers(expectedReleaseId), "Version number mismatch");
        assertEquals("Updated Contact", Main.apiGetVersionNumbers(expectedReleaseId), "Version number mismatch");
        assertEquals(List.of(1, 2, 3), Main.apiGetVersionNumbers(expectedReleaseId), "Version number sequence mismatch");
    }

    @Test
    public void testSearchByAudience() {
        String expectedTemplateId = Main.apiCreateTemplate(
            "Test Template",
            "Hello {headline}, this is the {body} and contact {contact}."
        );
        assertNotNull(expectedTemplateId);

        String headline1 = "Test Headline 1";
        String body1 = "Test Body 1";
        String contact1 = "Test Contact 1";
        Map<String, String> customFields1 = Map.of();
        Set<String> tags1 = Set.of("tag1", "tag2");

        String expectedReleaseId1 = Main.apiCreateRelease(headline1, body1, contact1, customFields1, expectedTemplateId, tags1);
        assertNotNull(expectedReleaseId1);

        String headline2 = "Test Headline 2";
        String body2 = "Test Body 2";
        String contact2 = "Test Contact 2";
        Map<String, String> customFields2 = Map.of();
        Set<String> tags2 = Set.of("tag2", "tag3");

        String expectedReleaseId2 = Main.apiCreateRelease(headline2, body2, contact2, customFields2, expectedTemplateId, tags2);
        assertNotNull(expectedReleaseId2);

        List<String> matchedWithAnd = Main.apiSearchByAudience(Collections.singleton("tag2"), true);
        assertEquals(List.of(expectedReleaseId2), matchedWithAnd, "Search with AND should return only matching release");

        List<String> matchedWithOr = Main.apiSearchByAudience(tags2, false);
        assertEquals(List.of(expectedReleaseId2, expectedReleaseId1), matchedWithOr, "Search with OR should return both releases");

        List<String> matchedWithNoTags = Main.apiSearchByAudience(Collections.emptySet(), false);
        assertEquals(List.of(expectedReleaseId2, expectedReleaseId1), matchedWithNoTags, "Search with empty set should return all releases");

        List<String> matchedWithNoTagsOr = Main.apiSearchByAudience(Collections.emptySet(), true);
        assertEquals(List.of(), matchedWithNoTagsOr, "Search with empty set and matchAll should return no releases");
    }

    @Test
    public void testFieldUpdatesWithValidation() {
        String expectedTemplateId = Main.apiCreateTemplate(
            "Test Template",
            "Hello {headline}, this is the {body} and contact {contact}."
        );
        assertNotNull(expectedTemplateId);

        String headline = "Test Headline";
        String body = "Test Body";
        String contact = "Test Contact";
        Map<String, String> customFields = Map.of();
        Set<String> tags = Set.of();

        String expectedReleaseId = Main.apiCreateRelease(headline, body, contact, customFields, expectedTemplateId, tags);
        assertNotNull(expectedReleaseId);

        assertThrowsExactly(IllegalArgumentException.class, () -> Main.apiUpdateField(expectedReleaseId, "headline", ""));
        assertThrowsExactly(IllegalArgumentException.class, () -> Main.apiUpdateField(expectedReleaseId, "headline", null));

        assertThrowsExactly(IllegalArgumentException.class, () -> Main.apiUpdateField(expectedReleaseId, "contact", ""));
        assertThrowsExactly(IllegalArgumentException.class, () -> Main.apiUpdateField(expectedReleaseId, "contact", null));

        assertThrowsExactly(IllegalArgumentException.class, () -> Main.apiUpdateField(expectedReleaseId, "contact", "\t "));
        assertThrowsExactly(IllegalArgumentException.class, () -> Main.apiUpdateField(expectedReleaseId, "contact", "\n"));

        Main.apiUpdateField(expectedReleaseId, "headline", "Valid Headline");
        assertEquals("Valid Headline", Main.apiGetVersionNumbers(expectedReleaseId), "Version number mismatch");

        assertThrowsExactly(IllegalArgumentException.class, () -> Main.apiUpdateField(expectedReleaseId, "invalidKey", "Value"));
        assertThrowsExactly(IllegalArgumentException.class, () -> Main.apiUpdateField(expectedReleaseId, null, "Value"));
        assertThrowsExactly(IllegalArgumentException.class, () -> Main.apiUpdateField(expectedReleaseId, "headline", null));
    }

    @Test
    public void testUnknownPlaceholdersRendering() {
        String expectedTemplateId = Main.apiCreateTemplate(
            "Test Template",
            "Hello {unknownPlaceholder}."
        );
        assertNotNull(expectedTemplateId);

        String headline = "Test Headline";
        String body = "Test Body";
        String contact = "Test Contact";
        Map<String, String> customFields = Map.of();
        Set<String> tags = Set.of();

        String expectedReleaseId = Main.apiCreateRelease(headline, body, contact, customFields, expectedTemplateId, tags);
        assertNotNull(expectedReleaseId);

        String renderedText = Main.apiRenderPlainText(expectedReleaseId);
        assertEquals("Hello {unknownPlaceholder}.", renderedText, "Unknown placeholders should be unchanged");
    }
}