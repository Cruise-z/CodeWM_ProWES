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
            Map<String, String> custom, 
            String templateId, 
            Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        return store.createRelease(headline, body, contact, custom, templateId, tags);
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = store.getRelease(releaseId);
        Template template = store.getTemplate(release.templateId);
        return PlaceholderEngine.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = store.getRelease(releaseId);
        if (!release.isEditable()) {
            throw new IllegalStateException("Cannot update fields in a PUBLISHED release.");
        }
        Validator.validateIfUpdatedField(fieldKey, newValue, release.headline, release.body, release.contact);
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

    private static class Store {
        private Map<String, Template> templates = new HashMap<>();
        private Map<String, Release> releases = new HashMap<>();
        private int templateSeq = 0;
        private int releaseSeq = 0;

        public void reset() {
            templates.clear();
            releases.clear();
            templateSeq = 0;
            releaseSeq = 0;
        }

        public String nextTemplateId() {
            return "T" + ++templateSeq;
        }

        public String nextReleaseId() {
            return "R" + ++releaseSeq;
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
                Map<String, String> custom, 
                String templateId, 
                Set<String> tags) {
            String releaseId = nextReleaseId();
            Release release = new Release(releaseId, templateId, headline, body, contact, custom, tags);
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
                if (matchAll) {
                    if (entry.getValue().tags.containsAll(tags)) {
                        matchingReleases.add(entry.getKey());
                    }
                } else {
                    if (!Collections.disjoint(entry.getValue().tags, tags)) {
                        matchingReleases.add(entry.getKey());
                    }
                }
            }
            return matchingReleases;
        }
    }

    private static class Template {
        private String id;
        private String name;
        private String text;

        public Template(String id, String name, String text) {
            this.id = id;
            this.name = name;
            this.text = text;
        }
    }

    private static class Release {
        private String id;
        private String templateId;
        private String headline;
        private String body;
        private String contact;
        private Map<String, String> custom;
        private Set<String> tags;
        private State state = State.DRAFT;
        private List<Version> versions = new ArrayList<>();
        private int nextVersionNumber = 1;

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
            this.custom = new HashMap<>(custom);
            this.tags = new HashSet<>(tags);
            snapshot();
        }

        public boolean isEditable() {
            return state == State.DRAFT || state == State.REVIEW;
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

        public void snapshot() {
            Map<String, String> customCopy = new HashMap<>(custom);
            Version version = new Version(nextVersionNumber++, headline, body, contact, customCopy);
            versions.add(version);
        }

        public void submit() {
            if (state == State.DRAFT) {
                state = State.REVIEW;
            } else {
                throw new IllegalStateException("Cannot submit a release that is not in DRAFT state.");
            }
        }

        public void publish() {
            if (state == State.REVIEW) {
                state = State.PUBLISHED;
            } else {
                throw new IllegalStateException("Cannot publish a release that is not in REVIEW state.");
            }
        }
    }

    private static class Version {
        private int number;
        private String headline;
        private String body;
        private String contact;
        private Map<String, String> customCopy;

        public Version(int number, String headline, String body, String contact, Map<String, String> customCopy) {
            this.number = number;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customCopy = new HashMap<>(customCopy);
        }
    }

    private static class Validator {
        public static void validateFields(String headline, String body, String contact) {
            if (headline == null || headline.trim().isEmpty()) {
                throw new IllegalArgumentException("Headline cannot be empty.");
            }
            if (body == null || body.trim().isEmpty()) {
                throw new IllegalArgumentException("Body cannot be empty.");
            }
            if (contact == null || contact.trim().isEmpty()) {
                throw new IllegalArgumentException("Contact cannot be empty.");
            }
        }

        public static void validateIfUpdatedField(
                String fieldKey, 
                String newValue, 
                String currentHeadline, 
                String currentBody, 
                String currentContact) {
            switch (fieldKey) {
                case "headline":
                    validateFields(newValue, currentBody, currentContact);
                    break;
                case "body":
                    validateFields(currentHeadline, newValue, currentContact);
                    break;
                case "contact":
                    validateFields(currentHeadline, currentBody, newValue);
                    break;
                default:
                    // Custom fields are assumed to be validated elsewhere or not require specific validation
                    break;
            }
        }
    }

    private static class PlaceholderEngine {
        public static String render(String templateText, Release release) {
            String result = templateText;
            result = result.replace("{headline}", release.headline);
            result = result.replace("{body}", release.body);
            result = result.replace("{contact}", release.contact);
            for (Map.Entry<String, String> entry : release.custom.entrySet()) {
                result = result.replace("{" + entry.getKey() + "}", entry.getValue());
            }
            return result;
        }
    }

    private enum State {
        DRAFT, REVIEW, PUBLISHED
    }
}