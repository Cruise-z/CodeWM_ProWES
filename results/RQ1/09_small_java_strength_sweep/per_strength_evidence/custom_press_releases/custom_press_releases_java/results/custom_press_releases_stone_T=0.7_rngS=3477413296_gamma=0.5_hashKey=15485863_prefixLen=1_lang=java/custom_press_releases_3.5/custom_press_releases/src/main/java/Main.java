import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class Main {

    private static final Store store = new Store();

    public static void main(String[] args) {
        resetInMemoryStore();
    }

    public static void resetInMemoryStore() {
        store.reset();
    }

    public static String apiCreateTemplate(String name, String templateText) {
        String templateId = store.nextTemplateId();
        Template template = new Template(templateId, name, templateText);
        store.templates.put(templateId, template);
        return templateId;
    }

    public static String apiCreateRelease(String headline, String body, String contact, Map<String, String> customFields, String templateId, Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        String releaseId = store.nextReleaseId();
        Release release = new Release(releaseId, templateId, headline, body, contact, customFields, tags);
        store.releases.put(releaseId, release);
        return releaseId;
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = store.releases.get(releaseId);
        Template template = store.templates.get(release.templateId);
        if (template == null || release == null) {
            throw new IllegalArgumentException("Release or Template not found");
        }
        return PlaceholderEngine.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = store.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release not found");
        }
        if (release.state != State.DRAFT && release.state != State.REVIEW) {
            throw new IllegalStateException("Cannot update released press release");
        }
        switch (fieldKey) {
            case "headline":
                Validator.validateFields(newValue, release.body, release.contact);
                release.headline = newValue;
                break;
            case "body":
                Validator.validateFields(release.headline, newValue, release.contact);
                release.body = newValue;
                break;
            case "contact":
                Validator.validateFields(release.headline, release.body, newValue);
                release.contact = newValue;
                break;
            default:
                release.custom.put(fieldKey, newValue);
                break;
        }
        release.snapshot();
    }

    public static void apiSubmit(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release not found");
        }
        if (release.state != State.DRAFT) {
            throw new IllegalStateException("Cannot submit non-draft press release");
        }
        release.state = State.REVIEW;
    }

    public static void apiPublish(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release not found");
        }
        if (release.state != State.REVIEW) {
            throw new IllegalStateException("Cannot publish non-reviewed press release");
        }
        release.state = State.PUBLISHED;
    }

    public static String apiGetState(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release not found");
        }
        return release.state.toString();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release not found");
        }
        List<Integer> versionNumbers = new ArrayList<>();
        for (Version version : release.versions) {
            versionNumbers.add(version.number);
        }
        return versionNumbers;
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        List<String> matchingReleaseIds = new ArrayList<>();
        for (Map.Entry<String, Release> entry : store.releases.entrySet()) {
            Release release = entry.getValue();
            if (matchAll) {
                if (release.tags.containsAll(tags)) {
                    matchingReleaseIds.add(entry.getKey());
                }
            } else {
                if (!Collections.disjoint(release.tags, tags)) {
                    matchingReleaseIds.add(entry.getKey());
                }
            }
        }
        return matchingReleaseIds;
    }

    private static class Store {
        private final Map<String, Template> templates = new ConcurrentHashMap<>();
        private final Map<String, Release> releases = new ConcurrentHashMap<>();
        private int templateSeq = 0;
        private int releaseSeq = 0;

        public void reset() {
            templates.clear();
            releases.clear();
            templateSeq = 0;
            releaseSeq = 0;
        }

        public String nextTemplateId() {
            return Integer.toString(++templateSeq);
        }

        public String nextReleaseId() {
            return Integer.toString(++releaseSeq);
        }
    }

    private static class Template {
        final String id;
        final String name;
        final String text;

        private Template(String id, String name, String text) {
            this.id = id;
            this.name = name;
            this.text = text;
        }
    }

    private static class Release {
        final String id;
        final String templateId;
        String headline;
        String body;
        String contact;
        final Map<String, String> custom;
        final Set<String> tags;
        State state;
        final List<Version> versions;
        private int nextVersionNumber = 1;

        private Release(String id, String templateId, String headline, String body, String contact, Map<String, String> custom, Set<String> tags) {
            this.id = id;
            this.templateId = templateId;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = custom;
            this.tags = tags;
            this.state = State.DRAFT;
            this.versions = new ArrayList<>();
            snapshot();
        }

        void snapshot() {
            Version version = new Version(nextVersionNumber++, headline, body, contact, new HashMap<>(custom));
            versions.add(version);
        }
    }

    private static class Version {
        final int number;
        final String headline;
        final String body;
        final String contact;
        final Map<String, String> customCopy;

        private Version(int number, String headline, String body, String contact, Map<String, String> customCopy) {
            this.number = number;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customCopy = customCopy;
        }
    }

    private static class Validator {
        private static void validateFields(String headline, String body, String contact) {
            if (headline == null || headline.trim().isEmpty()) {
                throw new IllegalArgumentException("Headline cannot be null or empty");
            }
            if (body == null || body.trim().isEmpty()) {
                throw new IllegalArgumentException("Body cannot be null or empty");
            }
            if (contact == null || contact.trim().isEmpty()) {
                throw new IllegalArgumentException("Contact cannot be null or empty");
            }
        }
    }

    private static class PlaceholderEngine {
        private static String render(String templateText, Release release) {
            String result = templateText;
            for (Map.Entry<String, String> entry : release.custom.entrySet()) {
                result = result.replace("${" + entry.getKey() + "}", entry.getValue());
            }
            result = result.replace("${headline}", release.headline);
            result = result.replace("${body}", release.body);
            result = result.replace("${contact}", release.contact);
            return result;
        }
    }

    private enum State {
        DRAFT,
        REVIEW,
        PUBLISHED
    }

    public static class MainTest {

        @BeforeEach
        public void setUp() {
            resetInMemoryStore();
        }

        @Test
        public void testBootstrapAndRendering() {
            String templateId = apiCreateTemplate("DefaultTemplate", "${headline}\n$body\n${contact}");
            String releaseId = apiCreateRelease("Hello World", "This is a test.", "Contact info", Collections.emptyMap(), templateId, Collections.emptySet());
            String rendered = apiRenderPlainText(releaseId);
            Assertions.assertEquals("Hello World\nThis is a test.\nContact info", rendered);
        }

        @Test
        public void testLifecycleAndVersioning() {
            String templateId = apiCreateTemplate("DefaultTemplate", "${headline}\n$body\n${contact}");
            String releaseId = apiCreateRelease("Hello World", "Initial version.", "Contact info", Collections.emptyMap(), templateId, Collections.emptySet());
            List<Integer> versions = apiGetVersionNumbers(releaseId);
            Assertions.assertEquals(1, versions.size());
            Assertions.assertEquals(1, (int) versions.get(0));

            apiUpdateField(releaseId, "headline", "Updated Headline");
            versions = apiGetVersionNumbers(releaseId);
            Assertions.assertEquals(2, versions.size());
            Assertions.assertEquals(2, (int) versions.get(1));

            try {
                apiPublish(releaseId);
                Assertions.fail("Expected exception due to invalid state transition.");
            } catch (IllegalStateException e) {
                // Expected
            }

            apiSubmit(releaseId);
            versions = apiGetVersionNumbers(releaseId);
            Assertions.assertEquals(2, versions.size()); // Publish doesn't increment version count

            try {
                apiUpdateField(releaseId, "headline", "Should fail");
                Assertions.fail("Expected exception due to update attempt after publishing.");
            } catch (IllegalStateException e) {
                // Expected
            }

            apiPublish(releaseId);
            versions = apiGetVersionNumbers(releaseId);
            Assertions.assertEquals(2, versions.size()); // Publish doesn't increment version count
        }

        @Test
        public void testAudienceTagSearchSemantic() {
            String templateId = apiCreateTemplate("DefaultTemplate", "${headline}\n$body\n${contact}");
            String releaseId1 = apiCreateRelease("Hello World 1", "Body 1.", "Contact 1", Collections.emptyMap(), templateId, Set.of("tag1", "tag2"));
            String releaseId2 = apiCreateRelease("Hello World 2", "Body 2.", "Contact 2", Collections.emptyMap(), templateId, Set.of("tag2", "tag3"));

            List<String> resultsOr = apiSearchByAudience(Set.of("tag1"), false);
            Assertions.assertTrue(resultsOr.contains(releaseId1));
            Assertions.assertEquals(1, resultsOr.size());

            resultsOr = apiSearchByAudience(Set.of("tag2"), false);
            Assertions.assertTrue(resultsOr.contains(releaseId1));
            Assertions.assertTrue(resultsOr.contains(releaseId2));
            Assertions.assertEquals(2, resultsOr.size());

            resultsOr = apiSearchByAudience(Set.of("tag1", "tag3"), false);
            Assertions.assertTrue(resultsOr.contains(releaseId1));
            Assertions.assertTrue(resultsOr.contains(releaseId2));
            Assertions.assertEquals(2, resultsOr.size());

            List<String> resultsAnd = apiSearchByAudience(Set.of("tag1", "tag2"), true);
            Assertions.assertTrue(resultsAnd.contains(releaseId1));
            Assertions.assertEquals(1, resultsAnd.size());

            resultsAnd = apiSearchByAudience(Set.of("tag2", "tag3"), true);
            Assertions.assertTrue(resultsAnd.contains(releaseId2));
            Assertions.assertEquals(1, resultsAnd.size());
        }
    }
}