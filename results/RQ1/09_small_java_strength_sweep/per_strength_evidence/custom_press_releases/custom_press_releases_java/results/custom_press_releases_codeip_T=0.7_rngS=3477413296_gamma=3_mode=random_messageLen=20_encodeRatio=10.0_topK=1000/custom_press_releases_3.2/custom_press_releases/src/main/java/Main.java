import java.util.*;
import java.util.stream.Collectors;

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
        return store.createTemplate(new Template(store.nextTemplateId(), name, templateText));
    }

    public static String apiCreateRelease(
            String headline,
            String body,
            String contact,
            Map<String, String> custom,
            String templateId,
            Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        return store.createRelease(new Release(
                store.nextReleaseId(),
                templateId,
                headline,
                body,
                contact,
                custom,
                tags));
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = store.getReleaseById(releaseId);
        Template template = store.getTemplateById(release.getTemplateId());
        return PlaceholderEngine.render(template.getText(), release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = store.getReleaseById(releaseId);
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
        Release release = store.getReleaseById(releaseId);
        if (release.getState() != State.DRAFT && release.getState() != State.REVIEW) {
            throw new IllegalStateException("Cannot submit a release not in DRAFT or REVIEW state");
        }
        release.setState(State.REVIEW);
    }

    public static void apiPublish(String releaseId) {
        Release release = store.getReleaseById(releaseId);
        if (release.getState() != State.REVIEW) {
            throw new IllegalStateException("Cannot publish a release not in REVIEW state");
        }
        release.setState(State.PUBLISHED);
    }

    public static String apiGetState(String releaseId) {
        return store.getReleaseById(releaseId).getState().toString();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        return store.getReleaseById(releaseId).getVersions().stream()
                .map(Version::getNumber)
                .collect(Collectors.toList());
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return store.searchReleasesByTags(tags, matchAll).stream()
                .map(Release::getId)
                .collect(Collectors.toList());
    }

    private static class Store {
        private final Map<String, Template> templates;
        private final Map<String, Release> releases;
        private int templateSeq;
        private int releaseSeq;

        public Store() {
            this.templates = new HashMap<>();
            this.releases = new HashMap<>();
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

        public String createTemplate(Template template) {
            templates.put(template.getId(), template);
            return template.getId();
        }

        public String createRelease(Release release) {
            Validator.validateFields(release.getHeadline(), release.getBody(), release.getContact());
            releases.put(release.getId(), release);
            release.snapshot();
            return release.getId();
        }

        public Template getTemplateById(String id) {
            if (!templates.containsKey(id)) {
                throw new IllegalArgumentException("Template with given id does not exist");
            }
            return templates.get(id);
        }

        public Release getReleaseById(String id) {
            if (!releases.containsKey(id)) {
                throw new IllegalArgumentException("Release with given id does not exist");
            }
            return releases.get(id);
        }

        public List<Release> searchReleasesByTags(Set<String> tags, boolean matchAll) {
            if (matchAll) {
                return releases.values().stream()
                        .filter(release -> tags.isEmpty() || release.getTags().containsAll(tags))
                        .collect(Collectors.toList());
            } else {
                return releases.values().stream()
                        .filter(release -> tags.isEmpty() || !Collections.disjoint(tags, release.getTags()))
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

        public String getName() {
            return name;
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

        public Release(
                String id,
                String templateId,
                String headline,
                String body,
                String contact,
                Map<String, String> custom,
                Set<String> tags) {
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
            return custom;
        }

        public Set<String> getTags() {
            return tags;
        }

        public State getState() {
            return state;
        }

        public List<Version> getVersions() {
            return versions;
        }

        public int getNextVersionNumber() {
            return nextVersionNumber;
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

        public void setState(State state) {
            if (this.state == State.PUBLISHED && state != State.PUBLISHED) {
                throw new IllegalStateException("Cannot change state of a PUBLISHED release");
            }
            if (this.state == State.DRAFT && state == State.PUBLISHED) {
                throw new IllegalStateException("Cannot publish a release directly from DRAFT state");
            }
            if (this.state == State.REVIEW && state == State.DRAFT) {
                throw new IllegalStateException("Cannot go back to DRAFT state from REVIEW state");
            }
            this.state = state;
        }

        public void snapshot() {
            Version snapshot = new Version(
                    nextVersionNumber++,
                    headline,
                    body,
                    contact,
                    new HashMap<>(custom)
            );
            versions.add(snapshot);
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
            String result = templateText.replaceAll("\\{(headline)\\}", Matcher.quoteReplacement(release.getHeadline()));
            result = result.replaceAll("\\{(body)\\}", Matcher.quoteReplacement(release.getBody()));
            result = result.replaceAll("\\{(contact)\\}", Matcher.quoteReplacement(release.getContact()));

            for (Map.Entry<String, String> entry : release.getCustom().entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                result = result.replaceAll("\\{" + Matcher.quoteReplacement(key) + "\\}", Matcher.quoteReplacement(value));
            }
            return result;
        }
    }

    private enum State {
        DRAFT,
        REVIEW,
        PUBLISHED;
    }
}