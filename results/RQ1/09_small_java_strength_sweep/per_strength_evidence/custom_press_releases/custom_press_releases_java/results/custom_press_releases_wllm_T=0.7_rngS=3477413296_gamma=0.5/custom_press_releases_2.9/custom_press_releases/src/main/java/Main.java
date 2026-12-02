import java.util.*;
import java.util.regex.*;

class Main {
    public static final Store store = new Store();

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
        Validator.validateFields(release.headline, release.body, release.contact);
        release.snapshot();
    }

    public static void apiSubmit(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release.state != State.DRAFT && release.state != State.REVIEW) {
            throw new IllegalArgumentException("Can only submit from DRAFT or REVIEW");
        }
        release.state = State.REVIEW;
    }

    public static void apiPublish(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release.state != State.REVIEW) {
            throw new IllegalArgumentException("Can only publish from REVIEW");
        }
        release.state = State.PUBLISHED;
    }

    public static String apiGetState(String releaseId) {
        return store.releases.get(releaseId).state.toString();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        return Collections.unmodifiableList(store.releases.get(releaseId).versions.stream()
                                                                                 .map(version -> version.number)
                                                                                 .collect(Collectors.toList()));
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return store.releases.values().stream()
                              .filter(release -> matchTags(release.tags, tags, matchAll))
                              .map(release -> release.id)
                              .collect(Collectors.toList());
    }

    private static boolean matchTags(Set<String> releaseTags, Set<String> queryTags, boolean matchAll) {
        return matchAll ? releaseTags.containsAll(queryTags) : !Collections.disjoint(releaseTags, queryTags);
    }

    static class Store {
        private final Map<String, Template> templates = new HashMap<>();
        private final Map<String, Release> releases = new HashMap<>();
        private int templateSeq = 0;
        private int releaseSeq = 0;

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
        private final String id;
        private final String name;
        private final String text;

        Template(String id, String name, String text) {
            this.id = id;
            this.name = name;
            this.text = text;
        }
    }

    static class Release {
        private final String id;
        private final String templateId;
        private final List<Version> versions = new ArrayList<>();
        private int nextVersionNumber = 0;
        private State state;

        private String headline;
        private String body;
        private String contact;
        private final Map<String, String> custom;
        private final Set<String> tags;

        Release(String id, String headline, String body, String contact,
                Map<String, String> customFields, Set<String> tags, String templateId) {
            this.id = id;
            this.templateId = templateId;
            this.state = State.DRAFT;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = new HashMap<>(customFields);
            this.tags = new HashSet<>(tags);
            snapshot();
        }

        private void snapshot() {
            if (state == State.PUBLISHED) {
                throw new IllegalArgumentException("Cannot update a PUBLISHED release");
            }
            versions.add(new Version(nextVersionNumber++, headline, body, contact, custom));
        }
    }

    static class Version {
        private final int number;
        private final String headline;
        private final String body;
        private final String contact;
        private final Map<String, String> customCopy;

        private Version(int number, String headline, String body, String contact, Map<String, String> custom) {
            this.number = number;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customCopy = new HashMap<>(custom);
        }
    }

    static class Validator {
        private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@(.+)$");

        static void validateFields(String headline, String body, String contact) {
            if (headline.trim().isEmpty() || body.trim().isEmpty() || contact.trim().isEmpty()) {
                throw new IllegalArgumentException("All fields must be non-empty");
            }
            if (!EMAIL_PATTERN.matcher(contact).matches()) {
                throw new IllegalArgumentException("Invalid contact email");
            }
        }
    }

    static class PlaceholderEngine {
        static String render(String templateText, Release release) {
            Matcher matcher = Pattern.compile("\\{([^}]+)\\}").matcher(templateText);
            StringBuilder renderedText = new StringBuilder();
            int lastEnd = 0;
            while (matcher.find()) {
                renderedText.append(templateText, lastEnd, matcher.start());
                String key = matcher.group(1).trim();
                String value = switch (key.toLowerCase()) {
                    case "headline" -> release.headline;
                    case "body" -> release.body;
                    case "contact" -> release.contact;
                    default -> release.custom.getOrDefault(key, "{" + key + "}");
                };
                renderedText.append(value);
                lastEnd = matcher.end();
            }
            renderedText.append(templateText.substring(lastEnd));
            return renderedText.toString();
        }
    }

    enum State {
        DRAFT, REVIEW, PUBLISHED
    }
}