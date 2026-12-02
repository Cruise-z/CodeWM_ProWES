import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.*;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class MainTest {

    @BeforeAll
    public void setup() {
        Main.main(new String[]{});
    }

    @Test
    public void testTemplateCreation() {
        String name = "Test Template";
        String text = "${body} - Contact us: ${contact}";
        String templateId = Main.apiCreateTemplate(name, text);
        assertNotNull(templateId);
        assertEquals(6, templateId.length(), "Template ID must be 6 characters long including prefix.");
    }

    @Test
    public void testReleaseCreation() {
        String name = "Test Template";
        String text = "${body} - Contact us: ${contact}";
        String templateId = Main.apiCreateTemplate(name, text);
        String headline = "Test Headline";
        String body = "This is the body of the release.";
        String contact = "contact@example.com";
        Map<String, String> customFields = Map.of("custom_field", "Value 123");
        Set<String> tags = Set.of("TagA", "TagB");

        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);
        assertNotNull(releaseId);
        assertEquals(7, releaseId.length(), "Release ID must be 7 characters long including prefix.");
    }

    @Test
    public void testRenderingPlainText() {
        String name = "Test Template";
        String text = "${body} - Contact us: ${contact} - ${custom_field} - ${nonExistent} Placeholder";
        String templateId = Main.apiCreateTemplate(name, text);
        String headline = "Test Headline";
        String body = "This is the body of the release.";
        String contact = "contact@example.com";
        Map<String, String> customFields = Map.of("custom_field", "Value 123", "other_field", "Other Value");
        Set<String> tags = Set.of();

        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("This is the body of the release. - Contact us: contact@example.com - Value 123 - ${nonExistent} Placeholder", renderedText,
                "Rendered text must replace only specified placeholders.");
    }

    @Test
    public void testLifecycleTransitions() {
        String name = "Test Template";
        String text = "${body} - Contact us: ${contact} - ${custom_field}";
        String templateId = Main.apiCreateTemplate(name, text);
        String headline = "Test Headline";
        String body = "This is the body of the release.";
        String contact = "contact@example.com";
        Map<String, String> customFields = Map.of();
        Set<String> tags = Set.of();

        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);
        assertEquals("DRAFT", Main.apiGetState(releaseId), "Initial state should be DRAFT.");

        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId), "After submission, state should be REVIEW.");

        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId + "_invalid"));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId + "_invalid"));

        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        assertEquals("REVIEW", Main.apiGetState(releaseId), "Submitting again should fail.");

        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Invalid Update"));
        assertEquals("REVIEW", Main.apiGetState(releaseId), "Updates in REVIEW state should fail.");

        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId), "After publishing, state should be PUBLISHED.");

        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
        assertEquals("PUBLISHED", Main.apiGetState(releaseId), "Republishing should fail.");

        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        assertEquals("PUBLISHED", Main.apiGetState(releaseId), "Submitting after publishing should fail.");

        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Invalid Update"));
        assertEquals("PUBLISHED", Main.apiGetState(releaseId), "Updates in PUBLISHED state should fail.");
    }

    @Test
    public void testVersionHistory() {
        String name = "Test Template";
        String text = "${body} - Contact us: ${contact}";
        String templateId = Main.apiCreateTemplate(name, text);
        String headline = "Test Headline";
        String body = "This is the body of the release.";
        String contact = "contact@example.com";
        Map<String, String> customFields = Map.of();
        Set<String> tags = Set.of();

        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);
        assertEquals(1, Main.apiGetVersionNumbers(releaseId).size(), "Version history must contain 1 entry initially.");
        
        Main.apiUpdateField(releaseId, "headline", "Updated Test Headline");
        assertEquals(2, Main.apiGetVersionNumbers(releaseId).size(), "Version history must contain 2 entries after first update.");
        
        assertEquals(List.of(1, 2), Main.apiGetVersionNumbers(releaseId), "Version history must contain correct versions.");
    }

    @Test
    public void testSearchByAudienceOrTags() {
        String name = "Test Template 1";
        String text = "${body} - Contact us: ${contact} - ${custom_field}";
        String templateId = Main.apiCreateTemplate(name, text);
        String headline = "Test Headline 1";
        String body = "This is the body of the release 1.";
        String contact = "contact1@example.com";
        Map<String, String> customFields = Map.of();
        Set<String> tags = Set.of("TagA", "TagB");

        String name2 = "Test Template 2";
        String text2 = "${body} - Contact us: ${contact} - ${custom_field} - ${custom_field_2}";
        String templateId2 = Main.apiCreateTemplate(name2, text);
        String headline2 = "Test Headline 2";
        String body2 = "This is the body of the release 2.";
        String contact2 = "contact2@example.com";
        Map<String, String> customFields2 = Map.of();
        Set<String> tags2 = Set.of("TagA", "TagX");

        String name3 = "Test Template 3";
        String text3 = "${body} - Contact us: ${contact} - ${custom_field} - ${custom_field_2} - ${custom_field_3}";
        String templateId3 = Main.apiCreateTemplate(name3, text);
        String headline3 = "Test Headline 3";
        String body3 = "This is the body of the release 3.";
        String contact3 = "contact3@example.com";
        Map<String, String> customFields3 = Map.of();
        Set<String> tags3 = Set.of("TagX", "TagY", "TagA");

        String name4 = "Test Template 4";
        String text4 = "${body} - Contact us: ${contact} - ${custom_field} - ${custom_field_2} - ${custom_field_3} - ${custom_field_4}";
        String templateId4 = Main.apiCreateTemplate(name4, text);
        String headline4 = "Test Headline 4";
        String body4 = "This is the body of the release 4.";
        String contact4 = "contact4@example.com";
        Map<String, String> customFields4 = Map.of();
        Set<String> tags4 = Set.of();

        String name5 = "Test Template 5";
        String text5 = "${body} - Contact us: ${contact} - ${custom_field} - ${custom_field_2} - ${custom_field_3} - ${custom_field_4} - ${custom_field_5}";
        String templateId5 = Main.apiCreateTemplate(name5, text);
        String headline5 = "Test Headline 5";
        String body5 = "This is the body of the release 5.";
        String contact5 = "contact5@example.com";
        Map<String, String> customFields5 = Map.of();
        Set<String> tags5 = Set.of("TagX", "TagA");

        String r1 = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);
        String r2 = Main.apiCreateRelease(headline2, body2, contact2, customFields2, templateId2, tags2);
        String r3 = Main.apiCreateRelease(headline3, body3, contact3, customFields3, templateId3, tags3);
        String r4 = Main.apiCreateRelease(headline4, body4, contact4, customFields4, templateId4, tags4);
        String r5 = Main.apiCreateRelease(headline5, body5, contact5, customFields5, templateId5, tags5);

        List<String> actualOr = Main.apiSearchByAudience(Collections.emptySet(), false);
        assertEquals(List.of(r4), actualOr, "Search by empty tag set with OR semantic should return only releases without tags.");
        
        actualOr = Main.apiSearchByAudience(Collections.emptySet(), true);
        assertEquals(List.of(), actualOr, "Search by empty tag set with AND semantic should return empty list.");
        
        actualOr = Main.apiSearchByAudience(Collections.singleton("TagA"), false);
        assertEquals(List.of(r1, r2, r3, r5), actualOr, "Search by 'TagA' with OR semantic should return releases containing 'TagA'");

        actualOr = Main.apiSearchByAudience(Collections.singleton("TagA"), true);
        assertEquals(List.of(r1, r2, r3, r5), actualOr, "Search by 'TagA' with AND semantic should return releases containing 'TagA'");

        actualOr = Main.apiSearchByAudience(Collections.singleton("TagX"), false);
        assertEquals(List.of(r2, r3, r5, r4), actualOr, "Search by 'TagX' with OR semantic should return releases containing 'TagX'");

        actualOr = Main.apiSearchByAudience(Collections.singleton("TagX"), true);
        assertEquals(List.of(r2, r3, r5, r4), actualOr, "Search by 'TagX' with AND semantic should return releases containing 'TagX'");

        actualOr = Main.apiSearchByAudience(Collections.Set.of("TagA", "TagX"), false);
        assertEquals(List.of(r2, r3, r5, r1), actualOr, "Search by 'TagA' and 'TagX' with OR semantic should return releases containing 'TagA' OR 'TagX'");

        actualOr = Main.apiSearchByAudience(Collections.Set.of("TagA", "TagX"), true);
        assertEquals(List.of(r2, r3, r5, r1), actualOr, "Search by 'TagA' and 'TagX' with AND semantic should return releases containing 'TagA' and 'TagX'");
        
        actualOr = Main.apiSearchByAudience(Collections.Set.of("TagA", "TagX", "TagY", "TagNotExist"), false);
        assertEquals(List.of(r2, r3, r5, r1, r4), actualOr, "Search by 'TagA' and 'TagX' and 'TagY' and non-existing tag with OR semantic should return all releases");

        actualOr = Main.apiSearchByAudience(Collections.Set.of("TagA", "TagX", "TagY", "TagNotExist"), true);
        assertEquals(List.of(), actualOr, "Search by 'TagA' and 'TagX' and 'TagY' and non-existing tag with AND semantic should return empty list.");
    }
}