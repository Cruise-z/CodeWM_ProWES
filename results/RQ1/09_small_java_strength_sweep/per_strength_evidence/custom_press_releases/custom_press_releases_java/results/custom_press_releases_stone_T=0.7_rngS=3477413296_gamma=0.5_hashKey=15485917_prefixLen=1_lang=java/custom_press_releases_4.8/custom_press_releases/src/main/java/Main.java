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
        return PlaceholderEngine.render(store.getTemplate(release.getTemplateId()).getText(), release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = store.getRelease(releaseId);
        if (!release.getState().isUpdatable()) {
            throw new UnsupportedOperationException("Update not allowed in current state: " + release.getState());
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

    public static void apiSubmit(String releaseId) {
        Release release = store.getRelease(releaseId);
        release.setState(State.REVIEW);
    }

    public static void apiPublish(String releaseId) {
        Release release = store.getRelease(releaseId);
        if (release.getState() != State.REVIEW) {
            throw new UnsupportedOperationException("Publication must follow submission.");
        }
        release.setState(State.PUBLISHED);
    }

    public static String apiGetState(String releaseId) {
        return store.getRelease(releaseId).getState().name();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        return store.getRelease(releaseId).getVersions().stream()
                .map(Version::getNumber)
                .sorted()
                .collect(Collectors.toList());
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return store.getReleases().values().stream()
                .filter(release -> matchAll ? 
                        release.tags.containsAll(tags) : 
                        !Collections.disjoint(release.tags, tags))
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
            templates.put(template.id, template);
            return template.id;
        }

        public void registerRelease(Release release) {
            releases.put(release.id, release);
        }

        public Template getTemplate(String templateId) {
            return templates.get(templateId);
        }

        public Release getRelease(String releaseId) {
            return releases.get(releaseId);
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
        private int nextVersionNumber = 0;

        public Release(String id, String templateId, String headline, String body, String contact,
                     Map<String, String> custom, Set<String> tags) {
            this.id = Objects.requireNonNull(id);
            this.templateId = Objects.requireNonNull(templateId);
            this.headline = Objects.requireNonNull(headline);
            this.body = Objects.requireNonNull(body);
            this.contact = Objects.requireNonNull(contact);
            this.state = State.DRAFT;
            this.versions = new ArrayList<>();
            this.custom = new HashMap<>(Objects.requireNonNull(custom));
            this.tags = new HashSet<>(Objects.requireNonNull(tags));
            nextVersionNumber = 0;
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
            return Collections.unmodifiableMap(custom);
        }

        public Set<String> getTags() {
            return Collections.unmodifiableSet(tags);
        }

        public State getState() {
            return state;
        }

        public void setState(State state) {
            if (!this.state.canTransitTo(state)) {
                throw new UnsupportedOperationException(state + " can't be transitioned directly.");
            }
            this.state = Objects.requireNonNull(state);
        }

        public List<Version> getVersions() {
            return Collections.unmodifiableList(versions);
        }

        public void snapshot() {
            Version version = new Version(
                    nextVersionNumber++,
                    Objects.requireNonNull(headline),
                    Objects.requireNonNull(body),
                    Objects.requireNonNull(contact),
                    new HashMap<>(custom));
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
            this.number = Objects.requireNonNull(number);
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

        public Map<String, String> getCustom() {
            return Collections.unmodifiableMap(customCopy);
        }
    }

    private static class Validator {
        public static void validateFields(String headline, String body, String contact) {
            validateHeadline(headline);
            validateBody(body);
            validateContact(contact);
        }

        public static void validateHeadline(String headline) {
            if (headline == null || headline.isBlank()) {
                throw new IllegalArgumentException("Headline cannot be null or blank.");
            }
        }

        public static void validateBody(String body) {
            if (body == null || body.isBlank()) {
                throw new IllegalArgumentException("Body cannot be null or blank.");
            }
        }

        public static void validateContact(String contact) {
            if (contact == null || contact.isBlank()) {
                throw new IllegalArgumentException("Contact cannot be null or blank.");
            }
        }
    }

    private static class PlaceholderEngine {
        public static String render(String templateText, Release release) {
            String result = Objects.requireNonNull(templateText);
            result = result.replace("${HEADLINE}", release.getHeadline())
                           .replace("${BODY}", release.getBody())
                           .replace("${CONTACT}", release.getContact());

            for (Map.Entry<String, String> entry : release.custom.entrySet()) {
                result = result.replace("${" + entry.getKey().toUpperCase() + "}", entry.getValue());
            }
            return result;
        }
    }

    private enum State {
        DRAFT(false) {
            @Override
            public boolean canTransitTo(State newState) {
                return newState == REVIEW;
            }
        },
        REVIEW(false) {
            @Override
            public boolean canTransitTo(State newState) {
                return newState == DRAFT || newState == PUBLISHED;
            }
        },
        PUBLISHED(true) {
            @Override
            public boolean canTransitTo(State newState) {
                return false;
            }
        };

        private final boolean updatable;

        State(boolean updatable) {
            this.updatable = updatable;
        }

        public abstract boolean canTransitTo(State newState);

        public boolean isUpdatable() {
            return updatable;
        }
    }
}