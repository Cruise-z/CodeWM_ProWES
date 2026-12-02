import java.util.*;
import java.util.stream.Collectors;

enum State {
    DRAFT,
    REVIEW,
    PUBLISHED
}

class Main {
    private static final Store store = new Store();
    private static final Validator validator = new Validator();
    private static final PlaceholderEngine placeholderEngine = new PlaceholderEngine();

    public static void main(String[] args) {
        store.reset();
    }

    public static void resetInMemoryStore() {
        store.reset();
    }

    public static String apiCreateTemplate(String name, String templateText) {
        String templateId = store.nextTemplateId();
        store.templates.put(templateId, new Template(templateId, name, templateText));
        return templateId;
    }

    public static String apiCreateRelease(String headline, String body, String contact,
                                         Map<String, String> custom, String templateId, Set<String> tags) {
        validator.validateFields(headline, body, contact);
        String releaseId = store.nextReleaseId();
        Template template = store.templates.get(templateId);
        if (template == null) {
            throw new IllegalArgumentException("Template with id " + templateId + " not found");
        }
        Release release = new Release(releaseId, templateId, headline, body, contact, custom, tags);
        store.releases.put(releaseId, release);
        return releaseId;
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release with id " + releaseId + " not found");
        }
        Template template = store.templates.get(release.templateId);
        if (template == null) {
            throw new IllegalStateException("Template with id " + release.templateId + " not found for release " + releaseId);
        }
        return placeholderEngine.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = store.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release with id " + releaseId + " not found");
        }
        if (!canUpdate(release)) {
            throw new IllegalStateException("Cannot update fields in published release");
        }
        switch (fieldKey) {
            case "headline":
                validator.validateFields(newValue, release.body, release.contact);
                release.headline = newValue;
                break;
            case "body":
                validator.validateFields(release.headline, newValue, release.contact);
                release.body = newValue;
                break;
            case "contact":
                validator.validateFields(release.headline, release.body, newValue);
                release.contact = newValue;
                break;
            default:
                release.custom.put(fieldKey, newValue);
                break;
        }
        release.snapshot();
    }

    private static boolean canUpdate(Release release) {
        return release.state != State.PUBLISHED;
    }

    public static void apiSubmit(String releaseId) {
        transitionState(releaseId, State.REVIEW);
    }

    public static void apiPublish(String releaseId) {
        transitionState(releaseId, State.PUBLISHED);
    }

    private static void transitionState(String releaseId, State targetState) {
        Release release = store.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release with id " + releaseId + " not found");
        }
        if (!isValidTransition(release.state, targetState)) {
            throw new IllegalStateException("Invalid state transition from " + release.state + " to " + targetState);
        }
        release.state = targetState;
    }

    private static boolean isValidTransition(State currentState, State targetState) {
        switch (currentState) {
            case DRAFT:
                return targetState == State.REVIEW;
            case REVIEW:
                return targetState == State.PUBLISHED;
            default:
                return false;
        }
    }

    public static String apiGetState(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release with id " + releaseId + " not found");
        }
        return release.state.name();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release with id " + releaseId + " not found");
        }
        return release.versions.stream()
                               .map(version -> version.number)
                               .sorted()
                               .collect(Collectors.toList());
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return store.releases.values().stream()
                            .filter(release -> matchTags(release.tags, tags, matchAll))
                            .map(release -> release.id)
                            .sorted()
                            .collect(Collectors.toList());
    }

    private static boolean matchTags(Set<String> releaseTags, Set<String> searchTags, boolean matchAll) {
        if (matchAll) {
            return searchTags.stream().allMatch(releaseTags::contains);
        } else {
            return !Collections.disjoint(releaseTags, searchTags);
        }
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
            return String.valueOf(++templateSeq);
        }

        public String nextReleaseId() {
            return String.valueOf(++releaseSeq);
        }
    }

    private static class Template {
        public final String id;
        public final String name;
        public final String text;

        public Template(String id, String name, String text) {
            this.id = id;
            this.name = name;
            this.text = text;
        }
    }

    private static class Release {
        public final String id;
        public final String templateId;
        public String headline;
        public String body;
        public String contact;
        public final Map<String, String> custom;
        public final Set<String> tags;
        public State state;
        public final List<Version> versions;
        public int nextVersionNumber;

        public Release(String id, String templateId, String headline, String body, String contact,
                     Map<String, String> custom, Set<String> tags) {
            this.id = id;
            this.templateId = templateId;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = new HashMap<>(custom);
            this.tags = new HashSet<>(tags);
            this.state = State.DRAFT;
            this.versions = new ArrayList<>();
            this.nextVersionNumber = 0;
            snapshot();
        }

        public void snapshot() {
            Map<String, String> customCopy = new HashMap<>(custom);
            this.versions.add(new Version(++nextVersionNumber, headline, body, contact, customCopy));
        }
    }

    private static class Version {
        public final int number;
        public final String headline;
        public final String body;
        public final String contact;
        public final Map<String, String> customCopy;

        public Version(int number, String headline, String body, String contact, Map<String, String> customCopy) {
            this.number = number;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customCopy = new HashMap<>(customCopy);
        }
    }

    private static class Validator {
        public static void validateFields(String headline, String body, String contact) {
            if (headline == null || headline.trim().isEmpty()) {
                throw new IllegalArgumentException("Headline cannot be empty");
            }
            if (body == null || body.trim().isEmpty()) {
                throw new IllegalArgumentException("Body cannot be empty");
            }
            if (contact == null || contact.trim().isEmpty()) {
                throw new IllegalArgumentException("Contact cannot be empty");
            }
        }
    }

    private static class PlaceholderEngine {
        public static String render(String templateText, Release release) {
            String result = templateText.replace("{headline}", release.headline)
                                        .replace("{body}", release.body)
                                        .replace("{contact}", release.contact);
            for (Map.Entry<String, String> entry : release.custom.entrySet()) {
                result = result.replace("{" + entry.getKey() + "}", entry.getValue());
            }
            return result;
        }
    }
}