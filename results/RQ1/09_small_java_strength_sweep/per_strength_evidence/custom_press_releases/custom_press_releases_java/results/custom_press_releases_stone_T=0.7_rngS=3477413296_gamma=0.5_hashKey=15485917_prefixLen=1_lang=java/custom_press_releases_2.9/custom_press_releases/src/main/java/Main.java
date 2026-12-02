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

    public static String apiCreateRelease(
            String headline,
            String body,
            String contact,
            Map<String, String> custom,
            String templateId,
            Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        return store.createRelease(new Release(headline, body, contact, custom, templateId, tags));
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = store.getRelease(releaseId);
        Template template = store.getTemplate(release.templateId);
        return PlaceholderEngine.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = store.getRelease(releaseId);
        if (!release.state.canModify()) {
            throw new IllegalStateException("Cannot modify released state");
        }
        switch (fieldKey) {
            case "headline":
                Validator.validateHeadline(newValue);
                release.headline = newValue;
                break;
            case "body":
                Validator.validateBody(newValue);
                release.body = newValue;
                break;
            case "contact":
                Validator.validateContact(newValue);
                release.contact = newValue;
                break;
            default:
                release.custom.put(fieldKey, newValue);
        }
        release.snapshot();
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
        return store.getRelease(releaseId).state.name();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        return store.getRelease(releaseId).versions.stream()
                .map(version -> version.number)
                .sorted()
                .collect(Collectors.toList());
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return store.releases.entrySet().stream()
                .filter(entry -> matchAll ? entry.getValue().tags.containsAll(tags) : !Collections.disjoint(entry.getValue().tags, tags))
                .map(Map.Entry::getKey)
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

        public String nextTemplateId() {
            return "template-" + templateSeq++;
        }

        public String nextReleaseId() {
            return "release-" + releaseSeq++;
        }

        public String createTemplate(String name, String templateText) {
            String templateId = nextTemplateId();
            templates.put(templateId, new Template(templateId, name, templateText));
            return templateId;
        }

        public String createRelease(Release release) {
            String releaseId = nextReleaseId();
            releases.put(releaseId, release);
            release.snapshot();
            return releaseId;
        }

        public Template getTemplate(String templateId) {
            Template template = templates.get(templateId);
            if (template == null) {
                throw new IllegalArgumentException("Template not found: " + templateId);
            }
            return template;
        }

        public Release getRelease(String releaseId) {
            Release release = releases.get(releaseId);
            if (release == null) {
                throw new IllegalArgumentException("Release not found: " + releaseId);
            }
            return release;
        }
    }

    private static class Template {
        public final String id;
        public final String name;
        public final String text;

        public Template(String id, String name, String text) {
            this.id = Objects.requireNonNull(id);
            this.name = Objects.requireNonNull(name);
            this.text = Objects.requireNonNull(text);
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

        public Release(
                String headline,
                String body,
                String contact,
                Map<String, String> custom,
                String templateId,
                Set<String> tags) {
            this.headline = Objects.requireNonNull(headline);
            this.body = Objects.requireNonNull(body);
            this.contact = Objects.requireNonNull(contact);
            this.custom = new HashMap<>(Objects.requireNonNull(custom));
            this.templateId = Objects.requireNonNull(templateId);
            this.tags = new HashSet<>(Objects.requireNonNull(tags));
            this.state = State.DRAFT;
            this.versions = new ArrayList<>();
            this.nextVersionNumber = 0;
        }

        public void snapshot() {
            Version version = new Version(
                    ++nextVersionNumber,
                    headline,
                    body,
                    contact,
                    new HashMap<>(custom)
            );
            versions.add(version);
        }

        public void submit() {
            if (state == State.DRAFT) {
                state = State.REVIEW;
            } else {
                throw new IllegalStateException("Invalid state transition: cannot submit from " + state);
            }
        }

        public void publish() {
            if (state == State.REVIEW) {
                state = State.PUBLISHED;
            } else {
                throw new IllegalStateException("Invalid state transition: cannot publish from " + state);
            }
        }
    }

    private static class Version {
        public final int number;
        public final String headline;
        public final String body;
        public final String contact;
        public final Map<String, String> customCopy;

        public Version(int number, String headline, String body, String contact, Map<String, String> customCopy) {
            this.number = number;
            this.headline = Objects.requireNonNull(headline);
            this.body = Objects.requireNonNull(body);
            this.contact = Objects.requireNonNull(contact);
            this.customCopy = new HashMap<>(Objects.requireNonNull(customCopy));
        }
    }

    private static class Validator {
        public static void validateFields(String headline, String body, String contact) {
            validateHeadline(headline);
            validateBody(body);
            validateContact(contact);
        }

        public static void validateHeadline(String headline) {
            if (headline == null || headline.isEmpty() || headline.length() > 100) {
                throw new IllegalArgumentException("Invalid headline: " + headline);
            }
        }

        public static void validateBody(String body) {
            if (body == null || body.isEmpty() || body.length() > 10000) {
                throw new IllegalArgumentException("Invalid body: " + body);
            }
        }

        public static void validateContact(String contact) {
            if (contact == null || contact.isEmpty() || contact.length() > 100) {
                throw new IllegalArgumentException("Invalid contact: " + contact);
            }
        }
    }

    private static class PlaceholderEngine {
        public static String render(String templateText, Release release) {
            String result = templateText.replace("${headline}", release.headline);
            result = result.replace("${body}", release.body);
            result = result.replace("${contact}", release.contact);
            for (Map.Entry<String, String> entry : release.custom.entrySet()) {
                result = result.replace("${" + entry.getKey() + "}", entry.getValue());
            }
            return result;
        }
    }

    private enum State {
        DRAFT(true),
        REVIEW(true),
        PUBLISHED(false);

        private final boolean canModify;

        State(boolean canModify) {
            this.canModify = canModify;
        }

        public boolean canModify() {
            return canModify;
        }
    }
}