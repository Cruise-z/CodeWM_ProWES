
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
            if ((newState == State.REVIEW && state != State.DRAFT) ||
                (newState == State.PUBLISHED && state != State.REVIEW)) {
                throw new IllegalArgumentException("Invalid state transition");
            }
            state = newState;
            snapshot();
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
                throw new IllegalArgumentException("Headline cannot be empty or null");
            }
            if (body == null || body.isEmpty()) {
                throw new IllegalArgumentException("Body cannot be empty or null");
            }
            if (contact == null || contact.isEmpty()) {
                throw new IllegalArgumentException("Contact cannot be empty or null");
            }
        }
    }

    static class PlaceholderEngine {
        static String render(String templateText, Release release) {
            StringBuilder renderedText = new StringBuilder();
            int pos = 0;
            int placeholderStart = templateText.indexOf("{", pos);
            int placeholderEnd = templateText.indexOf("}", pos);

            while (placeholderStart != -1 && placeholderEnd != -1) {
                renderedText.append(templateText.substring(pos, placeholderStart));
                String fieldName = templateText.substring(placeholderStart + 1, placeholderEnd);
                switch (fieldName) {
                    case "headline" -> renderedText.append(release.headline);
                    case "body" -> renderedText.append(release.body);
                    case "contact" -> renderedText.append(release.contact);
                    default -> renderedText.append(templateText.substring(placeholderStart, placeholderEnd + 1)); // Leave unchanged
                }
                pos = placeholderEnd + 1;
                placeholderStart = templateText.indexOf("{", pos);
                placeholderEnd = templateText.indexOf("}", pos);
            }
            renderedText.append(templateText.substring(pos));
            return renderedText.toString();
        }
    }

    static enum State {
        DRAFT, REVIEW, PUBLISHED;
    }

    private static final Store store = new Store();

    static void main(String[] args) {
        store.reset();
        // Bootstrapping logic here if needed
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

    static String apiCreateRelease(String headline, String body, String contact, Map<String, String> customFields, String templateId, Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        Template template = store.templates.get(templateId);
        if (template == null) {
            throw new IllegalArgumentException("Template not found with ID: " + templateId);
        }
        String id = store.nextReleaseId();
        Release release = new Release(id, template.id, headline, body, contact, customFields, tags, State.DRAFT);
        store.releases.put(id, release);
        return id;
    }

    static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = store.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release not found with ID: " + releaseId);
        }
        if (release.state == State.PUBLISHED) {
            throw new IllegalArgumentException("Cannot update fields of a PUBLISHED release");
        }
        Validator.validateFields(release.headline, release.body, release.contact);
        release.custom.put(fieldKey, newValue);
        release.snapshot(); // Create new version snapshot
    }

    static void apiSubmit(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release not found with ID: " + releaseId);
        }
        release.setState(State.REVIEW);
    }

    static void apiPublish(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release not found with ID: " + releaseId);
        }
        release.setState(State.PUBLISHED);
    }

    static State apiGetState(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release not found with ID: " + releaseId);
        }
        return release.state;
    }

    static List<Integer> apiGetVersionNumbers(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release not found with ID: " + releaseId);
        }
        List<Integer> versionNumbers = new ArrayList<>();
        for (Version version : release.versions) {
            versionNumbers.add(version.number);
        }
        return versionNumbers;
    }

    static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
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

    static String apiRenderPlainText(String releaseId) {
        Release release = store.releases.get(releaseId);
        Template template = store.templates.get(release.templateId);
        return PlaceholderEngine.render(template.text, release);
    }
}

// src/test/java/MainTest.java

public class MainTest {

    @Test
    void testInitialization() {
        Main.main(new String[0]);
        assertEquals(0, Main.apiGetVersionNumbers(Main.apiCreateRelease("Test headline", "Test body", "Test contact", new HashMap<>(), Main.apiCreateTemplate("Test Template", "{headline}\n{body}"), Collections.singleton("TestTag"))).size());
    }

    @Test
    void testLifecycleTransitions() {
        String releaseId = Main.apiCreateRelease("Test headline", "Test body", "Test contact", new HashMap<>(), Main.apiCreateTemplate("Test Template", "{headline}\n{body}"), Collections.singleton("TestTag"));
        assertEquals(Main.State.DRAFT, Main.apiGetState(releaseId));
        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW, Main.apiGetState(releaseId));
        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED, Main.apiGetState(releaseId));
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "Updated headline"));
    }

    @Test
    void testVersionHistoryAndRendering() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}");
        String releaseId = Main.apiCreateRelease("Initial headline", "Initial body", "Test contact", new HashMap<>(), templateId, Collections.singleton("TestTag"));
        assertEquals("Initial headline\nInitial body", Main.apiRenderPlainText(releaseId));
        assertEquals(1, Main.apiGetVersionNumbers(releaseId).size());

        Main.apiUpdateField(releaseId, "headline", "Updated headline");
        assertEquals("Updated headline\nInitial body", Main.apiRenderPlainText(releaseId));
        assertEquals(2, Main.apiGetVersionNumbers(releaseId).size());
    }

    @Test
    void testSearchByAudience() {
        String tag1 = "tag1";
        String tag2 = "tag2";
        String tag3 = "tag3";
        
        String r1Id = Main.apiCreateRelease("Release with tag1", "Test body 1", "Test contact", new HashMap<>(), Main.apiCreateTemplate("Test Template 1", "{headline}\n{body}"), Collections.singleton(tag1));
        String r2Id = Main.apiCreateRelease("Release with tag1 and tag2", "Test body 2", "Test contact", new HashMap<>(), Main.apiCreateTemplate("Test Template 2", "{headline}\n{body}"), Set.of(tag1, tag2));
        String r3Id = Main.apiCreateRelease("Release with tag3", "Test body 3", "Test contact", new HashMap<>(), Main.apiCreateTemplate("Test Template 3", "{headline}\n{body}"), Collections.singleton(tag3));

        List<String> expectedOrSearch = List.of(r1Id, r2Id); 
        List<String> expectedAndSearch = List.of(r2Id); 
        assertEquals(expectedOrSearch, Main.apiSearchByAudience(Set.of(tag1, tag3), false));
        assertEquals(expectedAndSearch, Main.apiSearchByAudience(Set.of(tag1, tag3), true));
    }
}