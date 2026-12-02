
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

    static void main(String[] args) {
        store.reset();
    }

    static void resetInMemoryStore() {
        store.reset();
    }

    static String apiCreateTemplate(String name, String templateText) {
        String id = store.nextTemplateId();
        Template template = new Template(id, name, templateText);
        store.templates.put(id, template);
        return id;
    }

    static String apiCreateRelease(String headline, String body, String contact, Map<String, String> custom, String templateId, Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        Template template = store.templates.get(templateId);
        if (template == null) {
            throw new IllegalArgumentException("Template not found");
        }
        String id = store.nextReleaseId();
        Release release = new Release(id, templateId, headline, body, contact, custom, tags, State.DRAFT);
        store.releases.put(id, release);
        return id;
    }

    static String apiRenderPlainText(String releaseId) {
        Release release = store.releases.get(releaseId);
        Template template = store.templates.get(release.templateId);
        return PlaceholderEngine.render(template.text, release);
    }

    static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = store.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release not found");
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

    static void apiSubmit(String releaseId) {
        Release release = store.releases.get(releaseId);
        release.setState(State.REVIEW);
        release.snapshot();
    }

    static void apiPublish(String releaseId) {
        Release release = store.releases.get(releaseId);
        release.setState(State.PUBLISHED);
        release.snapshot();
    }

    static String apiGetState(String releaseId) {
        Release release = store.releases.get(releaseId);
        return release.state.name();
    }

    static List<Integer> apiGetVersionNumbers(String releaseId) {
        Release release = store.releases.get(releaseId);
        List<Integer> versionNumbers = new ArrayList<>();
        for (Version version : release.versions) {
            versionNumbers.add(version.number);
        }
        return versionNumbers;
    }

    static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        List<String> matchingReleases = new ArrayList<>();
        for (Release release : store.releases.values()) {
            if ((matchAll && tags.containsAll(release.tags)) ||
                (!matchAll && !Collections.disjoint(tags, release.tags))) {
                matchingReleases.add(release.id);
            }
        }
        return matchingReleases;
    }
}

class MainTest {

    @Test
    void testInitialization() {
        Main.main(new String[]{});
        assertEquals(0, Main.apiGetVersionNumbers(Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", new HashMap<>(), Main.apiCreateTemplate("Template Name", "{headline}\n{body}\nContact: {contact}"), Collections.singleton("TagA"))).size());
    }

    @Test
    void testLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate("Template Name", "{headline}\n{body}\nContact: {contact}");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", new HashMap<>(), templateId, Collections.singleton("TagA"));

        assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(releaseId));
        Main.apiSubmit(releaseId);
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "New Headline"));
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));
    }

    @Test
    void testRenderingAndUpdates() {
        String templateId = Main.apiCreateTemplate("Template Name", "{headline}\n{body}\nContact: {contact}\nLocation: {location}");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", new HashMap<>(), templateId, Collections.singleton("TagA"));

        assertEquals("Test Headline\nTest Body\nContact: Test Contact\nLocation: {location}", Main.apiRenderPlainText(releaseId));
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals("Updated Headline\nTest Body\nContact: Test Contact\nLocation: {location}", Main.apiRenderPlainText(releaseId));
        assertEquals(2, Main.apiGetVersionNumbers(releaseId).size());
    }

    @Test
    void testSearchByAudience() {
        String templateId = Main.apiCreateTemplate("Template Name", "{headline}\n{body}\nContact: {contact}\nLocation: {location}");
        String releaseId1 = Main.apiCreateRelease("Test Headline 1", "Test Body 1", "Test Contact 1", new HashMap<>(), templateId, new HashSet<>(Arrays.asList("TagA", "TagB")));
        String releaseId2 = Main.apiCreateRelease("Test Headline 2", "Test Body 2", "Test Contact 2", new HashMap<>(), templateId, new HashSet<>(Arrays.asList("TagA", "TagC")));

        assertEquals(Arrays.asList(releaseId1, releaseId2), Main.apiSearchByAudience(Collections.singleton("TagA"), false));
        assertEquals(Arrays.asList(releaseId1), Main.apiSearchByAudience(new HashSet<>(Arrays.asList("TagA", "TagB")), true));
        assertEquals(Collections.emptyList(), Main.apiSearchByAudience(Collections.singleton("TagX"), true));
    }
}