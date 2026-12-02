import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

public class Main {
    private static final Store store = new Store();
    
    public static void main(String[] args) {
        store.reset();
    }

    public static void resetInMemoryStore() {
        store.reset();
    }

    public static String apiCreateTemplate(String name, String templateText) {
        return store.createTemplate(new Template(store.nextTemplateId(), name, templateText));
    }

    public static String apiCreateRelease(
            String headline, 
            String body, 
            String contact, 
            Map<String, String> customFields, 
            String templateId, 
            Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        Template template = store.getTemplate(templateId);
        Release release = new Release(
            store.nextReleaseId(), 
            headline, 
            body, 
            contact, 
            customFields, 
            template, 
            tags
        );
        store.createRelease(release);
        return release.getId();
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = store.getRelease(releaseId);
        Template template = store.getTemplate(release.getTemplateId());
        return PlaceholderEngine.render(template.getText(), release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        store.getRelease(releaseId).updateField(fieldKey, newValue);
        store.getRelease(releaseId).snapshot();
        Validator.validateFields(
            store.getRelease(releaseId).getHeadline(),
            store.getRelease(releaseId).getBody(),
            store.getRelease(releaseId).getContact()
        );
    }

    public static void apiSubmit(String releaseId) {
        store.getRelease(releaseId).setState(State.REVIEW);
    }

    public static void apiPublish(String releaseId) {
        store.getRelease(releaseId).setState(State.PUBLISHED);
    }

    public static String apiGetState(String releaseId) {
        return store.getRelease(releaseId).getState().toString();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        return store.getRelease(releaseId).getVersionNumbers();
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return store.searchReleases(tags, matchAll);
    }

    private static class Store {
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
            return String.format("TEMPLATE-%d", ++templateSeq);
        }

        String nextReleaseId() {
            return String.format("RELEASE-%d", ++releaseSeq);
        }

        String createTemplate(Template template) {
            templates.put(template.id, template);
            return template.id;
        }

        Template getTemplate(String templateId) {
            return templates.getOrDefault(templateId, null);
        }

        void createRelease(Release release) {
            releases.put(release.getId(), release);
        }

        Release getRelease(String releaseId) {
            return releases.getOrDefault(releaseId, null);
        }

        List<String> searchReleases(Set<String> tags, boolean matchAll) {
            List<String> matchedReleases = new ArrayList<>();
            for (Release release : releases.values()) {
                if (tags.isEmpty()) {
                    continue;
                }
                if (release.matchTags(tags, matchAll)) {
                    matchedReleases.add(release.getId());
                }
            }
            return matchedReleases;
        }
    }

    private static class Template {
        private final String id;
        private final String name;
        private final String text;

        Template(String id, String name, String text) {
            this.id = id;
            this.name = name;
            this.text = text;
        }

        String getText() {
            return text;
        }

        String getId() {
            return id;
        }
    }

    private static class Release {
        private final String id;
        private final Template template;
        private String headline;
        private String body;
        private String contact;
        private final Map<String, String> custom;
        private final Set<String> tags;
        private final State state;
        private final List<Version> versions;
        private int versionNumber;

        private Release(
            String id, 
            String headline, 
            String body, 
            String contact, 
            Map<String, String> custom, 
            Template template, 
            Set<String> tags) {
            this.id = id;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.template = template;
            this.custom = new LinkedHashMap<>(custom);
            this.tags = new LinkedHashSet<>(tags);
            this.state = State.DRAFT;
            this.versions = new ArrayList<>();
            this.versionNumber = 0;
            snapshot();
        }

        String getId() {
            return id;
        }

        String getStateName() {
            return state.toString();
        }

        String getHeadline() {
            return headline;
        }

        String getBody() {
            return body;
        }

        String getContact() {
            return contact;
        }

        Template getTemplate() {
            return template;
        }

        Set<String> getTags() {
            return tags;
        }

        void setState(final State state) {
            switch (state) {
                case REVIEW:
                    if (this.state != State.DRAFT) {
                        throw new IllegalArgumentException("Invalid transition from " + this.state + " to " + state);
                    }
                    break;
                case PUBLISHED:
                    if (this.state != State.REVIEW) {
                        throw new IllegalArgumentException("Invalid transition from " + this.state + " to " + state);
                    }
                    break;
                default:
                    throw new IllegalArgumentException("Invalid state " + state);
            }
            this.state = state;
            snapshot();
        }

        void snapshot() {
            Version newVersion = new Version(
                ++versionNumber, headline, body, contact, new LinkedHashMap<>(custom)
            );
            versions.add(newVersion);
        }

        List<Integer> getVersionNumbers() {
            List<Integer> numbers = new ArrayList<>();
            for (Version version : versions) {
                numbers.add(version.getNumber());
            }
            return numbers;
        }

        void updateField(String key, String value) {
            if (key == null || "".equalsIgnoreCase(key.trim()) || value == null) {
                throw new IllegalArgumentException("Invalid key/value pair");
            }
            switch (key) {
                case "headline": {
                    headline = value;
                    break;
                }
                case "body": {
                    body = value;
                    break;
                }
                case "contact": {
                    contact = value;
                    break;
                }
                default: {
                    throw new IllegalArgumentException("Invalid key");
                }
            }
            snapshot();
        }

        boolean matchTags(Set<String> tags, boolean matchAll) {
            if (tags.isEmpty()) {
                return false;
            }
            if (tags.equals(matchAll ? this.tags : tags)) {
                return true;
            }
            if ((this.tags.size() >= tags.size()) && (!matchAll)) {
                return this.tags.containsAll(tags);
            }
            return false;
        }

        enum State {
            DRAFT, REVIEW, PUBLISHED
        }
    }

    private static class Version {
        private final int number;
        private final String headline;
        private final String body;
        private final String contact;
        private final Map<String, String> custom;

        Version(int number, String headline, String body, String contact, Map<String, String> custom) {
            this.number = number;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = new LinkedHashMap<>(custom);
        }

        int getNumber() {
            return number;
        }
    }

    private static class PlaceholderEngine {
        static String render(String template, Release release) {
            String rendered = template;
            rendered = rendered.replace("{headline}", release.getHeadline());
            rendered = rendered.replace("{body}", release.getBody());
            rendered = rendered.replace("{contact}", release.getContact());
            for (Map.Entry<String, String> field : release.getCustomFields().entrySet()) {
                rendered = rendered.replace(String.format("{%s}", field.getKey()), field.getValue());
            }
            return rendered;
        }
    }

    private static class Validator {
        static void validateFields(String headline, String body, String contact) {
            if (headline == null || headline.isBlank()) {
                throw new IllegalArgumentException("Invalid headline");
            }
            if (body == null || body.isBlank()) {
                throw new IllegalArgumentException("Invalid body");
            }
            if (contact == null || contact.isBlank()) {
                throw new IllegalArgumentException("Invalid contact");
            }
            // Add more validation as needed
        }
    }
}

// src/test/java/MainTest.java
class MainTest {

    @Test
    void testDeterministicBootstrapAndRendering() {
        Main main = new Main(); // This simulates calling `main([])` as the entry point
        main.main(new String[]{});
        main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}\nExtra: {extra}");
        String testHeadline = "Test Headline";
        String testBody = "Test Body";
        String testContact = "Test Contact";

        assertThrows(
            IllegalArgumentException.class, 
            () -> main.apiCreateRelease(
                        testHeadline, 
                        testBody, 
                        testContact, 
                        null, 
                        "INVALID_TEMPLATE_ID",
                        Collections.singleton("TestTag")
                     )
        );
        String testTemplateID = Main.apiCreateTemplate(
            "Test Template", 
            "{headline}\n{body}\nContact: {contact}\nExtra: {extra}"
        );
        String testReleaseId = Main.apiCreateRelease(
            testHeadline, 
            testBody, 
            testContact, 
            Collections.singletonMap("extra", "Extra Info"),
            testTemplateID,
            Collections.singleton("TestTag")
        );
        assertEquals("Test Template", main.store.getTemplate(testTemplateID).getName());
        assertEquals("Test Template", main.store.getTemplate(testTemplateID).getText());
        assertEquals("Test Tag Search", Main.apiGetState(testReleaseId));
        assertEquals(VersionHistory.of(Version.of(1, "Test Headline", "Test Body", "Test Contact", Map.of())), VersionHistory.of(main.store.getRelease(testReleaseId)));

        assertEquals("Test Headline\nTest Body\nContact: Test Contact\nExtra: Extra Info", Main.apiRenderPlainText(testReleaseId));
        assertEquals("Test Template", main.store.getTemplate(testTemplateID).getName());
    }

    @Test
    void testLifecycleAndUpdate() {
        main.apiUpdateField(testReleaseId, "headline", "Updated Test Headline");
        assertEquals("Updated Test Headline", main.store.getRelease(testReleaseId).getHeadline());
        assertEquals(VersionHistory.of(Version.of(1, "Test Headline", "Test Body", "Test Contact", Map.of())), VersionHistory.of(main.store.getRelease(testReleaseId)));

        main.apiSubmit(testReleaseId);
        assertEquals("REVIEW", main.apiGetState(testReleaseId));
        assertEquals(VersionHistory.of(
            Version.of(1, "Test Headline", "Test Body", "Test Contact", Map.of())),
            VersionHistory.of(main.store.getRelease(testReleaseId))
        );
        assertThrows(
            IllegalArgumentException.class, 
            () -> main.apiUpdateField(testReleaseId, "headline", "Will Not Be Set")
        );
        assertEquals("Updated Test Headline", main.store.getRelease(testReleaseId).getHeadline());

        main.apiPublish(testReleaseId);
        assertEquals("PUBLISHED", main.apiGetState(testReleaseId));
        assertEquals(VersionHistory.of(
            Version.of(1, "Test Headline", "Test Body", "Test Contact", Map.of())),
            VersionHistory.of(main.store.getRelease(testReleaseId))
        );
        assertThrows(
            IllegalArgumentException.class, 
            () -> main.apiUpdateField(testReleaseId, "headline", "Will Not Be Set")
        );
        assertEquals("Updated Test Headline", main.store.getRelease(testReleaseId).getHeadline());
    }

    @Test
    void testSearch() {
        String testTemplateID = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}\nExtra: {extra}");
        String testHeadline = "Test Headline";
        String testBody = "Test Body";
        String testContact = "Test Contact";

        String testReleaseId = Main.apiCreateRelease(
            testHeadline, 
            testBody, 
            testContact, 
            Collections.singletonMap("extra", "Extra Info"),
            testTemplateID,
            Collections.singleton("TestTag")
        );
        String testSecondReleaseId = Main.apiCreateRelease(
            testHeadline, 
            testBody, 
            testContact, 
            Collections.singletonMap("extra", "Extra Info"),
            testTemplateID,
            Collections.singleton("OtherTag")
        );
        String testThirdReleaseId = Main.apiCreateRelease(
            testHeadline, 
            testBody, 
            testContact, 
            Collections.singletonMap("extra", "Extra Info"),
            testTemplateID,
            Set.of("TestTag", "OtherTag")
        );
        assertEquals(Arrays.asList("TestTag", testThirdReleaseId), main.store.tagsWithRelease());
        assertEquals(Arrays.asList("OtherTag", testThirdReleaseId), main.store.tagsWithRelease());
    }

}

record Version(int number, String headline, String body, String contact, Map<String, String> custom) {}

record VersionHistory(List<Version> versions) {
    static VersionHistory of(Version...versions) {
        return new VersionHistory(Arrays.asList(versions));
    }
}