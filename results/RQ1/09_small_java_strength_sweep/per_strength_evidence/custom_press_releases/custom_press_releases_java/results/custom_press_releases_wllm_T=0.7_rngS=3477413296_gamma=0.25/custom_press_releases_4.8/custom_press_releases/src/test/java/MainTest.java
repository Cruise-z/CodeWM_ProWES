
import static org.junit.jupiter.api.Assertions.*;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.HashSet;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    @BeforeEach
    void setUp() {
        // Initialize store before each test to ensure a clean state
        Main.resetInMemoryStore();
    }

    @Test
    void testInitializationAndRendering() {
        // Create a template and a release
        String templateId = Main.apiCreateTemplate("Template Name", "Headline: {{headline}}\nBody: {{body}}\nContact: {{contact}}\n{{custom_field}}");
        String releaseId = Main.apiCreateRelease(
            "Sample Headline",
            "Sample body goes here.",
            "Contact Info",
            Map.of("custom_field", "Custom Value"),
            templateId,
            Set.of("tech", "news")
        );

        // Render the plaintext of the release
        String renderedText = Main.apiRenderPlainText(releaseId);
        String expectedText = "Headline: Sample Headline\nBody: Sample body goes here.\nContact: Contact Info\nCustom Value";
        assertEquals(expectedText, renderedText);

        // Check that unknown placeholders remain unchanged
        String templateWithUnknownPlaceholder = "Headline: {{unknown_placeholder}}\n{{headline}}\n{{body}}\n{{unknown_placeholder2}}";
        String templateIdWithUnknownPlaceholder = Main.apiCreateTemplate("Template Name With Unknowns", templateWithUnknownPlaceholder);
        String releaseWithUnknownPlaceholderId = Main.apiCreateRelease(
            "Another Headline",
            "Another body goes here.",
            "Another Contact Info",
            Map.of("custom_field", "Another Custom Value"),
            templateIdWithUnknownPlaceholder,
            Set.of("tech", "sports")
        );
        String renderedTextWithUnknownPlaceholders = Main.apiRenderPlainText(releaseWithUnknownPlaceholderId);
        String expectedTextWithUnknownPlaceholders = "Headline: {{unknown_placeholder}}\nAnother Headline\nAnother body goes here.\n{{unknown_placeholder2}}";
        assertEquals(expectedTextWithUnknownPlaceholders, renderedTextWithUnknownPlaceholders);
    }

    @Test
    void testLifecycleTransitionsAndUpdateVersioning() {
        // Create a template and a release
        String templateId = Main.apiCreateTemplate("Template Name", "Headline: {{headline}}\nBody: {{body}}\nContact: {{contact}}\n{{custom_field}}");
        String releaseId = Main.apiCreateRelease(
            "Original Headline",
            "Original body goes here.",
            "Original Contact Info",
            Map.of("custom_field", "Original Custom Value"),
            templateId,
            Set.of("tech", "news")
        );

        // Check initial state is DRAFT
        String initialStates = Main.apiGetState(releaseId);
        assertEquals(Main.State.DRAFT.toString(), initialStates);

        // Check version number after creation
        List<Integer> versionNumbersAfterCreation = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1), versionNumbersAfterCreation);

        // Submit and change state to REVIEW
        Main.apiSubmit(releaseId);
        String submittedState = Main.apiGetState(releaseId);
        assertEquals(Main.State.REVIEW.toString(), submittedState);

        // Publish and change state to PUBLISHED
        Main.apiPublish(releaseId);
        String publishedState = Main.apiGetState(releaseId);
        assertEquals(Main.State.PUBLISHED.toString(), publishedState);

        // Check version number after update and submission
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);
        Main.apiPublish(releaseId); // This one should throw as the state is already PUBLISHED
        String publishedStateAgain = Main.apiGetState(releaseId);
        assertEquals(Main.State.PUBLISHED.toString(), publishedStateAgain);

        // Check version numbers
        List<Integer> finalVersionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3), finalVersionNumbers);

        // Verify exception when publishing in PUBLISHED state
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(releaseId);
        });
        String expectedMessage = "Can only transition from REVIEW to PUBLISHED.";
        String actualMessage = exception.getMessage();
        assertFalse(actualMessage.contains(expectedMessage));
    }

    @Test
    void testAudienceTagSearchSemantics() {
        // Create some releases with tags
        String templateId1 = Main.apiCreateTemplate("Template Name1", "Headline: {{headline}}\nBody: {{body}}\nContact: {{contact}}\n{{custom_field}}");
        String templateId2 = Main.apiCreateTemplate("Template Name2", "Headline: {{headline}}\nBody: {{body}}\nContact: {{contact}}\n{{custom_field}}");

        String release1 = Main.apiCreateRelease(
            "Headline1",
            "Body1",
            "Contact Info1",
            Map.of("custom_field", "Custom Value1"),
            templateId1,
            Set.of("tech", "news", "sports")
        );

        String release2 = Main.apiCreateRelease(
            "Headline2",
            "Body2",
            "Contact Info2",
            Map.of("custom_field", "Custom Value2"),
            templateId1,
            Set.of("tech", "sports")
        );

        String release3 = Main.apiCreateRelease(
            "Headline3",
            "Body3",
            "Contact Info3",
            Map.of("custom_field", "Custom Value3"),
            templateId1,
            Set.of("entertainment")
        );

        // Tag search: match only tech releases (inclusive)
        List<String> matchedTech = Main.apiSearchByAudience(Set.of("tech"), false);
        assertTrue(matchedTech.containsAll(Set.of(release1, release2)), "Both tech releases should match.");

        // Tag search: match only news and sport (inclusive)
        List<String> matchedNewsSport = Main.apiSearchByAudience(Set.of("news", "sports"), false);
        assertTrue(matchedNewsSport.size() == matchedTech.size() && matchedNewsSport.containsAll(Set.of(release1, release2)), "Both tech releases (news + sports) should match.");

        // Tag search: match only tech releases (inclusive)
        List<String> matchedTechReviewMode = Main.apiSearchByAudience(Set.of("tech"), false);
        assertTrue(matchedTechReviewMode.size() == matchedTech.size() && matchedTechReviewMode.containsAll(Set.of(release1, release2)), "Both tech releases (in review mode) should match.");

        // Tag search: match only tech releases (exclusive/AND semantics)
        List<String> matchedTechOrOnlyNews = Main.apiSearchByAudience(Set.of("tech", "news"), true);
        assertEquals(Collections.singletonList(release1), matchedTechOrOnlyNews, "Both tech releases (and also in news only) should match.");

        // Tag search: match only tech releases (no matches, strict exclusive/AND semantics)
        List<String> matchedTechEntertainmentStrictMatch = Main.apiSearchByAudience(Set.of("tech", "entertainment"), true);
        assertTrue(matchedTechEntertainmentStrictMatch.isEmpty(), "No intersection between these sets, hence no matches.");

        // Tag search: match only tech releases (no matches, strict exclusive/AND semantics again to check integrity)
        List<String> matchedTechEntertainmentStrictMatch2 = Main.apiSearchByAudience(Set.of("tech", "sports", "entertainment"), true);
        assertTrue(matchedTechEntertainmentStrictMatch2.isEmpty(), "No intersection due to entertainment tags.");

        // Tag search: match only tech releases (inclusive)
        List<String> matchedTechOrOnlyNewsSportReviewMode = Main.apiSearchByAudience(Set.of("tech", "sports"), false);
        assertTrue(matchedTechOrOnlyNewsSportReviewMode.size() == matchedNewsSport.size() && matchedTechOrOnlyNewsSportReviewMode.containsAll(Set.of(release1, release2)), "Both tech releases (in news or sports or review mode) should match.");
    }
}