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
        return store.createRelease(headline, body, contact, custom, templateId, tags);
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = store.getRelease(releaseId);
        Template template = store.getTemplate(release.templateId);
        return PlaceholderEngine.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        store.updateField(releaseId, fieldKey, newValue);
    }

    public static void apiSubmit(String releaseId) {
        store.submit(releaseId);
    }

    public static void apiPublish(String releaseId) {
        store.publish(releaseId);
    }

    public static String apiGetState(String releaseId) {
        return store.getState(releaseId).toString();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        return store.getVersionNumbers(releaseId);
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return store.searchByAudience(tags, matchAll);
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
            return "template-" + ++templateSeq;
        }

        public String nextReleaseId() {
            return "release-" + ++releaseSeq;
        }

        public String createTemplate(String name, String text) {
            String templateId = nextTemplateId();
            templates.put(templateId, new Template(templateId, name, text));
            return templateId;
        }

        public String createRelease(String headline, String body, String contact, Map<String, String> custom, String templateId, Set<String> tags) {
            Validator.validateFields(headline, body, contact);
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

        public void updateField(String releaseId, String fieldKey, String newValue) {
            Release release = releases.get(releaseId);
            switch (fieldKey) {
                case "headline":
                    release.headline = newValue;
                    break;
                case "body":
                    release.body = newValue;
                    break;
                case "contact":
                    release.contact = newValue;
                    break;
                default:
                    release.custom.put(fieldKey, newValue);
            }
            Validator.validateFields(release.headline, release.body, release.contact);
            release.snapshot();
        }

        public void submit(String releaseId) {
            Release release = releases.get(releaseId);
            if (release.state == State.DRAFT) {
                release.state = State.REVIEW;
            } else {
                throw new IllegalArgumentException("Cannot submit from state: " + release.state);
            }
        }

        public void publish(String releaseId) {
            Release release = releases.get(releaseId);
            if (release.state == State.REVIEW) {
                release.state = State.PUBLISHED;
            } else {
                throw new IllegalArgumentException("Cannot publish from state: " + release.state);
            }
        }

        public State getState(String releaseId) {
            return releases.get(releaseId).state;
        }

        public List<Integer> getVersionNumbers(String releaseId) {
            return releases.get(releaseId).versions.stream()
                    .map(version -> version.number)
                    .collect(Collectors.toList());
        }

        public List<String> searchByAudience(Set<String> tags, boolean matchAll) {
            return releases.values().stream()
                    .filter(release -> matchAll ? release.tags.containsAll(tags) : !Collections.disjoint(release.tags, tags))
                    .map(Release::getId)
                    .collect(Collectors.toList());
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

        @Override
        public String toString() {
            return "Template{" +
                    "id='" + id + '\'' +
                    ", name='" + name + '\'' +
                    ", text='" + text + '\'' +
                    '}';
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
            versions.add(new Version(nextVersionNumber++, headline, body, contact, new HashMap<>(custom)));
        }

        @Override
        public String toString() {
            return "Release{" +
                    "id='" + id + '\'' +
                    ", templateId='" + templateId + '\'' +
                    ", headline='" + headline + '\'' +
                    ", body='" + body + '\'' +
                    ", contact='" + contact + '\'' +
                    ", custom=" + custom +
                    ", tags=" + tags +
                    ", state=" + state +
                    ", versions=" + versions +
                    ", nextVersionNumber=" + nextVersionNumber +
                    '}';
        }

        public String getId() {
            return id;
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
            this.customCopy = customCopy;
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

    private static class Validator {
        static void validateFields(String headline, String body, String contact) {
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
        static String render(String templateText, Release release) {
            StringBuilder result = new StringBuilder();
            int length = templateText.length();
            int i = 0;
            while (i < length) {
                char c = templateText.charAt(i);
                if (c == '{') {
                    int start = i + 1;
                    int end = templateText.indexOf('}', start);
                    if (end != -1) {
                        String placeholder = templateText.substring(start, end);
                        String replacement = release.custom.getOrDefault(placeholder, "{" + placeholder + "}");
                        result.append(replacement);
                        i = end + 1;
                    } else {
                        result.append(c);
                        i++;
                    }
                } else {
                    result.append(c);
                    i++;
                }
            }
            return result.toString();
        }
    }

    private enum State {
        DRAFT, REVIEW, PUBLISHED
    }
}