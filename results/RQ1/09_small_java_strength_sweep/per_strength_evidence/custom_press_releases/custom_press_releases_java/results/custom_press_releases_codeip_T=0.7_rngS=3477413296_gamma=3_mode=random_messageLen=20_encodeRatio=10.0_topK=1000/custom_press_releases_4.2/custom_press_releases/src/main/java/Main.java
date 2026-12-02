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
            validateStateTransition(null, State.DRAFT);
            releases.put(releaseId, release);
            return releaseId;
        }

        public String nextTemplateId() {
            templateSeq++;
            return "template-" + templateSeq;
        }

        public String nextReleaseId() {
            releaseSeq++;
            return "release-" + releaseSeq;
        }

        public Template getTemplateById(String id) {
            if (!templates.containsKey(id)) throw new IllegalArgumentException("Template ID not found");
            return templates.get(id);
        }

        public Release getReleaseById(String id) {
            if (!releases.containsKey(id)) throw new IllegalArgumentException("Release ID not found");
            return releases.get(id);
        }

        public List<Integer> getVersionNumbers(String releaseId) {
            return releases.get(releaseId).getVersionNumbers();
        }

        public List<String> searchReleasesByTags(Set<String> tags, boolean matchAll) {
            List<String> matchingReleases = new ArrayList<>();
            for (Map.Entry<String, Release> entry : releases.entrySet()) {
                Release release = entry.getValue();
                if (matchAll ? release.getTags().containsAll(tags) : !Collections.disjoint(release.getTags(), tags)) {
                    matchingReleases.add(entry.getKey());
                }
            }
            Collections.sort(matchingReleases);
            return matchingReleases;
        }

        public void updateReleaseField(String releaseId, String fieldKey, String newValue) {
            Release release = getReleaseById(releaseId);
            validateStateTransition(release.getState(), null);
            if ("headline".equalsIgnoreCase(fieldKey)) {
                Validator.validateFieldUpdate(fieldKey, newValue);
                release.setHeadline(newValue);
            } else if ("body".equalsIgnoreCase(fieldKey)) {
                Validator.validateFieldUpdate(fieldKey, newValue);
                release.setBody(newValue);
            } else if ("contact".equalsIgnoreCase(fieldKey)) {
                Validator.validateFieldUpdate(fieldKey, newValue);
                release.setContact(newValue);
            }
        }

        public void setReleaseState(String releaseId, State newState) {
            Release release = getReleaseById(releaseId);
            validateStateTransition(release.getState(), newState);
            release.setState(newState);
        }

        private void validateTemplateId(String templateId) {
            if (!templates.containsKey(templateId)) throw new IllegalArgumentException("Invalid Template ID for release");
        }

        private void validateStateTransition(State currentState, State nextState) {
            if (nextState == null) {
                if (currentState == State.PUBLISHED)
                    throw new IllegalStateException("Cannot update fields of a PUBLISHED release");
            } else {
                switch (currentState) {
                    case DRAFT:
                        if (nextState == State.DRAFT || nextState == State.REVIEW)
                            break;
                        else
                            throw new IllegalStateException("Invalid state transition for DRAFT to " + nextState);
                    case REVIEW:
                        if (nextState == State.DRAFT || nextState == State.PUBLISHED)
                            break;
                        else
                            throw new IllegalStateException("Invalid state transition for REVIEW to " + nextState);
                    case PUBLISHED:
                        if (nextState == State.DRAFT || nextState == State.REVIEW)
                            throw new IllegalStateException("Cannot revert published release");
                        break;
                }
            }
        }
    }

    // Template entity (id, name, text) and registration
    private static class Template {

        private String id;
        private String name;
        private String text;

        public Template(String name, String text) {
            this.name = name;
            this.text = text;
            id = "";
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

    // Release entity (id, templateId, fields, custom map, tags, state, versions)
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
        private int versionSeq;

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
            this.templateId = templateId;
            this.tags = new HashSet<>(tags);
            state = State.DRAFT;
            versions = new ArrayList<>();
            versionSeq = 0;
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

        public List<Integer> getVersionNumbers() {
            List<Integer> versionNumbers = new ArrayList<>();
            for (Version version : versions) versionNumbers.add(version.getNumber());
            Collections.sort(versionNumbers);
            return versionNumbers;
        }

        public List<Version> getVersions() {
            return new ArrayList<>(versions);
        }

        public int getCurrentVersion() {
            if (versions.isEmpty()) throw new IllegalStateException("No versions created");
            return versions.get(versions.size() - 1).getNumber();
        }

        public Version getVersionByNumber(int version) {
            for (Version ver : versions) if (ver.getNumber() == version) return ver;
            throw new IllegalArgumentException("Version number not found");
        }

        public Version snapshot() {
            Version snapshot = new Version(versionSeq++, headline, body, contact, custom);
            versions.add(snapshot);
            state = State.DRAFT;
            return snapshot;
        }

        public void setId(String id) {
            this.id = id;
        }

        public void setHeadline(String headline) {
            this.headline = headline;
            if (state != State.DRAFT && state != State.REVIEW)
                snapshot();
        }

        public void setBody(String body) {
            this.body = body;
            if (state != State.DRAFT && state != State.REVIEW)
                snapshot();
        }

        public void setContact(String contact) {
            this.contact = contact;
            if (state != State.DRAFT && state != State.REVIEW)
                snapshot();
        }

        public void setState(State state) {
            this.state = state;
        }
    }

    // Version Entity and Immutable Snapshots (number, snapshot fields)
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
        public static void validateFields(String headline, String body, String contact) {
            if (headline == null || headline.trim().isEmpty()) throw new IllegalArgumentException("Invalid headline");
            if (body == null || body.trim().isEmpty()) throw new IllegalArgumentException("Invalid body");
            if (contact == null || contact.trim().isEmpty()) throw new IllegalArgumentException("Invalid contact");
        }

        public static void validateFieldUpdate(String fieldKey, String newValue) {
            if (("headline".equalsIgnoreCase(fieldKey) ||
                    "body".equalsIgnoreCase(fieldKey) ||
                    "contact".equalsIgnoreCase(fieldKey)) &&
                    (newValue == null || newValue.trim().isEmpty())) {
                throw new IllegalArgumentException("Invalid " + fieldKey);
            }
        }
    }

    // Placeholder engine for Deterministic Plain-Text rendering
    private static class PlaceholderEngine {
        public static String render(String templateText, Release release) {
            StringBuilder renderedText = new StringBuilder();
            String[] parts = templateText.split("\\$\\{([A-Za-z]+\\)}", -1);
            for (String part : parts) {
                renderedText.append(part);
                renderedText.append(getPlaceholderValue(part, release));
            }
            return renderedText.toString();
        }

        private static String getPlaceholderValue(String part, Release release) {
            if (part.equals("${headline}")) return release.getHeadline();
            if (part.equals("${body}")) return release.getBody();
            if (part.equals("${contact}")) return release.getContact();
            if (part.startsWith("$")) return part; // Unknown placeholder, leave unchanged
            if (release.getCustomFields().get(part) != null) return release.getCustomFields().get(part);
            return "";
        }
    }

    // Enum State for the lifecycle state machine
    private enum State {
        DRAFT,
        REVIEW,
        PUBLISHED;
    }
}