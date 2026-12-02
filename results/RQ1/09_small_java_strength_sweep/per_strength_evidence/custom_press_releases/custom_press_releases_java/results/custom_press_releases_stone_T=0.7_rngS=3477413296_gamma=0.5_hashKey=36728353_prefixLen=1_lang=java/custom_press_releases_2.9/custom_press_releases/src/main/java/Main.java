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
            throw new IllegalArgumentException("Template with id " + templateId + " not found");
        }
        RELEASE release = new Release(releaseId, templateId, headline, body, contact, custom, tags);
        STORE.releases.put(releaseId, release);
        return releaseId;
    }

    public static String apiRenderPlainText(String releaseId) {
        RELEASE release = STORE.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release with id " + releaseId + " not found");
        }
        TEMPLATE template = STORE.templates.get(release.templateId);
        if (template == null) {
            throw new IllegalStateException("Template for release with id " + releaseId + " not found");
        }
        return PLACEHOLDER_ENGINE.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        RELEASE release = STORE.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release with id " + releaseId + " not found");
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
        if (!release.state.equals(State.PUBLISHED)) {
            release.snapshot();
        } else {
            throw new IllegalStateException("Cannot update fields in published release");
        }
    }

    public static void apiSubmit(String releaseId) {
        RELEASE release = STORE.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release with id " + releaseId + " not found");
        }
        if (release.state.equals(State.DRAFT)) {
            release.state = State.REVIEW;
        } else {
            throw new IllegalStateException("Cannot submit release not in DRAFT state");
        }
    }

    public static void apiPublish(String releaseId) {
        RELEASE release = STORE.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release with id " + releaseId + " not found");
        }
        if (release.state.equals(State.REVIEW)) {
            release.state = State.PUBLISHED;
        } else {
            throw new IllegalStateException("Cannot publish release not in REVIEW state");
        }
    }

    public static String apiGetState(String releaseId) {
        RELEASE release = STORE.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release with id " + releaseId + " not found");
        }
        return release.state.name();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        RELEASE release = STORE.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release with id " + releaseId + " not found");
        }
        List<Integer> versionNumbers = new ArrayList<>();
        for (VERSION version : release.versions) {
            versionNumbers.add(version.number);
        }
        return versionNumbers;
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        List<String> matchingReleaseIds = new ArrayList<>();
        for (RELEASE release : STORE.releases.values()) {
            if (matchAll) {
                if (release.tags.containsAll(tags)) {
                    matchingReleaseIds.add(release.id);
                }
            } else {
                if (!Collections.disjoint(release.tags, tags)) {
                    matchingReleaseIds.add(release.id);
                }
            }
        }
        return matchingReleaseIds;
    }

    private static class Store {
        private final Map<String, TEMPLATE> templates = new HashMap<>();
        private final Map<String, RELEASE> releases = new HashMap<>();
        private int templateSeq = 0;
        private int releaseSeq = 0;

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
        int nextVersionNumber;

        RELEASE(String id, String templateId, String headline, String body, String contact, Map<String, String> custom, Set<String> tags) {
            this.id = id;
            this.templateId = templateId;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = custom != null ? custom : new HashMap<>();
            this.tags = tags != null ? tags : new HashSet<>();
            this.state = State.DRAFT;
            this.versions = new ArrayList<>();
            this.nextVersionNumber = 1;
            snapshot();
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

        VERSION(int number, String headline, String body, String contact, Map<String, String> customCopy) {
            this.number = number;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customCopy = new HashMap<>(customCopy);
        }
    }

    private static class Validator {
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
            // Add any other validation rules as necessary
        }
    }

    private static class PlaceholderEngine {
        static String render(String templateText, RELEASE release) {
            StringBuilder result = new StringBuilder(templateText);
            for (Map.Entry<String, String> entry : release.custom.entrySet()) {
                replacePlaceholders(result, entry.getKey(), entry.getValue());
            }
            replacePlaceholders(result, "headline", release.headline);
            replacePlaceholders(result, "body", release.body);
            replacePlaceholders(result, "contact", release.contact);
            return result.toString();
        }

        private static void replacePlaceholders(StringBuilder text, String key, String value) {
            String regex = "\\{" + Pattern.quote(key) + "}";
            Matcher matcher = Pattern.compile(regex).matcher(text.toString());
            StringBuffer buffer = new StringBuffer();
            while (matcher.find()) {
                matcher.appendReplacement(buffer, Matcher.quoteReplacement(value));
            }
            matcher.appendTail(buffer);
            text.setLength(0);
            text.append(buffer.toString());
        }
    }

    private enum State {
        DRAFT, REVIEW, PUBLISHED
    }
}