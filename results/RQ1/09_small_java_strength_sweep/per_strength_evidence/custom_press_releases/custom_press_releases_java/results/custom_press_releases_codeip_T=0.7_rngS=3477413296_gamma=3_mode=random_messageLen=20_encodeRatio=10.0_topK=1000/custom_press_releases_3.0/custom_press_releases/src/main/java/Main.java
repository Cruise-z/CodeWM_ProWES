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
            return "template-" + templateSeq++;
        }

        public String nextReleaseId() {
            return "release-" + releaseSeq++;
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
            return templates.get(id);
        }

        public Release getReleaseById(String id) {
            return releases.get(id);
        }

        public List<Release> searchReleasesByTags(Set<String> tags, boolean matchAll) {
            if (matchAll) {
                return releases.values().stream()
                        .filter(release -> tags.isEmpty() || release.getTags().containsAll(tags))
                        .collect(Collectors.toList());
            } else {
                return releases.values().stream()
                        .filter(release -> tags.isEmpty() || !Collections.disjoint(release.getTags(), tags))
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
        private String headline;
        private String body;
        private String contact;
        private final Map<String, String> custom = new HashMap<>();
        private final Set<String> tags;
        private State state;
        private final List<Version> versions = new ArrayList<>();
        private int nextVersionNumber = 1;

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
            this.custom.putAll(custom);
            this.tags = new HashSet<>(tags);
            this.state = State.DRAFT;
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
            if (state == State.PUBLISHED) {
                throw new IllegalStateException("Cannot update headline in PUBLISHED state");
            }
            this.headline = headline;
        }

        public void setBody(String body) {
            if (state == State.PUBLISHED) {
                throw new IllegalStateException("Cannot update body in PUBLISHED state");
            }
            this.body = body;
        }

        public void setContact(String contact) {
            if (state == State.PUBLISHED) {
                throw new IllegalStateException("Cannot update contact in PUBLISHED state");
            }
            this.contact = contact;
        }

        public void setState(State state) {
            if (this.state == State.PUBLISHED && state != State.PUBLISHED) {
                throw new IllegalStateException("Cannot change state from PUBLISHED");
            }
            if (this.state == State.REVIEW && state != State.DRAFT && state != State.PUBLISHED) {
                throw new IllegalStateException("Invalid transition for RELEASE state");
            }
            if (this.state == State.DRAFT && state != State.REVIEW) {
                throw new IllegalStateException("Invalid transition for DRAFT state");
            }
            this.state = state;
        }

        public void snapshot() {
            versions.add(new Version(nextVersionNumber++, headline, body, contact, new HashMap<>(custom)));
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
            return customCopy;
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
            String text = templateText
                    .replace("${headline}", release.getHeadline())
                    .replace("${body}", release.getBody())
                    .replace("${contact}", release.getContact());

            for (Map.Entry<String, String> entry : release.getCustom().entrySet()) {
                text = text.replace("${" + entry.getKey() + "}", entry.getValue());
            }

            // Unknown placeholders should remain unchanged
            return text;
        }
    }

    private enum State {
        DRAFT,
        REVIEW,
        PUBLISHED
    }
}