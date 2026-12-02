import java.util.*;
import java.util.stream.Collectors;

class Main {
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

    public static String apiCreateRelease(String headline, String body, String contact, Map<String, String> custom, String templateId, Set<String> tags) {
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
        if (!release.state.canUpdate()) {
            throw new IllegalStateException("Cannot update fields in state " + release.state);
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
        Release release = store.getRelease(releaseId);
        release.state.submit();
    }

    public static void apiPublish(String releaseId) {
        Release release = store.getRelease(releaseId);
        release.state.publish();
    }

    public static String apiGetState(String releaseId) {
        Release release = store.getRelease(releaseId);
        return release.state.toString();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        Release release = store.getRelease(releaseId);
        return release.versions.stream()
                              .map(version -> version.number)
                              .collect(Collectors.toList());
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return store.releases.values().stream()
                             .filter(release -> matchAll ? release.tags.containsAll(tags) : !Collections.disjoint(release.tags, tags))
                             .map(release -> release.id)
                             .collect(Collectors.toList());
    }

    private static class Store {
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

        public String createTemplate(String name, String templateText) {
            String templateId = nextTemplateId();
            Template template = new Template(templateId, name, templateText);
            templates.put(templateId, template);
            return templateId;
        }

        public String createRelease(String headline, String body, String contact, Map<String, String> custom, String templateId, Set<String> tags) {
            String releaseId = nextReleaseId();
            Release release = new Release(releaseId, templateId, headline, body, contact, custom, tags);
            releases.put(releaseId, release);
            release.snapshot();
            return releaseId;
        }

        public Template getTemplate(String templateId) {
            return templates.get(templateId);
        }

        public Release getRelease(String releaseId) {
            return releases.get(releaseId);
        }

        public String nextTemplateId() {
            return "template-" + (++templateSeq);
        }

        public String nextReleaseId() {
            return "release-" + (++releaseSeq);
        }
    }

    private static class Template {
        final String id;
        final String name;
        final String text;

        Template(String id, String name, String text) {
            this.id = id;
            this.name = name;
            this.text = text;
        }
    }

    private static class Release {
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
        }

        void snapshot() {
            Version version = new Version(nextVersionNumber++, headline, body, contact, new HashMap<>(custom));
            versions.add(version);
        }
    }

    private static class Version {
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
            this.customCopy = new HashMap<>(customCopy);
        }
    }

    private static class Validator {
        static void validateFields(String headline, String body, String contact) {
            if (headline == null || headline.trim().isEmpty()) {
                throw new IllegalArgumentException("Headline cannot be empty");
            }
            if (body == null || body.trim().isEmpty()) {
                throw new IllegalArgumentException("Body cannot be empty");
            }
            if (contact == null || contact.trim().isEmpty()) {
                throw new IllegalArgumentException("Contact cannot be empty");
            }
        }
    }

    private static class PlaceholderEngine {
        static String render(String templateText, Release release) {
            String result = templateText;
            result = result.replace("${headline}", release.headline);
            result = result.replace("${body}", release.body);
            result = result.replace("${contact}", release.contact);
            for (Map.Entry<String, String> entry : release.custom.entrySet()) {
                result = result.replace("${" + entry.getKey() + "}", entry.getValue());
            }
            return result;
        }
    }

    private static enum State {
        DRAFT {
            @Override
            void submit() {
                this.state = REVIEW;
            }

            @Override
            boolean canUpdate() {
                return true;
            }
        },
        REVIEW {
            @Override
            void publish() {
                this.state = PUBLISHED;
            }

            @Override
            boolean canUpdate() {
                return true;
            }
        },
        PUBLISHED {
            @Override
            boolean canUpdate() {
                return false;
            }
        };

        State state;

        void submit() {
            throw new IllegalStateException("Cannot submit from state " + this);
        }

        void publish() {
            throw new IllegalStateException("Cannot publish from state " + this);
        }

        boolean canUpdate() {
            return false;
        }
    }
}