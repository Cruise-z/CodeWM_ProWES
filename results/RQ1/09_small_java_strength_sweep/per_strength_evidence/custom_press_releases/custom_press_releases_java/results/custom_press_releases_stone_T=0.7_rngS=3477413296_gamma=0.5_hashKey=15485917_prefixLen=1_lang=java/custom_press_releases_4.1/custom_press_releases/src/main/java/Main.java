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
                .filter(release -> matchAll ? release.hasAllTags(tags) : release.hasAnyTag(tags))
                .map(Release::getId)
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

        public Template getTemplate(String templateId) {
            return templates.get(templateId);
        }

        public Release getRelease(String releaseId) {
            return Optional.ofNullable(releases.get(releaseId))
                    .orElseThrow(() -> new IllegalArgumentException("Release with id: " + releaseId + " not found"));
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
            this.id = Objects.requireNonNull(id, "Template ID cannot be null");
            this.name = Objects.requireNonNull(name, "Template name cannot be null");
            this.text = Objects.requireNonNull(text, "Template text cannot be null");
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

        public Release(String id, String templateId, String headline, String body, String contact, Map<String, String> custom, Set<String> tags) {
            this.id = Objects.requireNonNull(id, "Release ID cannot be null");
            this.templateId = Objects.requireNonNull(templateId, "Template ID cannot be null");
            this.headline = Objects.requireNonNull(headline, "Headline cannot be null");
            this.body = Objects.requireNonNull(body, "Body cannot be null");
            this.contact = Objects.requireNonNull(contact, "Contact cannot be null");
            this.custom = new HashMap<>(Objects.requireNonNull(custom, "Custom fields cannot be null"));
            this.tags = new HashSet<>(Objects.requireNonNull(tags, "Tags cannot be null"));
            this.state = State.DRAFT;
            this.versions = new ArrayList<>();
            this.nextVersionNumber = 0;
        }

        public void setHeadline(String headline) {
            this.headline = Objects.requireNonNull(headline, "Headline cannot be null");
        }

        public void setBody(String body) {
            this.body = Objects.requireNonNull(body, "Body cannot be null");
        }

        public void setContact(String contact) {
            this.contact = Objects.requireNonNull(contact, "Contact cannot be null");
        }

        public void setCustom(Map<String, String> custom) {
            this.custom.putAll(Objects.requireNonNull(custom, "Custom fields cannot be null"));
        }

        public void setState(State state) {
            this.state = Objects.requireNonNull(state, "State cannot be null");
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
            return Collections.unmodifiableList(versions);
        }

        public void snapshot() {
            Version version = new Version(
                    ++nextVersionNumber,
                    this.headline,
                    this.body,
                    this.contact,
                    new HashMap<>(this.custom)
            );
            versions.add(version);
        }

        public boolean hasAllTags(Set<String> tags) {
            return this.tags.containsAll(tags);
        }

        public boolean hasAnyTag(Set<String> tags) {
            for (String tag : tags) {
                if (this.tags.contains(tag)) {
                    return true;
                }
            }
            return false;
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
            this.headline = Objects.requireNonNull(headline, "Headline cannot be null");
            this.body = Objects.requireNonNull(body, "Body cannot be null");
            this.contact = Objects.requireNonNull(contact, "Contact cannot be null");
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

    private static class Validator {
        public static void validateFields(String headline, String body, String contact) {
            Objects.requireNonNull(headline, "Headline cannot be null");
            if (headline.isBlank()) {
                throw new IllegalArgumentException("Headline cannot be blank");
            }
            Objects.requireNonNull(body, "Body cannot be null");
            if (body.isBlank()) {
                throw new IllegalArgumentException("Body cannot be blank");
            }
            Objects.requireNonNull(contact, "Contact cannot be null");
            if (contact.isBlank()) {
                throw new IllegalArgumentException("Contact cannot be blank");
            }
        }

        public static void validateUpdatedFields(Release release, String fieldKey, String newValue) {
            switch (fieldKey) {
                case "headline":
                case "body":
                case "contact":
                    Objects.requireNonNull(newValue, fieldKey + " cannot be null");
                    if (newValue.isBlank()) {
                        throw new IllegalArgumentException(fieldKey + " cannot be blank");
                    }
                    break;
                default:
                    Objects.requireNonNull(newValue, "Custom field value cannot be null");
                    break;
            }
        }
    }

    private static class PlaceholderEngine {
        public static String render(String templateText, Release release) {
            String result = templateText;
            result = result.replace("${headline}", release.getHeadline());
            result = result.replace("${body}", release.getBody());
            result = result.replace("${contact}", release.getContact());
            release.getCustom().forEach((key, value) -> {
                result = result.replace("${" + key + "}", value);
            });
            return result;
        }
    }

    private enum State {
        DRAFT(false, false),
        REVIEW(true, false),
        PUBLISHED(false, true);

        private final boolean editable;
        private final boolean finalState;

        State(boolean editable, boolean finalState) {
            this.editable = editable;
            this.finalState = finalState;
        }

        public boolean isEditable() {
            return editable;
        }

        public boolean canTransitionTo(State newState) {
            switch (this) {
                case DRAFT:
                    return newState == REVIEW || newState == DRAFT;
                case REVIEW:
                    return newState == DRAFT || newState == PUBLISHED || newState == REVIEW;
                case PUBLISHED:
                    return false;
                default:
                    throw new UnsupportedOperationException();
            }
        }
    }
}