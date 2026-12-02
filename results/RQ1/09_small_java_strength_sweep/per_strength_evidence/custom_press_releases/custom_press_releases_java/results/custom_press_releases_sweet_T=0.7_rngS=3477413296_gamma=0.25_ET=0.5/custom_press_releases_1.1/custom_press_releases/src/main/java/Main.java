import java.util.*;
import java.util.stream.Collectors;

class Main {
    private static final Store store = new Store();

    public static void main(String[] args) {
        store.reset();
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
        if (release.state != State.DRAFT && release.state != State.REVIEW) {
            throw new IllegalStateException("Cannot update fields in PUBLISHED state");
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
        if (release.state != State.DRAFT) {
            throw new IllegalStateException("Can only submit from DRAFT state");
        }
        release.state = State.REVIEW;
    }

    public static void apiPublish(String releaseId) {
        Release release = store.getRelease(releaseId);
        if (release.state != State.REVIEW) {
            throw new IllegalStateException("Can only publish from REVIEW state");
        }
        release.state = State.PUBLISHED;
    }

    public static String apiGetState(String releaseId) {
        return store.getRelease(releaseId).state.name();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        return store.getRelease(releaseId).versions.stream()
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

        public String nextTemplateId() {
            return "T" + (++templateSeq);
        }

        public String nextReleaseId() {
            return "R" + (++releaseSeq);
        }

        public String createTemplate(String name, String templateText) {
            String templateId = nextTemplateId();
            templates.put(templateId, new Template(templateId, name, templateText));
            return templateId;
        }

        public String createRelease(String headline, String body, String contact, Map<String, String> custom, String templateId, Set<String> tags) {
            String releaseId = nextReleaseId();
            Release release = new Release(releaseId, templateId, headline, body, contact, custom, tags);
            release.snapshot();
            releases.put(releaseId, release);
            return releaseId;
        }

        public Template getTemplate(String templateId) {
            return templates.get(templateId);
        }

        public Release getRelease(String releaseId) {
            return releases.get(releaseId);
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
        public int nextVersionNumber = 1;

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
        }

        public void snapshot() {
            Map<String, String> customCopy = new HashMap<>(custom);
            versions.add(new Version(nextVersionNumber++, headline, body, contact, customCopy));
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
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customCopy = new HashMap<>(customCopy);
        }
    }

    private static class Validator {
        public static void validateFields(String headline, String body, String contact) {
            if (headline == null || headline.trim().isEmpty()) {
                throw new IllegalArgumentException("Headline cannot be null or empty");
            }
            if (body == null || body.trim().isEmpty()) {
                throw new IllegalArgumentException("Body cannot be null or empty");
            }
            if (contact == null || contact.trim().isEmpty()) {
                throw new IllegalArgumentException("Contact cannot be null or empty");
            }
        }
    }

    private static class PlaceholderEngine {
        public static String render(String templateText, Release release) {
            Map<String, String> context = new HashMap<>(release.custom);
            context.put("headline", release.headline);
            context.put("body", release.body);
            context.put("contact", release.contact);
            return templateText.replaceAll("\\{\\{(\\w+)\\}\\}", matcher -> {
                String key = matcher.group(1);
                return context.getOrDefault(key, matcher.group(0));
            });
        }
    }

    private enum State {
        DRAFT, REVIEW, PUBLISHED
    }
}