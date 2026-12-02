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

    public static String apiCreateRelease(String headline, String body, String contact,
                                         Map<String, String> customFields, String templateId, Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        String releaseId = store.nextReleaseId();
        Release release = new Release(releaseId, headline, body, contact, customFields, tags, templateId);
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
        switch (fieldKey.toLowerCase()) {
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
            throw new IllegalArgumentException("Release must be in DRAFT state to submit.");
        }
        release.state = State.REVIEW;
    }

    public static void apiPublish(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release.state != State.REVIEW) {
            throw new IllegalArgumentException("Release must be in REVIEW state to publish.");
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
        List<String> matchingReleases = new ArrayList<>();
        for (Map.Entry<String, Release> entry : store.releases.entrySet()) {
            Release release = entry.getValue();
            if (matchAll && release.tags.containsAll(tags)) {
                matchingReleases.add(release.id);
            } else if (!matchAll && !Collections.disjoint(release.tags, tags)) {
                matchingReleases.add(release.id);
            }
        }
        return matchingReleases;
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
            return "T" + String.format("%04d", ++templateSeq);
        }

        public String nextReleaseId() {
            return "R" + String.format("%04d", ++releaseSeq);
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
        String headline;
        String body;
        String contact;
        Map<String, String> custom;
        Set<String> tags;
        State state;
        List<Version> versions;
        int nextVersionNumber;

        Release(String id, String headline, String body, String contact,
                Map<String, String> customFields, Set<String> tags, String templateId) {
            this.id = id;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = new HashMap<>(customFields);
            this.tags = new HashSet<>(tags);
            this.state = State.DRAFT;
            this.versions = new ArrayList<>();
            this.nextVersionNumber = 1;
            snapshot();
        }

        public void snapshot() {
            if (state != State.PUBLISHED) {
                Version version = new Version(nextVersionNumber++, headline, body, contact, new HashMap<>(custom));
                versions.add(version);
            }
        }
    }

    static class Version {
        int number;
        String headline;
        String body;
        String contact;
        Map<String, String> customCopy;

        Version(int number, String headline, String body, String contact, Map<String, String> customFields) {
            this.number = number;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customCopy = new HashMap<>(customFields);
        }
    }

    static class Validator {
        private static final Pattern emailPattern = Pattern.compile("^[\\w.-]+@[^.]+\\..+$");
        private static final int MIN_LENGTH = 5;

        public static void validateFields(String headline, String body, String contact) {
            if (headline.length() < MIN_LENGTH) {
                throw new IllegalArgumentException("Headline is too short.");
            }
            if (body.length() < MIN_LENGTH) {
                throw new IllegalArgumentException("Body is too short.");
            }
            if (!emailPattern.matcher(contact).matches()) {
                throw new IllegalArgumentException("Invalid contact email format.");
            }
        }
    }

    static class PlaceholderEngine {
        private static final Pattern placeholderPattern = Pattern.compile("\\$\\{([^}]+)\\}");

        public static String render(String templateText, Release release) {
            Matcher matcher = placeholderPattern.matcher(templateText);
            StringBuffer result = new StringBuffer();
            while (matcher.find()) {
                String fieldName = matcher.group(1).trim();
                String fieldValue = switch (fieldName.toLowerCase()) {
                    case "headline" -> release.headline;
                    case "body" -> release.body;
                    case "contact" -> release.contact;
                    default -> release.custom.getOrDefault(fieldName, matcher.group(0));
                };
                matcher.appendReplacement(result, Matcher.quoteReplacement(fieldValue));
            }
            matcher.appendTail(result);
            return result.toString();
        }
    }

    enum State {
        DRAFT, REVIEW, PUBLISHED
    }
}