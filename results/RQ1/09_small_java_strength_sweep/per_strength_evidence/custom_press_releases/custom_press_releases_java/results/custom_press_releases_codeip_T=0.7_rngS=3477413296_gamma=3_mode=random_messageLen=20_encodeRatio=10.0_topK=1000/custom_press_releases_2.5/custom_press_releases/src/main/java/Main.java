import java.util.*;
import java.util.stream.Collectors;

class Main {

    private static final Store store = new Store();

    // Runtime Bootstrap and Deterministic Public API Surface
    public static void main(String[] args) {
        resetInMemoryStore();
    }

    public static void resetInMemoryStore() {
        store.reset();
    }

    public static String apiCreateTemplate(String name, String templateText) {
        return store.addTemplate(new Template(store.nextTemplateId(), name, templateText));
    }

    public static String apiCreateRelease(String headline, String body, String contact, Map<String, String> custom, String templateId, Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        Release release = new Release(store.nextReleaseId(), templateId, headline, body, contact, custom, tags);
        store.addRelease(release);
        return release.getId();
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = store.getRelease(releaseId);
        Template template = store.getTemplate(release.getTemplateId());
        return PlaceholderEngine.render(template.getText(), release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = store.getRelease(releaseId);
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
        Release release = store.getRelease(releaseId);
        if (release.getState() != State.DRAFT) {
            throw new IllegalStateException("Cannot submit a release that is not in DRAFT state");
        }
        release.setState(State.REVIEW);
    }

    public static void apiPublish(String releaseId) {
        Release release = store.getRelease(releaseId);
        if (release.getState() != State.REVIEW) {
            throw new IllegalStateException("Cannot publish a release that is not in REVIEW state");
        }
        release.setState(State.PUBLISHED);
    }

    public static String apiGetState(String releaseId) {
        return store.getRelease(releaseId).getState().toString();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        return store.getRelease(releaseId).getVersions().stream().map(Version::getNumber).collect(Collectors.toList());
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return store.searchReleasesByTags(tags, matchAll).stream().map(Release::getId).collect(Collectors.toList());
    }

    // Domain Entity: In-Memory Store and Stable ID Counters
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

        public String nextTemplateId() {
            return "T_" + templateSeq++;
        }

        public String nextReleaseId() {
            return "R_" + releaseSeq++;
        }

        public String addTemplate(Template template) {
            templates.put(template.getId(), template);
            return template.getId();
        }

        public Template getTemplate(String id) {
            return templates.get(id);
        }

        public void addRelease(Release release) {
            releases.put(release.getId(), release);
        }

        public Release getRelease(String id) {
            return releases.get(id);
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

    // Domain Entity: Template
    private static class Template {
        private final String id;
        private final String name;
        private final String text;

        public Template(String id, String name, String text) {
            this.id = id;
            this.name = name;
            this.text = text;
        }

        public String getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public String getText() {
            return text;
        }
    }

    // Domain Entity: Release
    private static class Release {
        private final String id;
        private final String templateId;
        private String headline;
        private String body;
        private String contact;
        private final Map<String, String> custom;
        private final Set<String> tags;
        private State state;
        private final List<Version> versions;
        private int nextVersionNumber;

        public Release(String id, String templateId, String headline, String body, String contact, Map<String, String> custom, Set<String> tags) {
            this.id = id;
            this.templateId = templateId;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = new HashMap<>(custom);
            this.tags = new HashSet<>(tags);
            this.state = State.DRAFT;
            this.versions = new ArrayList<>();
            this.nextVersionNumber = 1;
            snapshot();
        }

        public String getId() {
            return id;
        }

        public String getTemplateId() {
            return templateId;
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

        public Map<String, String> getCustom() {
            return custom;
        }

        public Set<String> getTags() {
            return tags;
        }

        public State getState() {
            return state;
        }

        public List<Version> getVersions() {
            return versions;
        }

        public void setHeadline(String headline) {
            this.headline = headline;
        }

        public void setBody(String body) {
            this.body = body;
        }

        public void setContact(String contact) {
            this.contact = contact;
        }

        public void setState(State state) {
            if (!canTransitionTo(state)) {
                throw new IllegalStateException("Invalid state transition: " + this.state + " to " + state);
            }
            this.state = state;
        }

        public boolean canTransitionTo(State newState) {
            if (this.state == State.DRAFT && newState == State.REVIEW) return true;
            if (this.state == State.REVIEW && newState == State.PUBLISHED) return true;
            return false;
        }

        public void snapshot() {
            Version version = new Version(nextVersionNumber++, headline, body, contact, new HashMap<>(custom));
            versions.add(version);
        }
    }

    // Domain Entity: Version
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
    }

    // Pure Rule: Validation Rules for Headline, Body, Contact
    private static class Validator {
        public static void validateFields(String headline, String body, String contact) {
            if (headline == null || headline.isBlank()) {
                throw new IllegalArgumentException("Headline cannot be null or blank");
            }
            if (body == null || body.isBlank()) {
                throw new IllegalArgumentException("Body cannot be null or blank");
            }
            if (contact == null || contact.isBlank()) {
                throw new IllegalArgumentException("Contact cannot be null or blank");
            }
        }
    }

    // Pure Rule: Placeholder Engine for Deterministic Plain-Text Rendering
    private static class PlaceholderEngine {
        public static String render(String templateText, Release release) {
            String text = replacePlaceholder(templateText, "{{headline}}", release.getHeadline());
            text = replacePlaceholder(text, "{{body}}", release.getBody());
            text = replacePlaceholder(text, "{{contact}}", release.getContact());
            for (Map.Entry<String, String> entry : release.getCustom().entrySet()) {
                text = replacePlaceholder(text, "{{" + entry.getKey() + "}}", entry.getValue());
            }
            return text;
        }

        private static String replacePlaceholder(String text, String placeholder, String replacement) {
            return text.replace(placeholder, replacement);
        }
    }

    // Pure Rule: Lifecycle State Machine (DRAFT -> REVIEW -> PUBLISHED)
    private enum State {
        DRAFT, REVIEW, PUBLISHED
    }
}