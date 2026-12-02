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
        STORE.templates.put(templateId, new Template(templateId, name, templateText));
        return templateId;
    }

    public static String apiCreateRelease(String headline, String body, String contact,
                                         Map<String, String> customFields, String templateId, Set<String> tags) {
        VALIDATOR.validateFields(headline, body, contact);
        String releaseId = STORE.nextReleaseId();
        Release release = new Release(releaseId, templateId, headline, body, contact, customFields, tags, State.DRAFT);
        STORE.releases.put(releaseId, release);
        release.snapshot();
        return releaseId;
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = STORE.releases.get(releaseId);
        if (release == null) throw new IllegalArgumentException("Release not found");
        Template template = STORE.templates.get(release.templateId);
        if (template == null) throw new IllegalStateException("Template missing for release");
        return PLACEHOLDER_ENGINE.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = STORE.releases.get(releaseId);
        if (release == null) throw new IllegalArgumentException("Release not found");
        if (!EnumSet.of(State.DRAFT, State.REVIEW).contains(release.state))
            throw new IllegalStateException("Cannot update fields for a published release");

        switch (fieldKey) {
            case "headline":
                VALIDATOR.validateFields(newValue, release.body, release.contact);
                release.headline = newValue;
                break;
            case "body":
                VALIDATOR.validateFields(release.headline, newValue, release.contact);
                release.body = newValue;
                break;
            case "contact":
                VALIDATOR.validateFields(release.headline, release.body, newValue);
                release.contact = newValue;
                break;
            default:
                release.custom.put(fieldKey, newValue);
                break;
        }
        release.snapshot();
    }

    public static void apiSubmit(String releaseId) {
        transitionState(releaseId, State.REVIEW);
    }

    public static void apiPublish(String releaseId) {
        transitionState(releaseId, State.PUBLISHED);
    }

    private static void transitionState(String releaseId, State targetState) {
        Release release = STORE.releases.get(releaseId);
        if (release == null) throw new IllegalArgumentException("Release not found");

        State currentState = release.state;
        if (!isValidTransition(currentState, targetState)) {
            throw new IllegalStateException(
                    "Invalid transition from " + currentState.toString() + " to " + targetState.toString()
            );
        }

        release.state = targetState;
    }

    private static boolean isValidTransition(State currentState, State targetState) {
        switch (currentState) {
            case DRAFT:
                return targetState.equals(State.REVIEW);
            case REVIEW:
                return targetState.equals(State.PUBLISHED);
            default:
                return false;
        }
    }

    public static String apiGetState(String releaseId) {
        Release release = STORE.releases.get(releaseId);
        if (release == null) throw new IllegalArgumentException("Release not found");
        return release.state.name();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        Release release = STORE.releases.get(releaseId);
        if (release == null) throw new IllegalArgumentException("Release not found");
        List<Integer> versions = new ArrayList<>();
        for (Version version : release.versions) {
            versions.add(version.number);
        }
        return versions;
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        List<String> matchingReleases = new ArrayList<>();
        for (Release release : STORE.releases.values()) {
            if ((matchAll && release.tags.containsAll(tags)) || (!matchAll && !Collections.disjoint(release.tags, tags))) {
                matchingReleases.add(release.id);
            }
        }
        return matchingReleases;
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
            return String.valueOf(++templateSeq);
        }

        String nextReleaseId() {
            return String.valueOf(++releaseSeq);
        }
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

        Release(String id, String templateId, String headline, String body, String contact,
                Map<String, String> custom, Set<String> tags, State state) {
            this.id = Objects.requireNonNull(id);
            this.templateId = Objects.requireNonNull(templateId);
            this.headline = Objects.requireNonNull(headline);
            this.body = Objects.requireNonNull(body);
            this.contact = Objects.requireNonNull(contact);
            this.custom = new HashMap<>(custom);
            this.tags = new HashSet<>(tags);
            this.state = Objects.requireNonNull(state);
            this.versions = new ArrayList<>();
        }

        void snapshot() {
            Map<String, String> snapshot = new HashMap<>(custom);
            snapshot.put("headline", headline);
            snapshot.put("body", body);
            snapshot.put("contact", contact);
            this.versions.add(new Version(++nextVersionNumber, headline, body, contact, snapshot));
        }
    }

    private static class Version {
        final int number;
        final String headline;
        final String body;
        final String contact;
        final Map<String, String> customCopy;

        Version(int number, String headline, String body, String contact, Map<String, String> custom) {
            this.number = number;
            this.headline = Objects.requireNonNull(headline);
            this.body = Objects.requireNonNull(body);
            this.contact = Objects.requireNonNull(contact);
            this.customCopy = new HashMap<>(custom);
        }
    }

    private static class Validator {
        private static final Pattern VALID_EMAIL = Pattern.compile("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}");

        static void validateFields(String headline, String body, String contact) {
            if (headline == null || headline.trim().isEmpty())
                throw new IllegalArgumentException("Headline cannot be empty");
            if (body == null || body.trim().isEmpty())
                throw new IllegalArgumentException("Body cannot be empty");
            if (!isValidEmail(contact))
                throw new IllegalArgumentException("Contact must be a valid email");
        }

        private static boolean isValidEmail(String email) {
            Matcher matcher = VALID_EMAIL.matcher(email);
            return matcher.matches();
        }
    }

    private static class PlaceholderEngine {
        private static final Pattern PLACEHOLDER_PATTERN = Pattern.compile("\\{([\\w.]+)\\}");

        static String render(String templateText, Release release) {
            Matcher matcher = PLACEHOLDER_PATTERN.matcher(templateText);
            StringBuffer rendered = new StringBuffer();
            while (matcher.find()) {
                String key = matcher.group(1);
                String replacement = getValueFromKey(release, key);
                if (replacement == null) replacement = matcher.group(); // Leave unknown placeholders unchanged
                matcher.appendReplacement(rendered, Matcher.quoteReplacement(replacement));
            }
            matcher.appendTail(rendered);
            return rendered.toString();
        }

        private static String getValueFromKey(Release release, String key) {
            String[] keys = key.split("\\.");
            String primary = keys[0];
            if ("custom".equals(primary)) {
                if (keys.length != 2) throw new IllegalArgumentException("Invalid placeholder: " + key);
                return release.custom.get(keys[1]);
            } else {
                switch (primary) {
                    case "headline":
                        return release.headline;
                    case "body":
                        return release.body;
                    case "contact":
                        return release.contact;
                    default:
                        return null;
                }
            }
        }
    }
}