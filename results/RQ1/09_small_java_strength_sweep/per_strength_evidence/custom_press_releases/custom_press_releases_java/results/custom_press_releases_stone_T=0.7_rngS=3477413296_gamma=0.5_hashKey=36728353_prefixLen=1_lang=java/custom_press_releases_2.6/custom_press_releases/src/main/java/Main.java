import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

class Main {
    private static final Store STORE = new Store();
    private static final Validator VALIDATOR = new Validator();
    private static final PlaceholderEngine PLACEHOLDER_ENGINE = new PlaceholderEngine();

    public static void main(String[] args) {
        resetInMemoryStore();
    }

    public static void resetInMemoryStore() {
        STORE.reset();
    }

    public static String apiCreateTemplate(String name, String templateText) {
        String templateId = STORE.nextTemplateId();
        TEMPLATE template = new Template(templateId, name, templateText);
        STORE.templates.put(templateId, template);
        return templateId;
    }

    public static String apiCreateRelease(String headline, String body, String contact, Map<String, String> custom, String templateId, Set<String> tags) {
        VALIDATOR.validateFields(headline, body, contact);
        String releaseId = STORE.nextReleaseId();
        TEMPLATE template = STORE.templates.get(templateId);
        if (template == null) {
            throw new IllegalArgumentException("Template not found");
        }
        RELEASE release = new Release(releaseId, templateId, headline, body, contact, custom, tags);
        release.snapshot();
        STORE.releases.put(releaseId, release);
        return releaseId;
    }

    public static String apiRenderPlainText(String releaseId) {
        RELEASE release = STORE.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release not found");
        }
        TEMPLATE template = STORE.templates.get(release.templateId);
        if (template == null) {
            throw new IllegalStateException("Template for release not found");
        }
        return PLACEHOLDER_ENGINE.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        RELEASE release = STORE.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release not found");
        }
        if (!EnumSet.of(State.DRAFT, State.REVIEW).contains(release.state)) {
            throw new IllegalStateException("Cannot update fields for a published release");
        }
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

    public static String apiGetState(String releaseId) {
        RELEASE release = STORE.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release not found");
        }
        return release.state.name();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        RELEASE release = STORE.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release not found");
        }
        List<Integer> versionNumbers = new ArrayList<>();
        for (VERSION version : release.versions) {
            versionNumbers.add(version.number);
        }
        return versionNumbers;
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        List<String> matchingReleaseIds = new ArrayList<>();
        for (Map.Entry<String, RELEASE> entry : STORE.releases.entrySet()) {
            String releaseId = entry.getKey();
            RELEASE release = entry.getValue();
            if (matchAll ? release.tags.containsAll(tags) : !Collections.disjoint(release.tags, tags)) {
                matchingReleaseIds.add(releaseId);
            }
        }
        return matchingReleaseIds;
    }

    private static void transitionState(String releaseId, State targetState) {
        RELEASE release = STORE.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release not found");
        }
        switch (targetState) {
            case REVIEW:
                if (release.state != State.DRAFT) {
                    throw new IllegalStateException("Cannot transition directly to REVIEW from " + release.state);
                }
                break;
            case PUBLISHED:
                if (release.state != State.REVIEW) {
                    throw new IllegalStateException("Cannot transition directly to PUBLISHED from " + release.state);
                }
                break;
            default:
                throw new UnsupportedOperationException("Unsupported transition to " + targetState);
        }
        release.state = targetState;
    }

    private static class Store {
        final Map<String, TEMPLATE> templates = new HashMap<>();
        final Map<String, RELEASE> releases = new HashMap<>();
        int templateSeq = 0;
        int releaseSeq = 0;

        void reset() {
            templates.clear();
            releases.clear();
            templateSeq = 0;
            releaseSeq = 0;
        }

        String nextTemplateId() {
            return "TEMPLATE-" + ++templateSeq;
        }

        String nextReleaseId() {
            return "RELEASE-" + ++releaseSeq;
        }
    }

    private static class TEMPLATE {
        final String id;
        final String name;
        final String text;

        TEMPLATE(String id, String name, String text) {
            this.id = id;
            this.name = name;
            this.text = text;
        }
    }

    private static class RELEASE {
        final String id;
        final String templateId;
        String headline;
        String body;
        String contact;
        final Map<String, String> custom;
        final Set<String> tags;
        State state;
        final List<VERSION> versions;
        int nextVersionNumber = 1;

        RELEASE(String id, String templateId, String headline, String body, String contact, Map<String, String> custom, Set<String> tags) {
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

        void snapshot() {
            VERSION version = new VERSION(nextVersionNumber++, headline, body, contact, new HashMap<>(custom));
            versions.add(version);
        }
    }

    private static class VERSION {
        final int number;
        final String headline;
        final String body;
        final String contact;
        final Map<String, String> customCopy;

        VERSION(int number, String headline, String body, String contact, Map<String, String> custom) {
            this.number = number;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customCopy = new HashMap<>(custom);
        }
    }

    private static class Validator {
        private static final Pattern VALID_HEADLINE_PATTERN = Pattern.compile("[a-zA-Z0-9\\s]+");
        private static final Pattern VALID_BODY_PATTERN = Pattern.compile("[a-zA-Z0-9\\s\\.\\,\\?\\!\\:\\;]+");
        private static final Pattern VALID_CONTACT_PATTERN = Pattern.compile("[a-zA-Z0-9\\s@\\.+\\-]+");

        static void validateFields(String headline, String body, String contact) {
            if (!isValid(VALID_HEADLINE_PATTERN, headline)) {
                throw new IllegalArgumentException("Invalid headline: " + headline);
            }
            if (!isValid(VALID_BODY_PATTERN, body)) {
                throw new IllegalArgumentException("Invalid body: " + body);
            }
            if (!isValid(VALID_CONTACT_PATTERN, contact)) {
                throw new IllegalArgumentException("Invalid contact: " + contact);
            }
        }

        private static boolean isValid(Pattern pattern, String input) {
            Matcher matcher = pattern.matcher(input);
            return matcher.matches();
        }
    }

    private static class PlaceholderEngine {
        static String render(String templateText, RELEASE release) {
            String result = templateText;
            for (Map.Entry<String, String> entry : release.custom.entrySet()) {
                result = result.replace("{{" + entry.getKey() + "}}", entry.getValue());
            }
            result = result.replace("{{headline}}", release.headline);
            result = result.replace("{{body}}", release.body);
            result = result.replace("{{contact}}", release.contact);
            return result;
        }
    }

    private enum State {
        DRAFT,
        REVIEW,
        PUBLISHED
    }
}