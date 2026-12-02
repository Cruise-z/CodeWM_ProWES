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
            templates.put(id, new Template(id));
            return id;
        }

        String nextReleaseId() {
            String id = Integer.toString(++releaseSeq);
            releases.put(id, new Release(id));
            return id;
        }

        Template getTemplate(String id) {
            Template template = templates.get(id);
            if (template == null) {
                throw new IllegalArgumentException("Template not found: " + id);
            }
            return template;
        }

        Release getRelease(String id) {
            Release release = releases.get(id);
            if (release == null) {
                throw new IllegalArgumentException("Release not found: " + id);
            }
            return release;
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
        Map<String, String> custom;
        Set<String> tags;
        State state;
        List<Version> versions;
        int nextVersionNumber;

        Release(String id) {
            this.id = id;
            this.custom = new HashMap<>();
            this.tags = new HashSet<>();
            this.state = State.DRAFT;
            this.versions = new ArrayList<>();
            this.nextVersionNumber = 0;
        }

        void snapshot() {
            Version version = new Version(nextVersionNumber++, headline, body, contact, custom);
            versions.add(version);
        }

        boolean canUpdate() {
            return state == State.DRAFT || state == State.REVIEW;
        }

        boolean canSubmit() {
            return state == State.DRAFT;
        }

        boolean canPublish() {
            return state == State.REVIEW;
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
            validateHeadline(headline);
            validateBody(body);
            validateContact(contact);
        }

        static void validateHeadline(String headline) {
            // Example validation: headline cannot be empty
            if (headline == null || headline.isEmpty()) {
                throw new IllegalArgumentException("Headline cannot be empty");
            }
        }

        static void validateBody(String body) {
            // Example validation: body cannot be empty
            if (body == null || body.isEmpty()) {
                throw new IllegalArgumentException("Body cannot be empty");
            }
        }

        static void validateContact(String contact) {
            // Example validation: contact cannot be empty
            if (contact == null || contact.isEmpty()) {
                throw new IllegalArgumentException("Contact cannot be empty");
            }
        }
    }

    private static class PlaceholderEngine {
        static String render(String templateText, Release release) {
            StringBuilder result = new StringBuilder();
            int i = 0;
            while (i < templateText.length()) {
                int j = templateText.indexOf("${", i);
                if (j == -1) {
                    result.append(templateText.substring(i));
                    break;
                }
                result.append(templateText, i, j);
                i = j + 2;
                j = templateText.indexOf("}", i);
                if (j == -1) {
                    throw new IllegalArgumentException("Unclosed placeholder starting at index " + i);
                }
                String placeholder = templateText.substring(i, j);
                String replacement = getReplacement(placeholder, release);
                result.append(replacement != null ? replacement : "${" + placeholder + "}");
                i = j + 1;
            }
            return result.toString();
        }

        private static String getReplacement(String placeholder, Release release) {
            switch (placeholder) {
                case "headline":
                    return release.headline;
                case "body":
                    return release.body;
                case "contact":
                    return release.contact;
                default:
                    return release.custom.getOrDefault(placeholder, null);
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

    @FunctionalInterface
    private interface IdGenerator<T extends Identifiable> {
        T applyTo(Consumer<T> initializer);
    }

    private abstract static class Identifiable {
        abstract String getId();
    }

    private abstract static class AbstractStore<T extends Identifiable> implements IdGenerator<T> {
        abstract T createNew(String id);

        abstract void store(T item);

        @Override
        public final T applyTo(Consumer<T> initializer) {
            String id = generateNextId();
            T item = createNew(id);
            initializer.accept(item);
            store(item);
            return item;
        }

        protected abstract String generateNextId();
    }
}