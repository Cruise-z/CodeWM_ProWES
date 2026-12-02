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

    public static void apiSubmit(String releaseId) {
        transitionState(releaseId, State.REVIEW);
    }

    public static void apiPublish(String releaseId) {
        transitionState(releaseId, State.PUBLISHED);
    }

    private static void transitionState(String releaseId, State targetState) {
        Store.Release release = STORE.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release not found");
        }
        if (!isValidStateTransition(release.state, targetState)) {
            throw new IllegalStateException("Invalid state transition");
        }
        release.state = targetState;
    }

    private static boolean isValidStateTransition(State currentState, State targetState) {
        switch (currentState) {
            case DRAFT:
                return targetState == State.REVIEW;
            case REVIEW:
                return targetState == State.PUBLISHED;
            default:
                return false;
        }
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
        List<Integer> versionNumbers = new ArrayList<>();
        for (Store.Version version : release.versions) {
            versionNumbers.add(version.number);
        }
        return versionNumbers;
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        List<String> matchingReleaseIds = new ArrayList<>();
        for (Map.Entry<String, Store.Release> entry : STORE.releases.entrySet()) {
            String releaseId = entry.getKey();
            Store.Release release = entry.getValue();
            if (tags.isEmpty()) {
                matchingReleaseIds.add(releaseId);
                continue;
            }
            if (matchAll && tags.containsAll(release.tags) ||
                !matchAll && !Collections.disjoint(tags, release.tags)) {
                matchingReleaseIds.add(releaseId);
            }
        }
        return matchingReleaseIds;
    }

    private static class Store {
        final Map<String, Template> templates = new HashMap<>();
        final Map<String, Release> releases = new HashMap<>();
        int templateSeq = 0;
        int releaseSeq = 0;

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

        private static class Template {
            final String id;
            final String name;
            final String text;

            Template(String id, String name, String text) {
                this.id = Objects.requireNonNull(id);
                this.name = Objects.requireNonNull(name);
                this.text = Objects.requireNonNull(text);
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
            }

            void snapshot() {
                nextVersionNumber++;
                Version version = new Version(nextVersionNumber, headline, body,
                                            contact, custom);
                this.versions.add(version);
            }
        }

        private static class Version {
            final int number;
            final String headline;
            final String body;
            final String contact;
            final Map<String, String> customCopy;

            Version(int number, String headline, String body,
                    String contact, Map<String, String> custom) {
                this.number = number;
                this.headline = Objects.requireNonNull(headline);
                this.body = Objects.requireNonNull(body);
                this.contact = Objects.requireNonNull(contact);
                this.customCopy = new HashMap<>(custom);
            }
        }
    }

    private static class Validator {

        private static final Pattern VALID_HEADLINE_PATTERN =
            Pattern.compile("[a-zA-Z0-9\\s,.!?'\"-]+");

        private static final Pattern VALID_BODY_PATTERN =
            Pattern.compile("[a-zA-Z0-9\\s,.!?'\"-]+");

        private static final Pattern VALID_CONTACT_PATTERN =
            Pattern.compile("[a-zA-Z0-9\\s,.!?'\"-@]+");

        public static void validateFields(String headline, String body, String contact) {
            validateHeadline(headline);
            validateBody(body);
            validateContact(contact);
        }

        public static void validateHeadline(String headline) {
            Matcher headlineMatcher = VALID_HEADLINE_PATTERN.matcher(headline.trim());
            if (!headlineMatcher.matches()) {
                throw new IllegalArgumentException("Invalid headline format");
            }
            if (headline.length() > 50) {
                throw new IllegalArgumentException("Headline too long");
            }
        }

        public static void validateBody(String body) {
            Matcher bodyMatcher = VALID_BODY_PATTERN.matcher(body.trim());
            if (!bodyMatcher.matches()) {
                throw new IllegalArgumentException("Invalid body format");
            }
            if (body.length() > 5000) {
                throw new IllegalArgumentException("Body too long");
            }
        }

        public static void validateContact(String contact) {
            Matcher contactMatcher = VALID_CONTACT_PATTERN.matcher(contact.trim());
            if (!contactMatcher.matches()) {
                throw new IllegalArgumentException("Invalid contact format");
            }
            if (contact.length() > 50) {
                throw new IllegalArgumentException("Contact too long");
            }
        }
    }

    private static class PlaceholderEngine {
        public static String render(String templateText, Store.Release release) {
            StringBuilder result = new StringBuilder(templateText);
            Map<String, String> placeholders = new HashMap<>(release.custom);
            placeholders.put("headline", release.headline);
            placeholders.put("body", release.body);
            placeholders.put("contact", release.contact);

            for (Map.Entry<String, String> placeholder : placeholders.entrySet()) {
                String key = placeholder.getKey();
                String value = placeholder.getValue();
                String regex = Pattern.quote("{{" + key + "}}");
                result = new StringBuilder(result.toString().replaceAll(regex, value));
            }
            return result.toString();
        }
    }
}