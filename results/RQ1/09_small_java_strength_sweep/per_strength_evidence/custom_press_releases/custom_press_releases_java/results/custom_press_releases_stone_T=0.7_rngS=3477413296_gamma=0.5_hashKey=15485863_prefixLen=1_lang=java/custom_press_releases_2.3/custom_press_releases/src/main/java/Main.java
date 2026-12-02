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

    public static String apiCreateRelease(String headline, String body, String contact, Map<String, String> custom, String templateId, Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        String releaseId = Store.getInstance().nextReleaseId();
        Store.getInstance().addRelease(new Release(releaseId, templateId, headline, body, contact, custom, tags));
        return releaseId;
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = Store.getInstance().getRelease(releaseId);
        Template template = Store.getInstance().getTemplate(release.templateId);
        return PlaceholderEngine.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = Store.getInstance().getRelease(releaseId);
        if (!release.canUpdate()) {
            throw new IllegalStateException("Cannot update released press release");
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
                break;
        }
        release.snapshot();
    }

    public static void apiSubmit(String releaseId) {
        Store.getInstance().getRelease(releaseId).submit();
    }

    public static void apiPublish(String releaseId) {
        Store.getInstance().getRelease(releaseId).publish();
    }

    public static String apiGetState(String releaseId) {
        return Store.getInstance().getRelease(releaseId).state.name();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        return Store.getInstance().getRelease(releaseId).versions.stream()
                .map(version -> version.number)
                .sorted()
                .collect(Collectors.toList());
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return Store.getInstance().releases.values().stream()
                .filter(release -> matchAll ? release.tags.containsAll(tags) : !Collections.disjoint(release.tags, tags))
                .map(release -> release.id)
                .collect(Collectors.toList());
    }

    private static class Store {
        private static final Map<String, Template> templates = new HashMap<>();
        private static final Map<String, Release> releases = new HashMap<>();
        private static int templateSeq = 0;
        private static int releaseSeq = 0;

        private Store() {}

        public static void reset() {
            templates.clear();
            releases.clear();
            templateSeq = 0;
            releaseSeq = 0;
        }

        public static synchronized Store getInstance() {
            return new Store();
        }

        public String nextTemplateId() {
            Template template = new Template(Integer.toString(++templateSeq), "Unnamed", "");
            templates.put(template.id, template);
            return template.id;
        }

        public String nextReleaseId() {
            return Integer.toString(++releaseSeq);
        }

        public void addRelease(Release release) {
            releases.put(release.id, release);
        }

        public Release getRelease(String releaseId) {
            return releases.get(releaseId);
        }

        public Template getTemplate(String templateId) {
            return templates.get(templateId);
        }
    }

    private static class Template {
        public final String id;
        public final String name;
        public final String text;

        public Template(String id, String name, String text) {
            this.id = id;
            this.name = name;
            this.text = text;
        }
    }

    private static class Release {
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

        public Release(String id, String templateId, String headline, String body, String contact, Map<String, String> custom, Set<String> tags) {
            this.id = id;
            this.templateId = templateId;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = new HashMap<>(custom);
            this.tags = new HashSet<>(tags);
            this.state = State.DRAFT;
            this.versions = new ArrayList<>();
            this.nextVersionNumber = 1;
            snapshot();
        }

        public boolean canUpdate() {
            return state == State.DRAFT || state == State.REVIEW;
        }

        public void submit() {
            if (state != State.DRAFT) {
                throw new IllegalStateException("Cannot submit from state: " + state);
            }
            state = State.REVIEW;
        }

        public void publish() {
            if (state != State.REVIEW) {
                throw new IllegalStateException("Cannot publish from state: " + state);
            }
            state = State.PUBLISHED;
        }

        public void snapshot() {
            versions.add(new Version(nextVersionNumber++, headline, body, contact, custom));
        }
    }

    private static class Version {
        public final int number;
        public final String headline;
        public final String body;
        public final String contact;
        public final Map<String, String> customCopy;

        public Version(int number, String headline, String body, String contact, Map<String, String> custom) {
            this.number = number;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customCopy = new HashMap<>(custom);
        }
    }

    private static class Validator {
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

    private static class PlaceholderEngine {
        public static String render(String templateText, Release release) {
            String result = templateText;
            for (Map.Entry<String, String> entry : release.custom.entrySet()) {
                String placeholder = "${" + entry.getKey() + "}";
                result = result.replace(placeholder, entry.getValue());
            }
            return result;
        }
    }

    private enum State {
        DRAFT,
        REVIEW,
        PUBLISHED
    }
}