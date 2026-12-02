import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

enum State {
    DRAFT,
    REVIEW,
    PUBLISHED
}

class Main {
    private static final Store STORE = new Store();
    private static final Validator VALIDATOR = new Validator();
    private static final PlaceholderEngine PLACEHOLDER_ENGINE = new PlaceholderEngine();

    public static void main(String[] args) {
        STORE.reset();
    }

    public static void resetInMemoryStore() {
        STORE.reset();
    }

    public static String apiCreateTemplate(String name, String templateText) {
        String templateId = STORE.nextTemplateId();
        Store.Template template = new Store.Template(templateId, name, templateText);
        STORE.templates.put(templateId, template);
        return templateId;
    }

    public static String apiCreateRelease(String headline, String body, String contact,
                                         Map<String, String> customFields, String templateId, Set<String> tags) {
        VALIDATOR.validateFields(headline, body, contact);
        String releaseId = STORE.nextReleaseId();
        Store.Release release = new Store.Release(
                releaseId, templateId, headline, body, contact, customFields, tags
        );
        release.snapshot();
        STORE.releases.put(releaseId, release);
        return releaseId;
    }

    public static String apiRenderPlainText(String releaseId) {
        Store.Release release = STORE.releases.get(releaseId);
        Store.Template template = STORE.templates.get(release.templateId);
        return PLACEHOLDER_ENGINE.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Store.Release release = STORE.releases.get(releaseId);
        if (!release.state.equals(State.DRAFT) && !release.state.equals(State.REVIEW)) {
            throw new IllegalStateException("Cannot update fields for a PUBLISHED release");
        }
        switch (fieldKey) {
            case "headline":
                VALIDATOR.validateField(newValue, VALIDATOR::isValidHeadline);
                release.headline = newValue;
                break;
            case "body":
                VALIDATOR.validateField(newValue, VALIDATOR::isValidBody);
                release.body = newValue;
                break;
            case "contact":
                VALIDATOR.validateField(newValue, VALIDATOR::isValidContact);
                release.contact = newValue;
                break;
            default:
                release.custom.put(fieldKey, newValue);
                break;
        }
        release.snapshot();
    }

    public static void apiSubmit(String releaseId) {
        Store.Release release = STORE.releases.get(releaseId);
        if (!release.state.equals(State.DRAFT)) {
            throw new IllegalStateException("Cannot submit a non-DRAFT release");
        }
        release.state = State.REVIEW;
    }

    public static void apiPublish(String releaseId) {
        Store.Release release = STORE.releases.get(releaseId);
        if (!release.state.equals(State.REVIEW)) {
            throw new IllegalStateException("Cannot publish a non-REVIEW release");
        }
        release.state = State.PUBLISHED;
    }

    public static String apiGetState(String releaseId) {
        Store.Release release = STORE.releases.get(releaseId);
        return release.state.name();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        Store.Release release = STORE.releases.get(releaseId);
        List<Integer> versions = new ArrayList<>();
        for (Store.Version version : release.versions) {
            versions.add(version.number);
        }
        return versions;
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        List<String> matchingReleaseIds = new ArrayList<>();
        for (Map.Entry<String, Store.Release> entry : STORE.releases.entrySet()) {
            if (tags.isEmpty() ||
                (matchAll && entry.getValue().tags.containsAll(tags)) ||
                (!matchAll && !Collections.disjoint(entry.getValue().tags, tags))) {
                matchingReleaseIds.add(entry.getKey());
            }
        }
        return matchingReleaseIds;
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
                this.nextVersionNumber = 0;
            }

            void snapshot() {
                this.versions.add(new Version(this));
                this.nextVersionNumber++;
            }
        }

        private static class Version {
            final int number;
            final String headline;
            final String body;
            final String contact;
            final Map<String, String> customCopy;

            Version(Store.Release release) {
                this.number = release.nextVersionNumber;
                this.headline = release.headline;
                this.body = release.body;
                this.contact = release.contact;
                this.customCopy = new HashMap<>(release.custom);
            }
        }
    }

    private static class Validator {

        private final Pattern headlinePattern = Pattern.compile(".{5,50}"); // 5-50 characters
        private final Pattern bodyPattern = Pattern.compile(".{50,}");    // 50+ characters
        private final Pattern contactPattern = Pattern.compile("\\S+@\\S+\\.\\S+");

        public void validateFields(String headline, String body, String contact) {
            validateField(headline, this::isValidHeadline);
            validateField(body, this::isValidBody);
            validateField(contact, this::isValidContact);
        }

        private void validateField(String field, Predicate<String> validator) {
            if (!validator.test(field)) {
                throw new IllegalArgumentException("Field validation failed: " + field);
            }
        }

        private boolean isValidHeadline(String headline) {
            Matcher matcher = headlinePattern.matcher(headline);
            return matcher.matches();
        }

        private boolean isValidBody(String body) {
            Matcher matcher = bodyPattern.matcher(body);
            return matcher.matches();
        }

        private boolean isValidContact(String contact) {
            Matcher matcher = contactPattern.matcher(contact);
            return matcher.matches();
        }
    }

    private static class PlaceholderEngine {
        public String render(String templateText, Store.Release release) {
            String result = replacePlaceholders(templateText, release.headline, "headline");
            result = replacePlaceholders(result, release.body, "body");
            result = replacePlaceholders(result, release.contact, "contact");
            for (Map.Entry<String, String> entry : release.custom.entrySet()) {
                result = replacePlaceholders(result, entry.getValue(), entry.getKey());
            }
            return result;
        }

        private String replacePlaceholders(String text, String value, String key) {
            if (value == null) return text;
            return text.replaceAll("\\{" + key + "\\}", value);
        }
    }

    private interface Predicate<T> {
        boolean test(T t);
    }
}