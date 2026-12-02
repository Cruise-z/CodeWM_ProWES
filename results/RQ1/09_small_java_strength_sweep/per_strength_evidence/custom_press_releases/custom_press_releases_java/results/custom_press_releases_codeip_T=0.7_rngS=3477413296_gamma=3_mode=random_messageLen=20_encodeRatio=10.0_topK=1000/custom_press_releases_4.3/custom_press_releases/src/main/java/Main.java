import java.util.*;

class Main {

    private static Store store = new Store();

    // Runtime Bootstrap and Deterministic Public API Surface
    public static void main(String[] args) {
        resetInMemoryStore();
    }

    // CRUD / Lifecycle / Search / Render operations
    public static void resetInMemoryStore() {
        store.reset();
    }

    public static String apiCreateTemplate(String name, String templateText) {
        return store.addTemplate(new Template(name, templateText));
    }

    public static String apiCreateRelease(
            String headline,
            String body,
            String contact,
            Map<String, String> custom,
            String templateId,
            Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        return store.addRelease(new Release(headline, body, contact, custom, templateId, tags));
    }

    public static String apiRenderPlainText(String releaseId) {
        return PlaceholderEngine.render(store.getTemplateById(store.getReleaseById(releaseId).getTemplateId()).getText(),
                store.getReleaseById(releaseId));
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Validator.validateFieldUpdate(fieldKey, newValue);
        store.updateReleaseField(releaseId, fieldKey, newValue);
    }

    public static void apiSubmit(String releaseId) {
        store.setReleaseState(releaseId, State.REVIEW);
    }

    public static void apiPublish(String releaseId) {
        store.setReleaseState(releaseId, State.PUBLISHED);
    }

    public static String apiGetState(String releaseId) {
        return store.getReleaseById(releaseId).getState().toString();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        return store.getVersionNumbers(releaseId);
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return store.searchReleasesByTags(tags, matchAll);
    }

    // Store class handling In-Memory storage logic and stable ID counters
    private static class Store {

        private Map<String, Template> templates;
        private Map<String, Release> releases;
        private int templateSeq;
        private int releaseSeq;

        public Store() {
            reset();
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
            releases.put(releaseId, release);
            return releaseId;
        }

        public Template getTemplateById(String id) {
            return templates.get(id);
        }

        public Release getReleaseById(String id) {
            return releases.get(id);
        }

        public String nextTemplateId() {
            return "T_" + templateSeq++;
        }

        public String nextReleaseId() {
            return "R_" + releaseSeq++;
        }

        public List<Integer> getVersionNumbers(String releaseId) {
            return releases.get(releaseId).getVersions().stream().map(Version::getNumber).collect(Collectors.toList());
        }

        public List<String> searchReleasesByTags(Set<String> tags, boolean matchAll) {
            if (matchAll) {
                return releases.values().stream()
                        .filter(release -> tags.isEmpty() || release.getTags().containsAll(tags))
                        .map(Release::getId)
                        .collect(Collectors.toList());
            } else {
                return releases.values().stream()
                        .filter(release -> !Collections.disjoint(tags, release.getTags()))
                        .map(Release::getId)
                        .collect(Collectors.toList());
            }
        }

        public void reset() {
            templates = new HashMap<>();
            releases = new HashMap<>();
            templateSeq = 0;
            releaseSeq = 0;
        }

        public void updateReleaseField(String releaseId, String fieldKey, String newValue) {
            getReleaseById(releaseId).snapshot();
            getReleaseById(releaseId).updateField(fieldKey, newValue);
        }

        public void setReleaseState(String releaseId, State state) {
            getReleaseById(releaseId).transitionState(state);
        }
    }

    // Template entity class with Template fields and creation method
    private static class Template {

        private String id;
        private String name;
        private String text;

        public Template(String name, String text) {
            this.name = name;
            this.text = text;
        }

        public String getId() {
            return id;
        }

        public String getText() {
            return text;
        }

        public String getName() {
            return name;
        }

        public void setId(String id) {
            this.id = id;
        }
    }

    // Release entity class with Release-related properties and operations
    private static class Release {
        private String id;
        private String templateId;
        private String headline;
        private String body;
        private String contact;
        private Map<String, String> custom;
        private Set<String> tags;
        private List<Version> versions;
        private int nextVersionNumber;
        private State state;

        public Release(
                String headline,
                String body,
                String contact,
                Map<String, String> custom,
                String templateId,
                Set<String> tags) {
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = new HashMap<>(custom);
            this.tags = new HashSet<>(tags);
            this.versions = new ArrayList<>();
            this.nextVersionNumber = 1;
            this.state = State.DRAFT;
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

        public Map<String, String> getCustomFields() {
            return new HashMap<>(custom);
        }

        public Set<String> getTags() {
            return new HashSet<>(tags);
        }

        public List<Version> getVersions() {
            return new ArrayList<>(versions);
        }

        public int getNextVersionNumber() {
            return nextVersionNumber;
        }

        public State getState() {
            return state;
        }

        public void setId(String id) {
            this.id = id;
        }

        public void updateField(String fieldKey, String newValue) {
            switch (fieldKey.toUpperCase()) {
                case "HEADLINE":
                    this.headline = newValue;
                    break;
                case "BODY":
                    this.body = newValue;
                    break;
                case "CONTACT":
                    this.contact = newValue;
                    break;
                default:
                    custom.put(fieldKey, newValue);
                    break;
            }
        }

        public void snapshot() {
            versions.add(new Version(nextVersionNumber++, headline, body, contact, custom));
        }

        public void transitionState(State newState) {
            if (state == State.DRAFT && newState == State.REVIEW) {
                this.state = newState;
            } else if (state == State.REVIEW && newState == State.PUBLISHED) {
                this.state = newState;
            } else {
                throw new IllegalStateException("Invalid state transition: from " + this.state + " to " + newState);
            }
        }
    }

    // Version class capturing snapshot information about the Release state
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

    // Validation Rules for Headline, Body, Contact
    private static class Validator {

        public static void validateFields(String headline, String body, String contact) {
            if (headline == null || headline.trim().isEmpty()) {
                throw new IllegalArgumentException("Invalid headline: cannot be empty");
            }
            if (body == null || body.trim().isEmpty()) {
                throw new IllegalArgumentException("Invalid body: cannot be empty");
            }
            if (contact == null || contact.trim().isEmpty()) {
                throw new IllegalArgumentException("Invalid contact: cannot be empty");
            }
        }

        public static void validateFieldUpdate(String fieldKey, String newValue) {
            if (newValue == null) {
                throw new IllegalArgumentException("Cannot update field with null value");
            }
        }
    }

    // Placeholder engine for determinstic plain-text rendering
    private static class PlaceholderEngine {

        public static String render(String templateText, Release release) {
            String text = templateText.replaceAll("%headline%", release.getHeadline());
            text = text.replaceAll("%body%", release.getBody());
            text = text.replaceAll("%contact%", release.getContact());

            for (Map.Entry<String, String> entry : release.getCustomFields().entrySet()) {
                text = text.replaceAll("%" + entry.getKey() + "%", entry.getValue());
            }

            // Unknown placeholders should remain unchanged
            return text;
        }
    }

    // Enum State defining lifecycle states for the Release object
    private enum State {
        DRAFT,
        REVIEW,
        PUBLISHED;
    }
}