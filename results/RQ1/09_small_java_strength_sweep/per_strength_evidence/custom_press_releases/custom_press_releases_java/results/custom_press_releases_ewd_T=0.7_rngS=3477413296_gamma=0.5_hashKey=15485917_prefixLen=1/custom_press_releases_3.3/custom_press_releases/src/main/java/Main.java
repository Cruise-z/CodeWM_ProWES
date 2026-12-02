import java.util.*;
import java.util.stream.Collectors;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class Main {
    public static class Store {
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
            return "T" + templateSeq++;
        }

        public String nextReleaseId() {
            return "R" + releaseSeq++;
        }

        public void addTemplate(Template template) {
            templates.put(template.id, template);
        }

        public void addRelease(Release release) {
            releases.put(release.id, release);
        }

        public Optional<Template> getTemplateById(String id) {
            return Optional.ofNullable(templates.get(id));
        }

        public Optional<Release> getReleaseById(String id) {
            return Optional.ofNullable(releases.get(id));
        }

        public List<String> searchReleasesByTags(Set<String> tags, boolean matchAll) {
            if (matchAll) {
                return releases.values().stream()
                        .filter(release -> release.tags.containsAll(tags))
                        .map(Release::getId)
                        .collect(Collectors.toList());
            } else {
                return releases.values().stream()
                        .filter(release -> release.tags.stream().anyMatch(tags::contains))
                        .map(Release::getId)
                        .collect(Collectors.toList());
            }
        }
    }

    public static class Template {
        private String id;
        private String name;
        private String text;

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

    public static class Release {
        private String id;
        private String templateId;
        private String headline;
        private String body;
        private String contact;
        private Map<String, String> custom;
        private Set<String> tags;
        private State state;
        private List<Version> versions;
        private int nextVersionNumber;

        public Release(String id, String templateId, String headline, String body, String contact, Map<String, String> custom, Set<String> tags) {
            this.id = id;
            this.templateId = templateId;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = custom;
            this.tags = tags;
            this.state = State.DRAFT;
            this.versions = new ArrayList<>();
            this.nextVersionNumber = 1;
            snapshot();
        }

        public void updateHeadline(String headline) {
            this.headline = headline;
        }

        public void updateBody(String body) {
            this.body = body;
        }

        public void updateContact(String contact) {
            this.contact = contact;
        }

        public void updateCustomField(String key, String value) {
            custom.put(key, value);
        }

        public void setTags(Set<String> tags) {
            this.tags = tags;
        }

        public void transition(State newState) {
            switch (newState) {
                case REVIEW:
                    if (state == State.DRAFT) {
                        state = State.REVIEW;
                    } else {
                        throw new IllegalStateException("Cannot transition from " + state + " to " + newState);
                    }
                    break;
                case PUBLISHED:
                    if (state == State.REVIEW) {
                        state = State.PUBLISHED;
                    } else {
                        throw new IllegalStateException("Cannot transition from " + state + " to " + newState);
                    }
                    break;
                default:
                    throw new IllegalArgumentException("Invalid state transition");
            }
        }

        public String getId() {
            return id;
        }

        public String getTemplateId() {
            return templateId;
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

        public Map<String, String> getCustom() {
            return custom;
        }

        public Set<String> getTags() {
            return tags;
        }

        public State getState() {
            return state;
        }

        public List<Integer> getVersionNumbers() {
            return versions.stream()
                    .map(Version::getNumber)
                    .collect(Collectors.toList());
        }

        public void snapshot() {
            Version version = new Version(nextVersionNumber++, headline, body, contact, new HashMap<>(custom));
            versions.add(version);
        }

        @Override
        public String toString() {
            return "Release{" +
                    "headline='" + headline + '\'' +
                    ", body='" + body + '\'' +
                    ", contact='" + contact + '\'' +
                    ", custom=" + custom +
                    ", tags=" + tags +
                    ", state=" + state +
                    ", versions=" + versions +
                    '}';
        }
    }

    public static class Version {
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
            this.customCopy = customCopy;
        }

        public int getNumber() {
            return number;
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

    public static class Validator {
        public static void validateFields(String headline, String body, String contact) {
            if (headline == null || headline.isBlank()) {
                throw new IllegalArgumentException("Headline cannot be null or blank");
            }
            if (body == null || body.isBlank()) {
                throw new IllegalArgumentException("Body cannot be null or blank");
            }
            if (contact == null || contact.isBlank()) {
                throw new IllegalArgumentException("Contact cannot be null or blank");
            }
        }
    }

    public static class PlaceholderEngine {
        public static String render(String templateText, Release release) {
            String result = templateText.replaceAll("\\{headline}", release.getHeadline())
                                       .replaceAll("\\{body}", release.getBody())
                                       .replaceAll("\\{contact}", release.getContact());

            for (Map.Entry<String, String> entry : release.getCustom().entrySet()) {
                result = result.replaceAll("\\{" + entry.getKey() + "\\}", entry.getValue());
            }
            return result;
        }
    }

    public static enum State {
        DRAFT, REVIEW, PUBLISHED
    }

    private static Store store = new Store();

    public static void main(String[] args) {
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

    public static String apiCreateRelease(
            String headline, 
            String body, 
            String contact, 
            Map<String, String> custom, 
            String templateId, 
            Set<String> tags) {
        
        Validator.validateFields(headline, body, contact);
        String releaseId = store.nextReleaseId();
        Release release = new Release(releaseId, templateId, headline, body, contact, custom, tags);
        store.addRelease(release);
        return releaseId;
    }

    public static String apiRenderPlainText(String releaseId) {
        return store.getReleaseById(releaseId)
                   .flatMap(release -> store.getTemplateById(release.getTemplateId())
                                           .map(template -> PlaceholderEngine.render(template.getText(), release)))
                   .orElseThrow(() -> new IllegalArgumentException("Release or template not found"));
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = store.getReleaseById(releaseId)
                              .orElseThrow(() -> new IllegalArgumentException("Release not found"));
        switch (fieldKey) {
            case "headline":
                release.updateHeadline(newValue);
                break;
            case "body":
                release.updateBody(newValue);
                break;
            case "contact":
                release.updateContact(newValue);
                break;
            default:
                release.updateCustomField(fieldKey, newValue);
                break;
        }
        release.snapshot();
    }

    public static void apiSubmit(String releaseId) {
        Release release = store.getReleaseById(releaseId)
                              .orElseThrow(() -> new IllegalArgumentException("Release not found"));
        release.transition(State.REVIEW);
    }

    public static void apiPublish(String releaseId) {
        Release release = store.getReleaseById(releaseId)
                              .orElseThrow(() -> new IllegalArgumentException("Release not found"));
        release.transition(State.PUBLISHED);
    }

    public static String apiGetState(String releaseId) {
        return store.getReleaseById(releaseId)
                   .map(Release::getState)
                   .map(Enum::toString)
                   .orElseThrow(() -> new IllegalArgumentException("Release not found"));
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        return store.getReleaseById(releaseId)
                   .map(Release::getVersionNumbers)
                   .orElseThrow(() -> new IllegalArgumentException("Release not found"));
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return store.searchReleasesByTags(tags, matchAll);
    }
}