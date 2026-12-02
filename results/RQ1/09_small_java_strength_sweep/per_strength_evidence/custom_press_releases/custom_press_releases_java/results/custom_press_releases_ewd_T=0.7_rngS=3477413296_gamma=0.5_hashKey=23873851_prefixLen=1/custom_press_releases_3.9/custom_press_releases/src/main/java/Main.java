import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class Main {
    private static final Store STORE = new Store();

    public static void main(String[] args) {
        // Initialize and reset in-memory store
        STORE.reset();
    }

    public static void resetInMemoryStore() {
        STORE.reset();
    }

    public static String apiCreateTemplate(String name, String templateText) {
        String templateId = STORE.nextTemplateId();
        Template template = new Template(templateId, name, templateText);
        STORE.templates.put(templateId, template);
        return templateId;
    }

    public static String apiCreateRelease(String headline, String body, String contact,
                                         Map<String, String> custom, String templateId, Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        String releaseId = STORE.nextReleaseId();
        Template template = STORE.templates.get(templateId);
        Release release = new Release(releaseId, template.id, headline, body, contact, custom, tags);
        release.snapshot();
        STORE.releases.put(releaseId, release);
        return releaseId;
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = STORE.releases.get(releaseId);
        Template template = STORE.templates.get(release.templateId);
        return PlaceholderEngine.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = STORE.releases.get(releaseId);
        switch (fieldKey) {
            case "headline" -> Validator.validateFields(newValue, release.body, release.contact);
            case "body" -> Validator.validateFields(release.headline, newValue, release.contact);
            case "contact" -> Validator.validateFields(release.headline, release.body, newValue);
            default -> release.custom.put(fieldKey, newValue);
        }
        release.update(fieldKey, newValue);
        release.snapshot();
    }

    public static void apiSubmit(String releaseId) {
        Release release = STORE.releases.get(releaseId);
        release.changeState(State.REVIEW);
    }

    public static void apiPublish(String releaseId) {
        Release release = STORE.releases.get(releaseId);
        release.changeState(State.PUBLISHED);
    }

    public static String apiGetState(String releaseId) {
        Release release = STORE.releases.get(releaseId);
        return release.state.toString();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        Release release = STORE.releases.get(releaseId);
        List<Integer> versionNumbers = new ArrayList<>();
        for (Version version : release.versions) {
            versionNumbers.add(version.number);
        }
        return versionNumbers;
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        List<String> matchingReleases = new ArrayList<>();
        for (Map.Entry<String, Release> entry : STORE.releases.entrySet()) {
            if (matchesTags(entry.getValue().tags, tags, matchAll)) {
                matchingReleases.add(entry.getKey());
            }
        }
        Collections.sort(matchingReleases);
        return matchingReleases;
    }

    private static boolean matchesTags(Set<String> releaseTags, Set<String> searchTags, boolean matchAll) {
        if (matchAll) {
            return releaseTags.containsAll(searchTags);
        } else {
            return !Collections.disjoint(releaseTags, searchTags);
        }
    }

    private static class Store {
        final Map<String, Template> templates = new HashMap<>();
        final Map<String, Release> releases = new HashMap<>();
        int templateSeq = 0;
        int releaseSeq = 0;

        void reset() {
            templates.clear();
            releases.clear();
            templateSeq = 0;
            releaseSeq = 0;
        }

        String nextTemplateId() {
            return "TEMPLATE_" + templateSeq++;
        }

        String nextReleaseId() {
            return "RELEASE_" + releaseSeq++;
        }
    }

    private static final class Template {
        final String id;
        final String name;
        final String text;

        Template(String id, String name, String text) {
            this.id = id;
            this.name = name;
            this.text = text;
        }
    }

    private static final class Release {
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

        Release(String id, String templateId, String headline, String body, String contact,
                Map<String, String> custom, Set<String> tags) {
            this.id = id;
            this.templateId = templateId;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = new HashMap<>(custom);
            this.tags = new HashSet<>(tags);
            this.state = State.DRAFT;
            this.versions = new ArrayList<>();
        }

        void changeState(State newState) {
            switch (state) {
                case DRAFT:
                    if (newState != State.REVIEW) throw new IllegalStateException("Invalid transition: cannot transition directly from DRAFT to PUBLISHED.");
                    break;
                case REVIEW:
                    if (newState != State.PUBLISHED) throw new IllegalStateException("Invalid transition: can only transition from REVIEW to PUBLISHED.");
                    break;
                case PUBLISHED:
                    throw new IllegalStateException("Invalid transition: cannot transition from PUBLISHED.");
                default:
                    throw new UnsupportedOperationException("Unexpected state: " + state);
            }
            this.state = newState;
        }

        void update(String fieldKey, String newValue) {
            switch (fieldKey) {
                case "headline" -> headline = newValue;
                case "body" -> body = newValue;
                case "contact" -> contact = newValue;
                default -> custom.put(fieldKey, newValue);
            }
        }

        void snapshot() {
            versions.add(new Version(nextVersionNumber++, headline, body, contact,
                    Map.copyOf(custom)));
        }
    }

    private static final class Version {
        final int number;
        final String headline;
        final String body;
        final String contact;
        final Map<String, String> customCopy;

        Version(int number, String headline, String body, String contact,
                Map<String, String> custom) {
            this.number = number;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customCopy = Map.copyOf(custom);
        }
    }

    private static final class Validator {
        static void validateFields(String headline, String body, String contact) {
            if (headline == null || headline.trim().isEmpty()) {
                throw new IllegalArgumentException("Headline cannot be null or empty.");
            }
            if (body == null || body.trim().isEmpty()) {
                throw new IllegalArgumentException("Body cannot be null or empty.");
            }
            if (contact == null || contact.trim().isEmpty()) {
                throw new IllegalArgumentException("Contact cannot be null or empty.");
            }
        }
    }

    private static final class PlaceholderEngine {
        static final Pattern PLACEHOLDER_PATTERN = Pattern.compile("\\{\\{(.*?)\\}\\}");

        static String render(String templateText, Release release) {
            Matcher matcher = PLACEHOLDER_PATTERN.matcher(templateText);
            StringBuffer buffer = new StringBuffer();
            while (matcher.find()) {
                String key = matcher.group(1);
                String replacement;
                switch (key) {
                    case "headline" -> replacement = release.headline;
                    case "body" -> replacement = release.body;
                    case "contact" -> replacement = release.contact;
                    default -> replacement = release.custom.getOrDefault(key, matcher.group(0));
                }
                matcher.appendReplacement(buffer, Matcher.quoteReplacement(replacement));
            }
            matcher.appendTail(buffer);
            return buffer.toString();
        }
    }

    private enum State {
        DRAFT, REVIEW, PUBLISHED
    }

    static final class MainTest {
        @Test
        void testBootstrapAndRendering() {
            Main.main(new String[]{});
            String templateId = Main.apiCreateTemplate("Test Template", "{{headline}} - {{body}} - Contact: {{contact}}");
            String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", Map.of("extraField", "Extra Value"),
                    templateId, Set.of("Tag1", "Tag2"));
            String result = Main.apiRenderPlainText(releaseId);
            assertEquals("Test Headline - Test Body - Contact: Test Contact", result);

            Main.apiUpdateField(releaseId, "headline", "Updated Headline");
            Main.apiSubmit(releaseId);
            Main.apiPublish(releaseId);
            assertEquals(State.PUBLISHED.toString(), Main.apiGetState(releaseId));
        }

        @Test
        void testLifecycleAndVersioning() {
            Main.main(new String[]{});
            String templateId = Main.apiCreateTemplate("Test Template", "{{headline}} - {{body}} - Contact: {{contact}}");
            String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", Map.of(),
                    templateId, Set.of("Tag1"));

            Main.apiUpdateField(releaseId, "body", "Updated Body");
            assertEquals(2, Main.apiGetVersionNumbers(releaseId).size());

            Main.apiSubmit(releaseId);
            assertThrows(IllegalArgumentException.class, () -> Main.apiSubmit(releaseId));
            assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "contact", "Updated Contact"));
            Main.apiPublish(releaseId);
            assertThrows(IllegalArgumentException.class, () -> Main.apiSubmit(releaseId));
        }

        @Test
        void testAudienceTagSearchSemantics() {
            Main.main(new String[]{});
            String templateId = Main.apiCreateTemplate("Test Template", "{{headline}} - {{body}} - Contact: {{contact}}");
            String releaseId1 = Main.apiCreateRelease("Test Headline", "Test Body 1", "Test Contact 1", Map.of(),
                    templateId, Set.of("Tag1", "Tag2"));
            String releaseId2 = Main.apiCreateRelease("Test Headline", "Test Body 2", "Test Contact 2", Map.of(),
                    templateId, Set.of("Tag2", "Tag3"));
            String releaseId3 = Main.apiCreateRelease("Test Headline", "Test Body 3", "Test Contact 3", Map.of(),
                    templateId, Set.of("Tag4", "Tag5"));

            assertEquals(List.of(releaseId1, releaseId2), Main.apiSearchByAudience(Set.of("Tag2"), false));
            assertEquals(List.of(releaseId2), Main.apiSearchByAudience(Set.of("Tag2", "Tag3"), true));
        }
    }
}