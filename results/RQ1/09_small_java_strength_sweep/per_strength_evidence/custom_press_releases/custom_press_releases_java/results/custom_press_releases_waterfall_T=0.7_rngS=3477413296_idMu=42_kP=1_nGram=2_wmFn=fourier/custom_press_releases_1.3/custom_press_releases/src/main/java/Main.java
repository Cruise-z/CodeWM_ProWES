import java.util.*;
import org.junit.jupiter.api.*;

public class Main {

    private static final Store store = new Store();

    public static void main(String[] args) {
        resetInMemoryStore();
    }

    public static void resetInMemoryStore() {
        store.reset();
    }

    public static String apiCreateTemplate(String name, String templateText) {
        return store.createTemplate(name, templateText);
    }

    public static String apiCreateRelease(
            String headline, 
            String body, 
            String contact, 
            Map<String, String> customFields, 
            String templateId, 
            Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        return store.createRelease(headline, body, contact, customFields, templateId, tags);
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = store.getRelease(releaseId);
        Template template = store.getTemplate(release.templateId);
        return PlaceholderEngine.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = store.getRelease(releaseId);
        Validator.validateIfUpdatedFieldIsCritical(fieldKey, newValue, release.headline, release.body, release.contact);
        release.updateField(fieldKey, newValue);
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
        Release release = store.getRelease(releaseId);
        return release.state.name();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        Release release = store.getRelease(releaseId);
        List<Integer> versionNumbers = new ArrayList<>();
        for (Version version : release.versions) {
            versionNumbers.add(version.number);
        }
        return versionNumbers;
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return store.searchReleasesByTags(tags, matchAll);
    }

    static class Store {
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
            return "TEMPLATE_" + templateSeq++;
        }

        public String nextReleaseId() {
            return "RELEASE_" + releaseSeq++;
        }

        public String createTemplate(String name, String templateText) {
            String templateId = nextTemplateId();
            templates.put(templateId, new Template(templateId, name, templateText));
            return templateId;
        }

        public String createRelease(
                String headline, 
                String body, 
                String contact, 
                Map<String, String> customFields, 
                String templateId, 
                Set<String> tags) {
            String releaseId = nextReleaseId();
            Release release = new Release(releaseId, templateId, headline, body, contact, customFields, tags);
            releases.put(releaseId, release);
            return releaseId;
        }

        public Template getTemplate(String templateId) {
            return templates.get(templateId);
        }

        public Release getRelease(String releaseId) {
            return releases.get(releaseId);
        }

        public List<String> searchReleasesByTags(Set<String> tags, boolean matchAll) {
            List<String> matchingReleases = new ArrayList<>();
            for (Map.Entry<String, Release> entry : releases.entrySet()) {
                Release release = entry.getValue();
                if (matchAll) {
                    if (release.tags.containsAll(tags)) {
                        matchingReleases.add(entry.getKey());
                    }
                } else {
                    if (!Collections.disjoint(release.tags, tags)) {
                        matchingReleases.add(entry.getKey());
                    }
                }
            }
            return matchingReleases;
        }
    }

    static class Template {
        public final String id;
        public final String name;
        public final String text;

        public Template(String id, String name, String text) {
            this.id = id;
            this.name = name;
            this.text = text;
        }
    }

    static class Release {
        public final String id;
        public final String templateId;
        public String headline;
        public String body;
        public String contact;
        public final Map<String, String> custom;
        public final Set<String> tags;
        public State state;
        public final List<Version> versions;
        public int nextVersionNumber;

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
            this.custom = custom != null ? new HashMap<>(custom) : new HashMap<>();
            this.tags = tags != null ? new HashSet<>(tags) : new HashSet<>();
            this.state = State.DRAFT;
            this.versions = new ArrayList<>();
            this.nextVersionNumber = 1;
            snapshot();
        }

        public void updateField(String fieldKey, String newValue) {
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
            }
            snapshot();
        }

        public void submit() {
            if (state == State.DRAFT) {
                state = State.REVIEW;
            } else {
                throw new IllegalStateException("Cannot submit from state " + state);
            }
        }

        public void publish() {
            if (state == State.REVIEW) {
                state = State.PUBLISHED;
            } else {
                throw new IllegalStateException("Cannot publish from state " + state);
            }
        }

        public void snapshot() {
            Version version = new Version(
                    nextVersionNumber++, 
                    headline, 
                    body, 
                    contact, 
                    new HashMap<>(custom)
            );
            versions.add(version);
        }
    }

    static class Version {
        public final int number;
        public final String headline;
        public final String body;
        public final String contact;
        public final Map<String, String> customCopy;

        public Version(int number, String headline, String body, String contact, Map<String, String> customCopy) {
            this.number = number;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customCopy = customCopy;
        }
    }

    static class Validator {
        public static void validateFields(String headline, String body, String contact) {
            if (headline == null || headline.isEmpty()) {
                throw new IllegalArgumentException("Headline cannot be null or empty");
            }
            if (body == null || body.isEmpty()) {
                throw new IllegalArgumentException("Body cannot be null or empty");
            }
            if (contact == null || contact.isEmpty()) {
                throw new IllegalArgumentException("Contact cannot be null or empty");
            }
        }

        public static void validateIfUpdatedFieldIsCritical(String fieldKey, String newValue, String currentHeadline, String currentBody, String currentContact) {
            if ("headline".equals(fieldKey) && !Objects.equals(newValue, currentHeadline)) {
                validateFields(newValue, null, null);
            } else if ("body".equals(fieldKey) && !Objects.equals(newValue, currentBody)) {
                validateFields(null, newValue, null);
            } else if ("contact".equals(fieldKey) && !Objects.equals(newValue, currentContact)) {
                validateFields(null, null, newValue);
            }
        }
    }

    static class PlaceholderEngine {
        public static String render(String templateText, Release release) {
            StringBuilder result = new StringBuilder();
            int i = 0;
            while (i < templateText.length()) {
                int placeholderStart = templateText.indexOf("${", i);
                if (placeholderStart == -1) {
                    result.append(templateText.substring(i));
                    break;
                }
                result.append(templateText, i, placeholderStart);
                int placeholderEnd = templateText.indexOf("}", placeholderStart + 2);
                if (placeholderEnd == -1) {
                    throw new IllegalArgumentException("Unclosed placeholder starting at index " + placeholderStart);
                }
                String placeholder = templateText.substring(placeholderStart + 2, placeholderEnd);
                String value = getValueForPlaceholder(placeholder, release);
                result.append(value);
                i = placeholderEnd + 1;
            }
            return result.toString();
        }

        private static String getValueForPlaceholder(String placeholder, Release release) {
            switch (placeholder) {
                case "headline":
                    return release.headline;
                case "body":
                    return release.body;
                case "contact":
                    return release.contact;
                default:
                    return release.custom.getOrDefault(placeholder, "${" + placeholder + "}");
            }
        }
    }

    enum State {
        DRAFT,
        REVIEW,
        PUBLISHED
    }
}