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
        Release release = new Release(
                store.nextReleaseId(),
                templateId,
                headline,
                body,
                contact,
                customFields,
                tags,
                State.DRAFT
        );
        release.snapshot();
        store.releases.put(release.id, release);
        return release.id;
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = store.getRelease(releaseId);
        Template template = store.getTemplate(release.templateId);
        return PlaceholderEngine.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = store.getRelease(releaseId);
        if (release.state == State.PUBLISHED) {
            throw new IllegalStateException("Cannot update fields in a PUBLISHED state.");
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
        release.snapshot();
    }

    public static void apiSubmit(String releaseId) {
        Release release = store.getRelease(releaseId);
        if (release.state != State.DRAFT) {
            throw new IllegalStateException("Release is not in DRAFT state.");
        }
        release.state = State.REVIEW;
    }

    public static void apiPublish(String releaseId) {
        Release release = store.getRelease(releaseId);
        if (release.state != State.REVIEW) {
            throw new IllegalStateException("Release is not in REVIEW state.");
        }
        release.state = State.PUBLISHED;
    }

    public static String apiGetState(String releaseId) {
        return store.getRelease(releaseId).state.name();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        return store.getRelease(releaseId).versions.stream()
                .map(version -> version.number)
                .toList();
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return store.releases.values().stream()
                .filter(release -> matchTags(release.tags, tags, matchAll))
                .map(release -> release.id)
                .toList();
    }

    private static boolean matchTags(Set<String> releaseTags, Set<String> tags, boolean matchAll) {
        if (matchAll) {
            return tags.isEmpty() || releaseTags.containsAll(tags);
        } else {
            return !tags.isEmpty() && !Collections.disjoint(releaseTags, tags);
        }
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
            return Integer.toString(++templateSeq);
        }

        public String nextReleaseId() {
            return Integer.toString(++releaseSeq);
        }

        public String createTemplate(Template template) {
            templates.put(template.id, template);
            return template.id;
        }

        public Template getTemplate(String templateId) {
            Template template = templates.get(templateId);
            if (template == null) {
                throw new IllegalArgumentException("Template not found for id: " + templateId);
            }
            return template;
        }

        public Release getRelease(String releaseId) {
            Release release = releases.get(releaseId);
            if (release == null) {
                throw new IllegalArgumentException("Release not found for id: " + releaseId);
            }
            return release;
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
        int nextVersionNumber = 1;

        Release(String id, String templateId, String headline, String body, String contact, Map<String, String> custom, Set<String> tags, State state) {
            this.id = id;
            this.templateId = templateId;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = new HashMap<>(custom);
            this.tags = new HashSet<>(tags);
            this.state = state;
            this.versions = new ArrayList<>();
            snapshot();
        }

        void snapshot() {
            Version newVersion = new Version(
                    nextVersionNumber++,
                    headline,
                    body,
                    contact,
                    new HashMap<>(custom)
            );
            versions.add(newVersion);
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
            this.customCopy = new HashMap<>(customCopy);
        }
    }

    private static class PlaceholderEngine {
        private static final String PLACEHOLDER_PATTERN = "\\{([^}]+)\\}";

        static String render(String templateText, Release release) {
            StringBuilder rendered = new StringBuilder();
            int startIndex = 0;
            while (startIndex < templateText.length()) {
                int placeholderStart = templateText.indexOf('{', startIndex);
                if (placeholderStart == -1) {
                    rendered.append(templateText.substring(startIndex));
                    break;
                }
                rendered.append(templateText, startIndex, placeholderStart);
                int placeholderEnd = templateText.indexOf('}', placeholderStart);
                if (placeholderEnd == -1) {
                    rendered.append(templateText.substring(placeholderStart));
                    break;
                }
                String key = templateText.substring(placeholderStart + 1, placeholderEnd);
                String value = release.headline.equals(key) ? release.headline :
                              release.body.equals(key) ? release.body :
                              release.contact.equals(key) ? release.contact :
                              release.custom.getOrDefault(key, "{" + key + "}");
                rendered.append(value);
                startIndex = placeholderEnd + 1;
            }
            return rendered.toString();
        }
    }

    private static class Validator {
        static void validateFields(String headline, String body, String contact) {
            if (headline == null || headline.isBlank()) {
                throw new IllegalArgumentException("Headline cannot be null or empty.");
            }
            if (body == null || body.isBlank()) {
                throw new IllegalArgumentException("Body cannot be null or empty.");
            }
            if (contact == null || contact.isBlank()) {
                throw new IllegalArgumentException("Contact cannot be null or empty.");
            }
            // Add more specific validation logic here if needed
        }
    }

    private enum State {
        DRAFT,
        REVIEW,
        PUBLISHED
    }

    public static class MainTest {
        @Test
        void testInitializationAndRendering() {
            Main.main(new String[]{});
            String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}\nExtra: {extra}");
            String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", Map.of("extra", "Extra Info"), templateId, Set.of("TagA"));
            assertEquals("Test Headline\nTest Body\nContact: Test Contact\nExtra: Extra Info", Main.apiRenderPlainText(releaseId));
        }

        @Test
        void testLifecycleTransitionsAndVersioning() {
            Main.main(new String[]{});
            String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}");
            String releaseId = Main.apiCreateRelease("Initial", "Content", "Test Contact", Map.of(), templateId, Set.of());
            
            Main.apiUpdateField(releaseId, "headline", "Updated Headline");
            assertEquals(State.DRAFT.toString(), Main.apiGetState(releaseId));
            assertEquals(List.of(1, 2), Main.apiGetVersionNumbers(releaseId));
            
            Main.apiSubmit(releaseId);
            assertEquals(State.REVIEW.toString(), Main.apiGetState(releaseId));
            assertThrowsExactly(IllegalStateException.class, (Executable) () -> Main.apiUpdateField(releaseId, "headline", "Invalid Update"));
            assertEquals(List.of(1, 2), Main.apiGetVersionNumbers(releaseId));
            
            Main.apiPublish(releaseId);
            assertEquals(State.PUBLISHED.toString(), Main.apiGetState(releaseId));
            assertThrowsExactly(IllegalStateException.class, (Executable) () -> Main.apiSubmit(releaseId));
        }

        @Test
        void testSearchByAudience() {
            Main.main(new String[]{});
            String templateId = Main.apiCreateTemplate("Test Template", "{headline}");
            String release1 = Main.apiCreateRelease("Test 1", "", "Test Contact 1", Map.of(), templateId, Set.of("TagA", "TagB"));
            String release2 = Main.apiCreateRelease("Test 2", "", "Test Contact 2", Map.of(), templateId, Set.of("TagA"));
            String release3 = Main.apiCreateRelease("Test 3", "", "Test Contact 3", Map.of(), templateId, Set.of("TagC"));
            String release4 = Main.apiCreateRelease("Test 4", "", "Test Contact 4", Map.of(), templateId, Set.of());

            assertEquals(List.of(release1, release2), Main.apiSearchByAudience(Set.of("TagA"), false));
            assertEquals(List.of(release1), Main.apiSearchByAudience(Set.of("TagA", "TagB"), true));
            assertEquals(List.of(release3), Main.apiSearchByAudience(Set.of("TagC"), true));
            assertEquals(List.of(release1, release2, release3, release4), Main.apiSearchByAudience(Collections.emptySet(), false));
        }
    }
}