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
        return matchAll ? releaseTags.containsAll(queryTags) : !queryTags.stream()
                                                                        .allMatch(tag -> !releaseTags.contains(tag));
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
            return "TEMPLATE-" + ++templateSeq;
        }

        public String nextReleaseId() {
            return "RELEASE-" + ++releaseSeq;
        }
    }

    static class Template {
        public final String id;
        public final String name;
        public final String text;

        public Template(String id, String name, String text) {
            this.id = id;
            this.name = name;
            this.text = text;
        }
    }

    static class Release {
        public final String id;
        public final String templateId;
        public String headline;
        public String body;
        public String contact;
        public final Map<String, String> custom;
        public final Set<String> tags;
        public State state;
        private final List<Version> versions = new ArrayList<>();
        private int nextVersionNumber = 0;

        public Release(String id, String headline, String body, String contact,
                       Map<String, String> customFields, Set<String> tags, String templateId) {
            this.id = id;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = new HashMap<>(customFields);
            this.tags = new HashSet<>(tags);
            this.state = State.DRAFT;
            this.templateId = templateId;
            snapshot();
        }

        public void snapshot() {
            Map<String, String> customCopy = new HashMap<>(custom);
            versions.add(new Version(++nextVersionNumber, headline, body, contact, customCopy));
        }
    }

    static class Version {
        public final int number;
        public final String headline;
        public final String body;
        public final String contact;
        public final Map<String, String> customCopy;

        public Version(int number, String headline, String body, String contact,
                       Map<String, String> customCopy) {
            this.number = number;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customCopy = new HashMap<>(customCopy);
        }
    }

    static class Validator {
        private static final Pattern EMAIL_PATTERN = Pattern.compile("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,6}");

        public static void validateFields(String headline, String body, String contact) {
            if (headline == null || headline.isEmpty()) {
                throw new IllegalArgumentException("Headline is required");
            }
            if (body == null || body.isEmpty()) {
                throw new IllegalArgumentException("Body is required");
            }
            if (!EMAIL_PATTERN.matcher(contact).matches()) {
                throw new IllegalArgumentException("Invalid contact email");
            }
        }
    }

    static class PlaceholderEngine {
        private static final Pattern PLACEHOLDER_PATTERN = Pattern.compile("\\{([^}]+)\\}");

        public static String render(String templateText, Release release) {
            Matcher matcher = PLACEHOLDER_PATTERN.matcher(templateText);
            StringBuilder renderedText = new StringBuilder();

            int lastEnd = 0;
            while (matcher.find()) {
                renderedText.append(templateText, lastEnd, matcher.start());
                String fieldName = matcher.group(1).trim();
                String fieldValue = resolveFieldValue(fieldName, release);
                if (fieldValue != null) {
                    renderedText.append(fieldValue);
                } else {
                    // Leave unknown placeholders unchanged
                    renderedText.append(matcher.group(0));
                }
                lastEnd = matcher.end();
            }
            renderedText.append(templateText.substring(lastEnd));

            return renderedText.toString();
        }

        private static String resolveFieldValue(String fieldName, Release release) {
            switch (fieldName.toLowerCase()) {
                case "headline":
                    return release.headline;
                case "body":
                    return release.body;
                case "contact":
                    return release.contact;
                default:
                    return release.custom.get(fieldName);
            }
        }
    }

    enum State {
        DRAFT, REVIEW, PUBLISHED;
    }
}