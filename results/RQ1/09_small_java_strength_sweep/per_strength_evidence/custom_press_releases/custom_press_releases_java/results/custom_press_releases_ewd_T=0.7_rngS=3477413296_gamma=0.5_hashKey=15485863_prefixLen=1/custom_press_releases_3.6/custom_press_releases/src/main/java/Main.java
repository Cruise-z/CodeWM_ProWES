import org.junit.jupiter.api.Assertions;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

enum State {
    DRAFT, REVIEW, PUBLISHED
}

public class Main {

    static final class Store {
        private final Map<String, Template> templates = new HashMap<>();
        private final Map<String, Release> releases = new HashMap<>();
        private int templateSeq;
        private int releaseSeq;

        void reset() {
            templates.clear();
            releases.clear();
            templateSeq = 0;
            releaseSeq = 0;
        }

        String nextTemplateId() {
            return "template-" + ++templateSeq;
        }

        String nextReleaseId() {
            return "release-" + ++releaseSeq;
        }

        void addTemplate(Template template) {
            templates.put(template.getId(), template);
        }

        void addRelease(Release release) {
            releases.put(release.getId(), release);
        }

        Optional<Template> getTemplate(String templateId) {
            return Optional.ofNullable(templates.get(templateId));
        }

        Optional<Release> getRelease(String releaseId) {
            return Optional.ofNullable(releases.get(releaseId));
        }

        Collection<Release> getReleases() {
            return releases.values();
        }
    }

    static final class Template {
        private final String id;
        private final String name;
        private final String text;

        Template(String id, String name, String text) {
            this.id = id;
            this.name = name;
            this.text = text;
        }

        String getId() {
            return id;
        }

        String getName() {
            return name;
        }

        String getText() {
            return text;
        }
    }

    static final class Release {
        private final String id;
        private final String templateId;
        private String headline;
        private String body;
        private String contact;
        private final Map<String, String> custom = new LinkedHashMap<>();
        private final Set<String> tags;
        private State state;
        private final List<Version> versions = new ArrayList<>();
        private int nextVersionNumber = 1;

        Release(String id, String templateId, String headline, String body, String contact, Map<String, String> custom, Set<String> tags) {
            this.id = id;
            this.templateId = templateId;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom.putAll(custom);
            this.tags = tags;
            this.state = State.DRAFT;
            snapshot();
        }

        void updateField(String fieldKey, String newValue) {
            switch (fieldKey) {
                case "headline":
                    headline = newValue;
                    break;
                case "body":
                    body = newValue;
                    break;
                case "contact":
                    contact = newValue;
                    break;
                default:
                    custom.put(fieldKey, newValue);
            }
        }

        void setState(State newState) {
            state = newState;
        }

        void snapshot() {
            versions.add(new Version(nextVersionNumber++, headline, body, contact, new LinkedHashMap<>(custom)));
        }

        List<Version> getVersions() {
            return Collections.unmodifiableList(versions);
        }

        State getState() {
            return state;
        }

        Set<String> getTags() {
            return Collections.unmodifiableSet(tags);
        }

        String getId() {
            return id;
        }

        String getTemplateId() {
            return templateId;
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

        Map<String, String> getCustomFields() {
            return Collections.unmodifiableMap(custom);
        }
    }

    static final class Version {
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

        int getNumber() {
            return number;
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

        Map<String, String> getCustomCopy() {
            return Collections.unmodifiableMap(customCopy);
        }
    }

    static final class Validator {
        static void validateFields(String headline, String body, String contact) {
            if (headline == null || headline.trim().isEmpty()) {
                throw new IllegalArgumentException("Headline cannot be null or empty");
            }
            if (body == null || body.trim().isEmpty()) {
                throw new IllegalArgumentException("Body cannot be null or empty");
            }
            if (contact == null || contact.trim().isEmpty()) {
                throw new IllegalArgumentException("Contact cannot be null or empty");
            }
        }
    }

    static final class PlaceholderEngine {
        static String render(String templateText, Release release) {
            String result = templateText;
            for (Map.Entry<String, String> entry : release.getCustomFields().entrySet()) {
                String key = "${" + entry.getKey() + "}";
                String value = entry.getValue();
                result = result.replace(key, value);
            }
            for (Map.Entry<String, String> entry : Map.of("headline", release.getHeadline(), "body", release.getBody(), "contact", release.getContact()).entrySet()) {
                String key = "${" + entry.getKey() + "}";
                String value = entry.getValue();
                result = result.replace(key, value);
            }
            return result;
        }
    }

    static final class LifecycleManager {
        static void submit(Release release) {
            if (release.getState() != State.DRAFT) {
                throw new IllegalStateException("Cannot submit from state: " + release.getState());
            }
            release.setState(State.REVIEW);
            release.snapshot();
        }

        static void publish(Release release) {
            if (release.getState() != State.REVIEW) {
                throw new IllegalStateException("Cannot publish from state: " + release.getState());
            }
            release.setState(State.PUBLISHED);
            release.snapshot();
        }

        static void updateField(Release release, String fieldKey, String newValue) {
            if (release.getState() == State.PUBLISHED) {
                throw new IllegalStateException("Cannot update fields in PUBLISHED state");
            }
            switch (fieldKey) {
                case "headline":
                case "body":
                case "contact":
                    Validator.validateFields(fieldKey.equals("headline") ? newValue : release.getHeadline(),
                                             fieldKey.equals("body")     ? newValue : release.getBody(),
                                             fieldKey.equals("contact")? newValue : release.getContact());
                    release.updateField(fieldKey, newValue);
                    release.snapshot();
                    break;
                default:
                    release.updateField(fieldKey, newValue);
            }
        }
    }

    static final class SearchManager {
        static List<String> searchByAudience(Store store, Set<String> tags, boolean matchAll) {
            List<Release> filtered = new ArrayList<>();
            for (Release release : store.getReleases()) {
                if (matchAll && release.getTags().containsAll(tags)) {
                    filtered.add(release);
                } else if (!matchAll && release.getTags().stream().anyMatch(tags::contains)) {
                    filtered.add(release);
                }
            }
            filtered.sort(Comparator.comparingInt(Version::getNumber));
            List<String> result = new ArrayList<>();
            for (Release release : filtered) {
                result.add(release.getId());
            }
            return result;
        }
    }

    private static final Store store = new Store();

    public static void main(String[] args) {
        resetInMemoryStore();
    }

    public static void resetInMemoryStore() {
        store.reset();
    }

    public static String apiCreateTemplate(String name, String templateText) {
        String templateId = store.nextTemplateId();
        Template template = new Template(templateId, name, templateText);
        store.addTemplate(template);
        return templateId;
    }

    public static String apiCreateRelease(String headline, String body, String contact,
                                         Map<String, String> custom,
                                         String templateId,
                                         Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        String releaseId = store.nextReleaseId();
        Release release = new Release(releaseId, templateId, headline, body, contact, custom, tags);
        store.addRelease(release);
        return releaseId;
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = store.getRelease(releaseId)
                             .orElseThrow(() -> new NoSuchElementException("Release not found"));
        Template template = store.getTemplate(release.getTemplateId())
                               .orElseThrow(() -> new NoSuchElementException("Template not found"));
        return PlaceholderEngine.render(template.getText(), release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = store.getRelease(releaseId)
                             .orElseThrow(() -> new NoSuchElementException("Release not found"));
        LifecycleManager.updateField(release, fieldKey, newValue);
    }

    public static void apiSubmit(String releaseId) {
        Release release = store.getRelease(releaseId)
                             .orElseThrow(() -> new NoSuchElementException("Release not found"));
        LifecycleManager.submit(release);
    }

    public static void apiPublish(String releaseId) {
        Release release = store.getRelease(releaseId)
                             .orElseThrow(() -> new NoSuchElementException("Release not found"));
        LifecycleManager.publish(release);
    }

    public static String apiGetState(String releaseId) {
        Release release = store.getRelease(releaseId)
                             .orElseThrow(() -> new NoSuchElementException("Release not found"));
        return release.getState().name();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        Release release = store.getRelease(releaseId)
                             .orElseThrow(() -> new NoSuchElementException("Release not found"));
        return release.getVersions().stream()
                     .map(Version::getNumber)
                     .sorted()
                     .toList();
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return SearchManager.searchByAudience(store, tags, matchAll);
    }

    // Static nested classes for unit testing only, NOT PART OF API
    static final class Testing {
        static Map<String, Template> getTemplates() {
            return Collections.unmodifiableMap(store.templates);
        }

        static Map<String, Release> getReleases() {
            return Collections.unmodifiableMap(store.releases);
        }

        static Store getStore() {
            return store;
        }

        static Validator getValidator() {
            return new Validator();
        }

        static LifecycleManager getLifecycleManager() {
            return new LifecycleManager();
        }

        static SearchManager getSearchManager() {
            return new SearchManager();
        }

        static PlaceholderEngine getPlaceholderEngine() {
            return new PlaceholderEngine();
        }
    }

    // Unit test class
    public static final class MainTest {
        @org.junit.jupiter.api.BeforeEach
        void setup() {
            Main.resetInMemoryStore();
        }

        @org.junit.jupiter.api.Test
        void testBootstrapAndRendering() {
            String templateId = apiCreateTemplate("Sample Template", "${headline}: ${body} - Contact us at ${contact}");
            Assertions.assertNotNull(templateId);

            Map<String, String> custom = new HashMap<>();
            custom.put("custom1", "value1");

            String releaseId = apiCreateRelease("Hello World", "This is a press release.", "support@example.com", custom, templateId, Set.of("tech", "news"));
            Assertions.assertNotNull(releaseId);

            Release release = Testing.getReleases().get(releaseId);
            Assertions.assertEquals("Hello World", release.getHeadline());
            Assertions.assertEquals("This is a press release.", release.getBody());
            Assertions.assertEquals("support@example.com", release.getContact());

            String rendered = apiRenderPlainText(releaseId);
            Assertions.assertEquals("Hello World: This is a press release. - Contact us at support@example.com", rendered);
        }

        @org.junit.jupiter.api.Test
        void testLifecycleAndVersioning() {
            String templateId = apiCreateTemplate("Sample Template", "${headline}: ${body} - Contact us at ${contact}");
            Assertions.assertNotNull(templateId);

            Map<String, String> custom = new HashMap<>();
            custom.put("custom1", "value1");

            String releaseId = apiCreateRelease("Hello World", "This is a press release.", "support@example.com", custom, templateId, Set.of("tech", "news"));
            Assertions.assertNotNull(releaseId);

            Release release = Testing.getReleases().get(releaseId);
            Assertions.assertEquals("Hello World", release.getHeadline());
            Assertions.assertEquals("This is a press release.", release.getBody());
            Assertions.assertEquals("support@example.com", release.getContact());

            List<Integer> versions = apiGetVersionNumbers(releaseId);
            Assertions.assertEquals(1, versions.size());
            Assertions.assertEquals(1, versions.get(0));

            try {
                apiPublish(releaseId);
                Assertions.fail("Expected IllegalStateException");
            } catch (IllegalStateException e) {
                // Expected
            }

            try {
                apiUpdateField(releaseId, "headline", "Updated Headline");
            } catch (Exception e) {
                Assertions.fail("Unexpected exception during update: " + e.getMessage());
            }

            versions = apiGetVersionNumbers(releaseId);
            Assertions.assertEquals(2, versions.size());
            Assertions.assertEquals(2, versions.get(1));

            try {
                apiPublish(releaseId);
            } catch (Exception e) {
                Assertions.fail("Unexpected exception during publish: " + e.getMessage());
            }

            try {
                apiUpdateField(releaseId, "headline", "Should not work");
                Assertions.fail("Expected IllegalStateException");
            } catch (IllegalStateException e) {
                // Expected
            }
        }

        @org.junit.jupiter.api.Test
        void testAudienceTagSearchSemantics() {
            String templateId1 = apiCreateTemplate("Sample Template 1", "${headline}: ${body} - Contact us at ${contact}");
            Assertions.assertNotNull(templateId1);

            String releaseId1 = apiCreateRelease("Hello World 1", "This is a press release 1.", "support1@example.com", new LinkedHashMap<>(), templateId1, Set.of("tech"));
            Assertions.assertNotNull(releaseId1);

            String releaseId2 = apiCreateRelease("Hello World 2", "This is a press release 2.", "support2@example.com", new LinkedHashMap<>(), templateId1, Set.of("tech", "news"));
            Assertions.assertNotNull(releaseId2);

            List<String> resultsOr = apiSearchByAudience(Set.of("tech"), false);
            Assertions.assertEquals(2, resultsOr.size());
            Assertions.assertTrue(resultsOr.contains(releaseId1));
            Assertions.assertTrue(resultsOr.contains(releaseId2));

            List<String> resultsOr2 = apiSearchByAudience(Set.of("tech", "news"), false);
            Assertions.assertEquals(2, resultsOr2.size());
            Assertions.assertTrue(resultsOr2.contains(releaseId1));
            Assertions.assertTrue(resultsOr2.contains(releaseId2));

            List<String> resultsAnd = apiSearchByAudience(Set.of("tech"), true);
            Assertions.assertEquals(1, resultsAnd.size());
            Assertions.assertTrue(resultsAnd.contains(releaseId1));

            List<String> resultsAnd2 = apiSearchByAudience(Set.of("tech", "news"), true);
            Assertions.assertEquals(1, resultsAnd2.size());
            Assertions.assertTrue(resultsAnd2.contains(releaseId2));
        }
    }
}