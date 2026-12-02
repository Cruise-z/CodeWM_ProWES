import java.util.*;
import java.util.stream.Collectors;

class Main {
    private static final Store store = new Store();

    public static void main(String[] args) {
        resetInMemoryStore();
    }

    public static void resetInMemoryStore() {
        store.reset();
    }

    public static String apiCreateTemplate(String name, String templateText) {
        return store.createTemplate(new Template(store.nextTemplateId(), name, templateText));
    }

    public static String apiCreateRelease(
            String headline, String body, String contact, Map<String, String> customFields,
            String templateId, Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        Release release = new Release(
                store.nextReleaseId(), templateId, headline, body, contact, customFields, tags, State.DRAFT
        );
        return store.createRelease(release);
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = store.getRelease(releaseId);
        Template template = store.getTemplate(release.templateId);
        return PlaceholderEngine.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = store.getRelease(releaseId);
        if (!release.state.canEdit()) {
            throw new IllegalStateException("Cannot edit release in " + release.state + " state.");
        }
        switch (fieldKey.toLowerCase(Locale.ROOT)) {
            case "headline":
                Validator.validateHeadline(newValue);
                release.headline = newValue;
                break;
            case "body":
                Validator.validateBody(newValue);
                release.body = newValue;
                break;
            case "contact":
                Validator.validateContact(newValue);
                release.contact = newValue;
                break;
            default:
                release.custom.put(fieldKey, newValue);
                break;
        }
        release.snapshot();
    }

    public static void apiSubmit(String releaseId) {
        Release release = store.getRelease(releaseId);
        if (release.state == State.REVIEW || release.state == State.PUBLISHED) {
            throw new IllegalStateException("Cannot submit release in " + release.state + " state.");
        }
        release.state = State.REVIEW;
        release.snapshot();
    }

    public static void apiPublish(String releaseId) {
        Release release = store.getRelease(releaseId);
        if (release.state != State.REVIEW) {
            throw new IllegalStateException("Cannot publish release in " + release.state + " state.");
        }
        release.state = State.PUBLISHED;
        release.snapshot();
    }

    public static String apiGetState(String releaseId) {
        return store.getRelease(releaseId).state.toString();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        return store.getRelease(releaseId).getVersionNumbers();
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return store.getReleasesByTags(tags, matchAll);
    }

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
            return "tpl-" + (++templateSeq);
        }

        String nextReleaseId() {
            return "rel-" + (++releaseSeq);
        }

        String createTemplate(Template template) {
            templates.put(template.id, template);
            return template.id;
        }

        String createRelease(Release release) {
            releases.put(release.id, release);
            release.snapshot();
            return release.id;
        }

        Template getTemplate(String templateId) {
            Template template = templates.get(templateId);
            if (template == null) {
                throw new NoSuchElementException("Template not found: " + templateId);
            }
            return template;
        }

        Release getRelease(String releaseId) {
            Release release = releases.get(releaseId);
            if (release == null) {
                throw new NoSuchElementException("Release not found: " + releaseId);
            }
            return release;
        }

        List<String> getReleasesByTags(Set<String> tags, boolean matchAll) {
            return releases.values()
                    .stream()
                    .filter(release -> matchAll ? release.tags.containsAll(tags) : !Collections.disjoint(release.tags, tags))
                    .map(Release::getId)
                    .sorted()
                    .collect(Collectors.toList());
        }
    }

    static class Template {
        final String id;
        final String name;
        final String text;

        Template(String id, String name, String text) {
            this.id = Objects.requireNonNull(id);
            this.name = Objects.requireNonNull(name);
            this.text = Objects.requireNonNull(text);
        }
    }

    static class Release {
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

        Release(
                String id, String templateId, String headline, String body, String contact,
                Map<String, String> custom, Set<String> tags, State state) {
            this.id = Objects.requireNonNull(id);
            this.templateId = Objects.requireNonNull(templateId);
            this.headline = Objects.requireNonNull(headline);
            this.body = Objects.requireNonNull(body);
            this.contact = Objects.requireNonNull(contact);
            this.custom = new HashMap<>(Objects.requireNonNull(custom));
            this.tags = new HashSet<>(Objects.requireNonNull(tags));
            this.state = Objects.requireNonNull(state);
            this.versions = new ArrayList<>();
            this.nextVersionNumber = 0;
        }

        void snapshot() {
            Version version = new Version(nextVersionNumber++, headline, body, contact, new HashMap<>(custom));
            versions.add(version);
        }

        List<Integer> getVersionNumbers() {
            return versions.stream()
                    .map(Version::getNumber)
                    .sorted()
                    .collect(Collectors.toList());
        }

        String getId() {
            return id;
        }
    }

    static class Version {
        final int number;
        final String headline;
        final String body;
        final String contact;
        final Map<String, String> customCopy;

        Version(int number, String headline, String body, String contact, Map<String, String> customCopy) {
            this.number = number;
            this.headline = Objects.requireNonNull(headline);
            this.body = Objects.requireNonNull(body);
            this.contact = Objects.requireNonNull(contact);
            this.customCopy = new HashMap<>(Objects.requireNonNull(customCopy));
        }

        int getNumber() {
            return number;
        }
    }

    static class Validator {
        static void validateFields(String headline, String body, String contact) {
            validateHeadline(headline);
            validateBody(body);
            validateContact(contact);
        }

        static void validateHeadline(String headline) {
            if (headline == null || headline.isBlank()) {
                throw new IllegalArgumentException("Headline cannot be null or blank.");
            }
        }

        static void validateBody(String body) {
            if (body == null || body.isBlank()) {
                throw new IllegalArgumentException("Body cannot be null or blank.");
            }
        }

        static void validateContact(String contact) {
            if (contact == null || contact.isBlank()) {
                throw new IllegalArgumentException("Contact cannot be null or blank.");
            }
        }
    }

    static class PlaceholderEngine {
        static String render(String templateText, Release release) {
            String result = templateText;
            result = result.replace("${HEADLINE}", release.headline);
            result = result.replace("${BODY}", release.body);
            result = result.replace("${CONTACT}", release.contact);
            for (Map.Entry<String, String> entry : release.custom.entrySet()) {
                result = result.replace("${" + entry.getKey().toUpperCase(Locale.ROOT) + "}", entry.getValue());
            }
            return result;
        }
    }

    enum State {
        DRAFT(true, false),
        REVIEW(false, true),
        PUBLISHED(false, false);

        private final boolean canEdit;
        private final boolean canPublish;

        State(boolean canEdit, boolean canPublish) {
            this.canEdit = canEdit;
            this.canPublish = canPublish;
        }

        boolean canEdit() {
            return canEdit;
        }

        boolean canPublish() {
            return canPublish;
        }
    }
}