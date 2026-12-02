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
            return "template-" + (++templateSeq);
        }

        public String nextReleaseId() {
            return "release-" + (++releaseSeq);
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
        public final List<Version> versions;
        public State state;

        public Release(
                String id,
                String templateId,
                String headline,
                String body,
                String contact,
                Map<String, String> custom,
                Set<String> tags,
                State initialState) {
            this.id = id;
            this.templateId = templateId;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = new HashMap<>(custom);
            this.tags = new HashSet<>(tags);
            this.versions = new ArrayList<>();
            this.state = initialState;
        }

        public void snapshot() {
            Version version = new Version(versions.size() + 1, headline, body, contact, new HashMap<>(custom));
            versions.add(version);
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
            this.customCopy = customCopy;
        }
    }

    private static class Validator {
        public static void validateFields(String headline, String body, String contact) {
            validateHeadline(headline);
            validateBody(body);
            validateContact(contact);
        }

        public static void validateHeadline(String headline) {
            if (headline == null || headline.isEmpty()) {
                throw new IllegalArgumentException("Headline cannot be null or empty.");
            }
        }

        public static void validateBody(String body) {
            if (body == null || body.isEmpty()) {
                throw new IllegalArgumentException("Body cannot be null or empty.");
            }
        }

        public static void validateContact(String contact) {
            if (contact == null || contact.isEmpty()) {
                throw new IllegalArgumentException("Contact cannot be null or empty.");
            }
        }
    }

    private static class PlaceholderEngine {
        public static String render(String templateText, Release release) {
            StringBuilder result = new StringBuilder();
            int i = 0;
            while (i < templateText.length()) {
                int placeholderStart = templateText.indexOf("${", i);
                if (placeholderStart == -1) {
                    result.append(templateText.substring(i));
                    break;
                }
                result.append(templateText, i, placeholderStart);
                int placeholderEnd = templateText.indexOf('}', placeholderStart + 2);
                if (placeholderEnd == -1) {
                    throw new IllegalArgumentException("Unclosed placeholder starting at index " + placeholderStart);
                }
                String placeholder = templateText.substring(placeholderStart + 2, placeholderEnd);
                String value = getValueForPlaceholder(placeholder, release);
                result.append(value);
                i = placeholderEnd + 1;
            }
            return result.toString();
        }

        private static String getValueForPlaceholder(String placeholder, Release release) {
            switch (placeholder) {
                case "headline":
                    return release.headline;
                case "body":
                    return release.body;
                case "contact":
                    return release.contact;
                default:
                    return release.custom.getOrDefault(placeholder, "${" + placeholder + "}");
            }
        }
    }

    private enum State {
        DRAFT {
            @Override
            public void submit() {
                this.state = REVIEW;
            }

            @Override
            public void publish() {
                throw new IllegalStateException("Cannot publish from DRAFT state.");
            }

            @Override
            public boolean canUpdate() {
                return true;
            }
        },
        REVIEW {
            @Override
            public void submit() {
                throw new IllegalStateException("Cannot resubmit from REVIEW state.");
            }

            @Override
            public void publish() {
                this.state = PUBLISHED;
            }

            @Override
            public boolean canUpdate() {
                return true;
            }
        },
        PUBLISHED {
            @Override
            public void submit() {
                throw new IllegalStateException("Cannot submit from PUBLISHED state.");
            }

            @Override
            public void publish() {
                throw new IllegalStateException("Already in PUBLISHED state.");
            }

            @Override
            public boolean canUpdate() {
                return false;
            }
        };

        protected State state = this;

        public abstract void submit();
        public abstract void publish();
        public abstract boolean canUpdate();
    }
}