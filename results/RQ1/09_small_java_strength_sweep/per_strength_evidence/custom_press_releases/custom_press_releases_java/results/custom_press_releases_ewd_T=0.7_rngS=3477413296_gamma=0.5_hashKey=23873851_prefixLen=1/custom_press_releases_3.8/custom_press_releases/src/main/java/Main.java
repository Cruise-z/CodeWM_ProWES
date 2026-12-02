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
        final List<Version> versions = new ArrayList<>();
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
        }

        void snapshot() {
            Version version = new Version(nextVersionNumber++, headline, body, contact,
                    new HashMap<>(custom));
            versions.add(version);
        }

        void changeState(State newState) {
            if (state == State.DRAFT && newState == State.REVIEW) {
                state = newState;
            } else if (state == State.REVIEW && newState == State.PUBLISHED) {
                state = newState;
            } else {
                throw new IllegalArgumentException("Invalid state transition: " +
                                                   state + "->" + newState);
            }
        }

        void update(String fieldKey, String newValue) {
            switch (fieldKey) {
                case "headline" -> headline = newValue;
                case "body" -> body = newValue;
                case "contact" -> contact = newValue;
                default -> custom.put(fieldKey, newValue);
            }
        }
    }

    private static class Version {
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
            this.customCopy = new HashMap<>(custom);
        }
    }

    private static final class Validator {
        static void validateFields(String headline, String body, String contact) {
            if (headline == null || headline.isEmpty() || body == null || body.isEmpty() ||
                contact == null || contact.isEmpty()) {
                throw new IllegalArgumentException("Headline, body, and contact must not be empty");
            }
        }
    }

    private static final class PlaceholderEngine {
        static final Pattern PLACEHOLDER_PATTERN = Pattern.compile("\\{([a-zA-Z0-9_]+)}");

        static String render(String templateText, Release release) {
            Matcher matcher = PLACEHOLDER_PATTERN.matcher(templateText);
            StringBuffer buffer = new StringBuffer();
            while (matcher.find()) {
                String key = matcher.group(1);
                String replacement = switch (key) {
                    case "headline" -> release.headline;
                    case "body" -> release.body;
                    case "contact" -> release.contact;
                    default -> release.custom.getOrDefault(key, matcher.group(0));
                };
                matcher.appendReplacement(buffer, replacement);
            }
            matcher.appendTail(buffer);
            return buffer.toString();
        }
    }

    private enum State {
        DRAFT, REVIEW, PUBLISHED
    }

    static class MainTest {
        @Test
        void testBootstrapAndRendering() {
            Main.main(new String[]{});
            String templateId = Main.apiCreateTemplate("Test Template", "{headline}: {body} - Contact {contact}");
            String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact",
                                                   Map.of("extraField", "Extra Value"),
                                                   templateId, Set.of("testTag"));
            String renderedText = Main.apiRenderPlainText(releaseId);
            assertEquals("Test Headline: Test Body - Contact Test Contact", renderedText);

            Main.apiUpdateField(releaseId, "contact", "Updated Contact");
            String updatedRenderedText = Main.apiRenderPlainText(releaseId);
            assertEquals("Test Headline: Test Body - Contact Updated Contact", updatedRenderedText);

            Main.apiSubmit(releaseId);
            Main.apiPublish(releaseId);
            assertEquals(Main.State.PUBLISHED.toString(), Main.apiGetState(releaseId));
        }

        @Test
        void testLifecycleAndVersioning() {
            Main.main(new String[]{});
            String templateId = Main.apiCreateTemplate("Test Template", "{headline}: {body} - Contact {contact}");
            String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact",
                                                   Map.of("extraField", "Extra Value"),
                                                   templateId, Set.of("testTag"));
            Main.apiSubmit(releaseId);
            assertThrows(IllegalArgumentException.class, () -> Main.apiSubmit(releaseId));
            assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(releaseId));
            Main.apiSubmit(releaseId);
            Main.apiPublish(releaseId);

            assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "contact", "Updated Contact"));

            List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
            assertEquals(2, versionNumbers.size());

            Main.apiUpdateField(releaseId, "extraField", "Updated Extra Value");
            versionNumbers = Main.apiGetVersionNumbers(releaseId);
            assertEquals(3, versionNumbers.size());

            assertEquals(Main.State.PUBLISHED.toString(), Main.apiGetState(releaseId));
        }

        @Test
        void testAudienceTagSearchSemantics() {
            Main.main(new String[]{});
            String templateId = Main.apiCreateTemplate("Test Template", "{headline}: {body} - Contact {contact}");

            String releaseId1 = Main.apiCreateRelease("Test Headline 1", "Test Body 1", "Test Contact 1",
                                                   Map.of("extraField1", "Extra Value 1"),
                                                   templateId, Set.of("testTag1"));

            String releaseId2 = Main.apiCreateRelease("Test Headline 2", "Test Body 2", "Test Contact 2",
                                                   Map.of("extraField2", "Extra Value 2"),
                                                   templateId, Set.of("testTag2"));

            String releaseId3 = Main.apiCreateRelease("Test Headline 3", "Test Body 3", "Test Contact 3",
                                                   Map.of("extraField3", "Extra Value 3"),
                                                   templateId, Set.of("testTag3"));

            List<String> result = Main.apiSearchByAudience(Set.of("testTag2"), false);
            assertEquals(2, result.size()); // releaseId2, releaseId1/2/3 because of OR

            result = Main.apiSearchByAudience(Set.of("testTag2"), true);
            assertEquals(1, result.size()); // releaseId2

            Main.apiSubmit(releaseId2);
            Main.apiSubmit(releaseId1);
            Main.apiSubmit(releaseId3);

            Main.apiPublish(releaseId2);

            result = Main.apiSearchByAudience(Set.of("testTag2"), false);
            assertEquals(2, result.size()); // releaseId2, releaseId1/2/3 because of OR

            result = Main.apiSearchByAudience(Set.of("testTag2"), true);
            assertEquals(1, result.size()); // releaseId2

            result = Main.apiSearchByAudience(Set.of("testTag2", "testTag3"), false);
            assertEquals(2, result.size()); // releaseId2, releaseId3 because of OR

            result = Main.apiSearchByAudience(Set.of("testTag2", "testTag3"), true);
            assertEquals(0, result.size()); // no release with both tags in DRAFT or REVIEW state
        }
    }
}