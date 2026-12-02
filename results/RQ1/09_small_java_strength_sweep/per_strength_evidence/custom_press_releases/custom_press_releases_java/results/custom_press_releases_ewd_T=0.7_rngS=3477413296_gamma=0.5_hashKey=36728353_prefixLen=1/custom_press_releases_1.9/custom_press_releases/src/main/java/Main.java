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
                throw new IllegalStateException("Cannot update fields in PUBLISHED state");
            default:
                throw new IllegalStateException("Unexpected state");
        }
    }

    public static void apiSubmit(String releaseId) {
        Release release = store.getRelease(releaseId);
        if (release.getState() == State.DRAFT) {
            release.setState(State.REVIEW);
        } else {
            throw new IllegalStateException("Cannot submit from non-DRAFT state");
        }
    }

    public static void apiPublish(String releaseId) {
        Release release = store.getRelease(releaseId);
        if (release.getState() == State.REVIEW) {
            release.setState(State.PUBLISHED);
        } else {
            throw new IllegalStateException("Cannot publish from non-REVIEW state");
        }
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
            return "template-" + ++templateSeq;
        }

        public String nextReleaseId() {
            return "release-" + ++releaseSeq;
        }

        public String createTemplate(Template template) {
            templates.put(template.getId(), template);
            return template.getId();
        }

        public Template getTemplate(String templateId) {
            return templates.get(templateId);
        }

        public void createRelease(Release release) {
            releases.put(release.getId(), release);
            release.snapshot();
        }

        public Release getRelease(String releaseId) {
            return releases.get(releaseId);
        }

        public List<String> searchReleases(Set<String> tags, boolean matchAll) {
            return releases.values().stream()
                    .filter(release -> {
                        if (matchAll) {
                            return release.getTags().containsAll(tags);
                        } else {
                            return !Collections.disjoint(release.getTags(), tags);
                        }
                    })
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
        private final Set<String> tags;
        private State state;
        private final List<Version> versions;
        private int nextVersionNumber;

        public Release(String id, String templateId, String headline, String body, String contact,
                       Map<String, String> customFields, Set<String> tags) {
            this.id = id;
            this.templateId = templateId;
            this.tags = new HashSet<>(tags);
            this.state = State.DRAFT;
            this.versions = new ArrayList<>();
            this.nextVersionNumber = 1;
            this.updateFields(headline, body, contact, customFields);
        }

        public String getId() {
            return id;
        }

        public String getTemplateId() {
            return templateId;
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

        public void setState(State state) {
            this.state = state;
        }

        public void updateFields(String headline, String body, String contact, Map<String, String> customFields) {
            Validator.validateFields(headline, body, contact);
            this.updateField("headline", headline);
            this.updateField("body", body);
            this.updateField("contact", contact);
            this.updateField("custom", new HashMap<>(customFields).toString());
        }

        public void updateField(String fieldKey, String newValue) {
            this.versions.get(this.versions.size() - 1).getCustomCopy().put(fieldKey, newValue);
            this.snapshot();
        }

        public void snapshot() {
            Map<String, String> customCopy = new HashMap<>(this.versions.isEmpty() ?
                    Collections.emptyMap() :
                    this.versions.get(this.versions.size() - 1).getCustomCopy());
            String headline = customCopy.getOrDefault("headline", "");
            String body = customCopy.getOrDefault("body", "");
            String contact = customCopy.getOrDefault("contact", "");
            customCopy.remove("headline");
            customCopy.remove("body");
            customCopy.remove("contact");
            this.versions.add(new Version(this.nextVersionNumber++, headline, body, contact, customCopy));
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
            Map<String, String> placeholders = new HashMap<>(release.getVersions().get(release.getVersions().size() - 1).getCustomCopy());
            placeholders.put("headline", release.getVersions().get(release.getVersions().size() - 1).getHeadline());
            placeholders.put("body", release.getVersions().get(release.getVersions().size() - 1).getBody());
            placeholders.put("contact", release.getVersions().get(release.getVersions().size() - 1).getContact());

            StringBuilder result = new StringBuilder();
            StringBuilder currentPlaceholder = new StringBuilder();
            boolean inPlaceholder = false;

            for (char c : templateText.toCharArray()) {
                if (c == '{') {
                    inPlaceholder = true;
                    currentPlaceholder.setLength(0);
                } else if (c == '}') {
                    if (inPlaceholder) {
                        String key = currentPlaceholder.toString();
                        result.append(placeholders.getOrDefault(key, "{" + key + "}"));
                        inPlaceholder = false;
                    } else {
                        result.append(c);
                    }
                } else {
                    if (inPlaceholder) {
                        currentPlaceholder.append(c);
                    } else {
                        result.append(c);
                    }
                }
            }

            return result.toString();
        }
    }
}