import java.util.*;
import java.util.stream.Collectors;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class Main {
    public static void main(String[] args) {
        resetInMemoryStore();
    }

    public static void resetInMemoryStore() {
        Store.getInstance().reset();
    }

    public static String apiCreateTemplate(String name, String templateText) {
        return Store.getInstance().createTemplate(new Template(Store.getInstance().nextTemplateId(), name, templateText));
    }

    public static String apiCreateRelease(
            String headline, 
            String body, 
            String contact, 
            Map<String, String> custom, 
            String templateId, 
            Set<String> tags) {
        
        Validator.validateFields(headline, body, contact);
        Release release = new Release(
                Store.getInstance().nextReleaseId(), 
                headline, 
                body, 
                contact, 
                custom, 
                templateId, 
                tags, 
                State.DRAFT
        );
        Store.getInstance().saveRelease(release);
        return release.getId();
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = Store.getInstance().getRelease(releaseId);
        Template template = Store.getInstance().getTemplate(release.getTemplateId());
        return PlaceholderEngine.render(template.getText(), release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = Store.getInstance().getRelease(releaseId);
        if (!release.getState().equals(State.DRAFT) && !release.getState().equals(State.REVIEW)) {
            throw new IllegalStateException("Cannot update release in " + release.getState() + " state.");
        }

        switch (fieldKey) {
            case "headline":
                Validator.validateHeadline(newValue);
                release.setHeadline(newValue);
                break;
            case "body":
                Validator.validateBody(newValue);
                release.setBody(newValue);
                break;
            case "contact":
                Validator.validateContact(newValue);
                release.setContact(newValue);
                break;
            default:
                release.getCustom().put(fieldKey, newValue);
                break;
        }

        release.snapshot();
    }

    public static void apiSubmit(String releaseId) {
        Release release = Store.getInstance().getRelease(releaseId);
        if (!release.getState().equals(State.DRAFT)) {
            throw new IllegalStateException("Cannot submit release from " + release.getState() + " state.");
        }
        release.setState(State.REVIEW);
    }

    public static void apiPublish(String releaseId) {
        Release release = Store.getInstance().getRelease(releaseId);
        if (!release.getState().equals(State.REVIEW)) {
            throw new IllegalStateException("Cannot publish release from " + release.getState() + " state.");
        }
        release.setState(State.PUBLISHED);
    }

    public static String apiGetState(String releaseId) {
        return Store.getInstance().getRelease(releaseId).getState().toString();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        return Store.getInstance().getRelease(releaseId).getVersions().stream()
                .map(Version::getNumber)
                .collect(Collectors.toList());
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return Store.getInstance().getReleases().values().stream()
                .filter(release -> matchAll ? 
                        release.getTags().containsAll(tags) : 
                        !Collections.disjoint(release.getTags(), tags))
                .map(Release::getId)
                .sorted()
                .collect(Collectors.toList());
    }

    private static class Store {
        private static final Store INSTANCE = new Store();

        private Map<String, Template> templates;
        private Map<String, Release> releases;
        private int templateSeq;
        private int releaseSeq;

        private Store() {
            reset();
        }

        public static Store getInstance() {
            return INSTANCE;
        }

        public void reset() {
            templates = new HashMap<>();
            releases = new HashMap<>();
            templateSeq = 0;
            releaseSeq = 0;
        }

        public String nextTemplateId() {
            templateSeq++;
            return "T" + templateSeq;
        }

        public String nextReleaseId() {
            releaseSeq++;
            return "R" + releaseSeq;
        }

        public String createTemplate(Template template) {
            templates.put(template.getId(), template);
            return template.getId();
        }

        public void saveRelease(Release release) {
            releases.put(release.getId(), release);
        }

        public Release getRelease(String id) {
            if (!releases.containsKey(id)) {
                throw new IllegalArgumentException("Unknown release id: " + id);
            }
            return releases.get(id);
        }

        public Template getTemplate(String id) {
            if (!templates.containsKey(id)) {
                throw new IllegalArgumentException("Unknown template id: " + id);
            }
            return templates.get(id);
        }

        public Map<String, Release> getReleases() {
            return Collections.unmodifiableMap(releases);
        }
    }

    private static class Template {
        private final String id;
        private final String name;
        private final String text;

        public Template(String id, String name, String text) {
            this.id = Objects.requireNonNull(id);
            this.name = Objects.requireNonNull(name);
            this.text = Objects.requireNonNull(text);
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

    private static class Release {
        private final String id;
        private String headline;
        private String body;
        private String contact;
        private Map<String, String> custom;
        private String templateId;
        private Set<String> tags;
        private State state;
        private List<Version> versions;
        private int nextVersionNumber;

        public Release(
                String id, 
                String headline, 
                String body, 
                String contact, 
                Map<String, String> custom, 
                String templateId, 
                Set<String> tags, 
                State state) {
            this.id = Objects.requireNonNull(id);
            this.headline = Objects.requireNonNull(headline);
            this.body = Objects.requireNonNull(body);
            this.contact = Objects.requireNonNull(contact);
            this.custom = Objects.requireNonNull(custom);
            this.templateId = Objects.requireNonNull(templateId);
            this.tags = Objects.requireNonNull(tags);
            this.state = Objects.requireNonNull(state);
            this.versions = new ArrayList<>();
            this.nextVersionNumber = 0;
            snapshot();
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

        public void setHeadline(String headline) {
            this.headline = Objects.requireNonNull(headline);
        }

        public String getBody() {
            return body;
        }

        public void setBody(String body) {
            this.body = Objects.requireNonNull(body);
        }

        public String getContact() {
            return contact;
        }

        public void setContact(String contact) {
            this.contact = Objects.requireNonNull(contact);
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

        public void setState(State state) {
            this.state = Objects.requireNonNull(state);
        }

        public List<Version> getVersions() {
            return Collections.unmodifiableList(versions);
        }

        public void snapshot() {
            nextVersionNumber++;
            Version version = new Version(
                    nextVersionNumber,
                    headline,
                    body,
                    contact,
                    new HashMap<>(custom)
            );
            versions.add(version);
        }
    }

    private static class Version {
        private final int number;
        private final String headline;
        private final String body;
        private final String contact;
        private final Map<String, String> customCopy;

        public Version(int number, String headline, String body, String contact, Map<String, String> customCopy) {
            this.number = number;
            this.headline = Objects.requireNonNull(headline);
            this.body = Objects.requireNonNull(body);
            this.contact = Objects.requireNonNull(contact);
            this.customCopy = Objects.requireNonNull(customCopy);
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
            return customCopy;
        }
    }

    private static class Validator {
        private Validator() {}

        public static void validateFields(String headline, String body, String contact) {
            validateHeadline(headline);
            validateBody(body);
            validateContact(contact);
        }

        public static void validateHeadline(String headline) {
            if (headline == null || headline.trim().isEmpty()) {
                throw new IllegalArgumentException("Invalid headline");
            }
        }

        public static void validateBody(String body) {
            if (body == null || body.trim().isEmpty()) {
                throw new IllegalArgumentException("Invalid body");
            }
        }

        public static void validateContact(String contact) {
            if (contact == null || contact.trim().isEmpty()) {
                throw new IllegalArgumentException("Invalid contact");
            }
        }
    }

    private static class PlaceholderEngine {
        private PlaceholderEngine() {}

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

    public enum State {
        DRAFT,
        REVIEW,
        PUBLISHED
    }
}