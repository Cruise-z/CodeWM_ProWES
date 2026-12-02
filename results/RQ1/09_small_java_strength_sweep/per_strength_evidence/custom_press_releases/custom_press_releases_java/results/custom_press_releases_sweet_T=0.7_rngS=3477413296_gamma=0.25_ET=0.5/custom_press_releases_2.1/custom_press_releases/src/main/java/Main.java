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

    public static String apiCreateRelease(String headline, String body, String contact, Map<String, String> custom,
                                          String templateId, Set<String> tags) {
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
        if (!release.isUpdatable()) {
            throw new IllegalStateException("Cannot update a PUBLISHED release");
        }
        release.updateField(fieldKey, newValue);
        release.snapshot();
    }

    public static void apiSubmit(String releaseId) {
        Release release = store.getRelease(releaseId);
        release.changeState(State.REVIEW);
    }

    public static void apiPublish(String releaseId) {
        Release release = store.getRelease(releaseId);
        release.changeState(State.PUBLISHED);
    }

    public static String apiGetState(String releaseId) {
        return store.getRelease(releaseId).state.toString();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        return store.getRelease(releaseId).getVersionNumbers();
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return store.searchReleasesByTags(tags, matchAll);
    }

    private static class Store {
        private final Map<String, Template> templates;
        private final Map<String, Release> releases;
        private int templateSeq;
        private int releaseSeq;

        Store() {
            this.templates = new HashMap<>();
            this.releases = new HashMap<>();
            this.templateSeq = 0;
            this.releaseSeq = 0;
        }

        void reset() {
            templates.clear();
            releases.clear();
            templateSeq = 0;
            releaseSeq = 0;
        }

        String nextTemplateId() {
            return "T" + templateSeq++;
        }

        String nextReleaseId() {
            return "R" + releaseSeq++;
        }

        String createTemplate(String name, String templateText) {
            String templateId = nextTemplateId();
            templates.put(templateId, new Template(templateId, name, templateText));
            return templateId;
        }

        String createRelease(Release release) {
            String releaseId = nextReleaseId();
            release.id = releaseId;
            release.snapshot();
            releases.put(releaseId, release);
            return releaseId;
        }

        Template getTemplate(String templateId) {
            return templates.get(templateId);
        }

        Release getRelease(String releaseId) {
            return releases.get(releaseId);
        }

        List<String> searchReleasesByTags(Set<String> tags, boolean matchAll) {
            return releases.values().stream()
                    .filter(release -> matchAll ? release.tags.containsAll(tags) : !Collections.disjoint(release.tags, tags))
                    .map(release -> release.id)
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
    }

    private static class Release {
        String id;
        final String templateId;
        String headline;
        String body;
        String contact;
        final Map<String, String> custom;
        final Set<String> tags;
        State state;
        final List<Version> versions;
        int nextVersionNumber;

        Release(String headline, String body, String contact, Map<String, String> custom, String templateId, Set<String> tags) {
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = new HashMap<>(custom);
            this.templateId = templateId;
            this.tags = new HashSet<>(tags);
            this.state = State.DRAFT;
            this.versions = new ArrayList<>();
            this.nextVersionNumber = 1;
        }

        void snapshot() {
            versions.add(new Version(nextVersionNumber++, headline, body, contact, new HashMap<>(custom)));
        }

        void updateField(String fieldKey, String newValue) {
            switch (fieldKey) {
                case "headline":
                    headline = newValue;
                    break;
                case "body":
                    body = newValue;
                    break;
                case "contact":
                    contact = newValue;
                    break;
                default:
                    custom.put(fieldKey, newValue);
            }
        }

        void changeState(State newState) {
            switch (state) {
                case DRAFT:
                    if (newState != State.REVIEW) {
                        throw new IllegalArgumentException("Invalid state transition from DRAFT");
                    }
                    break;
                case REVIEW:
                    if (newState != State.PUBLISHED) {
                        throw new IllegalArgumentException("Invalid state transition from REVIEW");
                    }
                    break;
                case PUBLISHED:
                    throw new IllegalStateException("Cannot change state of a PUBLISHED release");
            }
            state = newState;
        }

        boolean isUpdatable() {
            return state == State.DRAFT || state == State.REVIEW;
        }

        List<Integer> getVersionNumbers() {
            return versions.stream()
                    .map(version -> version.number)
                    .collect(Collectors.toList());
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
            StringBuilder result = new StringBuilder();
            int placeholderStart = templateText.indexOf("${");
            int lastPos = 0;

            while (placeholderStart != -1) {
                result.append(templateText, lastPos, placeholderStart);
                int placeholderEnd = templateText.indexOf("}", placeholderStart);
                if (placeholderEnd == -1) {
                    result.append(templateText.substring(placeholderStart));
                    break;
                }

                String placeholder = templateText.substring(placeholderStart + 2, placeholderEnd);
                String replacement = release.custom.getOrDefault(placeholder, "${" + placeholder + "}");
                result.append(replacement);

                lastPos = placeholderEnd + 1;
                placeholderStart = templateText.indexOf("${", lastPos);
            }

            result.append(templateText.substring(lastPos));
            return result.toString();
        }
    }

    private enum State {
        DRAFT,
        REVIEW,
        PUBLISHED
    }
}