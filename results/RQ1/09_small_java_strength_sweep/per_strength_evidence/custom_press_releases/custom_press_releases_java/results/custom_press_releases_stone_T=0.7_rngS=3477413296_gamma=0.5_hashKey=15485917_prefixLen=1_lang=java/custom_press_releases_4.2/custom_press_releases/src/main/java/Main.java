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
                    ++nextVersionNumber,
                    new String(headline),
                    new String(body),
                    new String(contact),
                    new HashMap<>(custom));
            versions.add(version);
        }

        boolean hasAllTags(Set<String> searchTags) {
            return tags.containsAll(searchTags);
        }

        boolean hasAnyTag(Set<String> searchTags) {
            return !CollectionUtils.intersection(searchTags, tags).isEmpty();
        }
    }

    static class Version {
        private final int number;
        private final String headline;
        private final String body;
        private final String contact;
        private final Map<String, String> customCopy;

        Version(int number, String headline, String body, String contact, Map<String, String> customMap) {
            this.number = number;
            this.headline = Objects.requireNonNull(headline);
            this.body = Objects.requireNonNull(body);
            this.contact = Objects.requireNonNull(contact);
            this.customCopy = new HashMap<>(customMap);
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
        private static final int MIN_FIELD_LENGTH = 3;
        private static final int MAX_FIELD_LENGTH = 150;

        static void validateFields(String headline, String body, String contact) {
            validateSingleField(headline, "headline");
            validateSingleField(body, "body");
            validateSingleField(contact, "contact");
        }

        static void validateUpdatedFields(Release release, String fieldKey, String newValue) {
            switch (fieldKey) {
                case "headline":
                case "body":
                case "contact":
                    if (!release.getState().isEditable()) {
                        throw new IllegalArgumentException("Field " + fieldKey + " is not editable.");
                    }
                    if (newValue == null || !newValue.trim().isEmpty() && !newValue.trim().matches(".*\\w.*")) {
                        throw new IllegalArgumentException("Field " + fieldKey + " is required and must not contain just whitespace.");
                    }
                    validateSingleField(newValue, fieldKey);
                    break;
                default:
                    if (newValue == null) {
                        throw new IllegalArgumentException("Field " + fieldKey + " is required and must not contain just whitespace.");
                    }
                    break;
            }
        }

        private static void validateSingleField(String field, String fieldName) {
            if (field == null || !field.trim().matches(".*\\w.*")) {
                throw new IllegalArgumentException("Field " + fieldName + " is required and must not contain just whitespace.");
            }
            if (field.length() < MIN_FIELD_LENGTH || field.length() > MAX_FIELD_LENGTH) {
                throw new IllegalArgumentException("Field " + fieldName + " length must be between " + MIN_FIELD_LENGTH + " and " + MAX_FIELD_LENGTH + " characters.");
            }
        }
    }

    static class PlaceholderEngine {
        static String render(String templateText, Release release) {
            String result = templateText;
            result = result.replace("${HEADLINE}", release.getHeadline());
            result = result.replace("${BODY}", release.getBody());
            result = result.replace("${CONTACT}", release.getContact());

            release.getCustom().forEach((key, value) -> {
                result = result.replace("${" + key + "}", value);
            });

            return result;
        }
    }

    enum State {
        DRAFT(false, true, Arrays.asList(REVIEW)),
        REVIEW(true, true, Arrays.asList(DRAFT, PUBLISHED)),
        PUBLISHED(false, false, List.of());

        private final boolean editable;
        private final boolean transitionable;
        private final List<State> validTransitions;

        State(boolean editable, boolean transitionable, List<State> validTransitions) {
            this.editable = editable;
            this.transitionable = transitionable;
            this.validTransitions = validTransitions;
        }

        boolean isEditable() {
            return editable;
        }

        boolean canTransitionTo(State newState) {
            return transitionable && validTransitions.contains(newState);
        }
    }

    static class CollectionUtils {
        static <E> Set<E> intersection(Set<? extends E> set1, Set<? extends E> set2) {
            if (set1.isEmpty() || set2.isEmpty()) {
                return Collections.emptySet();
            }

            Set<E> intersectionSet = new HashSet<>(set1);
            intersectionSet.retainAll(set2);
            return Collections.unmodifiableSet(intersectionSet);
        }
    }
}