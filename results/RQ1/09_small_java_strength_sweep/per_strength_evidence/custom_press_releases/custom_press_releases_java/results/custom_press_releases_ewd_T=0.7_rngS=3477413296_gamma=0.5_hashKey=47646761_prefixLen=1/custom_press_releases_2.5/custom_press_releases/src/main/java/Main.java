
import java.util.*;
import org.junit.jupiter.api.Assertions;

public class Main {

    private static final Store store = new Store();
    
    public static void main(String[] args) {
        store.reset();
    }

    public static void resetInMemoryStore() {
        store.reset();
    }

    public static String apiCreateTemplate(String name, String templateText) {
        Template template = new Template(store.nextTemplateId(), name, templateText);
        store.templates.put(template.id, template);
        return template.id;
    }

    public static String apiCreateRelease(
            String headline, 
            String body, 
            String contact, 
            Map<String, String> customFields, 
            String templateId, 
            Set<String> tags) {
        
        Validator.validateFields(headline, body, contact);
        Release release = new Release(
            store.nextReleaseId(), 
            templateId, 
            headline, 
            body, 
            contact, 
            customFields, 
            tags);
        store.releases.put(release.id, release);
        release.snapshot();
        return release.id;
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = store.releases.get(releaseId);
        Template template = store.templates.get(release.templateId);
        return PlaceholderEngine.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = store.releases.get(releaseId);
        if (release.state != State.DRAFT && release.state != State.REVIEW) {
            throw new IllegalArgumentException("Cannot update release in PUBLISHED state.");
        }
        switch (fieldKey) {
            case "headline":
                Validator.validateFields(newValue, release.body, release.contact);
                release.headline = newValue;
                break;
            case "body":
                Validator.validateFields(release.headline, newValue, release.contact);
                release.body = newValue;
                break;
            case "contact":
                Validator.validateFields(release.headline, release.body, newValue);
                release.contact = newValue;
                break;
            default:
                release.custom.put(fieldKey, newValue);
        }
        release.snapshot();
    }

    public static void apiSubmit(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release.state == State.DRAFT) {
            release.state = State.REVIEW;
        } else {
            throw new IllegalStateException("Invalid transition from " + release.state + " to REVIEW");
        }
    }

    public static void apiPublish(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release.state == State.REVIEW) {
            release.state = State.PUBLISHED;
        } else {
            throw new IllegalStateException("Invalid transition from " + release.state + " to PUBLISHED");
        }
    }

    public static String apiGetState(String releaseId) {
        return store.releases.get(releaseId).state.toString();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        return store.releases.get(releaseId).versions.stream()
                .map(version -> version.number)
                .toList();
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return store.releases.values().stream()
                .filter(release -> matchTags(release.tags, tags, matchAll))
                .map(release -> release.id)
                .toList();
    }

    private static boolean matchTags(Set<String> releaseTags, Set<String> searchTags, boolean matchAll) {
        if (matchAll) {
            return releaseTags.containsAll(searchTags);
        } else {
            return !Collections.disjoint(releaseTags, searchTags);
        }
    }

    static class Store {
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
            return Integer.toString(++templateSeq);
        }

        String nextReleaseId() {
            return Integer.toString(++releaseSeq);
        }
    }

    static class Template {
        final String id;
        final String name;
        final String text;

        Template(String id, String name, String text) {
            this.id = id;
            this.name = name;
            this.text = text;
        }
    }

    static class Release {
        final String id;
        final String templateId;
        String headline;
        String body;
        String contact;
        final Map<String, String> custom;
        final Set<String> tags;
        State state;
        final List<Version> versions;
        int nextVersionNumber = 1;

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
            snapshot();
        }

        void snapshot() {
            Version version = new Version(
                    nextVersionNumber++, 
                    headline, 
                    body, 
                    contact, 
                    new HashMap<>(custom));
            versions.add(version);
        }
    }

    static class Version {
        final int number;
        final String headline;
        final String body;
        final String contact;
        final Map<String, String> customCopy;

        Version(int number, String headline, String body, String contact, Map<String, String> customCopy) {
            this.number = number;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customCopy = Map.copyOf(customCopy);
        }
    }

    static class Validator {
        static void validateFields(String headline, String body, String contact) {
            // Add validation logic here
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
    }

    static class PlaceholderEngine {
        static String render(String templateText, Release release) {
            Map<String, String> allFields = new HashMap<>();
            allFields.put("headline", release.headline);
            allFields.put("body", release.body);
            allFields.put("contact", release.contact);
            allFields.putAll(release.custom);
            
            StringBuilder result = new StringBuilder();
            int placeholderStart = -1;
            for (int i = 0; i < templateText.length(); ++i) {
                char c = templateText.charAt(i);
                if (c == '{') {
                    placeholderStart = i + 1;
                } else if (c == '}') {
                    if (placeholderStart >= 0) {
                        String key = templateText.substring(placeholderStart, i);
                        String value = allFields.get(key);
                        if (value != null) {
                            result.append(value);
                        } else {
                            result.append(templateText, placeholderStart - 1, i + 1);
                        }
                        placeholderStart = -1;
                    }
                } else if (placeholderStart == -1) {
                    result.append(c);
                }
            }
            if (placeholderStart >= 0) {
                result.append(templateText.substring(placeholderStart - 1));
            }
            return result.toString();
        }
    }

    static enum State {
        DRAFT, REVIEW, PUBLISHED
    }
}