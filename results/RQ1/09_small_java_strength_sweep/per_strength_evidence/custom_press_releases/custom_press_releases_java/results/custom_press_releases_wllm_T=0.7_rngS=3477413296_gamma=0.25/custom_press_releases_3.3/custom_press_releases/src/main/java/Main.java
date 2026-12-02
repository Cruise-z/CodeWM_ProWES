
import java.util.*;
import java.util.regex.*;

class Main {
    private static final Store store = new Store();

    public static void main(String[] args) {
        // Bootstrap the application
        resetInMemoryStore();
    }

    public static void resetInMemoryStore() {
        store.reset();
    }

    public static String apiCreateTemplate(String name, String templateText) {
        return store.registerTemplate(name, templateText);
    }

    public static String apiCreateRelease(String headline, String body, String contact, Map<String, String> customFields, String templateId, Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        return store.registerRelease(new Release(headline, body, contact, customFields, templateId, tags));
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = store.getReleaseById(releaseId);
        Template template = store.getTemplateById(release.templateId);
        return PlaceholderEngine.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = store.getReleaseById(releaseId);
        Validator.validateFieldUpdate(release, fieldKey, newValue);
        release.updateField(fieldKey, newValue);
        release.snapshot();
    }

    public static void apiSubmit(String releaseId) {
        Release release = store.getReleaseById(releaseId);
        release.changeState(State.REVIEW);
    }

    public static void apiPublish(String releaseId) {
        Release release = store.getReleaseById(releaseId);
        release.changeState(State.PUBLISHED);
    }

    public static String apiGetState(String releaseId) {
        Release release = store.getReleaseById(releaseId);
        return release.state.name();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        Release release = store.getReleaseById(releaseId);
        return Collections.unmodifiableList(release.versionNumbers());
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return Collections.unmodifiableList(store.searchReleasesByTags(tags, matchAll));
    }

    private static class Store {
        private final Map<String, Template> templates;
        private final Map<String, Release> releases;
        private int templateSeq;
        private int releaseSeq;

        public Store() {
            this.templates = new HashMap<>();
            this.releases = new HashMap<>();
            this.templateSeq = 0;
            this.releaseSeq = 0;
        }

        public void reset() {
            templates.clear();
            releases.clear();
            templateSeq = 0;
            releaseSeq = 0;
        }

        public String nextTemplateId() {
            return Integer.toString(++templateSeq);
        }

        public String nextReleaseId() {
            return Integer.toString(++releaseSeq);
        }

        public String registerTemplate(String name, String templateText) {
            String templateId = nextTemplateId();
            templates.put(templateId, new Template(templateId, name, templateText));
            return templateId;
        }

        public String registerRelease(Release release) {
            release.id = nextReleaseId();
            release.snapshot();
            releases.put(release.id, release);
            return release.id;
        }

        public Template getTemplateById(String templateId) {
            Template template = templates.get(templateId);
            if (template == null) {
                throw new IllegalArgumentException("Template not found");
            }
            return template;
        }

        public Release getReleaseById(String releaseId) {
            Release release = releases.get(releaseId);
            if (release == null) {
                throw new IllegalArgumentException("Release not found");
            }
            return release;
        }

        public List<String> searchReleasesByTags(Set<String> tags, boolean matchAll) {
            List<String> matchedReleases = new ArrayList<>();
            for (Map.Entry<String, Release> entry : releases.entrySet()) {
                Release release = entry.getValue();
                if (matchAll) {
                    if (release.tags.containsAll(tags)) {
                        matchedReleases.add(entry.getKey());
                    }
                } else {
                    if (!Collections.disjoint(release.tags, tags)) {
                        matchedReleases.add(entry.getKey());
                    }
                }
            }
            return matchedReleases;
        }
    }

    private static class Template {
        String id;
        String name;
        String text;

        public Template(String id, String name, String text) {
            this.id = id;
            this.name = name;
            this.text = text;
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

        public Release(String headline, String body, String contact, Map<String, String> custom, String templateId, Set<String> tags) {
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = new HashMap<>(custom);
            this.templateId = templateId;
            this.tags = new HashSet<>(tags);
            this.state = State.DRAFT;
            this.versions = new ArrayList<>();
            this.nextVersionNumber = 0;
        }

        public void snapshot() {
            Version version = new Version(nextVersionNumber++, headline, body, contact, new HashMap<>(custom));
            versions.add(version);
        }

        public List<Integer> versionNumbers() {
            List<Integer> numbers = new ArrayList<>();
            for (Version version : versions) {
                numbers.add(version.number);
            }
            return numbers;
        }

        public void changeState(State newState) {
            switch (state) {
                case DRAFT:
                case REVIEW:
                    if (newState != State.DRAFT && newState != State.REVIEW) {
                        throw new IllegalStateException("Invalid transition");
                    }
                    break;
                case PUBLISHED:
                    throw new IllegalStateException("Cannot change state once published");
            }
            this.state = newState;
        }

        public void updateField(String fieldKey, String newValue) {
            switch (fieldKey) {
                case "headline":
                    this.headline = newValue;
                    break;
                case "body":
                    this.body = newValue;
                    break;
                case "contact":
                    this.contact = newValue;
                    break;
                default:
                    custom.put(fieldKey, newValue);
            }
        }
    }

    private static class Version {
        int number;
        String headline;
        String body;
        String contact;
        Map<String, String> customCopy;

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
            Objects.requireNonNull(headline);
            Objects.requireNonNull(body);
            Objects.requireNonNull(contact);
            if (headline.isBlank() || body.isBlank() || contact.isBlank()) {
                throw new IllegalArgumentException("Headline, body, and contact cannot be blank");
            }
        }

        public static void validateFieldUpdate(Release release, String fieldKey, String newValue) {
            Objects.requireNonNull(fieldKey);
            Objects.requireNonNull(newValue);
            switch (release.state) {
                case DRAFT:
                case REVIEW:
                    // Allow updates in DRAFT and REVIEW states
                    break;
                case PUBLISHED:
                    // Reject updates in PUBLISHED state
                    throw new IllegalStateException("Updates not allowed in PUBLISHED state");
            }
        }
    }

    private static class PlaceholderEngine {
        private static final Pattern PLACEHOLDER_PATTERN = Pattern.compile("\\{\\{(.*?)\\}\\}");

        public static String render(String templateText, Release release) {
            Matcher matcher = PLACEHOLDER_PATTERN.matcher(templateText);
            StringBuilder renderedText = new StringBuilder();
            int lastEnd = 0;
            while (matcher.find()) {
                renderedText.append(templateText, lastEnd, matcher.start());
                String fieldKey = matcher.group(1).trim();
                String fieldValue = switch (fieldKey) {
                    case "headline" -> release.headline;
                    case "body" -> release.body;
                    case "contact" -> release.contact;
                    default -> release.custom.getOrDefault(fieldKey, matcher.group(0)); // Leave unknown placeholders unchanged
                };
                renderedText.append(fieldValue);
                lastEnd = matcher.end();
            }
            renderedText.append(templateText.substring(lastEnd));
            return renderedText.toString();
        }
    }

    enum State {
        DRAFT, REVIEW, PUBLISHED
    }
}