
import static org.junit.jupiter.api.Assertions.*;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private static final String TEMPLATE_ID = "T000000001";
    private static final String RELEASE_ID = "R000000001";
    
    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testApiCreateTemplate() {
        String templateId = Main.apiCreateTemplate("Example Template", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        assertNotNull(templateId);
        assertEquals(templateId, TEMPLATE_ID);
    }

    @Test
    public void testApiCreateRelease() {
        Main.apiCreateTemplate("Example Template", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        String releaseId = Main.apiCreateRelease(
            "Example Headline",
            "Example Body",
            "example@example.com",
            Map.of("custom1", "value1"),
            TEMPLATE_ID,
            Set.of("tag1", "tag2")
        );
        assertNotNull(releaseId);
        assertEquals(releaseId, RELEASE_ID);
    }

    @Test
    public void testApiRenderPlainText() {
        Main.apiCreateTemplate("Example Template", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        Main.apiCreateRelease(
            "Example Headline",
            "Example Body",
            "example@example.com",
            Map.of("custom1", "value1"),
            TEMPLATE_ID,
            Set.of("tag1", "tag2")
        );

        String renderedText = Main.apiRenderPlainText(RELEASE_ID);
        assertEquals("Headline: Example Headline\nBody: Example Body\nContact: example@example.com", renderedText);
    }

    @Test
    public void testApiUpdateField() {
        Main.apiCreateTemplate("Example Template", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        Main.apiCreateRelease(
            "Example Headline",
            "Example Body",
            "example@example.com",
            Map.of("custom1", "value1"),
            TEMPLATE_ID,
            Set.of("tag1", "tag2")
        );

        Main.apiUpdateField(RELEASE_ID, "headline", "Updated Headline");
        Main.apiUpdateField(RELEASE_ID, "custom1", "updatedValue1");

        String renderedText = Main.apiRenderPlainText(RELEASE_ID);
        assertEquals("Headline: Updated Headline\nBody: Example Body\nContact: example@example.com", renderedText);

        Release release = Main.store.releases.get(RELEASE_ID);
        assertEquals(release.headline, "Updated Headline");
        assertEquals(release.custom.get("custom1"), "updatedValue1");
    }

    @Test
    public void testApiSubmitAndPublish() {
        Main.apiCreateTemplate("Example Template", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        Main.apiCreateRelease(
            "Example Headline",
            "Example Body",
            "example@example.com",
            Map.of("custom1", "value1"),
            TEMPLATE_ID,
            Set.of("tag1", "tag2")
        );

        Main.apiSubmit(RELEASE_ID);
        assertEquals(Main.apiGetState(RELEASE_ID), "REVIEW");

        Main.apiPublish(RELEASE_ID);
        assertEquals(Main.apiGetState(RELEASE_ID), "PUBLISHED");
    }

    @Test
    public void testApiSubmitAndPublishInvalidTransitions() {
        Main.apiCreateTemplate("Example Template", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        Main.apiCreateRelease(
            "Example Headline",
            "Example Body",
            "example@example.com",
            Map.of("custom1", "value1"),
            TEMPLATE_ID,
            Set.of("tag1", "tag2")
        );

        // Trying to publish directly from Draft
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(RELEASE_ID));

        Main.apiSubmit(RELEASE_ID);
        Main.apiPublish(RELEASE_ID);

        // Trying to update a published release
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(RELEASE_ID, "headline", "Updated Headline"));
    }

    @Test
    public void testApiGetVersionNumbers() {
        Main.apiCreateTemplate("Example Template", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        Main.apiCreateRelease(
            "Example Headline",
            "Example Body",
            "example@example.com",
            Map.of("custom1", "value1"),
            TEMPLATE_ID,
            Set.of("tag1", "tag2")
        );

        Main.apiUpdateField(RELEASE_ID, "headline", "Updated Headline");
        Main.apiUpdateField(RELEASE_ID, "custom1", "updatedValue1");

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(RELEASE_ID);
        assertEquals(List.of(1, 2, 3), versionNumbers);
    }

    @Test
    public void testApiSearchByAudience() {
        Main.apiCreateTemplate("Example Template", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        Main.apiCreateRelease(
            "Headline1",
            "Body1",
            "example1@example.com",
            Map.of("custom1", "value1"),
            TEMPLATE_ID,
            Set.of("tag1", "tag2")
        );
        Main.apiCreateRelease(
            "Headline2",
            "Body2",
            "example2@example.com",
            Map.of("custom1", "value2"),
            TEMPLATE_ID,
            Set.of("tag2", "tag3")
        );

        // Search with matchAll=false (OR semantics)
        List<String> resultsOr = Main.apiSearchByAudience(Set.of("tag2", "tag3"), false);
        assertEquals(List.of(RELEASE_ID, "R000000002"), resultsOr);

        // Search with matchAll=true (AND semantics)
        List<String> resultsAnd = Main.apiSearchByAudience(Set.of("tag2", "tag3"), true);
        assertEquals(List.of("R000000002"), resultsAnd);
    }
}