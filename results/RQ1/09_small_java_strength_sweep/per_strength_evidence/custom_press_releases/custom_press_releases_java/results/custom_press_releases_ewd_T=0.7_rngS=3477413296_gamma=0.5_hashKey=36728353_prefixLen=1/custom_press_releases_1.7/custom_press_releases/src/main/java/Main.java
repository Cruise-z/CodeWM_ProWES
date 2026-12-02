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
        return store.createTemplate(name, templateText);
    }

    public static String apiCreateRelease(String headline, String body, String contact, Map<String, String> custom, String templateId, Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        return store.createRelease(headline, body, contact, custom, templateId, tags);
    }

    public static String apiRenderPlainText(String releaseId) {
        return PlaceholderEngine.render(store.getRelease(releaseId).getTemplate().getText(), store.getRelease(releaseId));
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        store.updateField(releaseId, fieldKey, newValue);
    }

    public static void apiSubmit(String releaseId) {
        store.transitionState(releaseId, State.REVIEW);
    }

    public static void apiPublish(String releaseId) {
        store.transitionState(releaseId, State.PUBLISHED);
    }

    public static String apiGetState(String releaseId) {
        return store.getState(releaseId).toString();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        return store.getVersionNumbers(releaseId);
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return store.searchReleasesByTags(tags, matchAll);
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

        public String createTemplate(String name, String text) {
            String id = nextTemplateId();
            templates.put(id, new Template(id, name, text));
            return id;
        }

        public String createRelease(String headline, String body, String contact, Map<String, String> custom, String templateId, Set<String> tags) {
            String id = nextReleaseId();
            Release release = new Release(id, templateId, headline, body, contact, custom, tags);
            releases.put(id, release);
            release.snapshot();
            return id;
        }

        public Release getRelease(String releaseId) {
            return releases.get(releaseId);
        }

        public Template getTemplate(String templateId) {
            return templates.get(templateId);
        }

        public String nextTemplateId() {
            templateSeq++;
            return "template-" + templateSeq;
        }

        public String nextReleaseId() {
            releaseSeq++;
            return "release-" + releaseSeq;
        }

        public void updateField(String releaseId, String fieldKey, String newValue) {
            Release release = releases.get(releaseId);
            Validator.validateIfFieldUpdated(fieldKey, newValue, release);
            release.setField(fieldKey, newValue);
            release.snapshot();
        }

        public void transitionState(String releaseId, State targetState) {
            Release release = releases.get(releaseId);
            release.transitionTo(targetState);
        }

        public State getState(String releaseId) {
            return releases.get(releaseId).getState();
        }

        public List<Integer> getVersionNumbers(String releaseId) {
            return releases.get(releaseId).getVersions().stream()
                    .map(Version::getNumber)
                    .collect(Collectors.toList());
        }

        public List<String> searchReleasesByTags(Set<String> tags, boolean matchAll) {
            return releases.values().stream()
                    .filter(release -> matchAll ? release.getTags().containsAll(tags) : !Collections.disjoint(release.getTags(), tags))
                    .map(Release::getId)
                    .collect(Collectors.toList());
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
        private String headline;
        private String body;
        private String contact;
        private final Map<String, String> custom;
        private final Set<String> tags;
        private State state;
        private final List<Version> versions;
        private int nextVersionNumber;

        public Release(String id, String templateId, String headline, String body, String contact, Map<String, String> custom, Set<String> tags) {
            this.id = id;
            this.templateId = templateId;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = new HashMap<>(custom);
            this.tags = new HashSet<>(tags);
            this.state = State.DRAFT;
            this.versions = new ArrayList<>();
            this.nextVersionNumber = 1;
        }

        public Template getTemplate() {
            return store.getTemplate(templateId);
        }

        public String getId() {
            return id;
        }

        public State getState() {
            return state;
        }

        public List<Version> getVersions() {
            return versions;
        }

        public Set<String> getTags() {
            return tags;
        }

        public void setHeadline(String headline) {
            this.headline = headline;
        }

        public void setBody(String body) {
            this.body = body;
        }

        public void setContact(String contact) {
            this.contact = contact;
        }

        public void setField(String fieldKey, String newValue) {
            switch (fieldKey) {
                case "headline":
                    this.headline = newValue;
                    break;
                case "body":
                    this.body = newValue;
                    break;
                case "contact":
                    this.contact = newValue;
                    break;
                default:
                    custom.put(fieldKey, newValue);
            }
        }

        public void snapshot() {
            versions.add(new Version(nextVersionNumber++, headline, body, contact, custom));
        }

        public void transitionTo(State targetState) {
            if (!canTransitionTo(targetState)) {
                throw new IllegalStateException("Invalid state transition");
            }
            this.state = targetState;
        }

        private boolean canTransitionTo(State targetState) {
            if (state == State.PUBLISHED) {
                return false;
            }
            if (state == State.DRAFT && targetState == State.REVIEW) {
                return true;
            }
            if (state == State.REVIEW && targetState == State.PUBLISHED) {
                return true;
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

        public Version(int number, String headline, String body, String contact, Map<String, String> custom) {
            this.number = number;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customCopy = new HashMap<>(custom);
        }

        public int getNumber() {
            return number;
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

        public static void validateIfFieldUpdated(String fieldKey, String newValue, Release release) {
            if (!canUpdate(release.getState())) {
                throw new IllegalStateException("Cannot update fields in PUBLISHED state");
            }
            switch (fieldKey) {
                case "headline":
                    validateFields(newValue, release.getBody(), release.getContact());
                    break;
                case "body":
                    validateFields(release.getHeadline(), newValue, release.getContact());
                    break;
                case "contact":
                    validateFields(release.getHeadline(), release.getBody(), newValue);
                    break;
            }
        }

        private static boolean canUpdate(State state) {
            return state == State.DRAFT || state == State.REVIEW;
        }
    }

    private static class PlaceholderEngine {
        public static String render(String templateText, Release release) {
            Map<String, String> placeholders = new HashMap<>(release.getCustom());
            placeholders.put("headline", release.getHeadline());
            placeholders.put("body", release.getBody());
            placeholders.put("contact", release.getContact());

            for (Map.Entry<String, String> entry : placeholders.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                String placeholder = "${" + key + "}";
                templateText = templateText.replace(placeholder, value);
            }

            return templateText;
        }
    }
}