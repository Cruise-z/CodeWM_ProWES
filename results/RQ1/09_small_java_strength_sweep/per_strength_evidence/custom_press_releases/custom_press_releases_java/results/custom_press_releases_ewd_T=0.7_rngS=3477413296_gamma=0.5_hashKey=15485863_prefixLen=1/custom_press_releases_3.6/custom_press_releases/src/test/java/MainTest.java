import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public class MainTest {

    @BeforeEach
    void setup() {
        Main.resetInMemoryStore();
    }

    @Test
    void testBootstrapAndRendering() {
        String templateId = Main.apiCreateTemplate("Sample Template", "${headline}: ${body} - Contact us at ${contact}");
        Assertions.assertNotNull(templateId);

        Map<String, String> custom = new LinkedHashMap<>();
        custom.put("custom1", "value1");

        String releaseId = Main.apiCreateRelease("Hello World", "This is a press release.", "support@example.com", custom, templateId, Set.of("tech", "news"));
        Assertions.assertNotNull(releaseId);

        Release release = Main.Testing.getReleases().get(releaseId);
        Assertions.assertEquals("Hello World", release.getHeadline());
        Assertions.assertEquals("This is a press release.", release.getBody());
        Assertions.assertEquals("support@example.com", release.getContact());

        String rendered = Main.apiRenderPlainText(releaseId);
        Assertions.assertEquals("Hello World: This is a press release. - Contact us at support@example.com", rendered);
    }

    @Test
    void testLifecycleAndVersioning() {
        String templateId = Main.apiCreateTemplate("Sample Template", "${headline}: ${body} - Contact us at ${contact}");
        Assertions.assertNotNull(templateId);

        Map<String, String> custom = new LinkedHashMap<>();
        custom.put("custom1", "value1");

        String releaseId = Main.apiCreateRelease("Hello World", "This is a press release.", "support@example.com", custom, templateId, Set.of("tech", "news"));
        Assertions.assertNotNull(releaseId);

        Release release = Main.Testing.getReleases().get(releaseId);
        Assertions.assertEquals("Hello World", release.getHeadline());
        Assertions.assertEquals("This is a press release.", release.getBody());
        Assertions.assertEquals("support@example.com", release.getContact());

        List<Integer> versions = Main.apiGetVersionNumbers(releaseId);
        Assertions.assertEquals(1, versions.size());
        Assertions.assertEquals(1, versions.get(0));

        try {
            Main.apiPublish(releaseId);
            Assertions.fail("Expected IllegalStateException");
        } catch (IllegalStateException e) {
            // Expected
        }

        try {
            Main.apiUpdateField(releaseId, "headline", "Updated Headline");
            Main.apiUpdateField(releaseId, "body", "Updated Body");
            Main.apiUpdateField(releaseId, "contact", "updated@contact.com");
            Main.apiUpdateField(releaseId, "custom1", "updatedValue1");
            Main.apiUpdateField(releaseId, "newCustomField", "newCustomFieldValue");
        } catch (Exception e) {
            Assertions.fail("Unexpected exception during update: " + e.getMessage());
        }

        versions = Main.apiGetVersionNumbers(releaseId);
        Assertions.assertEquals(2, versions.size());
        Assertions.assertEquals(2, versions.get(1));

        try {
            Main.apiPublish(releaseId);
        } catch (Exception e) {
            Assertions.fail("Unexpected exception during publish: " + e.getMessage());
        }

        try {
            Main.apiUpdateField(releaseId, "headline", "Should not work");
            Assertions.fail("Expected IllegalStateException");
        } catch (IllegalStateException e) {
            // Expected
        }

        Assertions.assertEquals("UPUBLISHED", Main.apiGetState(releaseId));
    }

    @Test
    void testAudienceTagSearchSemantics() {
        String templateId1 = Main.apiCreateTemplate("Sample Template 1", "${headline}: ${body} - Contact us at ${contact}");
        Assertions.assertNotNull(templateId1);

        String releaseId1 = Main.apiCreateRelease("Hello World 1", "This is a press release 1.", "support1@example.com", new LinkedHashMap<>(), templateId1, Set.of("tech"));
        Assertions.assertNotNull(releaseId1);

        String releaseId2 = Main.apiCreateRelease("Hello World 2", "This is a press release 2.", "support2@example.com", new LinkedHashMap<>(), templateId1, Set.of("tech", "news"));
        Assertions.assertNotNull(releaseId2);

        List<String> resultsOr = Main.apiSearchByAudience(Set.of("tech"), false);
        Assertions.assertEquals(2, resultsOr.size());
        Assertions.assertTrue(resultsOr.contains(releaseId1));
        Assertions.assertTrue(resultsOr.contains(releaseId2));

        List<String> resultsOr2 = Main.apiSearchByAudience(Set.of("tech", "news"), false);
        Assertions.assertEquals(2, resultsOr2.size());
        Assertions.assertTrue(resultsOr2.contains(releaseId1));
        Assertions.assertTrue(resultsOr2.contains(releaseId2));

        List<String> resultsAnd = Main.apiSearchByAudience(Set.of("tech"), true);
        Assertions.assertEquals(1, resultsAnd.size());
        Assertions.assertTrue(resultsAnd.contains(releaseId1));

        List<String> resultsAnd2 = Main.apiSearchByAudience(Set.of("tech", "news"), true);
        Assertions.assertEquals(1, resultsAnd2.size());
        Assertions.assertTrue(resultsAnd2.contains(releaseId2));
    }

    // Nested class to access package-private classes for testing purposes
    static final class Testing {
        static Map<String, Template> getTemplates() {
            return Collections.unmodifiableMap(Main.store.templates);
        }

        static Map<String, Release> getReleases() {
            return Collections.unmodifiableMap(Main.store.releases);
        }

        static Store getStore() {
            return Main.store;
        }

        static Validator getValidator() {
            return new Validator();
        }

        static LifecycleManager getLifecycleManager() {
            return new LifecycleManager();
        }

        static SearchManager getSearchManager() {
            return new SearchManager();
        }

        static PlaceholderEngine getPlaceholderEngine() {
            return new PlaceholderEngine();
        }
    }
}