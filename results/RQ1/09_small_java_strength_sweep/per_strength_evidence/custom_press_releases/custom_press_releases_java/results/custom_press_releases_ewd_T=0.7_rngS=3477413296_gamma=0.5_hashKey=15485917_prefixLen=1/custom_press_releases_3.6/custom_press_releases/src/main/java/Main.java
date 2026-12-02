import java.util.*;
import java.util.stream.Collectors;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public final class Main {
    private static Store store;

    public static void main(String[] args) {
        resetInMemoryStore();
    }

    public static void resetInMemoryStore() {
        store = new Store();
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
                new HashSet<>(tags))
        );
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = store.getRelease(releaseId);
        Template template = store.getTemplate(release.templateId);
        return PlaceholderEngine.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = store.getRelease(releaseId);
        switch (fieldKey) {
            case "headline":
                Validator.validateHeadline(newValue);
                break;
            case "body":
                Validator.validateBody(newValue);
                break;
            case "contact":
                Validator.validateContact(newValue);
                break;
            default:
                break; // Allow other keys to be set without explicit validation
        }
        release.custom.put(fieldKey, newValue);
        release.snapshot();
    }

    public static void apiSubmit(String releaseId) {
        Release release = store.getRelease(releaseId);
        if (release.state == State.DRAFT) {
            release.state = State.REVIEW;
        } else {
            throw new IllegalStateException("Cannot submit non-DRAFT release");
        }
    }

    public static void apiPublish(String releaseId) {
        Release release = store.getRelease(releaseId);
        if (release.state == State.REVIEW) {
            release.state = State.PUBLISHED;
        } else {
            throw new IllegalStateException("Cannot publish non-REVIEW release");
        }
    }

    public static String apiGetState(String releaseId) {
        return store.getRelease(releaseId).state.name();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        return store.getRelease(releaseId).getVersionNumbers();
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return store.searchReleasesByTags(tags, matchAll);
    }

    private static class Store {
        private Map<String, Template> templates;
        private Map<String, Release> releases;
        private int templateSeq;
        private int releaseSeq;

        Store() {
            templates = new HashMap<>();
            releases = new HashMap<>();
            templateSeq = 0;
            releaseSeq = 0;
        }

        void reset() {
            templates.clear();
            releases.clear();
            templateSeq = 0;
            releaseSeq = 0;
        }

        String nextTemplateId() {
            templateSeq += 1;
            return "tpl-" + templateSeq;
        }

        String nextReleaseId() {
            releaseSeq += 1;
            return "rel-" + releaseSeq;
        }

        String createTemplate(Template template) {
            templates.put(template.id, template);
            return template.id;
        }

        String createRelease(Release release) {
            releases.put(release.id, release);
            return release.id;
        }

        Template getTemplate(String templateId) {
            return templates.get(templateId);
        }

        Release getRelease(String releaseId) {
            return releases.get(releaseId);
        }

        List<String> searchReleasesByTags(Set<String> tags, boolean matchAll) {
            if (matchAll) {
                return releases.values().stream()
                    .filter(release -> release.tags.containsAll(tags))
                    .map(release -> release.id)
                    .collect(Collectors.toList());
            } else {
                return releases.values().stream()
                    .filter(release -> release.tags.stream()
                        .anyMatch(tags::contains))
                    .map(release -> release.id)
                    .collect(Collectors.toList());
            }
        }
    }

    private static class Template {
        String id;
        String name;
        String text;

        Template(String id, String name, String text) {
            this.id = id;
            this.name = name;
            this.text = text;
        }

        @Override
        public String toString() {
            return "Template{" +
                    "id='" + id + '\'' +
                    ", name='" + name + '\'' +
                    ", text='" + text + '\'' +
                    '}';
        }
    }

    private static class Release {
        String id;
        String templateId;
        String headline;
        String body;
        String contact;
        Map<String, String> custom;
        Set<String> tags;
        State state;
        List<Version> versions;
        int nextVersionNumber;

        Release(String id, 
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
            this.custom = Objects.requireNonNull(custom);
            this.templateId = Objects.requireNonNull(templateId);
            this.tags = Objects.requireNonNull(tags);
            this.state = State.DRAFT;
            this.versions = new ArrayList<>();
            this.nextVersionNumber = 0;
            snapshot();
        }

        List<Integer> getVersionNumbers() {
            return versions.stream()
                .map(version -> version.number)
                .collect(Collectors.toList());
        }

        void snapshot() {
            nextVersionNumber += 1;
            Map<String, String> customCopy = new HashMap<>(custom);
            Version version = new Version(
                nextVersionNumber, 
                headline, 
                body, 
                contact, 
                customCopy);
            versions.add(version);
        }

        @Override
        public String toString() {
            return "Release{" +
                    "id='" + id + '\'' +
                    ", templateId='" + templateId + '\'' +
                    ", headline='" + headline + '\'' +
                    ", body='" + body + '\'' +
                    ", contact='" + contact + '\'' +
                    ", custom=" + custom +
                    ", tags=" + tags +
                    ", state=" + state +
                    ", versions=" + versions +
                    '}';
        }
    }

    private static class Version {
        int number;
        String headline;
        String body;
        String contact;
        Map<String, String> customCopy;

        Version(int number, 
                String headline, 
                String body, 
                String contact, 
                Map<String, String> customCopy) {
            this.number = number;
            this.headline = Objects.requireNonNull(headline);
            this.body = Objects.requireNonNull(body);
            this.contact = Objects.requireNonNull(contact);
            this.customCopy = Objects.requireNonNull(customCopy);
        }

        @Override
        public String toString() {
            return "Version{" +
                    "number=" + number +
                    ", headline='" + headline + '\'' +
                    ", body='" + body + '\'' +
                    ", contact='" + contact + '\'' +
                    ", customCopy=" + customCopy +
                    '}';
        }
    }

    private static class Validator {
        static void validateFields(String headline, String body, String contact) {
            validateHeadline(headline);
            validateBody(body);
            validateContact(contact);
        }

        static void validateHeadline(String headline) {
            if (headline == null || headline.isBlank()) {
                throw new IllegalArgumentException("Headline cannot be null or blank");
            }
        }

        static void validateBody(String body) {
            if (body == null || body.isBlank()) {
                throw new IllegalArgumentException("Body cannot be null or blank");
            }
        }

        static void validateContact(String contact) {
            if (contact == null || contact.isBlank()) {
                throw new IllegalArgumentException("Contact cannot be null or blank");
            }
        }
    }

    private static class PlaceholderEngine {
        static String render(String templateText, Release release) {
            String result = templateText;
            result = result.replace("${headline}", release.headline);
            result = result.replace("${body}", release.body);
            result = result.replace("${contact}", release.contact);
            result = result.replace("${custom.", "${");
            result = result.chars()
                .mapToObj(c -> Character.toString((char) c))
                .map(s -> s.matches("\\$\\{[a-zA-Z0-9._]*\\}") ? replacePlaceholder(release.custom, s) : s)
                .collect(Collectors.joining());
            result = result.replace("${", "${custom.");
            return result;
        }

        private static String replacePlaceholder(Map<String, String> custom, String placeholder) {
            String key = placeholder.replace("${", "").replace("}", "");
            if (!key.startsWith("custom.")) {
                return placeholder;
            }
            String actualKey = key.substring(7);
            if (!custom.containsKey(actualKey)) {
                return placeholder;
            }
            return custom.get(actualKey);
        }
    }

    public static enum State {
        DRAFT, 
        REVIEW, 
        PUBLISHED
    }
}