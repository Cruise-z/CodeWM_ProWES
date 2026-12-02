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

        public void reset() {
            templates = new HashMap<>();
            releases = new HashMap<>();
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
            validateTemplateId(release.getTemplateId());
            releases.put(releaseId, release);
            return releaseId;
        }

        public Template getTemplateById(String id) {
            if (!templates.containsKey(id)) throw new RuntimeException("Template not found");
            return templates.get(id);
        }

        public Release getReleaseById(String id) {
            if (!releases.containsKey(id)) throw new RuntimeException("Release not found");
            return releases.get(id);
        }

        public String nextTemplateId() {
            templateSeq++;
            return String.format("TMPL%05d", templateSeq);
        }

        public String nextReleaseId() {
            releaseSeq++;
            return String.format("REL%05d", releaseSeq);
        }

        public List<Integer> getVersionNumbers(String releaseId) {
            return new ArrayList<>(getReleaseById(releaseId).getVersions().stream().map(Version::getNumber).toList());
        }

        public List<String> searchReleasesByTags(Set<String> tags, boolean matchAll) {
            return releases.values().stream()
                    .filter(r -> matchTags(r.getTags(), tags, matchAll))
                    .map(Release::getId)
                    .collect(Collectors.toList());
        }

        public void updateReleaseField(String releaseId, String fieldKey, String newValue) {
            getReleaseById(releaseId).snapshot();
            getReleaseById(releaseId).updateField(fieldKey, newValue);
        }

        public void setReleaseState(String releaseId, State state) {
            getReleaseById(releaseId).setState(state);
        }

        private void validateTemplateId(String templateId) {
            if (!templates.containsKey(templateId)) throw new RuntimeException("Invalid template ID");
        }

        private static boolean matchTags(Set<String> releaseTags, Set<String> searchTags, boolean matchAll) {
            if (matchAll) return searchTags.stream().allMatch(releaseTags::contains);
            else return !searchTags.stream().noneMatch(releaseTags::contains);
        }
    }

    // Template entity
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

        public String getName() {
            return name;
        }

        public String getText() {
            return text;
        }

        public void setId(String id) {
            this.id = id;
        }
    }

    // Release entity
    private static class Release {
        private String id;
        private String templateId;
        private String headline;
        private String body;
        private String contact;
        private Map<String, String> custom;
        private Set<String> tags;
        private State state;
        private List<Version> versions;
        private int nextVersionNumber;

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
            this.state = State.DRAFT;
            this.versions = new ArrayList<>();
            this.nextVersionNumber = 1;

            // Initial snapshot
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

        public State getState() {
            return state;
        }

        public List<Version> getVersions() {
            return new ArrayList<>(versions);
        }

        public int getNextVersionNumber() {
            return nextVersionNumber;
        }

        public void setId(String id) {
            this.id = id;
        }

        public void setState(State newState) {
            if (((state == State.DRAFT && newState != State.REVIEW)
                    || (state == State.REVIEW && newState != State.PUBLISHED))) {
                throw new RuntimeException("Illegal state transition");
            }
            state = newState;
        }

        public void updateField(String fieldKey, String newValue) {
            if (state == State.PUBLISHED)
                throw new RuntimeException("Cannot update fields once released is in PUBLISHED state");
            switch (fieldKey) {
                case "headline":
                    headline = newValue;
                    break;
                case "body":
                    body = newValue;
                    break;
                case "contact":
                    contact = newValue;
                    break;
                case "template":
                case "tags":
                case "state":
                case "versions":
                case "id":
                case "custom":
                case "templateId":
                case "nextVersionNumber":
                default:
                    throw new RuntimeException("Field is immutable or invalid");
            }
        }

        public void snapshot() {
            Version snapshot = new Version(
                    nextVersionNumber++, 
                    headline,
                    body,
                    contact,
                    custom);

            versions.add(snapshot);
        }
    }

    // Version Entity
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

        public Map<String, String> getCustomFieldsCopy() {
            return new HashMap<>(customCopy);
        }
    }

    // Validation Rules for Headline, Body, Contact
    private static class Validator {
        public static void validateFields(
                String headline,
                String body,
                String contact) {
            if (headline == null || headline.trim().isEmpty()) throw new RuntimeException("Invalid headline");
            if (body == null || body.trim().isEmpty()) throw new RuntimeException("Invalid body");
            if (contact == null || contact.trim().isEmpty()) throw new RuntimeException("Invalid contact");
        }

        public static void validateFieldUpdate(String fieldKey, String newValue) {
            if (newValue == null) throw new RuntimeException("New value cannot be null");
            if (newValue.trim().isEmpty()) throw new RuntimeException("New value cannot be empty");
            if (("headline".equalsIgnoreCase(fieldKey) ||
                    "contact".equalsIgnoreCase(fieldKey) ||
                    "body".equalsIgnoreCase(fieldKey)).booleanValue()) return;

            if (("templateId".equalsIgnoreCase(fieldKey) ||
                    "tags".equalsIgnoreCase(fieldKey) ||
                    "state".equalsIgnoreCase(fieldKey) ||
                    "versions".equalsIgnoreCase(fieldKey) ||
                    "id".equalsIgnoreCase(fieldKey) ||
                    "custom".equalsIgnoreCase(fieldKey)).booleanValue()) throw new RuntimeException("Field is immutable or invalid");
        }
    }

    // Placeholder engine for Deterministic Plain-Text rendering
    private static class PlaceholderEngine {
        public static String render(String templateText, Release release) {
            String text = new String(templateText); // Ensure non-mutable original text
            Map<String, String> replacements = new HashMap<>(release.getCustomFields());
            replacements.put("HEADLINE", release.getHeadline());
            replacements.put("BODY", release.getBody());
            replacements.put("CONTACT", release.getContact());

            for (Map.Entry<String, String> entry : replacements.entrySet()) {
                text = replacePlaceholder(text, "{{" + entry.getKey().toUpperCase() + "}}", entry.getValue());
            }

            return text;
        }

        private static String replacePlaceholder(String content, String key, String value) {
            if (content.contains(key)) content = content.replace(key, value != null ? value : key);
            else content = content.replace(key, "");
            return content;
        }
    }

    // Enum State for the lifecycle state machine
    private enum State {
        DRAFT,
        REVIEW,
        PUBLISHED;
    }
}