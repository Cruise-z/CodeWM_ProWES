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
        return store.createTemplate(name, templateText);
    }

    public static String apiCreateRelease(
            String headline,
            String body,
            String contact,
            Map<String, String> custom,
            String templateId,
            Set<String> tags) {
        return store.createRelease(headline, body, contact, custom, templateId, tags);
    }

    public static String apiRenderPlainText(String releaseId) {
        return PlaceholderEngine.render(store.getTemplateIdForRelease(releaseId), store.getRelease(releaseId));
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        store.updateReleaseField(releaseId, fieldKey, newValue);
    }

    public static void apiSubmit(String releaseId) {
        store.changeState(releaseId, State.REVIEW);
    }

    public static void apiPublish(String releaseId) {
        store.changeState(releaseId, State.PUBLISHED);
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
        private final Map<String, Template> templates;
        private final Map<String, Release> releases;
        private int templateSeq;
        private int releaseSeq;

        public Store() {
            this.templates = new HashMap<>();
            this.releases = new HashMap<>();
            this.templateSeq = 0;
            this.releaseSeq = 0;
        }

        public void reset() {
            templates.clear();
            releases.clear();
            templateSeq = 0;
            releaseSeq = 0;
        }

        public String nextTemplateId() {
            return "TP" + (++templateSeq);
        }

        public String nextReleaseId() {
            return "RL" + (++releaseSeq);
        }

        public String createTemplate(String name, String templateText) {
            String templateId = nextTemplateId();
            templates.put(templateId, new Template(templateId, name, templateText));
            return templateId;
        }

        public String createRelease(
                String headline,
                String body,
                String contact,
                Map<String, String> custom,
                String templateId,
                Set<String> tags) {
            Validator.validateFields(headline, body, contact);
            String releaseId = nextReleaseId();
            Release release = new Release(releaseId, templateId, headline, body, contact, custom, tags);
            releases.put(releaseId, release);
            release.snapshot();
            return releaseId;
        }

        public void updateReleaseField(String releaseId, String fieldKey, String newValue) {
            if (!releases.containsKey(releaseId)) {
                throw new IllegalArgumentException("Release ID does not exist: " + releaseId);
            }
            Release release = releases.get(releaseId);
            if (release.getState() == State.PUBLISHED) {
                throw new IllegalStateException("Cannot update fields for a PUBLISHED release");
            }
            switch (fieldKey) {
                case "headline":
                    Validator.validateHeadline(newValue);
                    release.setHeadline(newValue);
                    break;
                case "body":
                    Validator.validateBody(newValue);
                    release.setBody(newValue);
                    break;
                case "contact":
                    Validator.validateContact(newValue);
                    release.setContact(newValue);
                    break;
                default:
                    release.custom.put(fieldKey, newValue);
                    break;
            }
            release.snapshot();
        }

        public void changeState(String releaseId, State newState) {
            if (!releases.containsKey(releaseId)) {
                throw new IllegalArgumentException("Release ID does not exist: " + releaseId);
            }
            releases.get(releaseId).changeState(newState);
        }

        public String getTemplateIdForRelease(String releaseId) {
            if (!releases.containsKey(releaseId)) {
                throw new IllegalArgumentException("Release ID does not exist: " + releaseId);
            }
            return releases.get(releaseId).getTemplateId();
        }

        public Release getRelease(String releaseId) {
            if (!releases.containsKey(releaseId)) {
                throw new IllegalArgumentException("Release ID does not exist: " + releaseId);
            }
            return releases.get(releaseId);
        }

        public String getState(String releaseId) {
            if (!releases.containsKey(releaseId)) {
                throw new IllegalArgumentException("Release ID does not exist: " + releaseId);
            }
            return releases.get(releaseId).getState().toString();
        }

        public List<Integer> getVersionNumbers(String releaseId) {
            if (!releases.containsKey(releaseId)) {
                throw new IllegalArgumentException("Release ID does not exist: " + releaseId);
            }
            return releases.get(releaseId).getVersions().stream()
                    .map(Version::getNumber)
                    .sorted()
                    .collect(Collectors.toList());
        }

        public List<String> searchReleasesByTags(Set<String> tags, boolean matchAll) {
            return releases.values().stream()
                    .filter(release -> matchAll ? release.tags.containsAll(tags) : !Collections.disjoint(release.tags, tags))
                    .map(Release::getId)
                    .sorted()
                    .collect(Collectors.toList());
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

        public Release(
                String id,
                String templateId,
                String headline,
                String body,
                String contact,
                Map<String, String> custom,
                Set<String> tags) {
            this.id = Objects.requireNonNull(id, "Release ID cannot be null");
            this.templateId = Objects.requireNonNull(templateId, "Template ID cannot be null");
            this.headline = Objects.requireNonNull(headline, "Headline cannot be null");
            this.body = Objects.requireNonNull(body, "Body cannot be null");
            this.contact = Objects.requireNonNull(contact, "Contact cannot be null");
            this.custom = new HashMap<>(Objects.requireNonNull(custom, "Custom map cannot be null"));
            this.tags = new HashSet<>(Objects.requireNonNull(tags, "Tags set cannot be null"));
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
            this.headline = Objects.requireNonNull(headline, "Headline cannot be null");
        }

        public String getBody() {
            return body;
        }

        public void setBody(String body) {
            this.body = Objects.requireNonNull(body, "Body cannot be null");
        }

        public String getContact() {
            return contact;
        }

        public void setContact(String contact) {
            this.contact = Objects.requireNonNull(contact, "Contact cannot be null");
        }

        public Map<String, String> getCustom() {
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

        public void changeState(State newState) {
            switch (newState) {
                case DRAFT:
                    if (state != State.REVIEW) {
                        throw new IllegalStateException("Invalid state transition: cannot move to DRAFT from " + state);
                    }
                    break;
                case REVIEW:
                    if (state != State.DRAFT) {
                        throw new IllegalStateException("Invalid state transition: cannot move to REVIEW from " + state);
                    }
                    break;
                case PUBLISHED:
                    if (state != State.REVIEW) {
                        throw new IllegalStateException("Invalid state transition: cannot move to PUBLISHED from " + state);
                    }
                    break;
                default:
                    throw new UnsupportedOperationException("Unknown state: " + newState);
            }
            this.state = newState;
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
            this.customCopy = new HashMap<>(Objects.requireNonNull(customCopy, "Custom map cannot be null"));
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
            return new HashMap<>(customCopy);
        }
    }

    private static class Validator {
        public static void validateFields(String headline, String body, String contact) {
            validateHeadline(headline);
            validateBody(body);
            validateContact(contact);
        }

        private static void validateHeadline(String headline) {
            if (headline == null || headline.isBlank()) {
                throw new IllegalArgumentException("Headline cannot be null or blank");
            }
        }

        private static void validateBody(String body) {
            if (body == null || body.isBlank()) {
                throw new IllegalArgumentException("Body cannot be null or blank");
            }
        }

        private static void validateContact(String contact) {
            if (contact == null || contact.isBlank()) {
                throw new IllegalArgumentException("Contact cannot be null or blank");
            }
        }
    }

    private static class PlaceholderEngine {
        public static String render(String templateId, Release release) {
            String templateText = store.templates.get(templateId).getText();
            String result = templateText.replaceAll("\\{([^}]*)\\}", matcher -> {
                String key = matcher.group(1);
                switch (key) {
                    case "headline":
                        return release.getHeadline();
                    case "body":
                        return release.getBody();
                    case "contact":
                        return release.getContact();
                    default:
                        return release.custom.getOrDefault(key, matcher.group(0));
                }
            });
            return result;
        }
    }

    private enum State {
        DRAFT,
        REVIEW,
        PUBLISHED
    }
}