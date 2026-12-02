import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

class Main {
    private static final Store STORE = new Store();
    private static final Validator VALIDATOR = new Validator();
    private static final PlaceholderEngine PLACEHOLDER_ENGINE = new PlaceholderEngine();

    public static void main(String[] args) {
        resetInMemoryStore();
    }

    public static void resetInMemoryStore() {
        STORE.reset();
    }

    public static String apiCreateTemplate(String name, String templateText) {
        return STORE.createTemplate(name, templateText);
    }

    public static String apiCreateRelease(String headline, String body, String contact, Map<String, String> custom, String templateId, Set<String> tags) {
        VALIDATOR.validateFields(headline, body, contact);
        return STORE.createRelease(headline, body, contact, custom, templateId, tags);
    }

    public static String apiRenderPlainText(String releaseId) {
        return PLACEHOLDER_ENGINE.render(STORE.getTemplateById(STORE.getReleaseById(releaseId).templateId), STORE.getReleaseById(releaseId));
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = STORE.getReleaseById(releaseId);
        VALIDATOR.validateIfUpdatedFieldsAreValid(release, fieldKey, newValue);
        switch (release.state) {
            case DRAFT:
            case REVIEW:
                STORE.updateReleaseField(releaseId, fieldKey, newValue);
                break;
            case PUBLISHED:
                throw new IllegalStateException("Cannot update fields of a published release");
            default:
                throw new IllegalStateException("Unexpected release state");
        }
    }

    public static void apiSubmit(String releaseId) {
        Release release = STORE.getReleaseById(releaseId);
        if (release.state == State.DRAFT) {
            release.changeState(State.REVIEW);
            release.snapshot();
        } else {
            throw new IllegalStateException("Cannot submit a release that is not in DRAFT state");
        }
    }

    public static void apiPublish(String releaseId) {
        Release release = STORE.getReleaseById(releaseId);
        if (release.state == State.REVIEW) {
            release.changeState(State.PUBLISHED);
            release.snapshot();
        } else {
            throw new IllegalStateException("Cannot publish a release that is not in REVIEW state");
        }
    }

    public static String apiGetState(String releaseId) {
        return STORE.getReleaseById(releaseId).state.name();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        return STORE.getReleaseById(releaseId).getVersionNumbers();
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return STORE.searchReleasesByTags(tags, matchAll);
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

        public String createTemplate(String name, String text) {
            String templateId = nextTemplateId();
            Template template = new Template(templateId, name, text);
            templates.put(templateId, template);
            return templateId;
        }

        public String createRelease(String headline, String body, String contact, Map<String, String> custom, String templateId, Set<String> tags) {
            String releaseId = nextReleaseId();
            Release release = new Release(releaseId, templateId, headline, body, contact, custom, tags, State.DRAFT);
            releases.put(releaseId, release);
            release.snapshot();
            return releaseId;
        }

        public Template getTemplateById(String templateId) {
            return templates.get(templateId);
        }

        public Release getReleaseById(String releaseId) {
            return releases.get(releaseId);
        }

        public void updateReleaseField(String releaseId, String fieldKey, String newValue) {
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
                    break;
            }
            release.snapshot();
        }

        public String nextTemplateId() {
            return String.valueOf(++templateSeq);
        }

        public String nextReleaseId() {
            return String.valueOf(++releaseSeq);
        }

        public List<String> searchReleasesByTags(Set<String> tags, boolean matchAll) {
            List<String> matchingReleaseIds = new ArrayList<>();
            for (Release release : releases.values()) {
                if (matchAll) {
                    if (release.tags.containsAll(tags)) {
                        matchingReleaseIds.add(release.id);
                    }
                } else {
                    if (!Collections.disjoint(release.tags, tags)) {
                        matchingReleaseIds.add(release.id);
                    }
                }
            }
            return matchingReleaseIds;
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
        int nextVersionNumber = 1;

        Release(String id, String templateId, String headline, String body, String contact, Map<String, String> custom, Set<String> tags, State state) {
            this.id = id;
            this.templateId = templateId;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = new HashMap<>(custom);
            this.tags = new HashSet<>(tags);
            this.state = state;
            this.versions = new ArrayList<>();
        }

        void changeState(State newState) {
            if (newState == State.REVIEW && this.state != State.DRAFT) {
                throw new IllegalStateException("Cannot transition directly from " + this.state + " to REVIEW");
            }
            if (newState == State.PUBLISHED && this.state != State.REVIEW) {
                throw new IllegalStateException("Cannot transition directly from " + this.state + " to PUBLISHED");
            }
            this.state = newState;
        }

        void snapshot() {
            Map<String, String> customCopy = new HashMap<>(custom);
            Version version = new Version(nextVersionNumber++, headline, body, contact, customCopy);
            versions.add(version);
        }

        List<Integer> getVersionNumbers() {
            List<Integer> versionNumbers = new ArrayList<>();
            for (Version version : versions) {
                versionNumbers.add(version.number);
            }
            return versionNumbers;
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
                throw new IllegalArgumentException("Headline cannot be null or empty");
            }
            if (body == null || body.trim().isEmpty()) {
                throw new IllegalArgumentException("Body cannot be null or empty");
            }
            if (contact == null || contact.trim().isEmpty()) {
                throw new IllegalArgumentException("Contact cannot be null or empty");
            }
        }

        static void validateIfUpdatedFieldsAreValid(Release release, String fieldKey, String newValue) {
            switch (fieldKey) {
                case "headline":
                    validateFields(newValue, release.body, release.contact);
                    break;
                case "body":
                    validateFields(release.headline, newValue, release.contact);
                    break;
                case "contact":
                    validateFields(release.headline, release.body, newValue);
                    break;
            }
        }
    }

    private static class PlaceholderEngine {
        static String render(Template template, Release release) {
            String renderedText = template.text;
            for (Map.Entry<String, String> entry : release.custom.entrySet()) {
                String key = "\\{" + Pattern.quote(entry.getKey()) + "\\}";
                String regex = Pattern.quote(key);
                Pattern pattern = Pattern.compile(regex);
                Matcher matcher = pattern.matcher(renderedText);
                if (matcher.find()) {
                    renderedText = matcher.replaceAll(Matcher.quoteReplacement(entry.getValue()));
                }
            }
            return renderedText;
        }
    }

    private enum State {
        DRAFT,
        REVIEW,
        PUBLISHED
    }
}