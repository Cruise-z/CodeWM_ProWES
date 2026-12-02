import java.util.*;
import java.util.stream.Collectors;

class Main {
    private static final Store store = new Store();

    public static void main(String[] args) {
        resetInMemoryStore();
    }

    public static void resetInMemoryStore() {
        store.reset();
    }

    public static String apiCreateTemplate(String name, String templateText) {
        return store.registerTemplate(new Template(store.nextTemplateId(), name, templateText));
    }

    public static String apiCreateRelease(
            String headline, String body, String contact, Map<String, String> customFields,
            String templateId, Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        Release release = new Release(store.nextReleaseId(), templateId, headline, body, contact, customFields, tags);
        store.registerRelease(release);
        release.snapshot();
        return release.getId();
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = store.getRelease(releaseId);
        Template template = store.getTemplate(release.getTemplateId());
        return PlaceholderEngine.render(template.getText(), release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = store.getRelease(releaseId);
        if (!release.getState().isEditable()) {
            throw new IllegalStateException("Cannot update fields for a release in " + release.getState() + " state.");
        }
        Validator.validateUpdatedFields(release, fieldKey, newValue);
        updateReleaseField(release, fieldKey, newValue);
        release.snapshot();
    }

    private static void updateReleaseField(Release release, String fieldKey, String newValue) {
        switch (fieldKey) {
            case "headline":
                release.setHeadline(newValue);
                break;
            case "body":
                release.setBody(newValue);
                break;
            case "contact":
                release.setContact(newValue);
                break;
            default:
                release.getCustom().put(fieldKey, newValue);
                break;
        }
    }

    public static void apiSubmit(String releaseId) {
        updateState(releaseId, State.REVIEW);
    }

    public static void apiPublish(String releaseId) {
        updateState(releaseId, State.PUBLISHED);
    }

    private static void updateState(String releaseId, State newState) {
        Release release = store.getRelease(releaseId);
        State currentState = release.getState();
        if (!currentState.canTransitionTo(newState)) {
            throw new IllegalStateException("Invalid transition from " + currentState + " to " + newState);
        }
        release.setState(newState);
    }

    public static String apiGetState(String releaseId) {
        return store.getRelease(releaseId).getState().toString();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        return store.getRelease(releaseId).getVersions().stream()
                .map(Version::getNumber)
                .sorted()
                .collect(Collectors.toList());
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return store.getReleases().values().stream()
                .filter(release -> matchAll ? release.getTags().containsAll(tags) : !Collections.disjoint(release.getTags(), tags))
                .map(Release::getId)
                .sorted()
                .collect(Collectors.toList());
    }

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

        public String nextTemplateId() {
            return "tpl-" + templateSeq++;
        }

        public String nextReleaseId() {
            return "rel-" + releaseSeq++;
        }

        public String registerTemplate(Template template) {
            templates.put(template.getId(), template);
            return template.getId();
        }

        public void registerRelease(Release release) {
            releases.put(release.getId(), release);
        }

        public Template getTemplate(String id) {
            return templates.get(id);
        }

        public Release getRelease(String id) {
            return releases.get(id);
        }

        public Map<String, Release> getReleases() {
            return Collections.unmodifiableMap(releases);
        }
    }

    private static class Template {
        private final String id;
        private final String name;
        private final String text;

        public Template(String id, String name, String text) {
            this.id = Objects.requireNonNull(id);
            this.name = Objects.requireNonNull(name);
            this.text = Objects.requireNonNull(text);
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

        public Release(
                String id, String templateId, String headline, String body, String contact, Map<String, String> customFields,
                Set<String> tags) {
            this.id = Objects.requireNonNull(id);
            this.templateId = Objects.requireNonNull(templateId);
            this.headline = Objects.requireNonNull(headline);
            this.body = Objects.requireNonNull(body);
            this.contact = Objects.requireNonNull(contact);
            this.custom = new HashMap<>(Objects.requireNonNull(customFields));
            this.tags = new HashSet<>(Objects.requireNonNull(tags));
            this.state = State.DRAFT;
            this.versions = new ArrayList<>();
            this.nextVersionNumber = 0;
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

        public void setHeadline(String headline) {
            this.headline = Objects.requireNonNull(headline);
        }

        public String getBody() {
            return body;
        }

        public void setBody(String body) {
            this.body = Objects.requireNonNull(body);
        }

        public String getContact() {
            return contact;
        }

        public void setContact(String contact) {
            this.contact = Objects.requireNonNull(contact);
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
            this.state = Objects.requireNonNull(state);
        }

        public List<Version> getVersions() {
            return Collections.unmodifiableList(versions);
        }

        public void snapshot() {
            Version version = new Version(
                    ++nextVersionNumber, headline, body, contact, new HashMap<>(custom));
            versions.add(version);
        }
    }

    private static class Version {
        private final int number;
        private final String headline;
        private final String body;
        private final String contact;
        private final Map<String, String> customCopy;

        public Version(int number, String headline, String body, String contact, Map<String, String> customCopy) {
            this.number = number;
            this.headline = Objects.requireNonNull(headline);
            this.body = Objects.requireNonNull(body);
            this.contact = Objects.requireNonNull(contact);
            this.customCopy = new HashMap<>(Objects.requireNonNull(customCopy));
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

    private static class Validator {
        public static void validateFields(String headline, String body, String contact) {
            if (headline == null || headline.isBlank()) {
                throw new IllegalArgumentException("Headline cannot be null or blank.");
            }
            if (body == null || body.isBlank()) {
                throw new IllegalArgumentException("Body cannot be null or blank.");
            }
            if (contact == null || contact.isBlank()) {
                throw new IllegalArgumentException("Contact cannot be null or blank.");
            }
        }

        public static void validateUpdatedFields(Release release, String fieldKey, String newValue) {
            if (("headline".equals(fieldKey) || "body".equals(fieldKey) || "contact".equals(fieldKey))
                    && (newValue == null || newValue.isBlank())) {
                throw new IllegalArgumentException(fieldKey + " cannot be null or blank.");
            }
        }
    }

    private static class PlaceholderEngine {
        public static String render(String templateText, Release release) {
            StringBuilder renderedText = new StringBuilder(templateText);
            Map<String, String> fields = new HashMap<>(release.getCustom());
            fields.put("headline", release.getHeadline());
            fields.put("body", release.getBody());
            fields.put("contact", release.getContact());

            for (Map.Entry<String, String> field : fields.entrySet()) {
                String placeholder = "{" + field.getKey() + "}";
                while (renderedText.indexOf(placeholder) != -1) {
                    renderedText.replace(renderedText.indexOf(placeholder), renderedText.indexOf(placeholder) + placeholder.length(), field.getValue());
                }
            }
            return renderedText.toString();
        }
    }

    private enum State {
        DRAFT(false),
        REVIEW(true),
        PUBLISHED(false);

        private final boolean editable;

        State(boolean editable) {
            this.editable = editable;
        }

        public boolean isEditable() {
            return editable;
        }

        public boolean canTransitionTo(State newState) {
            switch (this) {
                case DRAFT:
                    return newState == REVIEW;
                case REVIEW:
                    return newState == PUBLISHED;
                case PUBLISHED:
                    return false;
                default:
                    throw new UnsupportedOperationException("Unknown state: " + this);
            }
        }
    }
}