import java.util.*;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class Main {

    public enum State {
        DRAFT, REVIEW, PUBLISHED
    }

    public static class Template {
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

    public static class Version {
        private final int number;
        private final String headline;
        private final String body;
        private final String contact;
        private final Map<String, String> customCopy;

        public Version(int number, String headline, String body, String contact, Map<String, String> custom) {
            this.number = number;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customCopy = new HashMap<>(custom);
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
            return new HashMap<>(customCopy);
        }
    }

    public static class Release {
        private final String id;
        private final String templateId;
        private final Set<String> tags;
        private final List<Version> versions;
        private State state;
        private int nextVersionNumber;

        public Release(String id, String templateId, Set<String> tags, Map<String, String> custom, String headline, String body, String contact) {
            this.id = id;
            this.templateId = templateId;
            this.tags = new HashSet<>(tags);
            this.state = State.DRAFT;
            this.nextVersionNumber = 1;
            this.versions = new ArrayList<>();
            snapshot(headline, body, contact, custom);
        }

        public String getId() {
            return id;
        }

        public String getTemplateId() {
            return templateId;
        }

        public State getState() {
            return state;
        }

        public List<Integer> getVersionNumbers() {
            List<Integer> versionNumbers = new ArrayList<>();
            for (Version version : versions) {
                versionNumbers.add(version.getNumber());
            }
            return versionNumbers;
        }

        public void snapshot(String headline, String body, String contact, Map<String, String> custom) {
            versions.add(new Version(nextVersionNumber++, headline, body, contact, custom));
        }

        public void setState(State newState) {
            switch (newState) {
                case REVIEW:
                    if (state != State.DRAFT) throw new IllegalStateException("Cannot transition to REVIEW from " + state);
                    break;
                case PUBLISHED:
                    if (state != State.REVIEW) throw new IllegalStateException("Cannot transition to PUBLISHED from " + state);
                    break;
                default:
                    throw new IllegalArgumentException("Invalid state transition");
            }
            state = newState;
        }

        public Version getVersion(int versionNumber) {
            for (Version version : versions) {
                if (version.getNumber() == versionNumber) {
                    return version;
                }
            }
            throw new IllegalArgumentException("Version not found");
        }
    }

    public static class Store {
        private final Map<String, Template> templates;
        private final Map<String, Release> releases;
        private int templateSeq;
        private int releaseSeq;

        public Store() {
            templates = new HashMap<>();
            releases = new HashMap<>();
            templateSeq = 1;
            releaseSeq = 1;
        }

        public void reset() {
            templates.clear();
            releases.clear();
            templateSeq = 1;
            releaseSeq = 1;
        }

        public String nextTemplateId() {
            return String.valueOf(templateSeq++);
        }

        public String nextReleaseId() {
            return String.valueOf(releaseSeq++);
        }

        public Template getTemplate(String templateId) {
            return templates.get(templateId);
        }

        public Release getRelease(String releaseId) {
            return releases.get(releaseId);
        }

        public void addTemplate(Template template) {
            templates.put(template.getId(), template);
        }

        public void addRelease(Release release) {
            releases.put(release.getId(), release);
        }
    }

    public static class Validator {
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

    public static class PlaceholderEngine {
        public static String render(String templateText, Release release) {
            Map<String, String> fields = release.getVersions().get(release.getVersions().size() - 1).getCustomCopy();
            for (Map.Entry<String, String> entry : fields.entrySet()) {
                templateText = templateText.replace("${" + entry.getKey() + "}", entry.getValue());
            }
            return templateText;
        }
    }

    private static Store store;

    static {
        store = new Store();
    }

    public static void main(String[] args) {
        // Initialize and reset the in-memory store
        resetInMemoryStore();
    }

    public static void resetInMemoryStore() {
        store.reset();
    }

    public static String apiCreateTemplate(String name, String templateText) {
        String templateId = store.nextTemplateId();
        Template template = new Template(templateId, name, templateText);
        store.addTemplate(template);
        return templateId;
    }

    public static String apiCreateRelease(String headline, String body, String contact, Map<String, String> customFields, String templateId, Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        String releaseId = store.nextReleaseId();
        Template template = store.getTemplate(templateId);
        if (template == null) {
            throw new IllegalArgumentException("Template not found with ID: " + templateId);
        }
        Release release = new Release(releaseId, templateId, tags, customFields, headline, body, contact);
        store.addRelease(release);
        return releaseId;
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = store.getRelease(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release not found with ID: " + releaseId);
        }
        Template template = store.getTemplate(release.getTemplateId());
        if (template == null) {
            throw new IllegalArgumentException("Template not found for release ID: " + releaseId);
        }
        return PlaceholderEngine.render(template.getText(), release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = store.getRelease(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release not found with ID: " + releaseId);
        }
        if (release.getState() == State.PUBLISHED) {
            throw new IllegalStateException("Cannot update fields in PUBLISHED state");
        }
        Map<String, String> customFields = release.getVersions().get(release.getVersions().size() - 1).getCustomCopy();
        customFields.put(fieldKey, newValue);
        Validator.validateFields(customFields.getOrDefault("headline", ""), customFields.getOrDefault("body", ""), customFields.getOrDefault("contact", ""));
        release.snapshot(customFields.get("headline"), customFields.get("body"), customFields.get("contact"), customFields);
    }

    public static void apiSubmit(String releaseId) {
        Release release = store.getRelease(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release not found with ID: " + releaseId);
        }
        release.setState(State.REVIEW);
    }

    public static void apiPublish(String releaseId) {
        Release release = store.getRelease(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release not found with ID: " + releaseId);
        }
        release.setState(State.PUBLISHED);
    }

    public static String apiGetState(String releaseId) {
        Release release = store.getRelease(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release not found with ID: " + releaseId);
        }
        return release.getState().toString();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        Release release = store.getRelease(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release not found with ID: " + releaseId);
        }
        return release.getVersionNumbers();
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        List<String> matchingReleases = new ArrayList<>();
        for (Release release : store.releases.values()) {
            if (matchAll) {
                if (release.getTags().containsAll(tags)) {
                    matchingReleases.add(release.getId());
                }
            } else {
                if (!Collections.disjoint(release.getTags(), tags)) {
                    matchingReleases.add(release.getId());
                }
            }
        }
        return matchingReleases;
    }
}