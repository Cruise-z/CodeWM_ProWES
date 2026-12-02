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
        private State state;
        private final List<Version> versions;
        private int nextVersionNumber = 1;

        Release(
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
            this.custom = new HashMap<>(custom);
            this.tags = new LinkedHashSet<>(tags);
            this.state = State.DRAFT;
            this.versions = new ArrayList<>();
            snapshot();
        }

        void setState(State newState) {
            switch (newState) {
                case DRAFT:
                    throw new IllegalStateException("Invalid transition");
                case REVIEW:
                    if (state != State.DRAFT) {
                        throw new IllegalStateException("Invalid transition");
                    }
                    break;
                case PUBLISHED:
                    if (state != State.REVIEW) {
                        throw new IllegalStateException("Invalid transition");
                    }
                    break;
                default:
                    throw new IllegalArgumentException("Invalid state");
            }
            this.state = newState;
        }

        void snapshot() {
            Version newVersion = new Version(
                    nextVersionNumber++, 
                    headline, 
                    body, 
                    contact, 
                    new LinkedHashMap<>(this.custom)
                ); 
            versions.add(newVersion);
        }

        void updateField(String key, String value) {
            if (key == null || key.isBlank()) {
                throw new IllegalArgumentException("Field key can't be null or empty.");
            }
            if (key.equalsIgnoreCase("headline")) {
                this.headline = value;
            } else if (key.equalsIgnoreCase("body")) {
                this.body = value;
            } else if (key.equalsIgnoreCase("contact")) {
                this.contact = value;
            } else {
                this.custom.put(key, value);
            }
            snapshot();
        }

        String getId() {
            return id;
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

        List<Integer> getVersionNumbers() {
            List<Integer> numbers = new ArrayList<>();
            for (Version version : versions) {
                numbers.add(version.getNumber());
            }
            return numbers;
        }

        String getTemplateId() {
            return template.id;
        }

        boolean matchTags(Set<String> tags, boolean matchAll) {
            if (tags.isEmpty()) {
                return false;
            }
            if (matchAll) {
                return this.tags.containsAll(tags);
            } else {
                return !Collections.disjoint(this.tags, tags);
            }
        }

        State getState() {
            return state;
        }
    }

    private static class Version {
        private final int number;
        private final String headline;
        private final String body;
        private final String contact;
        private final Map<String, String> customCopy;

        Version(int number, String headline, String body, String contact, Map<String, String> customMap) {
            this.number = number;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customCopy = new LinkedHashMap<>(customMap);
        }

        int getNumber() {
            return number;
        }
    }

    private static class PlaceholderEngine {
        private PlaceholderEngine() {}  // Private constructor to prevent instantiation

        static String render(String templateText, Release release) {
            String renderedText = templateText;
            renderedText = renderedText.replace("{headline}", release.getHeadline());
            renderedText = renderedText.replace("{body}", release.getBody());
            renderedText = renderedText.replace("{contact}", release.getContact());
            for (Map.Entry<String, String> custom : release.custom.entrySet()) {
                renderedText = renderedText.replace(String.format("{%s}", custom.getKey()), custom.getValue());
            }
            return renderedText;
        }
    }

    private static class Validator {
        private Validator() {}  // Private constructor to prevent instantiation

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
            // Add further validation logic here if needed
        }
    }

    private enum State {
        DRAFT,
        REVIEW,
        PUBLISHED
    }
}

class MainTest {
    @Test
    void testInitialization() {
        assertDoesNotThrow((Executable) Main::resetInMemoryStore);
        assertNotNull(Main.apiCreateTemplate("Test Template", "{headline}\n{body} -- {contact}"));
    }

    @Test
    void testLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body} -- {contact}");
        String releaseId = Main.apiCreateRelease("Initial", "Content", "test@example.com", Map.of(), templateId, Set.of());

        assertEquals("DRAFT", Main.apiGetState(releaseId));
        assertThrowsExactly(IllegalStateException.class, () -> Main.apiPublish(releaseId));
        assertDoesNotThrow(() -> Main.apiSubmit(releaseId));
        assertEquals("REVIEW", Main.apiGetState(releaseId));
        assertDoesNotThrow(() -> Main.apiPublish(releaseId));
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));
        assertThrowsExactly(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Updated headline"));

        List<Integer> versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versions.size());
    }

    @Test
    void testPlaceholderSubstitution() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body} -- {contact}\nCustom: {fieldA}");
        String releaseId = Main.apiCreateRelease("Initial", "Content", "test@example.com", Map.of(), templateId, Set.of());

        assertEquals("Initial\nContent -- test@example.com\nCustom: \n", Main.apiRenderPlainText(releaseId));
        assertDoesNotThrow(() -> Main.apiUpdateField(releaseId, "headline", "Updated headline"));
        assertEquals("Updated headline\nContent -- test@example.com\nCustom: \n", Main.apiRenderPlainText(releaseId));
        assertDoesNotThrow(() -> Main.apiUpdateField(releaseId, "fieldA", "Value A"));
        assertEquals("Updated headline\nContent -- test@example.com\nCustom: Value A\n", Main.apiRenderPlainText(releaseId));
    }

    @Test
    void testSearchByAudience() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body} -- {contact}");

        String rel1Id = Main.apiCreateRelease("Rel1 Headline", "Content", "test@example.com", Map.of(), templateId, Set.of("A", "B", "C"));
        String rel2Id = Main.apiCreateRelease("Rel2 Headline", "Content", "test@example.com", Map.of(), templateId, Set.of("A"));
        String rel3Id = Main.apiCreateRelease("Rel3 Headline", "Content", "test@example.com", Map.of(), templateId, Set.of());

        List<String> matchesAnd = Main.apiSearchByAudience(Set.of("A", "B"), true);
        assertEquals(List.of(rel1Id), matchesAnd);

        List<String> matchesOr = Main.apiSearchByAudience(Set.of("A", "D"), false);
        assertEquals(List.of(rel1Id, rel2Id), matchesOr);

        List<String> matchesNone = Main.apiSearchByAudience(Collections.emptySet(), true);
        assertEquals(List.of(), matchesNone);

        List<String> matchesAny = Main.apiSearchByAudience(Collections.emptySet(), false);
        assertEquals(List.of(), matchesAny);
    }
}