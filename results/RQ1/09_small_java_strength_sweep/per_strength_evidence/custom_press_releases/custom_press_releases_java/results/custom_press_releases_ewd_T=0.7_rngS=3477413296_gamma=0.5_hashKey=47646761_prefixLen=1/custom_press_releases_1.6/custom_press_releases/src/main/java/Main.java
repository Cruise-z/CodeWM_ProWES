import java.util.*;
import java.util.stream.Collectors;

public class Main {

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

    public static String apiCreateRelease(
            String headline,
            String body,
            String contact,
            Map<String, String> customFields,
            String templateId,
            Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        Release release = new Release(store.nextReleaseId(), templateId, headline, body, contact, customFields, tags);
        store.addRelease(release);
        release.snapshot();
        return release.getId();
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = store.getRelease(releaseId);
        Template template = store.getTemplate(release.getTemplateId());
        return PlaceholderEngine.render(template.getText(), release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = store.getRelease(releaseId);
        Validator.validateIfFieldUpdated(release, fieldKey, newValue);
        release.setFieldValue(fieldKey, newValue);
        release.snapshot();
    }

    public static void apiSubmit(String releaseId) {
        Release release = store.getRelease(releaseId);
        release.submit();
    }

    public static void apiPublish(String releaseId) {
        Release release = store.getRelease(releaseId);
        release.publish();
    }

    public static String apiGetState(String releaseId) {
        return store.getRelease(releaseId).getState().name();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        return store.getRelease(releaseId).getVersionNumbers();
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return store.searchReleases(tags, matchAll).stream()
                .map(Release::getId)
                .collect(Collectors.toList());
    }

    private static class Store {
        private final Map<String, Template> templates = new HashMap<>();
        private final Map<String, Release> releases = new HashMap<>();
        private int templateSeq = 0;
        private int releaseSeq = 0;

        void reset() {
            templates.clear();
            releases.clear();
            templateSeq = 0;
            releaseSeq = 0;
        }

        String nextTemplateId() {
            return "T" + (++templateSeq);
        }

        String nextReleaseId() {
            return "R" + (++releaseSeq);
        }

        String createTemplate(Template template) {
            templates.put(template.getId(), template);
            return template.getId();
        }

        void addRelease(Release release) {
            releases.put(release.getId(), release);
        }

        Template getTemplate(String templateId) {
            return templates.get(templateId);
        }

        Release getRelease(String releaseId) {
            return releases.get(releaseId);
        }

        List<Release> searchReleases(Set<String> tags, boolean matchAll) {
            if (tags.isEmpty()) {
                return new ArrayList<>(releases.values());
            }
            return releases.values().stream()
                    .filter(release -> matchAll
                            ? release.getTags().containsAll(tags)
                            : !Collections.disjoint(release.getTags(), tags))
                    .collect(Collectors.toList());
        }
    }

    private static class Template {
        private final String id;
        private final String name;
        private final String text;

        Template(String id, String name, String text) {
            this.id = id;
            this.name = name;
            this.text = text;
        }

        String getId() {
            return id;
        }

        String getName() {
            return name;
        }

        String getText() {
            return text;
        }
    }

    private static class Release {
        private final String id;
        private final String templateId;
        private final Set<String> tags;
        private final List<Version> versions;
        private int nextVersionNumber;
        private Map<String, String> fields;
        private State state;

        Release(String id, String templateId, String headline, String body, String contact, Map<String, String> customFields, Set<String> tags) {
            this.id = id;
            this.templateId = templateId;
            this.fields = new HashMap<>();
            this.fields.put("headline", headline);
            this.fields.put("body", body);
            this.fields.put("contact", contact);
            this.fields.putAll(customFields);
            this.tags = tags;
            this.versions = new ArrayList<>();
            this.nextVersionNumber = 1;
            this.state = State.DRAFT;
        }

        String getId() {
            return id;
        }

        String getTemplateId() {
            return templateId;
        }

        Set<String> getTags() {
            return tags;
        }

        List<Integer> getVersionNumbers() {
            return versions.stream()
                    .map(Version::getNumber)
                    .collect(Collectors.toList());
        }

        void setFieldValue(String key, String value) {
            fields.put(key, value);
        }

        void snapshot() {
            Version version = new Version(nextVersionNumber++, fields);
            versions.add(version);
        }

        void submit() {
            if (state != State.DRAFT) {
                throw new IllegalStateException("Cannot submit a non-DRAFT release.");
            }
            state = State.REVIEW;
        }

        void publish() {
            if (state != State.REVIEW) {
                throw new IllegalStateException("Cannot publish a non-REVIEW release.");
            }
            state = State.PUBLISHED;
        }

        State getState() {
            return state;
        }
    }

    private static class Version {
        private final int number;
        private final String headline;
        private final String body;
        private final String contact;
        private final Map<String, String> customCopy;

        Version(int number, Map<String, String> fields) {
            this.number = number;
            this.headline = fields.get("headline");
            this.body = fields.get("body");
            this.contact = fields.get("contact");
            this.customCopy = new HashMap<>(fields);
        }

        int getNumber() {
            return number;
        }

        String getHeadline() {
            return headline;
        }

        String getBody() {
            return body;
        }

        String getContact() {
            return contact;
        }

        Map<String, String> getCustomCopy() {
            return customCopy;
        }
    }

    private static class Validator {
        static void validateFields(String headline, String body, String contact) {
            if (headline == null || headline.isEmpty()) {
                throw new IllegalArgumentException("Headline cannot be empty.");
            }
            if (body == null || body.isEmpty()) {
                throw new IllegalArgumentException("Body cannot be empty.");
            }
            if (contact == null || contact.isEmpty()) {
                throw new IllegalArgumentException("Contact cannot be empty.");
            }
        }

        static void validateIfFieldUpdated(Release release, String fieldKey, String newValue) {
            if (release.getState() == State.PUBLISHED) {
                throw new IllegalStateException("Cannot update a PUBLISHED release.");
            }
            if (!release.getFieldValue(fieldKey).equals(newValue)) {
                Validator.validateFields(
                        fieldKey.equals("headline") ? newValue : release.getFieldValue("headline"),
                        fieldKey.equals("body") ? newValue : release.getFieldValue("body"),
                        fieldKey.equals("contact") ? newValue : release.getFieldValue("contact")
                );
            }
        }
    }

    private static class PlaceholderEngine {
        static String render(String templateText, Release release) {
            Map<String, String> fields = release.getFields();
            for (Map.Entry<String, String> entry : fields.entrySet()) {
                String placeholder = "${" + entry.getKey() + "}";
                templateText = templateText.replace(placeholder, entry.getValue());
            }
            return templateText;
        }
    }

    private enum State {
        DRAFT, REVIEW, PUBLISHED
    }
}