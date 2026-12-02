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
                .sorted()
                .collect(Collectors.toList());
    }

    static class Store {
        private final Map<String, Template> templates;
        private final Map<String, Release> releases;
        private int templateSeq;
        private int releaseSeq;

        Store() {
            this.templates = new HashMap<>();
            this.releases = new HashMap<>();
            this.templateSeq = 0;
            this.releaseSeq = 0;
        }

        void reset() {
            templates.clear();
            releases.clear();
            templateSeq = 0;
            releaseSeq = 0;
        }

        String nextTemplateId() {
            return "tpl-" + templateSeq++;
        }

        String nextReleaseId() {
            return "rel-" + releaseSeq++;
        }

        String registerTemplate(Template template) {
            templates.put(template.getId(), template);
            return template.getId();
        }

        void registerRelease(Release release) {
            releases.put(release.getId(), release);
        }

        Template getTemplate(String templateId) {
            return templates.get(templateId);
        }

        Release getRelease(String releaseId) {
            return releases.get(releaseId);
        }

        Map<String, Release> getReleases() {
            return Collections.unmodifiableMap(releases);
        }
    }

    static class Template {
        private final String id;
        private final String name;
        private final String text;

        Template(String id, String name, String text) {
            this.id = Objects.requireNonNull(id);
            this.name = Objects.requireNonNull(name);
            this.text = Objects.requireNonNull(text);
        }

        String getId() {
            return id;
        }

        String getName() {
            return name;
        }

        String getText() {
            return text;
        }
    }

    static class Release {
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

        Release(
                String id, String templateId, String headline, String body, String contact,
                Map<String, String> customFields, Set<String> tags) {
            this.id = Objects.requireNonNull(id);
            this.templateId = Objects.requireNonNull(templateId);
            this.headline = Objects.requireNonNull(headline);
            this.body = Objects.requireNonNull(body);
            this.contact = Objects.requireNonNull(contact);
            this.custom = new HashMap<>(customFields);
            this.tags = new HashSet<>(tags);
            this.state = State.DRAFT;
            this.versions = new ArrayList<>();
            this.nextVersionNumber = 0;
        }

        String getId() {
            return id;
        }

        String getTemplateId() {
            return templateId;
        }

        String getHeadline() {
            return headline;
        }

        void setHeadline(String headline) {
            this.headline = Objects.requireNonNull(headline);
        }

        String getBody() {
            return body;
        }

        void setBody(String body) {
            this.body = Objects.requireNonNull(body);
        }

        String getContact() {
            return contact;
        }

        void setContact(String contact) {
            this.contact = Objects.requireNonNull(contact);
        }

        Map<String, String> getCustom() {
            return Collections.unmodifiableMap(custom);
        }

        void setCustom(Map<String, String> custom) {
            this.custom.clear();
            this.custom.putAll(Objects.requireNonNull(custom));
        }

        Set<String> getTags() {
            return Collections.unmodifiableSet(tags);
        }

        State getState() {
            return state;
        }

        void setState(State state) {
            this.state = Objects.requireNonNull(state);
        }

        List<Version> getVersions() {
            return Collections.unmodifiableList(versions);
        }

        void snapshot() {
            Version version = new Version(
                    ++nextVersionNumber, headline, body, contact, new HashMap<>(custom));
            versions.add(version);
        }

        boolean hasAllTags(Set<String> targetTags) {
            return tags.containsAll(targetTags);
        }

        boolean hasAnyTag(Set<String> targetTags) {
            return !Collections.disjoint(tags, targetTags);
        }
    }

    static class Version {
        private final int number;
        private final String headline;
        private final String body;
        private final String contact;
        private final Map<String, String> customCopy;

        Version(int number, String headline, String body, String contact, Map<String, String> custom) {
            this.number = number;
            this.headline = Objects.requireNonNull(headline);
            this.body = Objects.requireNonNull(body);
            this.contact = Objects.requireNonNull(contact);
            this.customCopy = new HashMap<>(custom);
        }

        int getNumber() {
            return number;
        }

        String getHeadline() {
            return headline;
        }

        String getBody() {
            return body;
        }

        String getContact() {
            return contact;
        }

        Map<String, String> getCustom() {
            return Collections.unmodifiableMap(customCopy);
        }
    }

    static class Validator {
        static void validateFields(String headline, String body, String contact) {
            Objects.requireNonNull(headline, "'headline' must not be null");
            if (headline.isBlank()) {
                throw new IllegalArgumentException("headline must not be blank");
            }
            Objects.requireNonNull(body, "'body' must not be null");
            if (body.isBlank()) {
                throw new IllegalArgumentException("body must not be blank");
            }
            Objects.requireNonNull(contact, "'contact' must not be null");
            if (contact.isBlank()) {
                throw new IllegalArgumentException("contact must not be blank");
            }
        }

        static void validateUpdatedFields(Release release, String fieldKey, String newValue) {
            if ("headline".equals(fieldKey) && (newValue == null || newValue.isBlank())) {
                throw new IllegalArgumentException("headline must not be null or blank");
            }
            if ("body".equals(fieldKey) && (newValue == null || newValue.isBlank())) {
                throw new IllegalArgumentException("body must not be null or blank");
            }
            if ("contact".equals(fieldKey) && (newValue == null || newValue.isBlank())) {
                throw new IllegalArgumentException("contact must not be null or blank");
            }
        }
    }

    static class PlaceholderEngine {
        static String render(String templateText, Release release) {
            StringBuilder renderedText = new StringBuilder(templateText);
            Map<String, String> fields = new HashMap<>();

            // Copy all fields into a single map for easier replacement
            fields.put("headline", release.getHeadline());
            fields.put("body", release.getBody());
            fields.put("contact", release.getContact());
            fields.putAll(release.getCustom());

            // Replace placeholders
            for (Map.Entry<String, String> fieldEntry : fields.entrySet()) {
                String placeholder = "{" + fieldEntry.getKey() + "}";
                String value = Objects.toString(fieldEntry.getValue(), placeholder);

                int index;
                while ((index = renderedText.indexOf(placeholder)) != -1) {
                    renderedText.replace(index, index + placeholder.length(), value);
                }
            }

            return renderedText.toString();
        }
    }

    enum State {
        DRAFT(false),
        REVIEW(false),
        PUBLISHED(true);

        private final boolean editable;

        State(boolean editable) {
            this.editable = editable;
        }

        boolean isEditable() {
            return editable;
        }

        boolean canTransitionTo(State newState) {
            switch (this) {
                case DRAFT:
                    return newState == REVIEW;
                case REVIEW:
                    return newState == PUBLISHED;
                case PUBLISHED:
                    return false;
                default:
                    return false;
            }
        }
    }
}