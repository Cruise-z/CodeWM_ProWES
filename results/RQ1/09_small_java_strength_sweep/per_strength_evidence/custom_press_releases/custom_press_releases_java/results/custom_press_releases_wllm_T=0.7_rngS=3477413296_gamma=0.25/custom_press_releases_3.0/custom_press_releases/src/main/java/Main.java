
import java.util.*;
import java.util.regex.*;

class Main {
    private static final Store store = new Store();

    public static void main(String[] args) {
        // Bootstrap the application
        resetInMemoryStore();
    }

    public static void resetInMemoryStore() {
        store.reset();
    }

    public static String apiCreateTemplate(String name, String templateText) {
        return store.createTemplate(name, templateText);
    }

    public static String apiCreateRelease(String headline, String body, String contact, Map<String, String> custom, String templateId, Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        return store.createRelease(new Release(headline, body, contact, custom, templateId, tags));
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = store.getReleaseById(releaseId);
        Template template = store.getTemplateById(release.templateId);
        return PlaceholderEngine.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = store.getReleaseById(releaseId);
        if (release.state != State.DRAFT && release.state != State.REVIEW) {
            throw new IllegalStateException("Cannot update a release that is not in DRAFT or REVIEW state.");
        }
        switch (fieldKey) {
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
        Release release = store.getReleaseById(releaseId);
        if (release.state != State.DRAFT) {
            throw new IllegalStateException("Can only submit a release that is in DRAFT state.");
        }
        release.state = State.REVIEW;
    }

    public static void apiPublish(String releaseId) {
        Release release = store.getReleaseById(releaseId);
        if (release.state != State.REVIEW) {
            throw new IllegalStateException("Can only publish a release that is in REVIEW state.");
        }
        release.state = State.PUBLISHED;
    }

    public static String apiGetState(String releaseId) {
        return store.getReleaseById(releaseId).state.toString();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        return Collections.unmodifiableList(store.getReleaseById(releaseId).versions.stream()
                .map(version -> version.number)
                .collect(Collectors.toList()));
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return store.searchReleasesByTags(tags, matchAll).stream()
                .map(Release::getId)
                .collect(Collectors.toList());
    }

    static class Store {
        private final Map<String, Template> templates;
        private final Map<String, Release> releases;
        private int templateSeq;
        private int releaseSeq;

        public Store() {
            this.templates = new HashMap<>();
            this.releases = new HashMap<>();
            this.templateSeq = 0;
            this.releaseSeq = 0;
        }

        public void reset() {
            templates.clear();
            releases.clear();
            templateSeq = 0;
            releaseSeq = 0;
        }

        public String nextTemplateId() {
            return "T" + (++templateSeq);
        }

        public String nextReleaseId() {
            return "R" + (++releaseSeq);
        }

        public String createTemplate(String name, String templateText) {
            String templateId = nextTemplateId();
            templates.put(templateId, new Template(templateId, name, templateText));
            return templateId;
        }

        public String createRelease(Release release) {
            release.id = nextReleaseId();
            release.snapshot();
            releases.put(release.id, release);
            return release.id;
        }

        public Template getTemplateById(String templateId) {
            return Optional.ofNullable(templates.get(templateId))
                    .orElseThrow(() -> new IllegalArgumentException("Template not found for ID: " + templateId));
        }

        public Release getReleaseById(String releaseId) {
            return Optional.ofNullable(releases.get(releaseId))
                    .orElseThrow(() -> new IllegalArgumentException("Release not found for ID: " + releaseId));
        }

        public List<Release> searchReleasesByTags(Set<String> tags, boolean matchAll) {
            return releases.values().stream()
                    .filter(release -> matchAll ? release.tags.containsAll(tags) : !Collections.disjoint(release.tags, tags))
                    .collect(Collectors.toList());
        }
    }

    static class Template {
        final String id;
        final String name;
        final String text;

        public Template(String id, String name, String text) {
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
        Map<String, String> custom;
        Set<String> tags;
        State state;
        List<Version> versions;
        int nextVersionNumber;

        public Release(String headline, String body, String contact, Map<String, String> custom, String templateId, Set<String> tags) {
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = new HashMap<>(custom != null ? custom : Collections.emptyMap());
            this.templateId = templateId;
            this.tags = new HashSet<>(tags != null ? tags : Collections.emptySet());
            this.state = State.DRAFT;
            this.versions = new ArrayList<>();
            this.nextVersionNumber = 1;
        }

        public void snapshot() {
            Map<String, String> customCopy = new HashMap<>(custom);
            versions.add(new Version(nextVersionNumber++, headline, body, contact, customCopy));
        }
    }

    static class Version {
        final int number;
        final String headline;
        final String body;
        final String contact;
        final Map<String, String> customCopy;

        public Version(int number, String headline, String body, String contact, Map<String, String> customCopy) {
            this.number = number;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customCopy = new HashMap<>(customCopy);
        }
    }

    static class Validator {
        static final Pattern CONTACT_PATTERN = Pattern.compile("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}");

        static void validateFields(String headline, String body, String contact) {
            if (headline == null || headline.trim().isEmpty()) {
                throw new IllegalArgumentException("Headline cannot be empty.");
            }
            if (body == null || body.trim().isEmpty()) {
                throw new IllegalArgumentException("Body cannot be empty.");
            }
            if (!CONTACT_PATTERN.matcher(contact).matches()) {
                throw new IllegalArgumentException("Invalid contact format.");
            }
        }
    }

    static class PlaceholderEngine {
        static String render(String templateText, Release release) {
            Map<String, String> allFields = new HashMap<>(release.custom);
            allFields.put("headline", release.headline);
            allFields.put("body", release.body);
            allFields.put("contact", release.contact);

            StringBuilder result = new StringBuilder();
            int i = 0;
            while (i < templateText.length()) {
                char c = templateText.charAt(i);
                if (c == '{') {
                    i++;
                    int end = templateText.indexOf('}', i);
                    if (end == -1) {
                        result.append(c);
                        continue;
                    }
                    String key = templateText.substring(i, end);
                    result.append(allFields.getOrDefault(key, "{" + key + "}"));
                    i = end + 1;
                } else {
                    result.append(c);
                    i++;
                }
            }
            return result.toString();
        }
    }

    enum State {
        DRAFT,
        REVIEW,
        PUBLISHED
    }
}