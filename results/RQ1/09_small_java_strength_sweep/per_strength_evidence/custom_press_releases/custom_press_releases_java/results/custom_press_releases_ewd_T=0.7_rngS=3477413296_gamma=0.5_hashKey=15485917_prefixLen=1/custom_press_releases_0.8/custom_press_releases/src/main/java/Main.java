import java.util.*;
import java.util.stream.Collectors;

public class Main {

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
            String headline, String body, String contact, 
            Map<String, String> custom, String templateId, 
            Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        return store.createRelease(new Release.Builder()
                .headline(headline)
                .body(body)
                .contact(contact)
                .custom(custom)
                .templateId(templateId)
                .tags(tags)
                .build());
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = store.getRelease(releaseId);
        Template template = store.getTemplate(release.templateId);
        return PlaceholderEngine.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = store.getRelease(releaseId);
        if (!release.isUpdatable()) {
            throw new IllegalStateException("Cannot update fields in the current state: " + release.state);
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
        release.submit();
    }

    public static void apiPublish(String releaseId) {
        Release release = store.getRelease(releaseId);
        release.publish();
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
        return store.searchReleasesByTags(tags, matchAll);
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

        String createTemplate(String name, String templateText) {
            String templateId = nextTemplateId();
            templates.put(templateId, new Template(templateId, name, templateText));
            return templateId;
        }

        String createRelease(Release release) {
            String releaseId = nextReleaseId();
            releases.put(releaseId, release);
            return releaseId;
        }

        Template getTemplate(String templateId) {
            return templates.get(templateId);
        }

        Release getRelease(String releaseId) {
            return releases.get(releaseId);
        }

        String nextTemplateId() {
            return "TEMPLATE-" + (++templateSeq);
        }

        String nextReleaseId() {
            return "RELEASE-" + (++releaseSeq);
        }

        List<String> searchReleasesByTags(Set<String> tags, boolean matchAll) {
            if (matchAll) {
                return releases.values().stream()
                        .filter(release -> release.tags.containsAll(tags))
                        .map(Release::getId)
                        .collect(Collectors.toList());
            } else {
                return releases.values().stream()
                        .filter(release -> !Collections.disjoint(release.tags, tags))
                        .map(Release::getId)
                        .collect(Collectors.toList());
            }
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
        int nextVersionNumber;

        Release(String id, String templateId, String headline, String body, String contact, Map<String, String> custom, Set<String> tags, State state, List<Version> versions) {
            this.id = id;
            this.templateId = templateId;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = custom;
            this.tags = tags;
            this.state = state;
            this.versions = versions;
            this.nextVersionNumber = 1;
        }

        void snapshot() {
            versions.add(new Version(nextVersionNumber++, headline, body, contact, new HashMap<>(custom)));
        }

        void submit() {
            if (state == State.DRAFT) {
                state = State.REVIEW;
            } else {
                throw new IllegalStateException("Cannot submit from state: " + state);
            }
        }

        void publish() {
            if (state == State.REVIEW) {
                state = State.PUBLISHED;
            } else {
                throw new IllegalStateException("Cannot publish from state: " + state);
            }
        }

        boolean isUpdatable() {
            return state == State.DRAFT || state == State.REVIEW;
        }

        static class Builder {
            private String headline;
            private String body;
            private String contact;
            private Map<String, String> custom = new HashMap<>();
            private String templateId;
            private Set<String> tags = new HashSet<>();

            Builder headline(String headline) {
                this.headline = headline;
                return this;
            }

            Builder body(String body) {
                this.body = body;
                return this;
            }

            Builder contact(String contact) {
                this.contact = contact;
                return this;
            }

            Builder custom(Map<String, String> custom) {
                this.custom = custom;
                return this;
            }

            Builder templateId(String templateId) {
                this.templateId = templateId;
                return this;
            }

            Builder tags(Set<String> tags) {
                this.tags = tags;
                return this;
            }

            Release build() {
                return new Release(null, templateId, headline, body, contact, custom, tags, State.DRAFT, new ArrayList<>());
            }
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
    }

    private static class Validator {
        static void validateFields(String headline, String body, String contact) {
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
        static String render(String templateText, Release release) {
            String result = templateText;
            result = replacePlaceholder(result, "headline", release.headline);
            result = replacePlaceholder(result, "body", release.body);
            result = replacePlaceholder(result, "contact", release.contact);
            for (Map.Entry<String, String> entry : release.custom.entrySet()) {
                result = replacePlaceholder(result, entry.getKey(), entry.getValue());
            }
            return result;
        }

        private static String replacePlaceholder(String text, String key, String value) {
            return text.replace("${" + key + "}", value);
        }
    }

    private enum State {
        DRAFT, REVIEW, PUBLISHED
    }
}