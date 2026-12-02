import java.util.*;

class Main {

    private static Store store = new Store();

    // Runtime Bootstrap and Deterministic Public API Surface
    public static void main(String[] args) {
        resetInMemoryStore();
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
                headline,
                body,
                contact,
                custom,
                templateId,
                tags));
    }

    public static String apiRenderPlainText(String releaseId) {
        return PlaceholderEngine.render(store.getTemplateById(store.getReleaseById(releaseId).getTemplateId()).getText(),
                store.getReleaseById(releaseId));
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
            throw new IllegalStateException("Cannot submit a release that is not in DRAFT or REVIEW state");
        }
        release.setState(State.REVIEW);
    }

    public static void apiPublish(String releaseId) {
        Release release = store.getReleaseById(releaseId);
        if (release.getState() != State.REVIEW) {
            throw new IllegalStateException("Cannot publish a release that is not in REVIEW state");
        }
        release.setState(State.PUBLISHED);
    }

    public static String apiGetState(String releaseId) {
        return store.getReleaseById(releaseId).getState().toString();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        return store.getReleaseById(releaseId).getVersionNumbers();
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return store.searchReleasesByTags(tags, matchAll);
    }

    // Data structures and Interfaces

    private static class Store {
        private final Map<String, Template> templates;
        private final Map<String, Release> releases;
        private int templateSeq;
        private int releaseSeq;

        public Store() {
            this.templates = new HashMap<>();
            this.releases = new HashMap<>();
        }

        public String nextTemplateId() {
            templateSeq++;
            return "T_" + templateSeq;
        }

        public String nextReleaseId() {
            releaseSeq++;
            return "R_" + releaseSeq;
        }

        public String createTemplate(Template template) {
            templates.put(template.getId(), template);
            return template.getId();
        }

        public String createRelease(Release release) {
            Validator.validateFields(release.getHeadline(), release.getBody(), release.getContact());
            release.snapshot();
            releases.put(release.getId(), release);
            return release.getId();
        }

        public Template getTemplateById(String id) {
            if (!templates.containsKey(id)) throw new IllegalArgumentException("Template with ID: " + id + " Not found");
            return templates.get(id);
        }

        public Release getReleaseById(String id) {
            if (!releases.containsKey(id)) throw new IllegalArgumentException("Release with ID: " + id + " Not found");
            return releases.get(id);
        }

        public List<String> searchReleasesByTags(Set<String> searchTags, boolean matchAll) {
            List<String> matchedReleases = new ArrayList<>();
            for (Map.Entry<String, Release> entry : releases.entrySet()) {
                Release release = entry.getValue();
                if (matchAll ? release.getTags().containsAll(searchTags) : !Collections.disjoint(release.getTags(), searchTags)) {
                    matchedReleases.add(entry.getKey());
                }
            }
            Collections.sort(matchedReleases);
            return matchedReleases;
        }

        public void reset() {
            templateSeq = 0;
            releaseSeq = 0;
            templates.clear();
            releases.clear();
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
        private final String id;
        private String templateId;
        private String headline;
        private String body;
        private String contact;
        private final Map<String, String> custom;
        private final Set<String> tags;
        private State state;
        private List<Version> versions;
        private int nextVersionNumber;

        public Release(
                String id,
                String headline,
                String body,
                String contact,
                Map<String, String> custom,
                String templateId,
                Set<String> tags) {
            this.id = id;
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
            List<Integer> versionNumbers = new ArrayList<>();
            for (Version version : versions) {
                versionNumbers.add(version.getNumber());
            }
            Collections.sort(versionNumbers);
            return versionNumbers;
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

        public void setState(State newState) {
            if (this.state == State.PUBLISHED || newState.ordinal() < this.state.ordinal()) {
                throw new UnsupportedOperationException("Invalid state transition or update on published release");
            }
            this.state = newState;
            snapshot();
        }

        public void snapshot() {
            versions.add(new Version(nextVersionNumber++, headline, body, contact, custom));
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
            if (headline == null || headline.trim().isEmpty()) throw new IllegalArgumentException("Headline cannot be empty");
            if (body == null || body.trim().isEmpty()) throw new IllegalArgumentException("Body cannot be empty");
            if (contact == null || contact.trim().isEmpty()) throw new IllegalArgumentException("Contact cannot be empty");
        }
    }

    private static class PlaceholderEngine {
        public static String render(String templateText, Release release) {
            String result = templateText;
            for (Map.Entry<String, String> entry : release.getCustom().entrySet()) {
                result = result.replace("{{" + entry.getKey() + "}}", entry.getValue());
            }
            result = result.replace("{{headline}}", release.getHeadline());
            result = result.replace("{{body}}", release.getBody());
            result = result.replace("{{contact}}", release.getContact());
            return result;
        }
    }

    private enum State {
        DRAFT,
        REVIEW,
        PUBLISHED;
    }
}