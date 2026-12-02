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
        Validator.validateFieldUpdate(fieldKey, newValue);
        store.updateReleaseField(releaseId, fieldKey, newValue);
    }

    public static void apiSubmit(String releaseId) {
        store.transitionToReview(releaseId);
    }

    public static void apiPublish(String releaseId) {
        store.transitionToPublished(releaseId);
    }

    public static String apiGetState(String releaseId) {
        return store.getRelease(releaseId).getState().name();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        return store.getVersionNumbers(releaseId);
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return store.searchByAudienceTags(tags, matchAll);
    }

    private static class Store {

        private Map<String, Template> templates;
        private Map<String, Release> releases;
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
            templateSeq++;
            return "template-" + templateSeq;
        }

        public String nextReleaseId() {
            releaseSeq++;
            return "release-" + releaseSeq;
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

        public Release getRelease(String releaseId) {
            if (!releases.containsKey(releaseId)) {
                throw new IllegalArgumentException("Invalid releaseId: " + releaseId);
            }
            return releases.get(releaseId);
        }

        public Template getTemplate(String templateId) {
            if (!templates.containsKey(templateId)) {
                throw new IllegalArgumentException("Invalid templateId: " + templateId);
            }
            return templates.get(templateId);
        }

        public void updateReleaseField(String releaseId, String fieldKey, String newValue) {
            Release release = getRelease(releaseId);
            if (release.getState() != State.DRAFT && release.getState() != State.REVIEW) {
                throw new IllegalStateException("Cannot update fields when release state is: " + release.getState());
            }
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
                    throw new IllegalArgumentException("Invalid fieldKey: " + fieldKey);
            }
        }

        public void transitionToReview(String releaseId) {
            getRelease(releaseId).transitionToReview();
        }

        public void transitionToPublished(String releaseId) {
            getRelease(releaseId).transitionToPublished();
        }

        public List<Integer> getVersionNumbers(String releaseId) {
            return getRelease(releaseId).getVersions().stream()
                    .map(Version::getNumber)
                    .collect(Collectors.toList());
        }

        public List<String> searchByAudienceTags(Set<String> tags, boolean matchAll) {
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

        private String id;
        private String name;
        private String text;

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

        private String id;
        private String templateId;
        private String headline;
        private String body;
        private String contact;
        private Map<String, String> custom;
        private Set<String> tags;
        private State state;
        private List<Version> versions;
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

        public List<Version> getVersions() {
            return new ArrayList<>(versions);
        }

        public int getNextVersionNumber() {
            return nextVersionNumber;
        }

        public void setHeadline(String headline) {
            this.headline = headline;
            snapshot();
        }

        public void setBody(String body) {
            this.body = body;
            snapshot();
        }

        public void setContact(String contact) {
            this.contact = contact;
            snapshot();
        }

        public void snapshot() {
            Version version = new Version(nextVersionNumber++, headline, body, contact, custom);
            versions.add(version);
        }

        public void transitionToReview() {
            if (state == State.DRAFT) {
                this.state = State.REVIEW;
            } else {
                throw new IllegalStateException("Cannot transition from state " + state + " to REVIEW");
            }
        }

        public void transitionToPublished() {
            if (state == State.REVIEW) {
                this.state = State.PUBLISHED;
            } else {
                throw new IllegalStateException("Cannot transition from state " + state + " to PUBLISHED");
            }
        }
    }

    private static class Version {

        private int number;
        private String headline;
        private String body;
        private String contact;
        private Map<String, String> customCopy;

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
                throw new IllegalArgumentException("Invalid headline");
            }
            if (body == null || body.isEmpty()) {
                throw new IllegalArgumentException("Invalid body");
            }
            if (contact == null || contact.isEmpty()) {
                throw new IllegalArgumentException("Invalid contact");
            }
        }

        public static void validateFieldUpdate(String fieldKey, String newValue) {
            if (newValue == null || newValue.isEmpty()) {
                throw new IllegalArgumentException("Invalid value for " + fieldKey);
            }
        }
    }

    private static class PlaceholderEngine {

        public static String render(String templateText, Release release) {
            String text = templateText.replaceAll("\\$\\{headline\\}", Matcher.quoteReplacement(release.getHeadline()));
            text = text.replaceAll("\\$\\{body\\}", Matcher.quoteReplacement(release.getBody()));
            text = text.replaceAll("\\$\\{contact\\}", Matcher.quoteReplacement(release.getContact()));
            for (Map.Entry<String, String> entry : release.getCustom().entrySet()) {
                text = text.replaceAll("\\$\\{" + entry.getKey() + "\\}", Matcher.quoteReplacement(entry.getValue()));
            }
            return text;
        }
    }

    private enum State {
        DRAFT, REVIEW, PUBLISHED;
    }
}