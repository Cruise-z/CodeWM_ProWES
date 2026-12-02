import java.util.*;

class Main {

    private static Store store = new Store();

    public static void main(String[] args) {
        // Initialize in-memory store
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
        Release release = store.getRelease(releaseId);
        Template template = store.getTemplate(release.getTemplateId());
        return PlaceholderEngine.render(template.getText(), release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = store.getRelease(releaseId);
        switch (fieldKey) {
            case "headline":
                Validator.validateFields(newValue, release.getBody(), release.getContact());
                release.setHeadline(newValue);
                break;
            case "body":
                Validator.validateFields(release.getHeadline(), newValue, release.getContact());
                release.setBody(newValue);
                break;
            case "contact":
                Validator.validateFields(release.getHeadline(), release.getBody(), newValue);
                release.setContact(newValue);
                break;
            default:
                release.getCustom().put(fieldKey, newValue);
                break;
        }
        release.snapshot();
    }

    public static void apiSubmit(String releaseId) {
        Release release = store.getRelease(releaseId);
        if (release.getState() != State.DRAFT) {
            throw new IllegalArgumentException("Cannot submit a release that is not in DRAFT state");
        }
        release.setState(State.REVIEW);
    }

    public static void apiPublish(String releaseId) {
        Release release = store.getRelease(releaseId);
        if (release.getState() != State.REVIEW) {
            throw new IllegalArgumentException("Cannot publish a release that is not in REVIEW state");
        }
        release.setState(State.PUBLISHED);
    }

    public static String apiGetState(String releaseId) {
        return store.getRelease(releaseId).getState().toString();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        return store.getRelease(releaseId).getVersionNumbers();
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

        public String createTemplate(String name, String templateText) {
            String templateId = nextTemplateId();
            Template template = new Template(templateId, name, templateText);
            templates.put(templateId, template);
            return templateId;
        }

        public String createRelease(String headline, String body, String contact, Map<String, String> custom, String templateId, Set<String> tags) {
            String releaseId = nextReleaseId();
            Release release = new Release(releaseId, templateId, headline, body, contact, custom, tags);
            releases.put(releaseId, release);
            return releaseId;
        }

        public Template getTemplate(String templateId) {
            return templates.get(templateId);
        }

        public Release getRelease(String releaseId) {
            return releases.get(releaseId);
        }

        public String nextTemplateId() {
            templateSeq++;
            return "T" + templateSeq;
        }

        public String nextReleaseId() {
            releaseSeq++;
            return "R" + releaseSeq;
        }

        public List<String> searchReleasesByTags(Set<String> tags, boolean matchAll) {
            if (matchAll) {
                return releases.values().stream()
                        .filter(release -> release.getTags().containsAll(tags))
                        .map(Release::getId)
                        .collect(Collectors.toList());
            } else {
                return releases.values().stream()
                        .filter(release -> !Collections.disjoint(release.getTags(), tags))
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
            snapshot();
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
            return new HashMap<>(custom);
        }

        public Set<String> getTags() {
            return new HashSet<>(tags);
        }

        public State getState() {
            return state;
        }

        public List<Integer> getVersionNumbers() {
            return versions.stream().map(Version::getNumber).collect(Collectors.toList());
        }

        public void setHeadline(String headline) {
            if (state != State.DRAFT && state != State.REVIEW) {
                throw new IllegalStateException("Cannot update headline in " + state.toString() + " state");
            }
            this.headline = headline;
        }

        public void setBody(String body) {
            if (state != State.DRAFT && state != State.REVIEW) {
                throw new IllegalStateException("Cannot update body in " + state.toString() + " state");
            }
            this.body = body;
        }

        public void setContact(String contact) {
            if (state != State.DRAFT && state != State.REVIEW) {
                throw new IllegalStateException("Cannot update contact in " + state.toString() + " state");
            }
            this.contact = contact;
        }

        public void setState(State state) {
            if (!isValidTransition(this.state, state)) {
                throw new IllegalArgumentException("Invalid state transition: " + this.state + " to " + state);
            }
            this.state = state;
        }

        public void snapshot() {
            versions.add(new Version(nextVersionNumber++, headline, body, contact, custom));
        }

        private boolean isValidTransition(State currentState, State nextState) {
            if (currentState == State.DRAFT && nextState == State.REVIEW) {
                return true;
            }
            if (currentState == State.REVIEW && nextState == State.PUBLISHED) {
                return true;
            }
            return currentState == nextState;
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
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customCopy = new HashMap<>(customCopy);
        }

        public int getNumber() {
            return number;
        }
    }

    private static class Validator {
        public static void validateFields(String headline, String body, String contact) {
            if (headline == null || headline.isEmpty()) {
                throw new IllegalArgumentException("Headline cannot be empty");
            }
            if (body == null || body.isEmpty()) {
                throw new IllegalArgumentException("Body cannot be empty");
            }
            if (contact == null || contact.isEmpty()) {
                throw new IllegalArgumentException("Contact cannot be empty");
            }
        }
    }

    private static class PlaceholderEngine {
        public static String render(String templateText, Release release) {
            String result = templateText.replaceAll("\\{headline\\}", Matcher.quoteReplacement(release.getHeadline()));
            result = result.replaceAll("\\{body\\}", Matcher.quoteReplacement(release.getBody()));
            result = result.replaceAll("\\{contact\\}", Matcher.quoteReplacement(release.getContact()));

            for (Map.Entry<String, String> entry : release.getCustom().entrySet()) {
                result = result.replaceAll("\\{" + entry.getKey() + "\\}", Matcher.quoteReplacement(entry.getValue()));
            }

            // Unknown placeholders should remain unchanged
            return result;
        }
    }

    private enum State {
        DRAFT,
        REVIEW,
        PUBLISHED
    }
}