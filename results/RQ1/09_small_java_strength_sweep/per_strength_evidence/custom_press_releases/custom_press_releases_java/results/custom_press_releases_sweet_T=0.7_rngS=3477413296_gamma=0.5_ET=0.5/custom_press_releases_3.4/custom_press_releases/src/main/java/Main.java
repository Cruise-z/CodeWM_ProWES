import java.util.*;
import java.util.regex.*;

class Main {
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
        store.templates.put(templateId, template);
        return templateId;
    }

    public static String apiCreateRelease(String headline, String body, String contact, Map<String, String> customFields, String templateId, Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        String releaseId = store.nextReleaseId();
        Release release = new Release(releaseId, templateId, headline, body, contact, customFields, tags);
        store.releases.put(releaseId, release);
        return releaseId;
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = store.releases.get(releaseId);
        Template template = store.templates.get(release.templateId);
        return PlaceholderEngine.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = store.releases.get(releaseId);
        switch (fieldKey) {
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
        Release release = store.releases.get(releaseId);
        if (release.state != State.DRAFT) {
            throw new IllegalArgumentException("Release can only be submitted when it's in DRAFT state.");
        }
        release.state = State.REVIEW;
    }

    public static void apiPublish(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release.state != State.REVIEW) {
            throw new IllegalArgumentException("Release can only be published when it's in REVIEW state.");
        }
        release.state = State.PUBLISHED;
    }

    public static String apiGetState(String releaseId) {
        Release release = store.releases.get(releaseId);
        return release.state.toString();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        Release release = store.releases.get(releaseId);
        List<Integer> versionNumbers = new ArrayList<>();
        for (Version version : release.versions) {
            versionNumbers.add(version.number);
        }
        return versionNumbers;
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        List<String> matchingReleaseIds = new ArrayList<>();
        for (Map.Entry<String, Release> entry : store.releases.entrySet()) {
            Release release = entry.getValue();
            if (matchAll && release.tags.containsAll(tags)) {
                matchingReleaseIds.add(entry.getKey());
            } else if (!matchAll && !Collections.disjoint(release.tags, tags)) {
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
            return "T" + ++templateSeq;
        }

        public String nextReleaseId() {
            return "R" + ++releaseSeq;
        }
    }

    private static class Template {
        public final String id;
        public final String name;
        public final String text;

        public Template(String id, String name, String text) {
            this.id = id;
            this.name = name;
            this.text = text;
        }
    }

    private static class Release {
        public final String id;
        public final String templateId;
        public String headline;
        public String body;
        public String contact;
        public final Map<String, String> custom;
        public final Set<String> tags;
        public State state;
        public final List<Version> versions;
        public int nextVersionNumber = 1;

        public Release(String id, String templateId, String headline, String body, String contact, Map<String, String> custom, Set<String> tags) {
            this.id = id;
            this.templateId = templateId;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = new HashMap<>(custom);
            this.tags = new HashSet<>(tags);
            this.state = State.DRAFT;
            this.versions = new ArrayList<>();
            snapshot();
        }

        public void snapshot() {
            Map<String, String> customCopy = new HashMap<>(custom);
            Version version = new Version(nextVersionNumber++, headline, body, contact, customCopy);
            versions.add(version);
        }
    }

    private static class Version {
        public final int number;
        public final String headline;
        public final String body;
        public final String contact;
        public final Map<String, String> customCopy;

        public Version(int number, String headline, String body, String contact, Map<String, String> customCopy) {
            this.number = number;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customCopy = new HashMap<>(customCopy);
        }
    }

    private static class Validator {
        private static final Pattern HEADLINE_PATTERN = Pattern.compile("^[A-Za-z0-9 .?!-]{1,100}$");
        private static final Pattern BODY_PATTERN = Pattern.compile("^[A-Za-z0-9 .?!-]{1,1000}$");
        private static final Pattern CONTACT_PATTERN = Pattern.compile("^[A-Za-z0-9 .@!?-]{1,50}$");

        public static void validateFields(String headline, String body, String contact) {
            validateHeadline(headline);
            validateBody(body);
            validateContact(contact);
        }

        public static void validateHeadline(String headline) {
            if (!HEADLINE_PATTERN.matcher(headline).matches()) {
                throw new IllegalArgumentException("Invalid headline. Headline must be 1-100 characters long and contain only alphanumeric characters, spaces, punctuation marks except for special characters.");
            }
        }

        public static void validateBody(String body) {
            if (!BODY_PATTERN.matcher(body).matches()) {
                throw new IllegalArgumentException("Invalid body. Body must be 1-1000 characters long and contain only alphanumeric characters, spaces, punctuation marks except for special characters.");
            }
        }

        public static void validateContact(String contact) {
            if (!CONTACT_PATTERN.matcher(contact).matches()) {
                throw new IllegalArgumentException("Invalid contact. Contact must be 1-50 characters long and contain only alphanumeric characters, spaces, punctuation marks except for special characters.");
            }
        }
    }

    private static class PlaceholderEngine {
        private static final Pattern PLACEHOLDER_PATTERN = Pattern.compile("\\{([^}]+)\\}");

        public static String render(String templateText, Release release) {
            Matcher matcher = PLACEHOLDER_PATTERN.matcher(templateText);
            StringBuffer result = new StringBuffer();
            while (matcher.find()) {
                String placeholder = matcher.group(1);
                String replacement = switch (placeholder) {
                    case "headline" -> release.headline;
                    case "body" -> release.body;
                    case "contact" -> release.contact;
                    default -> release.custom.getOrDefault(placeholder, matcher.group(0));
                };
                matcher.appendReplacement(result, Matcher.quoteReplacement(replacement));
            }
            matcher.appendTail(result);
            return result.toString();
        }
    }

    private enum State {
        DRAFT, REVIEW, PUBLISHED
    }
}