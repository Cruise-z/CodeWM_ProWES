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
       (store.templates).put(templateId, new Template(templateId, name, templateText));
        return templateId;
    }

    public static String apiCreateRelease(String headline, String body, String contact, Map<String, String> customFields, String templateId, Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        String releaseId = store.nextReleaseId();
        Release release = new Release(releaseId, templateId, headline, body, contact, customFields, tags);
        store.releases.put(releaseId, release);
        release.snapshot();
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
                Validator.validateFields(newValue, release.body, release.contact);
                release.headline = newValue;
                break;
            case "body":
                Validator.validateFields(release.headline, newValue, release.contact);
                release.body = newValue;
                break;
            case "contact":
                Validator.validateFields(release.headline, release.body, newValue);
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
        return store.releases.get(releaseId).state.name();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        return new ArrayList<>(store.releases.get(releaseId).versions.keySet());
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        List<String> matchingReleases = new ArrayList<>();
        for (Map.Entry<String, Release> entry : store.releases.entrySet()) {
            Set<String> releaseTags = entry.getValue().tags;
            if (matchAll? tags.stream().allMatch(releaseTags::contains) : !Collections.disjointtags, releaseTags)) {
                matchingReleases.add(entry.getKey());
            }
        }
        return matchingReleases;
    }

    static class Store {
        Map<String, Template> templates = new HashMap<>();
        Map<String, Release> releases = new HashMap<>();
        int templateSeq = 0;
        int releaseSeq = 0;

        void reset() {
            templates.clear();
            releases.clear();
            templateSeq = 0;
            releaseSeq = 0;
        }

        String nextTemplateId() {
            return "T" + ++templateSeq;
        }

        String nextReleaseId() {
            return "R" + ++releaseSeq;
        }
    }

    static class Template {
        String id;
        String name;
        String text;

        Template(String id, String name, String text) {
            this.id = id;
            this.name = name;
            this.text = text;
        }
    }

    static class Release {
        String id;
        String templateId;
        String headline;
        String body;
        String contact;
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags;
        State state;

        Map<Integer, Version> versions = new HashMap<>();
        int nextVersionNumber = 0;

        Release(String id, String templateId, String headline, String body, String contact, Map<String, String> customFields, Set<String> tags) {
            this.id = id;
            this.templateId = templateId;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customFields.putAll(customFields);
            this.tags = tags;
            this.state = State.DRAFT;
        }

        void snapshot() {
            if (versions.get(nextVersionNumber) == null) {
                versions.put(0, new Version(0, headline, body, contact, copyMap(customFields)));
            }
            if (!versions.get(nextVersionNumber).equals(new Version(nextVersionNumber++, headline, body, contact, copyMap(customFields)))) {
                versions.put(nextVersionNumber++, new Version(nextVersionNumber++, headline, body, contact, copyMap(customFields)));
            }
        }

        private Map<String, String> copyMap(Map<String, String> original) {
            return new HashMap<>(original);
        }
    }

    static class Version {
        int number;
        String headline;
        String body;
        String contact;
        Map<String, String> customFieldsCopy;

        Version(int number, String headline, String body, String contact, Map<String, String> customFieldsCopy) {
            this.number = number;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customFieldsCopy = new HashMap<>(customFieldsCopy);
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Version version = (Version) o;
            return Objects.equals(headline, version.headline) &&
                   Objects.equals(body, version.body) &&
                   Objects.equals(contact, version.contact) &&
                   Objects.equals(customFieldsCopy, version.customFieldsCopy);
        }

        @Override
        public int hashCode() {
            return Objects.hash(headline, body, contact, customFieldsCopy);
        }
    }

    static class Validator {
        static final Pattern EMAIL_PATTERN = Pattern.compile("^[^ ]+@[^ ]+\\.[^ ]+$");
        static final Pattern URL_PATTERN = Pattern.compile("^(https?):\\/\\/([^ ]+:\\/\\/)?[^ ]+(\\/[^ ]*)$");

        static void validateFields(String headline, String body, String contact) {
            if (headline == null || headline.isEmpty()) {
                throw new IllegalArgumentException("Headline cannot be blank.");
            }
            if (body == null || body.isEmpty()) {
                throw new IllegalArgumentException("Body cannot be blank.");
            }
            if (contact == null || contact.isEmpty()) {
                throw new IllegalArgumentException("Contact cannot be blank.");
            }
            if (!EMAIL_PATTERN.matcher(contact).matches() && !URL_PATTERN.matcher(contact).matches()) {
                throw new IllegalArgumentException("Contact must be an email or a url.");
            }
        }
    }

    static class PlaceholderEngine {
        static String render(String templateText, Release release) {
            StringBuilder renderedText = new StringBuilder();
            Matcher matcher = Pattern.compile("\\{([^}]+)\\}").matcher(templateText);
            int lastAppendPosition = 0;

            while (matcher.find()) {
                // Append the text preceding the current match
                renderedText.append(templateText, lastAppendPosition, matcher.start()).append(getFieldValueFromMatcher(matcher, release));
                lastAppendPosition = matcher.end();
            }
            renderedText.append(templateText.substring(lastAppendPosition));

            return renderedText.toString();
        }

        private static String getFieldValueFromMatcher(Matcher matcher, Release release) {
            String fieldKey = matcher.group(1);

            switch (fieldKey.toLowerCase()) {
                case "headline":
                    return release.headline;
                case "body":
                    return release.body;
                case "contact":
                    return release.contact;
                default:
                    return release.customFields.getOrDefault(fieldKey, matcher.group()); // Leave undefined placeholders unchanged
            }
        }
    }

    enum State {
        DRAFT,
        REVIEW,
        PUBLISHED
    }
}