import java.util.*;
import java.util.stream.Collectors;
import org.junit.jupiter.api.*;

public class Main {

    public static void main(String[] args) {
        resetInMemoryStore();
    }

    public static void resetInMemoryStore() {
        Store.INSTANCE.reset();
    }

    public static String apiCreateTemplate(String name, String templateText) {
        return Store.INSTANCE.nextTemplateId();
    }

    public static String apiCreateRelease(
            String headline, 
            String body, 
            String contact, 
            Map<String, String> custom, 
            String templateId, 
            Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        return Store.INSTANCE.nextReleaseId();
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = Store.INSTANCE.releases.get(releaseId);
        Template template = Store.INSTANCE.templates.get(release.templateId);
        return PlaceholderEngine.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = Store.INSTANCE.releases.get(releaseId);
        if (!release.state.canUpdate()) {
            throw new IllegalStateException("Cannot update fields for a release in the current state.");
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
        Release release = Store.INSTANCE.releases.get(releaseId);
        if (!release.state.canSubmit()) {
            throw new IllegalStateException("Cannot submit the release in the current state.");
        }
        release.state = State.REVIEW;
    }

    public static void apiPublish(String releaseId) {
        Release release = Store.INSTANCE.releases.get(releaseId);
        if (!release.state.canPublish()) {
            throw new IllegalStateException("Cannot publish the release in the current state.");
        }
        release.state = State.PUBLISHED;
    }

    public static String apiGetState(String releaseId) {
        return Store.INSTANCE.releases.get(releaseId).state.toString();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        return Store.INSTANCE.releases.get(releaseId).versions.stream()
                .map(version -> version.number)
                .collect(Collectors.toList());
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return Store.INSTANCE.releases.entrySet().stream()
                .filter(entry -> matchAll ? entry.getValue().tags.containsAll(tags) : !entry.getValue().tags.stream().noneMatch(tags::contains))
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }

    static class Store {
        private final Map<String, Template> templates = new HashMap<>();
        private final Map<String, Release> releases = new HashMap<>();
        private int templateSeq = 0;
        private int releaseSeq = 0;

        private static final Store INSTANCE = new Store();

        private Store() {}

        void reset() {
            templates.clear();
            releases.clear();
            templateSeq = 0;
            releaseSeq = 0;
        }

        String nextTemplateId() {
            String id = String.valueOf(++templateSeq);
            templates.put(id, new Template(id, "", ""));
            return id;
        }

        String nextReleaseId() {
            String id = String.valueOf(++releaseSeq);
            releases.put(id, new Release(id));
            return id;
        }
    }

    static class Template {
        String id;
        String name;
        String text;

        Template(String id, String name, String text) {
            this.id = id;
            this.name = name;
            this.text = text;
        }
    }

    static class Release {
        String id;
        String templateId = "";
        String headline = "";
        String body = "";
        String contact = "";
        Map<String, String> custom = new HashMap<>();
        Set<String> tags = new HashSet<>();
        State state = State.DRAFT;
        List<Version> versions = new ArrayList<>();
        int nextVersionNumber = 0;

        Release(String id) {
            this.id = id;
            snapshot();
        }

        void snapshot() {
            Version version = new Version(
                    ++nextVersionNumber,
                    this.headline,
                    this.body,
                    this.contact,
                    new HashMap<>(this.custom)
            );
            versions.add(version);
        }
    }

    static class Version {
        int number;
        String headline;
        String body;
        String contact;
        Map<String, String> customCopy;

        Version(int number, String headline, String body, String contact, Map<String, String> customCopy) {
            this.number = number;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customCopy = customCopy;
        }
    }

    static class Validator {
        static void validateFields(String headline, String body, String contact) {
            validateHeadline(headline);
            validateBody(body);
            validateContact(contact);
        }

        static void validateHeadline(String headline) {
            // Example validation: headline must not be null or empty
            if (headline == null || headline.trim().isEmpty()) {
                throw new IllegalArgumentException("Headline cannot be null or empty.");
            }
        }

        static void validateBody(String body) {
            // Example validation: body must not be null or empty
            if (body == null || body.trim().isEmpty()) {
                throw new IllegalArgumentException("Body cannot be null or empty.");
            }
        }

        static void validateContact(String contact) {
            // Example validation: contact must not be null or empty
            if (contact == null || contact.trim().isEmpty()) {
                throw new IllegalArgumentException("Contact cannot be null or empty.");
            }
        }
    }

    static class PlaceholderEngine {
        static String render(String templateText, Release release) {
            String result = templateText;
            result = result.replace("${headline}", release.headline);
            result = result.replace("${body}", release.body);
            result = result.replace("${contact}", release.contact);
            for (Map.Entry<String, String> entry : release.custom.entrySet()) {
                result = result.replace("${" + entry.getKey() + "}", entry.getValue());
            }
            return result;
        }
    }

    enum State {
        DRAFT(true, true, false),
        REVIEW(false, true, true),
        PUBLISHED(false, false, false);

        boolean canUpdate;
        boolean canSubmit;
        boolean canPublish;

        State(boolean canUpdate, boolean canSubmit, boolean canPublish) {
            this.canUpdate = canUpdate;
            this.canSubmit = canSubmit;
            this.canPublish = canPublish;
        }

        boolean canUpdate() {
            return canUpdate;
        }

        boolean canSubmit() {
            return canSubmit;
        }

        boolean canPublish() {
            return canPublish;
        }
    }
}