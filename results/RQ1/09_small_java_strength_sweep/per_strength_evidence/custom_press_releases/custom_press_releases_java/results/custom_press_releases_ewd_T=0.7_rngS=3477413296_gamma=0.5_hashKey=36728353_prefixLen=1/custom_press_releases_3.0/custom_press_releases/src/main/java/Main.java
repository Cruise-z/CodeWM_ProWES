import java.util.*;
import java.util.stream.Collectors;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class Main {
    private static final Store STORE = new Store();
    
    public static void main(String[] args) {
        STORE.reset();
    }

    public static void resetInMemoryStore() {
        STORE.reset();
    }

    public static String apiCreateTemplate(String name, String templateText) {
        return STORE.createTemplate(new Template(STORE.nextTemplateId(), name, templateText));
    }

    public static String apiCreateRelease(String headline, String body, String contact,
                                         Map<String, String> customFields, String templateId, Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        String releaseId = STORE.nextReleaseId();
        Release release = new Release(releaseId, templateId, headline, body, contact, customFields, tags, State.DRAFT);
        STORE.saveRelease(release);
        return releaseId;
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = STORE.loadRelease(releaseId);
        Template template = STORE.loadTemplate(release.templateId);
        return PlaceholderEngine.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = STORE.loadRelease(releaseId);
        if (!release.canUpdate()) {
            throw new IllegalStateException("Cannot update fields for a published release");
        }
        switch (fieldKey) {
            case "headline":
                Validator.validateHeadline(newValue);
                release.headline = newValue;
                break;
            case "body":
                Validator.validateBody(newValue);
                release.body = newValue;
                break;
            case "contact":
                Validator.validateContact(newValue);
                release.contact = newValue;
                break;
            default:
                release.custom.put(fieldKey, newValue);
                break;
        }
        release.snapshot();
    }

    public static void apiSubmit(String releaseId) {
        Release release = STORE.loadRelease(releaseId);
        if (!release.canSubmit()) {
            throw new IllegalStateException("Cannot submit a published release");
        }
        release.state = State.REVIEW;
    }

    public static void apiPublish(String releaseId) {
        Release release = STORE.loadRelease(releaseId);
        if (!release.canPublish()) {
            throw new IllegalStateException("Cannot publish a release that is not in REVIEW state");
        }
        release.state = State.PUBLISHED;
    }

    public static String apiGetState(String releaseId) {
        return STORE.loadRelease(releaseId).state.toString();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        return STORE.loadRelease(releaseId).getVersionNumbers();
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return STORE.searchReleases(tags, matchAll);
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
            return String.format("template_%d", ++templateSeq);
        }

        public String createTemplate(Template template) {
            templates.put(template.id, template);
            return template.id;
        }

        public String nextReleaseId() {
            return String.format("release_%d", ++releaseSeq);
        }

        public void saveRelease(Release release) {
            releases.put(release.id, release);
        }

        public Release loadRelease(String releaseId) {
            return releases.get(releaseId);
        }

        public Template loadTemplate(String templateId) {
            return templates.get(templateId);
        }

        public List<String> searchReleases(Set<String> tags, boolean matchAll) {
            if (tags.isEmpty()) {
                return new ArrayList<>(releases.keySet());
            }

            if (matchAll) {
                return releases.entrySet().stream()
                    .filter(entry -> entry.getValue().tags.containsAll(tags))
                    .map(Map.Entry::getKey)
                    .collect(Collectors.toList());
            } else {
                return releases.entrySet().stream()
                    .filter(entry -> !Collections.disjoint(entry.getValue().tags, tags))
                    .map(Map.Entry::getKey)
                    .collect(Collectors.toList());
            }
        }
    }

    private static class Template {
        final String id;
        final String name;
        final String text;

        private Template(String id, String name, String text) {
            this.id = Objects.requireNonNull(id);
            this.name = Objects.requireNonNull(name);
            this.text = Objects.requireNonNull(text);
        }
    }

    private static class Release {
        final String id;
        final String templateId;
        String headline;
        String body;
        String contact;
        final Map<String, String> custom;
        final Set<String> tags;
        State state;
        final List<Version> versions;
        int nextVersionNumber = 0;

        private Release(String id, String templateId, String headline, String body, String contact,
                      Map<String, String> custom, Set<String> tags, State state) {
            this.id = Objects.requireNonNull(id);
            this.templateId = Objects.requireNonNull(templateId);
            this.headline = Objects.requireNonNull(headline);
            this.body = Objects.requireNonNull(body);
            this.contact = Objects.requireNonNull(contact);
            this.custom = Objects.requireNonNull(custom);
            this.tags = Objects.requireNonNull(tags);
            this.state = Objects.requireNonNull(state);
            this.versions = new ArrayList<>();
            snapshot();
        }

        private void snapshot() {
            Map<String, String> customSnapshot = new HashMap<>(custom);
            customSnapshot.put("headline", headline);
            customSnapshot.put("body", body);
            customSnapshot.put("contact", contact);
            versions.add(new Version(++nextVersionNumber, customSnapshot));
        }

        public List<Integer> getVersionNumbers() {
            return versions.stream()
                          .map(version -> version.number)
                          .collect(Collectors.toList());
        }

        public boolean canUpdate() {
            return state == State.DRAFT || state == State.REVIEW;
        }

        public boolean canSubmit() {
            return state == State.DRAFT;
        }

        public boolean canPublish() {
            return state == State.REVIEW;
        }
    }

    private static class Version {
        final int number;
        final Map<String, String> customCopy;

        private Version(int number, Map<String, String> custom) {
            this.number = number;
            this.customCopy = new HashMap<>(custom);
        }
    }

    private static enum State {
        DRAFT,
        REVIEW,
        PUBLISHED
    }

    private static class Validator {
        public static void validateFields(String headline, String body, String contact) {
            validateHeadline(headline);
            validateBody(body);
            validateContact(contact);
        }

        private static void validateHeadline(String headline) {
            if (headline == null || headline.isBlank()) {
                throw new IllegalArgumentException("Headline cannot be empty");
            }
        }

        private static void validateBody(String body) {
            if (body == null || body.isBlank()) {
                throw new IllegalArgumentException("Body cannot be empty");
            }
        }

        private static void validateContact(String contact) {
            if (contact == null || contact.isBlank()) {
                throw new IllegalArgumentException("Contact cannot be empty");
            }
        }
    }

    private static class PlaceholderEngine {
        public static String render(String templateText, Release release) {
            String result = templateText;
            for (Map.Entry<String, String> field : release.custom.entrySet()) {
                result = result.replace("{{" + field.getKey() + "}}", field.getValue());
            }
            // Leave unknown placeholders unchanged
            return result;
        }
    }
}