import java.util.*;
import java.util.stream.Collectors;

enum State {
    DRAFT,
    REVIEW,
    PUBLISHED
}

class Main {
    private static final Store store = new Store();

    public static void main(String[] args) {
        store.reset();
    }

    public static void resetInMemoryStore() {
        store.reset();
    }

    public static String apiCreateTemplate(String name, String templateText) {
        return store.createTemplate(new Template(store.nextTemplateId(), name, templateText));
    }

    public static String apiCreateRelease(String headline, String body, String contact,
                                         Map<String, String> customFields, String templateId, Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        Release release = new Release(store.nextReleaseId(), templateId, headline, body, contact, customFields, tags);
        store.createRelease(release);
        return release.getId();
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = store.getRelease(releaseId);
        Template template = store.getTemplate(release.getTemplateId());
        return PlaceholderEngine.render(template.getText(), release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = store.getRelease(releaseId);
        switch (release.getState()) {
            case DRAFT:
            case REVIEW:
                release.updateField(fieldKey, newValue);
                break;
            case PUBLISHED:
                throw new IllegalStateException("Cannot update fields of a published release");
            default:
                throw new IllegalStateException("Unknown state");
        }
    }

    public static void apiSubmit(String releaseId) {
        transitionState(releaseId, State.DRAFT, State.REVIEW);
    }

    public static void apiPublish(String releaseId) {
        transitionState(releaseId, State.REVIEW, State.PUBLISHED);
    }

    private static void transitionState(String releaseId, State fromState, State toState) {
        Release release = store.getRelease(releaseId);
        if (release.getState() != fromState) {
            throw new IllegalStateException("Invalid state transition");
        }
        release.setState(toState);
    }

    public static String apiGetState(String releaseId) {
        return store.getRelease(releaseId).getState().toString();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        return store.getRelease(releaseId).getVersions().stream()
                   .map(Version::getNumber)
                   .collect(Collectors.toList());
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return store.searchReleases(tags, matchAll);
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

        public String createTemplate(Template template) {
            templates.put(template.getId(), template);
            return template.getId();
        }

        public void createRelease(Release release) {
            releases.put(release.getId(), release);
            release.snapshot();
        }

        public Template getTemplate(String templateId) {
            return templates.get(templateId);
        }

        public Release getRelease(String releaseId) {
            return releases.get(releaseId);
        }

        public List<String> searchReleases(Set<String> tags, boolean matchAll) {
            if (matchAll) {
                return releases.values().stream()
                               .filter(r -> r.getTags().containsAll(tags))
                               .map(Release::getId)
                               .collect(Collectors.toList());
            } else {
                return releases.values().stream()
                               .filter(r -> !Collections.disjoint(r.getTags(), tags))
                               .map(Release::getId)
                               .collect(Collectors.toList());
            }
        }
    }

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

    private static class Release {
        private final String id;
        private final String templateId;
        private final Set<String> tags;
        private State state;
        private final List<Version> versions;
        private final Map<String, String> custom;
        private int nextVersionNumber;

        public Release(String id, String templateId, String headline, String body, String contact,
                     Map<String, String> custom, Set<String> tags) {
            this.id = id;
            this.templateId = templateId;
            this.tags = new HashSet<>(tags);
            this.state = State.DRAFT;
            this.versions = new ArrayList<>();
            this.custom = new HashMap<>(custom);
            this.custom.put("headline", headline);
            this.custom.put("body", body);
            this.custom.put("contact", contact);
            this.nextVersionNumber = 0;
            snapshot();
        }

        public String getId() {
            return id;
        }

        public String getTemplateId() {
            return templateId;
        }

        public Set<String> getTags() {
            return Collections.unmodifiableSet(tags);
        }

        public State getState() {
            return state;
        }

        public void setState(State state) {
            this.state = state;
        }

        public List<Version> getVersions() {
            return Collections.unmodifiableList(versions);
        }

        public String getHeadline() {
            return custom.get("headline");
        }

        public String getBody() {
            return custom.get("body");
        }

        public String getContact() {
            return custom.get("contact");
        }

        public void updateField(String fieldKey, String newValue) {
            custom.put(fieldKey, newValue);
            snapshot();
        }

        public void snapshot() {
            Map<String, String> customCopy = new HashMap<>(custom);
            versions.add(new Version(++nextVersionNumber, customCopy));
        }
    }

    private static class Version {
        private final int number;
        private final Map<String, String> customCopy;

        public Version(int number, Map<String, String> customCopy) {
            this.number = number;
            this.customCopy = new HashMap<>(customCopy);
        }

        public int getNumber() {
            return number;
        }

        public String getHeadline() {
            return customCopy.get("headline");
        }

        public String getBody() {
            return customCopy.get("body");
        }

        public String getContact() {
            return customCopy.get("contact");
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
            String result = templateText;
            for (Map.Entry<String, String> entry : release.custom.entrySet()) {
                String placeholder = String.format("${%s}", entry.getKey());
                result = result.replace(placeholder, entry.getValue());
            }
            return result;
        }
    }
}