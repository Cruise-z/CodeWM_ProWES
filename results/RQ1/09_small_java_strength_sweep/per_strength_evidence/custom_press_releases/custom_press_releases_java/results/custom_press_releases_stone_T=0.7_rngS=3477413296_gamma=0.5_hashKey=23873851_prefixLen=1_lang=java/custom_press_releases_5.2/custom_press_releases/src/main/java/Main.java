import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

class Main {
    private static final Store STORE = new Store();

    public static void main(String[] args) {
        // Initialize and reset the in-memory store
        STORE.reset();
    }

    public static void resetInMemoryStore() {
        STORE.reset();
    }

    public static String apiCreateTemplate(String name, String templateText) {
        String templateId = STORE.nextTemplateId();
        Template template = new Template(templateId, name, templateText);
        STORE.templates.put(template.id, template);
        return template.id;
    }

    public static String apiCreateRelease(String headline, String body, String contact, Map<String, String> custom, String templateId, Set<String> tags) {
        Validator.validateFields(headline, body, contact);

        String releaseId = STORE.nextReleaseId();
        Template template = STORE.templates.get(templateId);
        Release release = new Release(releaseId, template.id, headline, body, contact, custom, tags);
        release.snapshot();

        STORE.releases.put(release.id, release);
        return release.id;
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = STORE.releases.get(releaseId);
        Template template = STORE.templates.get(release.templateId);
        return PlaceholderEngine.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = STORE.releases.get(releaseId);
        if (release.state != State.DRAFT && release.state != State.REVIEW) {
            throw new IllegalStateException("Release cannot be updated when it is PUBLISHED.");
        }

        switch (fieldKey) {
            case "headline" -> Validator.validateFields(newValue, release.body, release.contact);
            case "body" -> Validator.validateFields(release.headline, newValue, release.contact);
            case "contact" -> Validator.validateFields(release.headline, release.body, newValue);
            default -> throw new IllegalArgumentException("Invalid field key: " + fieldKey);
        }

        switch (fieldKey) {
            case "headline" -> release.headline = newValue;
            case "body" -> release.body = newValue;
            case "contact" -> release.contact = newValue;
            default -> throw new IllegalArgumentException("Unexpected field key: " + fieldKey);
        }

        release.custom.putIfAbsent(fieldKey, newValue);

        release.snapshot();
    }

    public static void apiSubmit(String releaseId) {
        Release release = STORE.releases.get(releaseId);
        if (release.state != State.DRAFT) {
            throw new IllegalStateException("Release can only be submitted from the DRAFT state.");
        }
        release.setState(State.REVIEW);
    }

    public static void apiPublish(String releaseId) {
        Release release = STORE.releases.get(releaseId);
        if (release.state != State.REVIEW) {
            throw new IllegalStateException("Release can only be published from the REVIEW state.");
        }
        release.setState(State.PUBLISHED);
    }

    public static String apiGetState(String releaseId) {
        Release release = STORE.releases.get(releaseId);
        return release.state.name();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        Release release = STORE.releases.get(releaseId);
        List<Integer> versionNumbers = new ArrayList<>();
        for (Version version : release.versions) {
            versionNumbers.add(version.number);
        }
        return versionNumbers;
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        List<String> matchedReleases = new ArrayList<>();

        for (Release release : STORE.releases.values()) {
            if (tags.isEmpty() || (matchAll ? tags.size() == release.tags.retainAll(tags) : !release.tags.retainAll(tags).isEmpty())) {
                matchedReleases.add(release.id);
            }
        }

        return matchedReleases;
    }

    private static class Store {
        Map<String, Template> templates = new HashMap<>();
        Map<String, Release> releases = new HashMap<>();
        int templateSeq = 0;
        int releaseSeq = 0;

        void reset() {
            templateSeq = 0;
            releaseSeq = 0;
            templates.clear();
            releases.clear();
        }

        String nextTemplateId() {
            return "tpl-" + templateSeq++;
        }

        String nextReleaseId() {
            return "rel-" + releaseSeq++;
        }
    }

    private static class Template {
        String id;
        String name;
        String text;

        Template(String id, String name, String text) {
            this.id = id;
            this.name = name;
            this.text = text;
        }
    }

    private static class Release {
        String id;
        String templateId;
        String headline;
        String body;
        String contact;
        Map<String, String> custom;
        Set<String> tags;
        State state;
        List<Version> versions;
        int nextVersionNumber;

        Release(String id, String templateId, String headline, String body, String contact, Map<String, String> custom, Set<String> tags) {
            this.id = id;
            this.templateId = templateId;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = custom != null ? new HashMap<>(custom) : new HashMap<>();
            this.tags = new HashSet<>(tags);
            this.state = State.DRAFT;
            this.versions = new LinkedList<>();
            this.nextVersionNumber = 0;
        }

        void setState(State newState) {
            if (newState.ordinal() > state.ordinal() + 1) {
                throw new IllegalStateException(String.format("%s cannot transition directly to %s.", state, newState));
            }
            this.state = newState;
        }

        void snapshot() {
            Version version = new Version(this.nextVersionNumber++, this.headline, this.body, this.contact, new HashMap<>(this.custom));
            this.versions.add(version);
        }
    }

    private static class Version {
        int number;
        String headline;
        String body;
        String contact;
        Map<String, String> customCopy;

        Version(int number, String headline, String body, String contact, Map<String, String> custom) {
            this.number = number;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customCopy = new HashMap<>(custom);
        }
    }

    private static class Validator {
        private static final String HEADLINE_REGEX = "^.{1,100}$";
        private static final String BODY_REGEX = "^.{1,1000}$";
        private static final String CONTACT_REGEX = "^\\S+@\\S+\\.\\S+$"; // Simplified Email Validation Regex

        static void validateFields(String headline, String body, String contact) {
            if (headline == null || !headline.matches(HEADLINE_REGEX)) {
                throw new IllegalArgumentException(String.format("Invalid headline: %s. Must comply with regex: %s", headline, HEADLINE_REGEX));
            }
            if (body == null || !body.matches(BODY_REGEX)) {
                throw new IllegalArgumentException(String.format("Invalid body: %s. Must comply with regex: %s", body, BODY_REGEX));
            }
            if (contact == null || !contact.matches(CONTACT_REGEX)) {
                throw new IllegalArgumentException(String.format("Invalid contact: %s. Must comply with regex: %s", contact, CONTACT_REGEX));
            }
        }
    }

    private static class PlaceholderEngine {
        private static final String PLACEHOLDER_REGEX = "\\{([a-zA-Z0-9._%+-]+)\\}";

        static String render(String templateText, Release release) {
            Matcher matcher = Pattern.compile(PLACEHOLDER_REGEX).matcher(templateText);

            StringBuffer sb = new StringBuffer();
            while (matcher.find()) {
                String key = matcher.group(1);
                String replacement = release.custom.getOrDefault(key, matcher.group(0));
                matcher.appendReplacement(sb, replacement);
            }
            matcher.appendTail(sb);

            return sb.toString();
        }
    }

    private enum State {
        DRAFT,
        REVIEW,
        PUBLISHED
    }
}