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

        public String addTemplate(Template template) {
            String templateId = nextTemplateId();
            template.setId(templateId);
            templates.put(templateId, template);
            return templateId;
        }

        public String addRelease(Release release) {
            String releaseId = nextReleaseId();
            release.setId(releaseId);
            release.snapshot();
            releases.put(releaseId, release);
            return releaseId;
        }

        public Template getTemplateById(String templateId) {
            return templates.get(templateId);
        }

        public Release getReleaseById(String releaseId) {
            return releases.get(releaseId);
        }

        public String nextTemplateId() {
            return "T" + String.format("%05d", templateSeq++);
        }

        public String nextReleaseId() {
            return "R" + String.format("%05d", releaseSeq++);
        }

        public List<Release> searchReleasesByTags(Set<String> tags, boolean matchAll) {
            if (matchAll) {
                return releases.values().stream()
                        .filter(release -> release.getTags().containsAll(tags))
                        .collect(Collectors.toList());
            } else {
                return releases.values().stream()
                        .filter(release -> !Collections.disjoint(release.getTags(), tags))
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
        private final Map<String, String> custom;
        private final Set<String> tags;
        private State state;
        private final List<Version> versions;
        private int nextVersionNumber;

        public Release(String headline, String body, String contact, Map<String, String> custom, String templateId, Set<String> tags) {
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = new HashMap<>(custom);
            this.templateId = templateId;
            this.tags = new HashSet<>(tags);
            this.state = State.DRAFT;
            this.versions = new ArrayList<>();
            this.nextVersionNumber = 1;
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

        public int getNextVersionNumber() {
            return nextVersionNumber;
        }

        public void snapshot() {
            versions.add(new Version(nextVersionNumber++, headline, body, contact, custom));
        }
    }

    // Version entity and immutable snapshots (number, snapshot fields)
    private static class Version {
        private final int number;
        private final String headline;
        private final String body;
        private final String contact;
        private final Map<String, String> customCopy;

        public Version(int number, String headline, String body, String contact, Map<String, String> custom) {
            this.number = number;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customCopy = new HashMap<>(custom);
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

        private static String replacePlaceholder(String text, String placeholder, String replacement) {
            return text.replace("{{" + placeholder + "}}", replacement);
        }
    }

    // Lifecycle state machine (DRAFT -> REVIEW -> PUBLISHED) with guarded transitions
    private enum State {
        DRAFT, REVIEW, PUBLISHED
    }
}