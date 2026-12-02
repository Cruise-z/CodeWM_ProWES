import java.util.*;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class Main {

    public static void main(String[] args) {
        Store.reset();
    }

    public static void resetInMemoryStore() {
        Store.reset();
    }

    public static String apiCreateTemplate(String name, String templateText) {
        return Store.getInstance().nextTemplateId();
    }

    public static String apiCreateRelease(String headline, String body, String contact,
                                         Map<String, String> customFields, String templateId,
                                         Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        return Store.getInstance().nextReleaseId();
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = Store.getInstance().getReleases().get(releaseId);
        Template template = Store.getInstance().getTemplates().get(release.getTemplateId());
        return PlaceholderEngine.render(template.getText(), release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = Store.getInstance().getReleases().get(releaseId);
        if (release.getState() == State.PUBLISHED) {
            throw new IllegalStateException("Cannot update released version");
        }
        release.getCustom().put(fieldKey, newValue);
        release.snapshot();
    }

    public static void apiSubmit(String releaseId) {
        Release release = Store.getInstance().getReleases().get(releaseId);
        if (release.getState() == State.DRAFT) {
            release.setState(State.REVIEW);
        } else {
            throw new IllegalStateException("Cannot submit non-draft release");
        }
    }

    public static void apiPublish(String releaseId) {
        Release release = Store.getInstance().getReleases().get(releaseId);
        if (release.getState() == State.REVIEW) {
            release.setState(State.PUBLISHED);
        } else {
            throw new IllegalStateException("Cannot publish non-reviewed release");
        }
    }

    public static String apiGetState(String releaseId) {
        Release release = Store.getInstance().getReleases().get(releaseId);
        return release.getState().name();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        Release release = Store.getInstance().getReleases().get(releaseId);
        List<Integer> versionNumbers = new ArrayList<>();
        for (Version version : release.getVersions()) {
            versionNumbers.add(version.getNumber());
        }
        return versionNumbers;
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        List<String> matchingReleases = new ArrayList<>();
        for (Map.Entry<String, Release> entry : Store.getInstance().getReleases().entrySet()) {
            Release release = entry.getValue();
            if (matchAll && release.getTags().containsAll(tags)) {
                matchingReleases.add(entry.getKey());
            } else if (!matchAll && !Collections.disjoint(release.getTags(), tags)) {
                matchingReleases.add(entry.getKey());
            }
        }
        return matchingReleases;
    }

    static class Store {
        private static final Map<String, Template> templates = new HashMap<>();
        private static final Map<String, Release> releases = new HashMap<>();
        private static int templateSeq = 0;
        private static int releaseSeq = 0;

        private Store() {}

        public static synchronized void reset() {
            templates.clear();
            releases.clear();
            templateSeq = 0;
            releaseSeq = 0;
        }

        public static synchronized Store getInstance() {
            return new Store();
        }

        public Map<String, Template> getTemplates() {
            return templates;
        }

        public Map<String, Release> getReleases() {
            return releases;
        }

        public synchronized String nextTemplateId() {
            Template template = new Template(Integer.toString(++templateSeq));
            templates.put(template.getId(), template);
            return template.getId();
        }

        public synchronized String nextReleaseId() {
            Release release = new Release(Integer.toString(++releaseSeq));
            releases.put(release.getId(), release);
            return release.getId();
        }
    }

    static class Template {
        private final String id;
        private final String name;
        private final String text;

        private Template(String id) {
            this.id = id;
            this.name = "";
            this.text = "";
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

    static class Release {
        private final String id;
        private String templateId;
        private String headline;
        private String body;
        private String contact;
        private Map<String, String> custom;
        private Set<String> tags;
        private State state;
        private List<Version> versions;
        private int nextVersionNumber;

        private Release(String id) {
            this.id = id;
            this.templateId = "";
            this.headline = "";
            this.body = "";
            this.contact = "";
            this.custom = new HashMap<>();
            this.tags = new HashSet<>();
            this.state = State.DRAFT;
            this.versions = new ArrayList<>();
            this.nextVersionNumber = 1;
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

        public void setState(State state) {
            this.state = state;
        }

        public List<Version> getVersions() {
            return versions;
        }

        public void snapshot() {
            Version version = new Version(nextVersionNumber++, this);
            versions.add(version);
        }
    }

    static class Version {
        private int number;
        private String headline;
        private String body;
        private String contact;
        private Map<String, String> customCopy;

        private Version(int number, Release release) {
            this.number = number;
            this.headline = release.getHeadline();
            this.body = release.getBody();
            this.contact = release.getContact();
            this.customCopy = new HashMap<>(release.getCustom());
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

    static class Validator {
        private Validator() {}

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
    }

    static class PlaceholderEngine {
        private PlaceholderEngine() {}

        public static String render(String templateText, Release release) {
            String result = templateText;
            for (Map.Entry<String, String> entry : release.getCustom().entrySet()) {
                String placeholder = "${" + entry.getKey() + "}";
                String value = entry.getValue();
                result = result.replace(placeholder, value);
            }
            return result;
        }
    }

    enum State {
        DRAFT, REVIEW, PUBLISHED
    }
}