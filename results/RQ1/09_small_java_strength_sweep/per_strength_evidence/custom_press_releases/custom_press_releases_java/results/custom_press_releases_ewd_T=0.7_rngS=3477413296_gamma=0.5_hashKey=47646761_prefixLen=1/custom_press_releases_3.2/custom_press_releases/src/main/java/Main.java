
import java.util.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class Main {

    static class Store {
        private final Map<String, Template> templates = new HashMap<>();
        private final Map<String, Release> releases = new HashMap<>();
        private int templateSeq = 0;
        private int releaseSeq = 0;

        void reset() {
            templates.clear();
            releases.clear();
            templateSeq = 0;
            releaseSeq = 0;
        }

        String nextTemplateId() {
            return String.valueOf(++templateSeq);
        }

        String nextReleaseId() {
            return String.valueOf(++releaseSeq);
        }
    }

    static class Template {
        private final String id;
        private final String name;
        private final String text;

        Template(String id, String name, String text) {
            this.id = id;
            this.name = name;
            this.text = text;
        }
    }

    static class Release {
        private final String id;
        private final String templateId;
        private final String headline;
        private final String body;
        private final String contact;
        private final Map<String, String> custom;
        private final Set<String> tags;
        private final State state;
        private final List<Version> versions;
        private int nextVersionNumber = 1;

        Release(String id, String templateId, String headline, String body, String contact, Map<String, String> custom, Set<String> tags, State state) {
            this.id = id;
            this.templateId = templateId;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = custom;
            this.tags = tags;
            this.state = state;
            this.versions = new ArrayList<>();
            snapshot();
        }

        void snapshot() {
            Version version = new Version(nextVersionNumber++, headline, body, contact, new HashMap<>(custom));
            versions.add(version);
        }

        void setState(State newState) {
            if ((newState == State.REVIEW && state == State.DRAFT) || 
                (newState == State.PUBLISHED && state == State.REVIEW)) {
                this.state = newState;
            } else {
                throw new IllegalArgumentException("Invalid state transition");
            }
        }
    }

    static class Version {
        private final int number;
        private final String headline;
        private final String body;
        private final String contact;
        private final Map<String, String> customCopy;

        Version(int number, String headline, String body, String contact, Map<String, String> customCopy) {
            this.number = number;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customCopy = customCopy;
        }
    }

    static class Validator {
        static void validateFields(String headline, String body, String contact) {
            if (headline == null || headline.isEmpty()) {
                throw new IllegalArgumentException("Headline cannot be empty");
            }
            if (body == null || body.isEmpty()) {
                throw new IllegalArgumentException("Body cannot be empty");
            }
            if (contact == null || contact.isEmpty()) {
                throw new IllegalArgumentException("Contact cannot be empty");
            }
        }
    }

    static class PlaceholderEngine {
        static String render(String templateText, Release release) {
            Map<String, String> fields = new HashMap<>();
            fields.put("headline", release.headline);
            fields.put("body", release.body);
            fields.put("contact", release.contact);
            fields.putAll(release.custom);

            StringBuilder result = new StringBuilder();
            int start = 0;
            int placeholderStart = templateText.indexOf("{", start);
            while (placeholderStart != -1) {
                int placeholderEnd = templateText.indexOf("}", placeholderStart);
                if (placeholderEnd == -1) break; // Malformed placeholder, leave as-is
                String key = templateText.substring(placeholderStart + 1, placeholderEnd);
                result.append(templateText, start, placeholderStart);
                result.append(fields.getOrDefault(key, "{" + key + "}"));
                start = placeholderEnd + 1;
                placeholderStart = templateText.indexOf("{", start);
            }
            result.append(templateText.substring(start));

            return result.toString();
        }
    }

    enum State {
        DRAFT, REVIEW, PUBLISHED
    }

    private static final Store store = new Store();

    public static void main(String[] args) {
        store.reset();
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
        Template template = store.templates.get(templateId);
        if (template == null) {
            throw new IllegalArgumentException("Template not found");
        }
        String releaseId = store.nextReleaseId();
        Release release = new Release(releaseId, templateId, headline, body, contact, customFields, tags, State.DRAFT);
        store.releases.put(releaseId, release);
        return releaseId;
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release not found");
        }
        Template template = store.templates.get(release.templateId);
        return PlaceholderEngine.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = store.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release not found");
        }
        if (release.state != State.DRAFT && release.state != State.REVIEW) {
            throw new IllegalStateException("Cannot update release in PUBLISHED state");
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
        }
        release.snapshot();
    }

    public static void apiSubmit(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release not found");
        }
        release.setState(State.REVIEW);
    }

    public static void apiPublish(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release not found");
        }
        release.setState(State.PUBLISHED);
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
        List<String> matchingReleases = new ArrayList<>();
        for (Release release : store.releases.values()) {
            if ((matchAll && release.tags.containsAll(tags)) ||
                (!matchAll && !Collections.disjoint(release.tags, tags))) {
                matchingReleases.add(release.id);
            }
        }
        return matchingReleases;
    }
}

class MainTest {

    @Test
    void testDeterministicBootstrapAndRendering() {
        Main.main(new String[]{});
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n\n{body}\n\nContact us: {contact}\n\n{customField}");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "Special Value");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "contact@example.com", customFields, templateId, new HashSet<>());
        assertNotNull(releaseId);

        assertEquals("Test Headline\n\nTest Body\n\nContact us: contact@example.com\n\nSpecial Value", Main.apiRenderPlainText(releaseId));
    }

    @Test
    void testLifecycleAndVersioning() {
        Main.main(new String[]{});
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n\n{body}");
        assertNotNull(templateId);

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "contact@example.com", new HashMap<>(), templateId, new HashSet<>());
        assertNotNull(releaseId);

        assertEquals("Initial Headline", Main.apiRenderPlainText(releaseId));
        assertEquals(List.of(1), Main.apiGetVersionNumbers(releaseId));
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Updated Headline"));

        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Updated Headline"));
    }

    @Test
    void testAudienceTagSearchSemantics() {
        Main.main(new String[]{});
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n\n{body}");
        assertNotNull(templateId);

        Set<String> tagsRelease1 = new HashSet<>(Arrays.asList("TagA", "TagB"));
        String release1Id = Main.apiCreateRelease("Release1 Headline", "Release1 Body", "contact1@example.com", new HashMap<>(), templateId, tagsRelease1);
        assertNotNull(release1Id);

        Set<String> tagsRelease2 = new HashSet<>(Arrays.asList("TagA", "TagC"));
        String release2Id = Main.apiCreateRelease("Release2 Headline", "Release2 Body", "contact2@example.com", new HashMap<>(), templateId, tagsRelease2);
        assertNotNull(release2Id);

        assertEquals(List.of(release1Id, release2Id), Main.apiSearchByAudience(Collections.singleton("TagA"), false));
        assertEquals(List.of(release1Id), Main.apiSearchByAudience(tagsRelease1, true));
        assertEquals(List.of(release1Id, release2Id), Main.apiSearchByAudience(tagsRelease1, false));
        assertEquals(List.of(), Main.apiSearchByAudience(Collections.singleton("TagX"), true));
    }
}