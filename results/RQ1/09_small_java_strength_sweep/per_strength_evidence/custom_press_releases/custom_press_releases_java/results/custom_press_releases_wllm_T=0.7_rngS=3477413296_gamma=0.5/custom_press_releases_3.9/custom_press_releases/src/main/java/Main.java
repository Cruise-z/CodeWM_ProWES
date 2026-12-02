import java.util.*;
import java.util.stream.Collectors;
import java.nio.charset.StandardCharsets;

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
        switch (fieldKey.toLowerCase()) {
            case "headline":
                release.headline = newValue;
                release.snapshot();
                Validator.validateFields(newValue, release.body, release.contact);
                break;
            case "body":
                release.body = newValue;
                release.snapshot();
                Validator.validateFields(release.headline, newValue, release.contact);
                break;
            case "contact":
                release.contact = newValue;
                release.snapshot();
                Validator.validateFields(release.headline, release.body, newValue);
                break;
            default:
                release.custom.put(fieldKey, newValue);
                release.snapshot();
        }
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
        Release release = store.releases.get(releaseId);
        return release.state.toString();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        Release release = store.releases.get(releaseId);
        return release.versions.stream()
                              .map(version -> version.number)
                              .collect(Collectors.toList());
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
            return "TEMPLATE-" + ++templateSeq;
        }

        String nextReleaseId() {
            return "RELEASE-" + ++releaseSeq;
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
        private final List<Version> versions = new ArrayList<>();
        private final Set<String> tags;
        private int nextVersionNumber = 0;
        private State state;

        private String headline;
        private String body;
        private String contact;
        private final Map<String, String> customFields;
        private final String templateId;

        Release(String id, String headline, String body, String contact,
                Map<String, String> customFields, Set<String> tags, State state, String templateId) {
            this.id = id;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.state = state;
            this.customFields = new HashMap<>(customFields);
            this.tags = new HashSet<>(tags);
            this.templateId = templateId;
            snapshot();
        }

        void snapshot() {
            Map<String, String> customCopy = new HashMap<>(customFields);
            Version newVersion = new Version(++nextVersionNumber, headline, body, contact, customCopy);
            versions.add(newVersion);
        }
    }

    static class Version {
        private final int number;
        private final String headline;
        private final String body;
        private final String contact;
        private final Map<String, String> customFieldsCopy;

        Version(int number, String headline, String body, String contact,
                Map<String, String> customFieldsCopy) {
            this.number = number;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customFieldsCopy = new HashMap<>(customFieldsCopy);
        }
    }

    static class Validator {
        static void validateFields(String headline, String body, String contact) {
            if (headline == null || headline.isEmpty()) {
                throw new IllegalArgumentException("Invalid headline");
            }
            if (body == null || body.isEmpty()) {
                throw new IllegalArgumentException("Invalid body");
            }
            if (contact == null || contact.isEmpty()) {
                throw new IllegalArgumentException("Invalid contact");
            }
        }
    }

    static class PlaceholderEngine {
        static String render(String templateText, Release release) {
            StringBuilder renderedText = new StringBuilder();
            StringBuilder keyBuffer = new StringBuilder();
            boolean inKey = false;

            for (char c : templateText.toCharArray()) {
                if (c == '{') {
                    if (inKey) {
                        renderedText.append(c); // handle escaped brace
                    } else {
                        keyBuffer.setLength(0);
                        inKey = true;
                    }
                } else if (c == '}') {
                    if (inKey) {
                        String key = keyBuffer.toString().trim();
                        String fieldValue = release.customFields.getOrDefault(key, release.contact);
                        renderedText.append(fieldValue == null ? "{" + key + "}" : fieldValue);
                        inKey = false;
                    } else {
                        renderedText.append(c); // handle escaped brace
                    }
                } else if (inKey) {
                    keyBuffer.append(c);
                } else {
                    renderedText.append(c);
                }
            }
            return renderedText.toString();
        }
    }

    enum State {
        DRAFT, REVIEW, PUBLISHED
    }
}