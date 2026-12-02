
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
        List<Integer> versions = new ArrayList<>();
        for (Version version : release.versions) {
            versions.add(version.number);
        }
        return versions;
    }

    static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        List<String> matchingReleases = new ArrayList<>();
        for (Map.Entry<String, Release> entry : store.releases.entrySet()) {
            Release release = entry.getValue();
            if ((matchAll && tags.containsAll(release.tags)) || (!matchAll && !Collections.disjoint(tags, release.tags))) {
                matchingReleases.add(entry.getKey());
            }
        }
        return matchingReleases;
    }
}

class MainTest {

    @Test
    void testInitializationAndRendering() {
        Main.resetInMemoryStore();
        String templateId = Main.apiCreateTemplate("Template Name", "{headline}\n{body}\nContact us: {contact}\nExtra: {extra}");
        Map<String, String> customFields = Map.of("extra", "Custom Field");
        Set<String> tags = Set.of("tech", "news");
        String releaseId = Main.apiCreateRelease("Sample Headline", "Sample Body", "contact@example.com", customFields, templateId, tags);
        assertEquals("Sample Headline\nSample Body\nContact us: contact@example.com\nExtra: Custom Field", Main.apiRenderPlainText(releaseId));
    }

    @Test
    void testLifecycleAndVersioning() {
        Main.resetInMemoryStore();
        String templateId = Main.apiCreateTemplate("Template Name", "{headline}\n{body}");
        Set<String> tags = Set.of("tech");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "contact@example.com", Map.of(), templateId, tags);
        assertEquals("Initial Headline", Main.apiRenderPlainText(releaseId));
        assertEquals(List.of(1), Main.apiGetVersionNumbers(releaseId));
        assertEquals("DRAFT", Main.apiGetState(releaseId));
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals("Updated Headline", Main.apiRenderPlainText(releaseId));
        assertEquals(List.of(1, 2), Main.apiGetVersionNumbers(releaseId));
        assertEquals("DRAFT", Main.apiGetState(releaseId));
        Main.apiSubmit(releaseId);
        assertEquals(List.of(1, 2), Main.apiGetVersionNumbers(releaseId));
        assertEquals("REVIEW", Main.apiGetState(releaseId));
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "Invalid Update"));
        assertEquals("REVIEW", Main.apiGetState(releaseId));
        assertEquals(List.of(1, 2), Main.apiGetVersionNumbers(releaseId));
        Main.apiPublish(releaseId);
        assertEquals(List.of(1, 2), Main.apiGetVersionNumbers(releaseId));
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));
        assertThrows(IllegalArgumentException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    void testAudienceTagSearch() {
        Main.resetInMemoryStore();
        String templateId = Main.apiCreateTemplate("Template Name", "{headline}\n{body}");
        Set<String> tags1 = Set.of("tech", "news");
        Set<String> tags2 = Set.of("sports");
        Set<String> tags3 = Set.of("tech", "sports");
        String release1Id = Main.apiCreateRelease("Headline 1", "Body 1", "contact1@example.com", Map.of(), templateId, tags1);
        String release2Id = Main.apiCreateRelease("Headline 2", "Body 2", "contact2@example.com", Map.of(), templateId, tags2);
        String release3Id = Main.apiCreateRelease("Headline 3", "Body 3", "contact3@example.com", Map.of(), templateId, tags3);
        assertEquals(List.of(release1Id, release2Id, release3Id), Main.apiSearchByAudience(Set.of("tech"), false));
        assertEquals(List.of(release3Id), Main.apiSearchByAudience(Set.of("tech"), true));
        assertEquals(List.of(release3Id), Main.apiSearchByAudience(Set.of("tech", "sports"), true));
        assertEquals(List.of(release1Id), Main.apiSearchByAudience(Set.of("tech", "news"), true));
        assertEquals(List.of(release1Id, release2Id, release3Id), Main.apiSearchByAudience(Set.of(), false));
        assertEquals(List.of(), Main.apiSearchByAudience(Set.of(), true));
    }
}