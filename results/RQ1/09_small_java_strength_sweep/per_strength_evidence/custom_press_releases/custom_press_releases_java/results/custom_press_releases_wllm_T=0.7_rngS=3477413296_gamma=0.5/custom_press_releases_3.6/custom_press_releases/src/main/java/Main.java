import java.util.*;
import java.util.regex.*;

class Main {
    public static final int INITIAL_VERSION = 1;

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

    public static String apiCreateRelease(String headline, String body, String contact,
                                         Map<String, String> customFields, String templateId, Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        String releaseId = store.nextReleaseId();
        Release release = new Release(releaseId, headline, body, contact, customFields, tags, State.DRAFT, templateId);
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
        Validator.validateFieldUpdate(release, fieldKey, newValue);
        switch (fieldKey.toLowerCase()) {
            case "headline":
                release.headline = newValue;
                break;
            case "body":
                release.body = newValue;
                break;
            case "contact":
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
        if (release.state != State.DRAFT && release.state != State.REVIEW) {
            throw new IllegalArgumentException("Release can only be submitted when it's in DRAFT or REVIEW state");
        }
        release.state = State.REVIEW;
    }

    public static void apiPublish(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release.state != State.REVIEW) {
            throw new IllegalArgumentException("Release can only be published when it's in REVIEW state");
        }
        release.state = State.PUBLISHED;
    }

    public static String apiGetState(String releaseId) {
        return store.releases.get(releaseId).state.name();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        return Collections.unmodifiableList(store.releases.get(releaseId).versions.stream()
                                                                                 .map(version -> version.number)
                                                                                 .collect(Collectors.toList()));
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        List<String> matchingReleases = new ArrayList<>();
        for (Map.Entry<String, Release> entry : store.releases.entrySet()) {
            Release release = entry.getValue();
            Set<String> releaseTags = release.tags;
            if (matchAll ? releaseTags.containsAll(tags) : !Collections.disjoint(releaseTags, tags)) {
                matchingReleases.add(entry.getKey());
            }
        }
        return Collections.unmodifiableList(matchingReleases);
    }

    private static final Store store = new Store();

    enum State {
        DRAFT, REVIEW, PUBLISHED;
    }

    static class Store {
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
            return "T_" + ++templateSeq;
        }

        public String nextReleaseId() {
            return "R_" + ++releaseSeq;
        }
    }

    static class Template {
        private final String id;
        private final String name;
        private final String text;

        private Template(String id, String name, String text) {
            this.id = id;
            this.name = name;
            this.text = text;
        }
    }

    static class Release {
        private final String id;
        private final String templateId;
        private final List<Version> versions = new ArrayList<>();
        private int nextVersionNumber = INITIAL_VERSION;
        private State state;

        private String headline;
        private String body;
        private String contact;
        private final Map<String, String> custom;
        private final Set<String> tags;

        private Release(String id, String headline, String body, String contact,
                       Map<String, String> customFields, Set<String> tags, State state, String templateId) {
            this.id = id;
            this.state = state;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = new HashMap<>(customFields);
            this.tags = new HashSet<>(tags);
            this.templateId = templateId;
            snapshot();
        }

        private void snapshot() {
            if (versions.stream().anyMatch(v -> v.number == nextVersionNumber)) {
                throw new IllegalStateException("Duplicate version number detected.");
            }
            Map<String, String> customCopy = new HashMap<>(custom);
            Version newVersion = new Version(nextVersionNumber++, headline, body, contact, customCopy);
            versions.add(newVersion);
        }
    }

    static class Version {
        private final int number;
        private final String headline;
        private final String body;
        private final String contact;
        private final Map<String, String> customCopy;

        private Version(int number, String headline, String body, String contact, Map<String, String> customFields) {
            this.number = number;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customCopy = new HashMap<>(customFields);
        }
    }

    static class Validator {
        private static final int MIN_LENGTH = 5;

        public static void validateFields(String headline, String body, String contact) {
            validateField(headline);
            validateField(body);
            validateField(contact);
        }

        private static void validateField(String field) {
            if (field == null || field.length() < MIN_LENGTH) {
                throw new IllegalArgumentException("Field must be non-null and at least " + MIN_LENGTH + " characters long");
            }
        }

        public static void validateFieldUpdate(Release release, String fieldKey, String newValue) {
            if (release.state != State.DRAFT && release.state != State.REVIEW) {
                throw new IllegalArgumentException("Field update is only allowed in DRAFT or REVIEW states");
            }
            validateField(newValue);
        }
    }

    static class PlaceholderEngine {
        private static final Pattern PLACEHOLDER_PATTERN = Pattern.compile("\\$\\{([^}]+)\\}");

        public static String render(String templateText, Release release) {
            Matcher matcher = PLACEHOLDER_PATTERN.matcher(templateText);
            StringBuffer sb = new StringBuffer();
            while (matcher.find()) {
                String fieldName = matcher.group(1).trim().toLowerCase();
                String fieldValue;
                switch (fieldName) {
                    case "headline":
                        fieldValue = release.headline;
                        break;
                    case "body":
                        fieldValue = release.body;
                        break;
                    case "contact":
                        fieldValue = release.contact;
                        break;
                    default:
                        fieldValue = release.custom.getOrDefault(fieldName, matcher.group(0));
                }
                matcher.appendReplacement(sb, Matcher.quoteReplacement(fieldValue));
            }
            matcher.appendTail(sb);
            return sb.toString();
        }
    }
}