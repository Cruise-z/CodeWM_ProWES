import java.util.*;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {
        resetInMemoryStore();
    }

    public static void resetInMemoryStore() {
        store.reset();
    }

    public static String apiCreateTemplate(String name, String templateText) {
        return store.nextTemplateId().applyTo(template -> {
            template.name = name;
            template.text = templateText;
        });
    }

    public static String apiCreateRelease(
            String headline, String body, String contact,
            Map<String, String> custom, String templateId, Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        return store.nextReleaseId().applyTo(release -> {
            release.templateId = templateId;
            release.headline = headline;
            release.body = body;
            release.contact = contact;
            release.custom = custom;
            release.tags = tags;
            release.snapshot();
        });
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = store.getRelease(releaseId);
        Template template = store.getTemplate(release.templateId);
        return PlaceholderEngine.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = store.getRelease(releaseId);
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
        if (release.state == State.DRAFT) {
            release.state = State.REVIEW;
        } else {
            throw new IllegalStateException("Cannot submit from state: " + release.state);
        }
    }

    public static void apiPublish(String releaseId) {
        Release release = store.getRelease(releaseId);
        if (release.state == State.REVIEW) {
            release.state = State.PUBLISHED;
        } else {
            throw new IllegalStateException("Cannot publish from state: " + release.state);
        }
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

    private static final Store store = new Store();

    private static class Store {
        private final Map<String, Template> templates = new HashMap<>();
        private final Map<String, Release> releases = new HashMap<>();
        private int templateSeq = 0;
        private int releaseSeq = 0;

        void reset() {
            templates.clear();
            releases.clear();
            templateSeq = 0;
            releaseSeq = 0;
        }

        String nextTemplateId() {
            String id = "T" + (++templateSeq);
            templates.put(id, new Template(id));
            return id;
        }

        String nextReleaseId() {
            String id = "R" + (++releaseSeq);
            releases.put(id, new Release(id));
            return id;
        }

        Template getTemplate(String id) {
            Template template = templates.get(id);
            if (template == null) {
                throw new NoSuchElementException("Template not found: " + id);
            }
            return template;
        }

        Release getRelease(String id) {
            Release release = releases.get(id);
            if (release == null) {
                throw new NoSuchElementException("Release not found: " + id);
            }
            return release;
        }

        <T> String applyTo(T item, ConsumerWithException<T> consumer) {
            try {
                consumer.accept(item);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
            return item instanceof Template ? ((Template) item).id : ((Release) item).id;
        }

        @FunctionalInterface
        interface ConsumerWithException<T> {
            void accept(T t) throws Exception;
        }
    }

    private static class Template {
        String id;
        String name;
        String text;

        Template(String id) {
            this.id = id;
        }
    }

    private static class Release {
        String id;
        String templateId;
        String headline;
        String body;
        String contact;
        Map<String, String> custom = new HashMap<>();
        Set<String> tags = new HashSet<>();
        State state = State.DRAFT;
        List<Version> versions = new ArrayList<>();
        int nextVersionNumber = 0;

        void snapshot() {
            Version version = new Version(nextVersionNumber++, headline, body, contact, custom);
            versions.add(version);
        }

        Release(String id) {
            this.id = id;
        }
    }

    private static class Version {
        int number;
        String headline;
        String body;
        String contact;
        Map<String, String> customCopy;

        Version(int number, String headline, String body, String contact, Map<String, String> custom) {
            this.number = number;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customCopy = new HashMap<>(custom);
        }
    }

    private static class Validator {
        static void validateFields(String headline, String body, String contact) {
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

    private static class PlaceholderEngine {
        static String render(String templateText, Release release) {
            StringBuilder rendered = new StringBuilder();
            int i = 0;
            while (i < templateText.length()) {
                if (templateText.startsWith("${", i)) {
                    int end = templateText.indexOf('}', i + 2);
                    if (end != -1) {
                        String key = templateText.substring(i + 2, end);
                        String value = release.custom.getOrDefault(key, "${" + key + "}");
                        rendered.append(value);
                        i = end + 1;
                    } else {
                        rendered.append("${");
                        i += 2;
                    }
                } else {
                    rendered.append(templateText.charAt(i));
                    i++;
                }
            }
            return rendered.toString();
        }
    }

    private enum State {
        DRAFT, REVIEW, PUBLISHED
    }
}