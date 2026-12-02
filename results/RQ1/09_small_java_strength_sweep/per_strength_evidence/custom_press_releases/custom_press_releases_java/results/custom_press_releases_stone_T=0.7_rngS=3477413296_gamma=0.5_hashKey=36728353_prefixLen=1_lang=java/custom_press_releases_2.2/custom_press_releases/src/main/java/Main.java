import java.util.*;
import java.util.stream.Collectors;

class Main {
    private static final Store STORE = new Store();
    private static final Validator VALIDATOR = new Validator();
    private static final PlaceholderEngine PLACEHOLDER_ENGINE = new PlaceholderEngine();

    public static void main(String[] args) {
        resetInMemoryStore();
    }

    public static void resetInMemoryStore() {
        STORE.reset();
    }

    public static String apiCreateTemplate(String name, String templateText) {
        String templateId = STORE.nextTemplateId();
        STORE.templates.put(templateId, new Template(templateId, name, templateText));
        return templateId;
    }

    public static String apiCreateRelease(String headline, String body, String contact,
                                         Map<String, String> customFields, String templateId, Set<String> tags) {
        VALIDATOR.validateFields(headline, body, contact);
        String releaseId = STORE.nextReleaseId();
        Template template = STORE.templates.get(templateId);
        if (template == null) {
            throw new IllegalArgumentException("Template with id " + templateId + " not found");
        }
        Release release = new Release(releaseId, templateId, headline, body, contact, customFields, tags, State.DRAFT);
        STORE.releases.put(releaseId, release);
        release.snapshot();
        return releaseId;
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = STORE.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release with id " + releaseId + " not found");
        }
        Template template = STORE.templates.get(release.templateId);
        if (template == null) {
            throw new IllegalStateException("Template with id " + release.templateId + " not found for release " + releaseId);
        }
        return PLACEHOLDER_ENGINE.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = STORE.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release with id " + releaseId + " not found");
        }
        if (!canUpdate(release.state)) {
            throw new IllegalStateException("Cannot update fields in " + release.state + " state");
        }
        switch (fieldKey) {
            case "headline":
                VALIDATOR.validateHeadline(newValue);
                release.headline = newValue;
                break;
            case "body":
                VALIDATOR.validateBody(newValue);
                release.body = newValue;
                break;
            case "contact":
                VALIDATOR.validateContact(newValue);
                release.contact = newValue;
                break;
            default:
                release.custom.put(fieldKey, newValue);
                break;
        }
        release.snapshot();
    }

    public static void apiSubmit(String releaseId) {
        transitionState(releaseId, State.REVIEW);
    }

    public static void apiPublish(String releaseId) {
        transitionState(releaseId, State.PUBLISHED);
    }

    public static String apiGetState(String releaseId) {
        Release release = STORE.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release with id " + releaseId + " not found");
        }
        return release.state.name();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        Release release = STORE.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release with id " + releaseId + " not found");
        }
        return release.versions.stream()
                               .map(version -> version.number)
                               .sorted()
                               .collect(Collectors.toList());
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return STORE.releases.values().stream()
                            .filter(release -> matchTags(tags, release.tags, matchAll))
                            .map(release -> release.id)
                            .sorted()
                            .collect(Collectors.toList());
    }

    private static boolean canUpdate(State state) {
        return state == State.DRAFT || state == State.REVIEW;
    }

    private static void transitionState(String releaseId, State targetState) {
        Release release = STORE.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release with id " + releaseId + " not found");
        }
        switch (release.state) {
            case DRAFT:
                if (targetState != State.REVIEW) {
                    throw new IllegalStateException("Cannot transition from DRAFT to " + targetState);
                }
                break;
            case REVIEW:
                if (targetState != State.PUBLISHED) {
                    throw new IllegalStateException("Cannot transition from REVIEW to " + targetState);
                }
                break;
            case PUBLISHED:
                throw new IllegalStateException("Cannot transition from PUBLISHED");
            default:
                throw new IllegalStateException("Unknown state: " + release.state);
        }
        release.state = targetState;
    }

    private static boolean matchTags(Set<String> searchTags, Set<String> releaseTags, boolean matchAll) {
        if (matchAll) {
            return searchTags.stream().allMatch(releaseTags::contains);
        } else {
            return !Collections.disjoint(searchTags, releaseTags);
        }
    }

    private static class Store {
        Map<String, Template> templates = new HashMap<>();
        Map<String, Release> releases = new HashMap<>();
        int templateSeq = 0;
        int releaseSeq = 0;

        void reset() {
            templates.clear();
            releases.clear();
            templateSeq = 0;
            releaseSeq = 0;
        }

        String nextTemplateId() {
            return "template-" + (templateSeq++);
        }

        String nextReleaseId() {
            return "release-" + (releaseSeq++);
        }
    }

    private static class Template {
        final String id;
        final String name;
        final String text;

        Template(String id, String name, String text) {
            this.id = id;
            this.name = name;
            this.text = text;
        }
    }

    private static class Release {
        final String id;
        final String templateId;
        String headline;
        String body;
        String contact;
        final Map<String, String> custom;
        final Set<String> tags;
        State state;
        final List<Version> versions;
        int nextVersionNumber = 1;

        Release(String id, String templateId, String headline, String body, String contact,
                Map<String, String> custom, Set<String> tags, State state) {
            this.id = id;
            this.templateId = templateId;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = custom;
            this.tags = tags;
            this.state = state;
            this.versions = new ArrayList<>();
        }

        void snapshot() {
            Map<String, String> customCopy = new HashMap<>(custom);
            versions.add(new Version(nextVersionNumber++, headline, body, contact, customCopy));
        }
    }

    private static class Version {
        final int number;
        final String headline;
        final String body;
        final String contact;
        final Map<String, String> customCopy;

        Version(int number, String headline, String body, String contact, Map<String, String> customCopy) {
            this.number = number;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customCopy = customCopy;
        }
    }

    private static class Validator {
        static void validateFields(String headline, String body, String contact) {
            validateHeadline(headline);
            validateBody(body);
            validateContact(contact);
        }

        static void validateHeadline(String headline) {
            if (headline == null || headline.trim().isEmpty()) {
                throw new IllegalArgumentException("Headline cannot be null or empty");
            }
        }

        static void validateBody(String body) {
            if (body == null || body.trim().isEmpty()) {
                throw new IllegalArgumentException("Body cannot be null or empty");
            }
        }

        static void validateContact(String contact) {
            if (contact == null || contact.trim().isEmpty()) {
                throw new IllegalArgumentException("Contact cannot be null or empty");
            }
        }
    }

    private static class PlaceholderEngine {
        static String render(String templateText, Release release) {
            String result = templateText;
            for (Map.Entry<String, String> entry : release.custom.entrySet()) {
                String key = "${" + entry.getKey() + "}";
                result = result.replace(key, entry.getValue());
            }
            return result;
        }
    }

    private enum State {
        DRAFT, REVIEW, PUBLISHED
    }
}