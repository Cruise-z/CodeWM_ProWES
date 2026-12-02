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
            String headline, 
            String body, 
            String contact, 
            Map<String, String> custom, 
            String templateId, 
            Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        return store.nextReleaseId().applyTo(release -> {
            release.templateId = templateId;
            release.headline = headline;
            release.body = body;
            release.contact = contact;
            release.custom = new HashMap<>(custom);
            release.tags = new HashSet<>(tags);
            release.state = State.DRAFT;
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
        if (!release.state.canUpdate()) {
            throw new IllegalStateException("Cannot update fields in current state: " + release.state);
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
                break;
        }
        release.snapshot();
    }

    public static void apiSubmit(String releaseId) {
        Release release = store.getRelease(releaseId);
        if (!release.state.canSubmit()) {
            throw new IllegalStateException("Cannot submit from current state: " + release.state);
        }
        release.state = State.REVIEW;
    }

    public static void apiPublish(String releaseId) {
        Release release = store.getRelease(releaseId);
        if (!release.state.canPublish()) {
            throw new IllegalStateException("Cannot publish from current state: " + release.state);
        }
        release.state = State.PUBLISHED;
    }

    public static String apiGetState(String releaseId) {
        return store.getRelease(releaseId).state.toString();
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
            String id = Integer.toString(++templateSeq);
            templates.computeIfAbsent(id, k -> new Template());
            return id;
        }

        String nextReleaseId() {
            String id = Integer.toString(++releaseSeq);
            releases.computeIfAbsent(id, k -> new Release());
            return id;
        }

        Template getTemplate(String id) {
            return templates.get(id);
        }

        Release getRelease(String id) {
            return releases.get(id);
        }

        <T> String applyTo(String id, Map<String, T> map, Consumer<T> action) {
            map.computeIfAbsent(id, k -> {
                T obj = (T) new Object();
                action.accept(obj);
                return obj;
            });
            return id;
        }

        @FunctionalInterface
        interface Consumer<T> {
            void accept(T t);
        }

        static class TemplateIdAction implements Consumer<Template> {
            private String id;

            @Override
            public void accept(Template template) {
                template.id = id;
            }
        }

        static class ReleaseIdAction implements Consumer<Release> {
            private String id;

            @Override
            public void accept(Release release) {
                release.id = id;
            }
        }

        <T> String applyTo(Consumer<T> action) {
            String id = nextTemplateId();
            action.accept((T) templates.get(id));
            return id;
        }

        <T> String nextTemplateId(Function<String, T> factory) {
            String id = Integer.toString(++templateSeq);
            templates.computeIfAbsent(id, factory);
            return id;
        }

        <T> String nextReleaseId(Function<String, T> factory) {
            String id = Integer.toString(++releaseSeq);
            releases.computeIfAbsent(id, factory);
            return id;
        }
    }

    private static class Template {
        String id;
        String name;
        String text;
    }

    private static class Release {
        String id;
        String templateId;
        String headline;
        String body;
        String contact;
        Map<String, String> custom;
        Set<String> tags;
        State state;
        List<Version> versions;
        int nextVersionNumber;

        Release() {
            custom = new HashMap<>();
            tags = new HashSet<>();
            versions = new ArrayList<>();
            nextVersionNumber = 1;
        }

        void snapshot() {
            Version version = new Version();
            version.number = nextVersionNumber++;
            version.headline = headline;
            version.body = body;
            version.contact = contact;
            version.customCopy = new HashMap<>(custom);
            versions.add(version);
        }
    }

    private static class Version {
        int number;
        String headline;
        String body;
        String contact;
        Map<String, String> customCopy;
    }

    private static class Validator {
        static void validateFields(String headline, String body, String contact) {
            validateHeadline(headline);
            validateBody(body);
            validateContact(contact);
        }

        static void validateHeadline(String headline) {
            // Add specific headline validation logic here
            if (headline == null || headline.isEmpty()) {
                throw new IllegalArgumentException("Headline cannot be null or empty");
            }
        }

        static void validateBody(String body) {
            // Add specific body validation logic here
            if (body == null || body.isEmpty()) {
                throw new IllegalArgumentException("Body cannot be null or empty");
            }
        }

        static void validateContact(String contact) {
            // Add specific contact validation logic here
            if (contact == null || contact.isEmpty()) {
                throw new IllegalArgumentException("Contact cannot be null or empty");
            }
        }
    }

    private static class PlaceholderEngine {
        static String render(String templateText, Release release) {
            StringBuilder result = new StringBuilder();
            int i = 0, start;
            while ((start = templateText.indexOf("${", i)) != -1) {
                result.append(templateText, i, start);
                int end = templateText.indexOf('}', start + 2);
                if (end == -1) {
                    throw new IllegalArgumentException("Unclosed placeholder starting at index " + start);
                }
                String key = templateText.substring(start + 2, end);
                result.append(renderPlaceholder(key, release));
                i = end + 1;
            }
            result.append(templateText.substring(i));
            return result.toString();
        }

        private static String renderPlaceholder(String key, Release release) {
            switch (key) {
                case "headline":
                    return release.headline;
                case "body":
                    return release.body;
                case "contact":
                    return release.contact;
                default:
                    return release.custom.getOrDefault(key, "${" + key + "}");
            }
        }
    }

    private enum State {
        DRAFT(true, true, false),
        REVIEW(false, true, true),
        PUBLISHED(false, false, false);

        private final boolean canUpdate;
        private final boolean canSubmit;
        private final boolean canPublish;

        State(boolean canUpdate, boolean canSubmit, boolean canPublish) {
            this.canUpdate = canUpdate;
            this.canSubmit = canSubmit;
            this.canPublish = canPublish;
        }

        boolean canUpdate() {
            return canUpdate;
        }

        boolean canSubmit() {
            return canSubmit;
        }

        boolean canPublish() {
            return canPublish;
        }
    }
}