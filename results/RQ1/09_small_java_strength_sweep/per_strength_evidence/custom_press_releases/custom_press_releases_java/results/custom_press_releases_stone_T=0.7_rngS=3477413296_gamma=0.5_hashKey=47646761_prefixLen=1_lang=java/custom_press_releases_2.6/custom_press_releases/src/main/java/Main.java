import java.util.*;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class Main {

    public static void main(String[] args) {
        resetInMemoryStore();
    }

    private static final Store store = new Store();

    public static void resetInMemoryStore() {
        store.reset();
    }

    public static String apiCreateTemplate(String name, String templateText) {
        return store.createTemplate(new Template(store.nextTemplateId(), name, templateText));
    }

    public static String apiCreateRelease(
            String headline, String body, String contact, Map<String, String> custom, String templateId, Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        return store.createRelease(new Release(store.nextReleaseId(), templateId, headline, body, contact, custom, tags));
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = store.getRelease(releaseId);
        Template template = store.getTemplate(release.templateId);
        return PlaceholderEngine.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        store.updateField(releaseId, fieldKey, newValue);
    }

    public static void apiSubmit(String releaseId) {
        store.changeState(releaseId, State.REVIEW);
    }

    public static void apiPublish(String releaseId) {
        store.changeState(releaseId, State.PUBLISHED);
    }

    public static String apiGetState(String releaseId) {
        return store.getRelease(releaseId).state.toString();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        return store.getRelease(releaseId).getVersionNumbers();
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return store.searchReleasesByTags(tags, matchAll);
    }

    private static class Store {
        private final Map<String, Template> templates = new HashMap<>();
        private final Map<String, Release> releases = new HashMap<>();
        private int templateSeq = 0;
        private int releaseSeq = 0;

        public void reset() {
            templates.clear();
            releases.clear();
            templateSeq = 0;
            releaseSeq = 0;
        }

        public String nextTemplateId() {
            return String.valueOf(++templateSeq);
        }

        public String nextReleaseId() {
            return String.valueOf(++releaseSeq);
        }

        public String createTemplate(Template template) {
            templates.put(template.id, template);
            return template.id;
        }

        public String createRelease(Release release) {
            releases.put(release.id, release);
            release.snapshot();
            return release.id;
        }

        public Release getRelease(String releaseId) {
            return releases.get(releaseId);
        }

        public Template getTemplate(String templateId) {
            return templates.get(templateId);
        }

        public void updateField(String releaseId, String fieldKey, String newValue) {
            Release release = releases.get(releaseId);
            if (release.state == State.PUBLISHED) {
                throw new IllegalStateException("Cannot update a PUBLISHED release.");
            }
            switch (fieldKey) {
                case "headline" -> Validator.validateFields(newValue, release.body, release.contact);
                case "body" -> Validator.validateFields(release.headline, newValue, release.contact);
                case "contact" -> Validator.validateFields(release.headline, release.body, newValue);
                default -> throw new IllegalArgumentException("Invalid field key");
            }
            release.updateField(fieldKey, newValue);
        }

        public void changeState(String releaseId, State targetState) {
            Release release = releases.get(releaseId);
            switch (release.state) {
                case DRAFT:
                    if (targetState != State.REVIEW) {
                        throw new IllegalStateException("Invalid transition.");
                    }
                    break;
                case REVIEW:
                    if (targetState != State.PUBLISHED) {
                        throw new IllegalStateException("Invalid transition.");
                    }
                    break;
                case PUBLISHED:
                    throw new IllegalStateException("Published releases cannot be transitioned further.");
                default:
                    throw new IllegalStateException("Unknown state.");
            }
            release.state = targetState;
        }

        public List<String> searchReleasesByTags(Set<String> tags, boolean matchAll) {
            List<String> matchedReleases = new ArrayList<>();
            for (Release release : releases.values()) {
                if (matchAll ? release.tags.containsAll(tags) : !Collections.disjoint(release.tags, tags)) {
                    matchedReleases.add(release.id);
                }
            }
            return matchedReleases;
        }
    }

    private static class Template {
        final String id;
        final String name;
        final String text;

        Template(String id, String name, String text) {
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
        int nextVersionNumber;

        Release(String id, String templateId, String headline, String body, String contact, Map<String, String> custom, Set<String> tags) {
            this.id = id;
            this.templateId = templateId;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = custom;
            this.tags = tags;
            this.state = State.DRAFT;
            this.versions = new ArrayList<>();
            this.nextVersionNumber = 1;
        }

        void snapshot() {
            Version version = new Version(
                    nextVersionNumber++,
                    headline,
                    body,
                    contact,
                    new HashMap<>(custom)
            );
            versions.add(version);
        }

        void updateField(String fieldKey, String newValue) {
            switch (fieldKey) {
                case "headline" -> headline = newValue;
                case "body" -> body = newValue;
                case "contact" -> contact = newValue;
                default -> throw new IllegalArgumentException("Invalid field key");
            }
            snapshot();
        }

        List<Integer> getVersionNumbers() {
            List<Integer> versionNumbers = new ArrayList<>();
            for (Version version : versions) {
                versionNumbers.add(version.number);
            }
            return versionNumbers;
        }
    }

    private static class Version {
        final int number;
        final String headline;
        final String body;
        final String contact;
        final Map<String, String> customCopy;

        Version(int number, String headline, String body, String contact, Map<String, String> customCopy) {
            this.number = number;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customCopy = customCopy;
        }
    }

    private static class Validator {
        private static final int MIN_LENGTH = 5;
        private static final int MAX_LENGTH = 100;

        static void validateFields(String headline, String body, String contact) {
            if (!isValidString(headline, MIN_LENGTH, MAX_LENGTH)) {
                throw new IllegalArgumentException("Invalid headline length.");
            }
            if (!isValidString(body, MIN_LENGTH, MAX_LENGTH)) {
                throw new IllegalArgumentException("Invalid body length.");
            }
            if (!isValidString(contact, MIN_LENGTH, MAX_LENGTH)) {
                throw new IllegalArgumentException("Invalid contact length.");
            }
        }

        private static boolean isValidString(String s, int minLength, int maxLength) {
            return s != null && s.length() >= minLength && s.length() <= maxLength;
        }
    }

    private static class PlaceholderEngine {
        static String render(String templateText, Release release) {
            String renderedText = templateText;
            renderedText = renderedText.replace("{headline}", release.headline);
            renderedText = renderedText.replace("{body}", release.body);
            renderedText = renderedText.replace("{contact}", release.contact);
            for (Map.Entry<String, String> entry : release.custom.entrySet()) {
                renderedText = renderedText.replace("{" + entry.getKey() + "}", entry.getValue());
            }
            return renderedText;
        }
    }

    enum State {
        DRAFT,
        REVIEW,
        PUBLISHED
    }
}

// src/test/java/MainTest.java
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    @BeforeEach
    void setup() {
        Main.resetInMemoryStore();
    }

    @Test
    void testTemplateCreation() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        assertNotNull(templateId);
        assertEquals("1", templateId);
    }

    @Test
    void testReleaseCreation() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "Test Body",
                "Test Contact",
                Map.of("customField", "CustomValue"),
                templateId,
                Set.of("tag1", "tag2")
        );
        assertNotNull(releaseId);
        assertEquals("1", releaseId);

        assertEquals("Test Headline", Main.apiRenderPlainText(releaseId));
    }

    @Test
    void testLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "Test Body",
                "Test Contact",
                Map.of(),
                templateId,
                Set.of()
        );
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "New Headline"));
    }

    @Test
    void testVersionHistory() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "Test Body",
                "Test Contact",
                Map.of(),
                templateId,
                Set.of()
        );
        assertEquals(List.of(1), Main.apiGetVersionNumbers(releaseId));

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals(List.of(1, 2), Main.apiGetVersionNumbers(releaseId));
    }

    @Test
    void testSearchByAudience() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        String releaseId1 = Main.apiCreateRelease(
                "Test Headline 1",
                "Test Body 1",
                "Test Contact 1",
                Map.of(),
                templateId,
                Set.of("tag1", "tag2")
        );
        String releaseId2 = Main.apiCreateRelease(
                "Test Headline 2",
                "Test Body 2",
                "Test Contact 2",
                Map.of(),
                templateId,
                Set.of("tag2", "tag3")
        );

        assertEquals(List.of(releaseId1, releaseId2), Main.apiSearchByAudience(Set.of("tag2"), false));
        assertEquals(List.of(releaseId2), Main.apiSearchByAudience(Set.of("tag2", "tag3"), true));
        assertEquals(List.of(), Main.apiSearchByAudience(Set.of("nonexistent"), false));
    }
}