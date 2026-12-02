import org.junit.jupiter.api.Test;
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
        String templateId = store.nextTemplateId();
        Template template = new Template(templateId, name, templateText);
        store.templates.put(templateId, template);
        return templateId;
    }

    public static String apiCreateRelease(
            String headline, String body, String contact, 
            Map<String, String> customFields, 
            String templateId, Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        String releaseId = store.nextReleaseId();
        Template template = store.templates.getOrDefault(templateId, null);
        if (template == null) {
            throw new IllegalArgumentException("Invalid template ID");
        }
        Release release = new Release(releaseId, template.id, headline, body, contact, customFields, tags);
        store.releases.put(releaseId, release);
        release.snapshot(); // Create initial snapshot
        return release.id;
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = store.releases.getOrDefault(releaseId, null);
        if (release == null) {
            throw new IllegalArgumentException("Invalid release ID");
        }
        Template template = store.templates.get(release.templateId);
        return PlaceholderEngine.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = store.releases.getOrDefault(releaseId, null);
        if (release == null) {
            throw new IllegalArgumentException("Invalid release ID");
        }
        if (release.state != State.DRAFT && release.state != State.REVIEW) {
            throw new IllegalStateException("Release cannot be updated in its current state");
        }
        switch (fieldKey) {
            case "headline" -> {
                Validator.validateFields(newValue, release.body, release.contact);
                release.headline = newValue;
            }
            case "body" -> {
                Validator.validateFields(release.headline, newValue, release.contact);
                release.body = newValue;
            }
            case "contact" -> {
                Validator.validateFields(release.headline, release.body, newValue);
                release.contact = newValue;
            }
            default -> release.custom.put(fieldKey, newValue);
        }
        release.snapshot(); // Create new version snapshot
    }

    public static void apiSubmit(String releaseId) {
        transitionLifecycle(releaseId, State.REVIEW);
    }

    public static void apiPublish(String releaseId) {
        transitionLifecycle(releaseId, State.PUBLISHED);
    }

    private static void transitionLifecycle(String releaseId, State targetState) {
        Release release = store.releases.getOrDefault(releaseId, null);
        if (release == null) {
            throw new IllegalArgumentException("Invalid release ID");
        }
        switch (release.state) {
            case DRAFT -> {
                if (targetState != State.REVIEW) {
                    throw new IllegalStateException("Invalid lifecycle transition");
                }
                release.state = State.REVIEW;
            }
            case REVIEW -> {
                if (targetState != State.PUBLISHED) {
                    throw new IllegalStateException("Invalid lifecycle transition");
                }
                release.state = State.PUBLISHED;
            }
            case PUBLISHED -> {
                throw new IllegalStateException("Published release cannot change state");
            }
        }
    }

    public static String apiGetState(String releaseId) {
        Release release = store.releases.getOrDefault(releaseId, null);
        if (release == null) {
            throw new IllegalArgumentException("Invalid release ID");
        }
        return release.state.toString();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        Release release = store.releases.getOrDefault(releaseId, null);
        if (release == null) {
            throw new IllegalArgumentException("Invalid release ID");
        }
        List<Integer> versions = new ArrayList<>();
        for (Version version : release.versions) {
            versions.add(version.number);
        }
        return versions;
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

    private static class Store {
        Map<String, Template> templates = new HashMap<>();
        Map<String, Release> releases = new HashMap<>();
        int templateSeq = 0;
        int releaseSeq = 0;

        void reset() {
            templates.clear();
            releases.clear();
            templateSeq = 0;
            releaseSeq = 0;
        }

        String nextTemplateId() {
            return Integer.toString(++templateSeq);
        }

        String nextReleaseId() {
            return Integer.toString(++releaseSeq);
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
        Map<String, String> custom = new HashMap<>();
        Set<String> tags;
        State state = State.DRAFT;
        List<Version> versions = new ArrayList<>();
        int nextVersionNumber = 0;

        Release(String id, String templateId, String headline, String body, String contact, Map<String, String> custom, Set<String> tags) {
            this.id = id;
            this.templateId = templateId;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = custom;
            this.tags = tags;
            snapshot(); // Create initial snapshot
        }

        void snapshot() {
            Map<String, String> customCopy = new HashMap<>(this.custom);
            Version version = new Version(++nextVersionNumber, headline, body, contact, customCopy);
            versions.add(version);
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
            // Add more validation as needed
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

    private enum State {
        DRAFT, REVIEW, PUBLISHED
    }

}

// src/test/java/MainTest.java
class MainTest {

    @Test
    void testInitialization() {
        Main.resetInMemoryStore();
        assertNotNull(Main.store);
        assertEquals(0, Main.store.releaseSeq);
        assertEquals(0, Main.store.templateSeq);
        assertEquals(0, Main.store.releases.size());
        assertEquals(0, Main.store.templates.size());
    }

    @Test
    void testLifecycleTransitions() {
        Main.resetInMemoryStore();
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "contact", Map.of(), templateId, Set.of());

        assertEquals("DRAFT", Main.apiGetState(releaseId));
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Updated Headline"));
    }

    @Test
    void testRendering() {
        Main.resetInMemoryStore();
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "contact", Map.of(), templateId, Set.of());

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Initial Headline\nInitial Body", renderedText);

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Updated Headline\nInitial Body", renderedText);

        renderedText = Main.apiRenderPlainText(releaseId); // Ensure rendering consistency
        assertEquals("Updated Headline\nInitial Body", renderedText);

        assertThrows(IllegalArgumentException.class, () -> Main.apiRenderPlainText("invalidReleaseId"));
    }

    @Test
    void testSearchByAudience() {
        Main.resetInMemoryStore();
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}");
        
        String release1Id = Main.apiCreateRelease("Headline 1", "Body 1", "contact", Map.of(), templateId, Set.of("dev", "prod"));
        String release2Id = Main.apiCreateRelease("Headline 2", "Body 2", "contact", Map.of(), templateId, Set.of("qa", "prod"));
        String release3Id = Main.apiCreateRelease("Headline 3", "Body 3", "contact", Map.of(), templateId, Set.of("dev"));

        List<String> matchesAnd = Main.apiSearchByAudience(Set.of("dev", "prod"), true);
        assertEquals(List.of(release1Id), matchesAnd);

        List<String> matchesOr = Main.apiSearchByAudience(Set.of("dev", "prod"), false);
        assertEquals(List.of(release1Id, release2Id, release3Id), matchesOr);
    }
}