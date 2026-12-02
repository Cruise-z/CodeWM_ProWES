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
        if (!canUpdate(release)) {
            throw new IllegalStateException("Cannot update in published state");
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
        release.snapshot(); // Snapshot after update
    }

    private static boolean canUpdate(Store.Release release) {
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
        switch (targetState) {
            case REVIEW:
                if (release.state != State.DRAFT) {
                    throw new IllegalStateException("Cannot transition directly to REVIEW from " + release.state);
                }
                release.state = State.REVIEW;
                break;
            case PUBLISHED:
                if (release.state != State.REVIEW) {
                    throw new IllegalStateException("Cannot transition directly to PUBLISHED from " + release.state);
                }
                release.state = State.PUBLISHED;
                break;
            default:
                throw new UnsupportedOperationException("Unsupported transition");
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
            if (matchAll) {
                if (release.tags.containsAll(tags)) {
                    matchingReleaseIds.add(releaseId);
                }
            } else {
                if (!Collections.disjoint(release.tags, tags)) {
                    matchingReleaseIds.add(releaseId);
                }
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
            templateSeq++;
            return String.valueOf(templateSeq);
        }

        public String nextReleaseId() {
            releaseSeq++;
            return String.valueOf(releaseSeq);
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

            Release(String id, String templateId, String headline, String body,
                    String contact, Map<String, String> custom, Set<String> tags) {
                this.id = id;
                this.templateId = templateId;
                this.headline = headline;
                this.body = body;
                this.contact = contact;
                this.custom = new HashMap<>(custom);
                this.tags = new HashSet<>(tags);
                this.state = State.DRAFT;
                this.versions = new ArrayList<>();
                this.nextVersionNumber = 1;
            }

            void snapshot() {
                Map<String, String> customSnapshot = new HashMap<>(custom);
                Store.Version version = new Store.Version(nextVersionNumber++, headline, body, contact, customSnapshot);
                versions.add(version);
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
                this.headline = headline;
                this.body = body;
                this.contact = contact;
                this.customCopy = new HashMap<>(custom);
            }
        }
    }

    private static class Validator {
        private static final Pattern VALID_EMAIL = Pattern.compile("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}");

        public static void validateFields(String headline, String body, String contact) {
            if (headline == null || headline.trim().isEmpty()) {
                throw new IllegalArgumentException("Headline cannot be empty");
            }
            if (body == null || body.trim().isEmpty()) {
                throw new IllegalArgumentException("Body cannot be empty");
            }
            if (!isValidEmail(contact)) {
                throw new IllegalArgumentException("Contact must be a valid email address");
            }
        }

        private static boolean isValidEmail(String email) {
            Matcher matcher = VALID_EMAIL.matcher(email);
            return matcher.matches();
        }
    }

    private static class PlaceholderEngine {
        private static final Pattern PLACEHOLDER_PATTERN = Pattern.compile("\\{([a-zA-Z0-9_]+)\\}");

        public static String render(String templateText, Store.Release release) {
            Matcher matcher = PLACEHOLDER_PATTERN.matcher(templateText);
            StringBuffer rendered = new StringBuffer();
            while (matcher.find()) {
                String field = matcher.group(1);
                String value = getFieldFromRelease(field, release);
                matcher.appendReplacement(rendered, Matcher.quoteReplacement(value));
            }
            matcher.appendTail(rendered);
            return rendered.toString();
        }

        private static String getFieldFromRelease(String field, Store.Release release) {
            switch (field) {
                case "headline":
                    return release.headline;
                case "body":
                    return release.body;
                case "contact":
                    return release.contact;
                default:
                    return release.custom.getOrDefault(field, "{" + field + "}"); // Leave unknown placeholders unchanged
            }
        }
    }
}