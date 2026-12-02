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

    public static String apiCreateRelease(String headline, String body, String contact, Map<String, String> customFields, String templateId, Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        Release release = new Release(store.nextReleaseId(), templateId, headline, body, contact, customFields, tags);
        store.addRelease(release);
        release.snapshot();
        return release.getId();
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = store.getReleaseById(releaseId);
        Template template = store.getTemplateById(release.getTemplateId());
        return PlaceholderEngine.render(template.getText(), release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = store.getReleaseById(releaseId);
        Validator.validateIfUpdatedFieldIsCritical(fieldKey, newValue, release);
        release.updateField(fieldKey, newValue);
        release.snapshot();
    }

    public static void apiSubmit(String releaseId) {
        Release release = store.getReleaseById(releaseId);
        release.submit();
    }

    public static void apiPublish(String releaseId) {
        Release release = store.getReleaseById(releaseId);
        release.publish();
    }

    public static String apiGetState(String releaseId) {
        Release release = store.getReleaseById(releaseId);
        return release.getState().toString();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        Release release = store.getReleaseById(releaseId);
        return release.getVersionNumbers();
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

        void reset() {
            templates.clear();
            releases.clear();
            templateSeq = 0;
            releaseSeq = 0;
        }

        String nextTemplateId() {
            return "template-" + (++templateSeq);
        }

        String nextReleaseId() {
            return "release-" + (++releaseSeq);
        }

        String createTemplate(Template template) {
            templates.put(template.getId(), template);
            return template.getId();
        }

        void addRelease(Release release) {
            releases.put(release.getId(), release);
        }

        Template getTemplateById(String templateId) {
            return templates.get(templateId);
        }

        Release getReleaseById(String releaseId) {
            return releases.get(releaseId);
        }

        List<Release> searchReleasesByTags(Set<String> tags, boolean matchAll) {
            return releases.values().stream()
                    .filter(release -> matchAll ? release.getTags().containsAll(tags) : !Collections.disjoint(release.getTags(), tags))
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
        private String headline;
        private String body;
        private String contact;
        private final Map<String, String> custom;
        private final Set<String> tags;
        private State state;
        private final List<Version> versions;
        private int nextVersionNumber = 1;

        Release(String id, String templateId, String headline, String body, String contact, Map<String, String> custom, Set<String> tags) {
            this.id = id;
            this.templateId = templateId;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = new HashMap<>(custom);
            this.tags = new HashSet<>(tags);
            this.state = State.DRAFT;
            this.versions = new ArrayList<>();
        }

        void snapshot() {
            Version version = new Version(nextVersionNumber++, headline, body, contact, new HashMap<>(custom));
            versions.add(version);
        }

        void updateField(String fieldKey, String newValue) {
            switch (fieldKey) {
                case "headline":
                    headline = newValue;
                    break;
                case "body":
                    body = newValue;
                    break;
                case "contact":
                    contact = newValue;
                    break;
                default:
                    custom.put(fieldKey, newValue);
                    break;
            }
        }

        void submit() {
            if (state == State.DRAFT) {
                state = State.REVIEW;
            } else {
                throw new IllegalStateException("Cannot submit from state: " + state);
            }
        }

        void publish() {
            if (state == State.REVIEW) {
                state = State.PUBLISHED;
            } else {
                throw new IllegalStateException("Cannot publish from state: " + state);
            }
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

        State getState() {
            return state;
        }

        List<Integer> getVersionNumbers() {
            return versions.stream().map(Version::getNumber).collect(Collectors.toList());
        }
    }

    private static class Version {
        private final int number;
        private final String headline;
        private final String body;
        private final String contact;
        private final Map<String, String> customCopy;

        Version(int number, String headline, String body, String contact, Map<String, String> customCopy) {
            this.number = number;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customCopy = new HashMap<>(customCopy);
        }

        int getNumber() {
            return number;
        }
    }

    private static class Validator {
        static void validateFields(String headline, String body, String contact) {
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

        static void validateIfUpdatedFieldIsCritical(String fieldKey, String newValue, Release release) {
            if (release.getState() == State.PUBLISHED) {
                throw new IllegalStateException("Cannot update fields in PUBLISHED state");
            }
            if ((fieldKey.equals("headline") && !Objects.equals(newValue, release.headline)) ||
                (fieldKey.equals("body") && !Objects.equals(newValue, release.body)) ||
                (fieldKey.equals("contact") && !Objects.equals(newValue, release.contact))) {
                validateFields(newValue, newValue, newValue);
            }
        }
    }

    private static class PlaceholderEngine {
        static String render(String templateText, Release release) {
            StringBuilder renderedText = new StringBuilder(templateText);
            for (Map.Entry<String, String> entry : release.custom.entrySet()) {
                String placeholder = "${" + entry.getKey() + "}";
                int index = renderedText.indexOf(placeholder);
                while (index != -1) {
                    renderedText.replace(index, index + placeholder.length(), entry.getValue());
                    index = renderedText.indexOf(placeholder, index + entry.getValue().length());
                }
            }
            return renderedText.toString();
        }
    }

    private enum State {
        DRAFT, REVIEW, PUBLISHED
    }
}