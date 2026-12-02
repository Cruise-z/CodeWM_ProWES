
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

    public static String apiCreateRelease(String headline, String body, String contact, Map<String, String> custom, String templateId, Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        String releaseId = store.nextReleaseId();
        Template template = store.templates.get(templateId);
        if (template == null) {
            throw new IllegalArgumentException("Invalid template ID");
        }
        Release release = new Release(releaseId, templateId, headline, body, contact, custom, tags, State.DRAFT);
        store.releases.put(releaseId, release);
        return releaseId;
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Invalid release ID");
        }
        Template template = store.templates.get(release.templateId);
        return PlaceholderEngine.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = store.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Invalid release ID");
        }
        if (release.state == State.PUBLISHED) {
            throw new IllegalStateException("Cannot update a published release");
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
            throw new IllegalArgumentException("Invalid release ID");
        }
        release.setState(State.REVIEW);
    }

    public static void apiPublish(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Invalid release ID");
        }
        release.setState(State.PUBLISHED);
    }

    public static String apiGetState(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Invalid release ID");
        }
        return release.state.toString();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Invalid release ID");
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
            if (matchAll) {
                if (release.tags.containsAll(tags)) {
                    matchingReleases.add(release.id);
                }
            } else {
                if (!Collections.disjoint(release.tags, tags)) {
                    matchingReleases.add(release.id);
                }
            }
        }
        return matchingReleases;
    }
}

class MainTest {

    @Test
    void testLifecycleTransitionsAndVersioning() {
        Main.main(new String[]{});
        String templateId = Main.apiCreateTemplate("Template Name", "{headline}\n{body}\nContact: {contact}");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "Initial Contact", Map.of(), templateId, Set.of("TagA", "TagB"));

        assertEquals("DRAFT", Main.apiGetState(releaseId));
        assertEquals(List.of(1), Main.apiGetVersionNumbers(releaseId));
        assertEquals("Initial Headline\nInitial Body\nContact: Initial Contact", Main.apiRenderPlainText(releaseId));

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals(List.of(1, 2), Main.apiGetVersionNumbers(releaseId));
        assertEquals("Updated Headline\nInitial Body\nContact: Initial Contact", Main.apiRenderPlainText(releaseId));

        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "contact", "Updated Contact"));
        assertEquals("Updated Headline\nInitial Body\nContact: Initial Contact", Main.apiRenderPlainText(releaseId));

        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));
        assertEquals(List.of(1, 2), Main.apiGetVersionNumbers(releaseId));
        assertEquals("Updated Headline\nInitial Body\nContact: Initial Contact", Main.apiRenderPlainText(releaseId));

        assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(releaseId + "invalid"));
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));
        assertEquals(List.of(1, 2), Main.apiGetVersionNumbers(releaseId));
        assertEquals("Updated Headline\nInitial Body\nContact: Initial Contact", Main.apiRenderPlainText(releaseId));
    }

    @Test
    void testSearchByAudience() {
        Main.main(new String[]{});
        String templateId = Main.apiCreateTemplate("Template Name", "{headline}\n{body}\nContact: {contact}");

        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "Contact 1", Map.of(), templateId, Set.of("TagA", "TagB"));
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "Contact 2", Map.of(), templateId, Set.of("TagA", "TagC"));
        String releaseId3 = Main.apiCreateRelease("Headline 3", "Body 3", "Contact 3", Map.of(), templateId, Set.of("TagB", "TagC"));

        assertEquals(List.of(releaseId1), Main.apiSearchByAudience(Set.of("TagA", "TagB"), true));
        assertEquals(List.of(releaseId2), Main.apiSearchByAudience(Set.of("TagA", "TagC"), true));
        assertEquals(List.of(releaseId3), Main.apiSearchByAudience(Set.of("TagB", "TagC"), true));

        assertEquals(List.of(releaseId1, releaseId2), Main.apiSearchByAudience(Set.of("TagA", "TagB"), false));
        assertEquals(List.of(releaseId2), Main.apiSearchByAudience(Set.of("TagA", "TagC"), false));
        assertEquals(List.of(releaseId1, releaseId2, releaseId3), Main.apiSearchByAudience(Set.of("TagA", "TagB", "TagC"), false));
    }
}