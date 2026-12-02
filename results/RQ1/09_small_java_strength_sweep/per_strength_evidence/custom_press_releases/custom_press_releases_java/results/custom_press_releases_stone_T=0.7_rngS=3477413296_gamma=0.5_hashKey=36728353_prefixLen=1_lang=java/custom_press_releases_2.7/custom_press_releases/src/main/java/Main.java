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
            throw new IllegalStateException("Cannot update fields in PUBLISHED state");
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
            throw new IllegalStateException("Cannot submit from " + release.state);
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
            throw new IllegalStateException("Cannot publish from " + release.state);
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
        for (Map.Entry<String, RELEASE> entry : STORE.releases.entrySet()) {
            if (matchAll) {
                if (entry.getValue().tags.containsAll(tags)) {
                    matchingReleaseIds.add(entry.getKey());
                }
            } else {
                if (!Collections.disjoint(entry.getValue().tags, tags)) {
                    matchingReleaseIds.add(entry.getKey());
                }
            }
        }
        Collections.sort(matchingReleaseIds);
        return matchingReleaseIds;
    }

    private static class Store {
        final Map<String, TEMPLATE> templates = new HashMap<>();
        final Map<String, RELEASE> releases = new HashMap<>();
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
        }
    }

    private static class PlaceholderEngine {
        static String render(String templateText, RELEASE release) {
            Map<String, String> placeholders = new HashMap<>(release.custom);
            placeholders.put("headline", release.headline);
            placeholders.put("body", release.body);
            placeholders.put("contact", release.contact);

            StringBuilder result = new StringBuilder();
            Matcher matcher = Pattern.compile("\\{([^}]+)}").matcher(templateText);
            int lastEnd = 0;
            while (matcher.find()) {
                result.append(templateText, lastEnd, matcher.start());
                String key = matcher.group(1).trim();
                result.append(placeholders.getOrDefault(key, matcher.group(0)));
                lastEnd = matcher.end();
            }
            result.append(templateText.substring(lastEnd));
            return result.toString();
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
        final List<VERSION> versions;
        int nextVersionNumber = 1;

        Release(String id, String templateId, String headline, String body, String contact, Map<String, String> custom, Set<String> tags) {
            this.id = Objects.requireNonNull(id);
            this.templateId = Objects.requireNonNull(templateId);
            this.headline = Objects.requireNonNull(headline);
            this.body = Objects.requireNonNull(body);
            this.contact = Objects.requireNonNull(contact);
            this.custom = new HashMap<>(Objects.requireNonNull(custom));
            this.tags = new HashSet<>(Objects.requireNonNull(tags));
            this.state = State.DRAFT;
            this.versions = new ArrayList<>();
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

        VERSION(int number, String headline, String body, String contact, Map<String, String> custom) {
            this.number = number;
            this.headline = Objects.requireNonNull(headline);
            this.body = Objects.requireNonNull(body);
            this.contact = Objects.requireNonNull(contact);
            this.customCopy = new HashMap<>(Objects.requireNonNull(custom));
        }
    }

    private enum State {
        DRAFT, REVIEW, PUBLISHED
    }
}