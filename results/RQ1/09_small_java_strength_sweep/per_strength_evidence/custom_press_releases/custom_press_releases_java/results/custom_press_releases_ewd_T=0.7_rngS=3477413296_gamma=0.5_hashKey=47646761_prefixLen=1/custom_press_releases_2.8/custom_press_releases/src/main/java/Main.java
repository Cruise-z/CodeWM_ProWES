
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
        Release release = new Release(store.nextReleaseId(), templateId, headline, body, contact, customFields, tags);
        release.snapshot();
        store.releases.put(release.id, release);
        return release.id;
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = store.releases.get(releaseId);
        Template template = store.templates.get(release.templateId);
        return PlaceholderEngine.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = store.releases.get(releaseId);
        Validator.validateIfApplicable(fieldKey, newValue, release);
        release.updateField(fieldKey, newValue);
        release.snapshot();
    }

    public static void apiSubmit(String releaseId) {
        Release release = store.releases.get(releaseId);
        release.submit();
    }

    public static void apiPublish(String releaseId) {
        Release release = store.releases.get(releaseId);
        release.publish();
    }

    public static String apiGetState(String releaseId) {
        return store.releases.get(releaseId).state.toString();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        return store.releases.get(releaseId).getVersionNumbers();
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        List<String> matchingReleases = new ArrayList<>();
        for (Release release : store.releases.values()) {
            if ((matchAll && release.tags.containsAll(tags)) || (!matchAll && !Collections.disjoint(release.tags, tags))) {
                matchingReleases.add(release.id);
            }
        }
        return matchingReleases;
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
        private final String id;
        private final String name;
        private final String text;

        Template(String id, String name, String text) {
            this.id = id;
            this.name = name;
            this.text = text;
        }
    }

    static class Release {
        private final String id;
        private final String templateId;
        private final Set<String> tags;
        private final List<Version> versions = new ArrayList<>();
        private State state;
        private final Map<String, String> customFields;
        private int nextVersionNumber = 1;

        Release(String id, String templateId, String headline, String body, String contact, Map<String, String> customFields, Set<String> tags) {
            this.id = id;
            this.templateId = templateId;
            this.customFields = new HashMap<>(customFields);
            this.tags = new HashSet<>(tags);
            customFields.put("headline", headline);
            customFields.put("body", body);
            customFields.put("contact", contact);
            this.state = State.DRAFT;
            snapshot();
        }

        void snapshot() {
            Map<String, String> customCopy = new HashMap<>(this.customFields);
            Version newVersion = new Version(nextVersionNumber++, customCopy.get("headline"), customCopy.get("body"), customCopy.get("contact"), customCopy);
            versions.add(newVersion);
        }

        void updateField(String fieldKey, String newValue) {
            customFields.put(fieldKey, newValue);
        }

        void submit() {
            if (state == State.DRAFT) {
                state = State.REVIEW;
            } else {
                throw new IllegalStateException("Release cannot be submitted from current state.");
            }
        }

        void publish() {
            if (state == State.REVIEW) {
                state = State.PUBLISHED;
            } else {
                throw new IllegalStateException("Release cannot be published from current state.");
            }
        }

        List<Integer> getVersionNumbers() {
            List<Integer> versionNumbers = new ArrayList<>();
            for (Version version : versions) {
                versionNumbers.add(version.number);
            }
            return versionNumbers;
        }
    }

    static class Version {
        private final int number;
        private final String headline;
        private final String body;
        private final String contact;
        private final Map<String, String> customCopy;

        Version(int number, String headline, String body, String contact, Map<String, String> customFields) {
            this.number = number;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customCopy = new HashMap<>(customFields);
        }
    }

    static class Validator {
        private static void validateFields(String headline, String body, String contact) {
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

        private static void validateIfApplicable(String fieldKey, String newValue, Release release) {
            if ("headline".equals(fieldKey) || "body".equals(fieldKey) || "contact".equals(fieldKey)) {
                switch (fieldKey) {
                    case "headline":
                        validateFields(newValue, release.customFields.get("body"), release.customFields.get("contact"));
                        break;
                    case "body":
                        validateFields(release.customFields.get("headline"), newValue, release.customFields.get("contact"));
                        break;
                    case "contact":
                        validateFields(release.customFields.get("headline"), release.customFields.get("body"), newValue);
                        break;
                }
            }
            if (release.state == State.PUBLISHED) {
                throw new IllegalStateException("Fields cannot be updated in PUBLISHED state.");
            }
        }
    }

    static class PlaceholderEngine {
        private static String render(String templateText, Release release) {
            StringBuilder renderedText = new StringBuilder();
            int templateLength = templateText.length();
            int i = 0;

            while (i < templateLength) {
                char currentChar = templateText.charAt(i);
                if (currentChar == '{') {
                    int closeIndex = templateText.indexOf('}', i);
                    if (closeIndex != -1) {
                        String placeholder = templateText.substring(i + 1, closeIndex);
                        String value = release.customFields.getOrDefault(placeholder, "{" + placeholder + "}");
                        renderedText.append(value);
                        i = closeIndex + 1;
                    } else {
                        renderedText.append(currentChar);
                        i++;
                    }
                } else {
                    renderedText.append(currentChar);
                    i++;
                }
            }
            return renderedText.toString();
        }
    }

    static enum State {
        DRAFT, REVIEW, PUBLISHED
    }
}