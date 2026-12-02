import java.util.*;
import java.util.stream.Collectors;

class Main {

    private static final Store store = new Store();

    // Runtime bootstrap and deterministic public API surface (main, reset, CRUD/Lifecycle/Search/Render)
    public static void main(String[] args) {
        resetInMemoryStore();
    }

    public static void resetInMemoryStore() {
        store.reset();
    }

    public static String apiCreateTemplate(String name, String templateText) {
        return store.addTemplate(new Template(name, templateText));
    }

    public static String apiCreateRelease(String headline, String body, String contact, Map<String, String> custom, String templateId, Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        Release release = new Release(headline, body, contact, custom, templateId, tags);
        return store.addRelease(release);
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = store.getReleaseById(releaseId);
        Template template = store.getTemplateById(release.getTemplateId());
        return PlaceholderEngine.render(template.getText(), release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = store.getReleaseById(releaseId);
        switch (fieldKey) {
            case "headline":
                Validator.validateFields(newValue, release.getBody(), release.getContact());
                release.setHeadline(newValue);
                break;
            case "body":
                Validator.validateFields(release.getHeadline(), newValue, release.getContact());
                release.setBody(newValue);
                break;
            case "contact":
                Validator.validateFields(release.getHeadline(), release.getBody(), newValue);
                release.setContact(newValue);
                break;
            default:
                release.getCustom().put(fieldKey, newValue);
                break;
        }
        release.snapshot();
    }

    public static void apiSubmit(String releaseId) {
        Release release = store.getReleaseById(releaseId);
        if (release.getState() == State.DRAFT) {
            release.setState(State.REVIEW);
        } else {
            throw new IllegalStateException("Cannot submit a non-DRAFT release");
        }
    }

    public static void apiPublish(String releaseId) {
        Release release = store.getReleaseById(releaseId);
        if (release.getState() == State.REVIEW) {
            release.setState(State.PUBLISHED);
        } else {
            throw new IllegalStateException("Cannot publish a non-REVIEW release");
        }
    }

    public static String apiGetState(String releaseId) {
        return store.getReleaseById(releaseId).getState().toString();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        return store.getReleaseById(releaseId).getVersions().stream()
                .map(Version::getNumber)
                .collect(Collectors.toList());
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return store.searchReleasesByTags(tags, matchAll).stream()
                .map(Release::getId)
                .collect(Collectors.toList());
    }

    // In-memory store and stable ID counters (templates, releases, per-release version counters)
    private static class Store {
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

        public String addTemplate(Template template) {
            String id = nextTemplateId();
            template.setId(id);
            templates.put(id, template);
            return id;
        }

        public String addRelease(Release release) {
            String id = nextReleaseId();
            release.setId(id);
            release.snapshot();
            releases.put(id, release);
            return id;
        }

        public String nextTemplateId() {
            return "T" + templateSeq++;
        }

        public String nextReleaseId() {
            return "R" + releaseSeq++;
        }

        public Template getTemplateById(String id) {
            return templates.get(id);
        }

        public Release getReleaseById(String id) {
            return releases.get(id);
        }

        public List<Release> searchReleasesByTags(Set<String> tags, boolean matchAll) {
            if (matchAll) {
                return releases.values().stream()
                        .filter(r -> r.getTags().containsAll(tags))
                        .collect(Collectors.toList());
            } else {
                return releases.values().stream()
                        .filter(r -> !Collections.disjoint(r.getTags(), tags))
                        .collect(Collectors.toList());
            }
        }
    }

    // Template entity (id, name, text) and registration
    private static class Template {
        private String id;
        private final String name;
        private final String text;

        public Template(String name, String text) {
            this.name = name;
            this.text = text;
        }

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public String getText() {
            return text;
        }
    }

    // Release entity (id, templateId, fields, custom map, tags, state, versions)
    private static class Release {
        private String id;
        private final String templateId;
        private String headline;
        private String body;
        private String contact;
        private final Map<String, String> custom = new HashMap<>();
        private final Set<String> tags;
        private State state = State.DRAFT;
        private final List<Version> versions = new ArrayList<>();
        private int nextVersionNumber = 1;

        public Release(String headline, String body, String contact, Map<String, String> custom, String templateId, Set<String> tags) {
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            if (custom != null) {
                this.custom.putAll(custom);
            }
            this.templateId = templateId;
            this.tags = new HashSet<>(tags);
        }

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getTemplateId() {
            return templateId;
        }

        public String getHeadline() {
            return headline;
        }

        public void setHeadline(String headline) {
            this.headline = headline;
        }

        public String getBody() {
            return body;
        }

        public void setBody(String body) {
            this.body = body;
        }

        public String getContact() {
            return contact;
        }

        public void setContact(String contact) {
            this.contact = contact;
        }

        public Map<String, String> getCustom() {
            return custom;
        }

        public Set<String> getTags() {
            return tags;
        }

        public State getState() {
            return state;
        }

        public void setState(State state) {
            this.state = state;
        }

        public List<Version> getVersions() {
            return versions;
        }

        public void snapshot() {
            Version version = new Version(nextVersionNumber++, headline, body, contact, new HashMap<>(custom));
            versions.add(version);
        }
    }

    // Version entity and immutable snapshots (number, snapshot fields)
    private static class Version {
        private final int number;
        private final String headline;
        private final String body;
        private final String contact;
        private final Map<String, String> customCopy;

        public Version(int number, String headline, String body, String contact, Map<String, String> customCopy) {
            this.number = number;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customCopy = new HashMap<>(customCopy);
        }

        public int getNumber() {
            return number;
        }

        public String getHeadline() {
            return headline;
        }

        public String getBody() {
            return body;
        }

        public String getContact() {
            return contact;
        }

        public Map<String, String> getCustomCopy() {
            return customCopy;
        }
    }

    // Validation rules for headline, body, contact
    private static class Validator {
        public static void validateFields(String headline, String body, String contact) {
            if (headline == null || headline.isEmpty()) {
                throw new IllegalArgumentException("Headline cannot be empty");
            }
            if (body == null || body.isEmpty()) {
                throw new IllegalArgumentException("Body cannot be empty");
            }
            if (contact == null || contact.isEmpty()) {
                throw new IllegalArgumentException("Contact cannot be empty");
            }
        }
    }

    // Placeholder engine for deterministic plain-text rendering
    private static class PlaceholderEngine {
        public static String render(String templateText, Release release) {
            String result = templateText;
            result = replacePlaceholder(result, "HEADLINE", release.getHeadline());
            result = replacePlaceholder(result, "BODY", release.getBody());
            result = replacePlaceholder(result, "CONTACT", release.getContact());
            for (Map.Entry<String, String> entry : release.getCustom().entrySet()) {
                result = replacePlaceholder(result, entry.getKey(), entry.getValue());
            }
            return result;
        }

        private static String replacePlaceholder(String text, String key, String value) {
            return text.replace("{" + key + "}", value);
        }
    }

    // Lifecycle state machine (DRAFT -> REVIEW -> PUBLISHED) with guarded transitions
    private enum State {
        DRAFT, REVIEW, PUBLISHED
    }
}