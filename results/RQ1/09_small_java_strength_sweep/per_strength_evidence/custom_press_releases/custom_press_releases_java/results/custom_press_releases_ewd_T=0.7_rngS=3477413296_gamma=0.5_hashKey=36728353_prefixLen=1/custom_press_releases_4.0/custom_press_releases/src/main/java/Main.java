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
        release.snapshot(); // Initial version
        STORE.releases.put(releaseId, release);
        return releaseId;
    }

    public static String apiRenderPlainText(String releaseId) {
        Store.Release release = STORE.releases.get(releaseId);
        Store.Template template = STORE.templates.get(release.templateId);
        if (template == null || release == null) {
            throw new IllegalArgumentException("Release or template not found");
        }
        return PLACEHOLDER_ENGINE.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Store.Release release = STORE.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release not found");
        }
        if (!canBeUpdated(release)) {
            throw new IllegalStateException("Cannot update in this state");
        }
        switch (fieldKey) {
            case "headline":
                VALIDATOR.validateHeadline(newValue);
                release.headline = newValue;
                break;
            case "body":
                VALIDATOR.validateBody(newValue);
                release.body = newValue;
                break;
            case "contact":
                VALIDATOR.validateContact(newValue);
                release.contact = newValue;
                break;
            default:
                release.custom.put(fieldKey, newValue);
                break;
        }
        release.snapshot(); // Snapshot on update
    }

    private static boolean canBeUpdated(Store.Release release) {
        return release.state != State.PUBLISHED;
    }

    private static boolean canTransition(State from, State to) {
        switch (from) {
            case DRAFT:
                return to == State.REVIEW;
            case REVIEW:
                return to == State.PUBLISHED;
            default:
                return false;
        }
    }

    public static void apiSubmit(String releaseId) {
        transitionState(releaseId, State.REVIEW);
    }

    public static void apiPublish(String releaseId) {
        transitionState(releaseId, State.PUBLISHED);
    }

    private static void transitionState(String releaseId, State newState) {
        Store.Release release = STORE.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release not found");
        }
        if (!canTransition(release.state, newState)) {
            throw new IllegalStateException("Invalid state transition");
        }
        release.state = newState;
    }

    public static String apiGetState(String releaseId) {
        Store.Release release = STORE.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release not found");
        }
        return release.state.name();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        Store.Release release = STORE.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release not found");
        }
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

    private static class Validator {

        public static void validateFields(String headline, String body, String contact) {
            validateHeadline(headline);
            validateBody(body);
            validateContact(contact);
        }

        public static void validateHeadline(String headline) {
            if (headline == null || headline.trim().isEmpty()) {
                throw new IllegalArgumentException("Headline cannot be empty");
            }
            if (headline.length() > 100) { // Example max length
                throw new IllegalArgumentException("Headline too long");
            }
        }

        public static void validateBody(String body) {
            if (body == null || body.trim().isEmpty()) {
                throw new IllegalArgumentException("Body cannot be empty");
            }
            if (body.length() > 5000) { // Example max length
                throw new IllegalArgumentException("Body too long");
            }
        }

        public static void validateContact(String contact) {
            if (contact == null || contact.trim().isEmpty()) {
                throw new IllegalArgumentException("Contact info cannot be empty");
            }
            if (!isValidEmail(contact) && !isValidPhone(contact)) {
                throw new IllegalArgumentException("Contact info must be a valid email or phone number");
            }
        }

        private static boolean isValidEmail(String email) {
            String emailRegex = "[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}";
            Pattern pattern = Pattern.compile(emailRegex);
            Matcher matcher = pattern.matcher(email);
            return matcher.matches();
        }

        private static boolean isValidPhone(String phone) {
            String phoneRegex = "^\\+?([0-9]{1,4}[ ][0-9]{1,4}|[0-9]{12})$";
            Pattern pattern = Pattern.compile(phoneRegex);
            Matcher matcher = pattern.matcher(phone);
            return matcher.matches();
        }
    }

    private static class PlaceholderEngine {
        public static String render(String templateText, Store.Release release) {
            Map<String, String> placeholderValues = new HashMap<>(release.custom);
            placeholderValues.put("headline", release.headline);
            placeholderValues.put("body", release.body);
            placeholderValues.put("contact", release.contact);

            StringBuilder result = new StringBuilder();
            int index = 0;
            Matcher placeholderMatcher = Pattern.compile("\\{([^}]+)\\}").matcher(templateText);
            while (placeholderMatcher.find(index)) {
                result.append(templateText.substring(index, placeholderMatcher.start()));
                String key = placeholderMatcher.group(1).trim();
                String value = placeholderValues.getOrDefault(key, String.format("{{%s}}", key));
                result.append(value);
                index = placeholderMatcher.end();
            }
            if (index < templateText.length()) {
                result.append(templateText.substring(index));
            }
            return result.toString();
        }
    }

    private static class Store {
        final Map<String, Template> templates = new HashMap<>();
        final Map<String, Release> releases = new HashMap<>();
        private int templateSeq = 0;
        private int releaseSeq = 0;

        public String nextTemplateId() {
            templateSeq++;
            return String.valueOf(templateSeq);
        }

        public String nextReleaseId() {
            releaseSeq++;
            return String.valueOf(releaseSeq);
        }

        public void reset() {
            templates.clear();
            releases.clear();
            templateSeq = 0;
            releaseSeq = 0;
        }

        private class Template {
            final String id;
            final String name;
            final String text;

            Template(String id, String name, String text) {
                this.id = Objects.requireNonNull(id);
                this.name = Objects.requireNonNull(name);
                this.text = Objects.requireNonNull(text);
            }
        }

        private class Release {
            final String id;
            final String templateId;
            String headline;
            String body;
            String contact;
            final Map<String, String> custom;
            final Set<String> tags;
            State state;
            final List<Version> versions;
            int nextVersionNumber = 0;

            Release(String id, String templateId, String headline, String body,
                    String contact, Map<String, String> custom, Set<String> tags) {
                this.id = Objects.requireNonNull(id);
                this.templateId = Objects.requireNonNull(templateId);
                this.headline = Objects.requireNonNull(headline);
                this.body = Objects.requireNonNull(body);
                this.contact = Objects.requireNonNull(contact);
                this.custom = Objects.requireNonNull(custom);
                this.tags = Objects.requireNonNull(tags);
                this.state = State.DRAFT;
                this.versions = new ArrayList<>();
                this.nextVersionNumber = 0;
            }

            void snapshot() {
                nextVersionNumber++;
                versions.add(new Version(this));
            }
        }

        private class Version {
            final int number;
            final String headline;
            final String body;
            final String contact;
            final Map<String, String> customCopy;

            Version(Store.Release release) {
                this.number = Objects.requireNonNull(release).nextVersionNumber;
                this.headline = Objects.requireNonNull(release.headline);
                this.body = Objects.requireNonNull(release.body);
                this.contact = Objects.requireNonNull(release.contact);
                this.customCopy = new HashMap<>(Objects.requireNonNull(release.custom));
            }
        }
    }
}