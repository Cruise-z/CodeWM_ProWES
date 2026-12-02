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
        Template template = new Template(store.nextTemplateId(), name, templateText);
        store.templates.put(template.id, template);
        return template.id;
    }

    public static String apiCreateRelease(
            String headline, String body, String contact, Map<String, String> custom, String templateId, Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        Release release = new Release(
                store.nextReleaseId(), templateId, headline, body, contact, custom, tags, State.DRAFT);
        release.snapshot();
        store.releases.put(release.id, release);
        return release.id;
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = store.releases.get(releaseId);
        Template template = store.templates.get(release.templateId);
        return PlaceholderEngine.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = store.releases.get(releaseId);
        if (!release.state.canUpdate()) {
            throw new IllegalStateException("Cannot update fields in " + release.state + " state.");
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
        Release release = store.releases.get(releaseId);
        release.state.submit();
    }

    public static void apiPublish(String releaseId) {
        Release release = store.releases.get(releaseId);
        release.state.publish();
    }

    public static String apiGetState(String releaseId) {
        return store.releases.get(releaseId).state.toString();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        return store.releases.get(releaseId).versions.stream()
                .map(version -> version.number)
                .collect(Collectors.toList());
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return store.releases.values().stream()
                .filter(release -> matchAll ? release.tags.containsAll(tags) : !Collections.disjoint(release.tags, tags))
                .map(release -> release.id)
                .sorted()
                .collect(Collectors.toList());
    }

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
            return "template-" + (++templateSeq);
        }

        String nextReleaseId() {
            return "release-" + (++releaseSeq);
        }
    }

    private static class Template {
        final String id;
        final String name;
        final String text;

        Template(String id, String name, String text) {
            this.id = Objects.requireNonNull(id);
            this.name = Objects.requireNonNull(name);
            this.text = Objects.requireNonNull(text);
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

        Release(
                String id, String templateId, String headline, String body, String contact, Map<String, String> custom,
                Set<String> tags, State initialState) {
            this.id = Objects.requireNonNull(id);
            this.templateId = Objects.requireNonNull(templateId);
            this.headline = Objects.requireNonNull(headline);
            this.body = Objects.requireNonNull(body);
            this.contact = Objects.requireNonNull(contact);
            this.custom = new HashMap<>(Objects.requireNonNull(custom));
            this.tags = new HashSet<>(Objects.requireNonNull(tags));
            this.state = Objects.requireNonNull(initialState);
            this.versions = new ArrayList<>();
        }

        void snapshot() {
            Map<String, String> customCopy = new HashMap<>(custom);
            Version version = new Version(nextVersionNumber++, headline, body, contact, customCopy);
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
            this.headline = Objects.requireNonNull(headline);
            this.body = Objects.requireNonNull(body);
            this.contact = Objects.requireNonNull(contact);
            this.customCopy = new HashMap<>(Objects.requireNonNull(customCopy));
        }
    }

    private static class Validator {
        private static void validateFields(String headline, String body, String contact) {
            validateHeadline(headline);
            validateBody(body);
            validateContact(contact);
        }

        private static void validateHeadline(String headline) {
            if (headline == null || headline.isEmpty()) {
                throw new IllegalArgumentException("Headline cannot be null or empty.");
            }
        }

        private static void validateBody(String body) {
            if (body == null || body.isEmpty()) {
                throw new IllegalArgumentException("Body cannot be null or empty.");
            }
        }

        private static void validateContact(String contact) {
            if (contact == null || contact.isEmpty()) {
                throw new IllegalArgumentException("Contact cannot be null or empty.");
            }
        }
    }

    private static class PlaceholderEngine {
        private static String render(String templateText, Release release) {
            String result = templateText;
            result = replacePlaceholder(result, "{headline}", release.headline);
            result = replacePlaceholder(result, "{body}", release.body);
            result = replacePlaceholder(result, "{contact}", release.contact);
            for (Map.Entry<String, String> entry : release.custom.entrySet()) {
                result = replacePlaceholder(result, "{" + entry.getKey() + "}", entry.getValue());
            }
            return result;
        }

        private static String replacePlaceholder(String text, String placeholder, String replacement) {
            if (replacement != null) {
                return text.replace(placeholder, replacement);
            }
            return text;
        }
    }

    private enum State {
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

        abstract void submit();

        abstract void publish();

        abstract boolean canUpdate();
    }
}