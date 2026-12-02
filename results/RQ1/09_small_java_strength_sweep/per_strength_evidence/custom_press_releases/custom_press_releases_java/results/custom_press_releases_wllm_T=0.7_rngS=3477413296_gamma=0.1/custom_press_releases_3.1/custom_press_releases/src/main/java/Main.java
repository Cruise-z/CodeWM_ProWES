
import java.util.*;
import java.util.regex.*;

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
        Release release = store.getReleaseById(releaseId);
        Template template = store.getTemplateById(release.templateId);
        return PlaceholderEngine.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        store.updateField(releaseId, fieldKey, newValue);
    }

    public static void apiSubmit(String releaseId) {
        store.submitRelease(releaseId);
    }

    public static void apiPublish(String releaseId) {
        store.publishRelease(releaseId);
    }

    public static String apiGetState(String releaseId) {
        return store.getReleaseById(releaseId).state.toString();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        return store.getReleaseById(releaseId).getVersionNumbers();
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return store.searchReleasesByTags(tags, matchAll);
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
            return "T" + (++templateSeq);
        }

        public String nextReleaseId() {
            return "R" + (++releaseSeq);
        }

        public String createTemplate(String name, String templateText) {
            String templateId = nextTemplateId();
            templates.put(templateId, new Template(templateId, name, templateText));
            return templateId;
        }

        public String createRelease(String headline, String body, String contact, Map<String, String> custom, String templateId, Set<String> tags) {
            Validator.validateFields(headline, body, contact);
            String releaseId = nextReleaseId();
            Release release = new Release(releaseId, templateId, headline, body, contact, custom, tags);
            release.snapshot();
            releases.put(releaseId, release);
            return releaseId;
        }

        public Template getTemplateById(String templateId) {
            return templates.get(templateId);
        }

        public Release getReleaseById(String releaseId) {
            return releases.get(releaseId);
        }

        public void updateField(String releaseId, String fieldKey, String newValue) {
            Release release = getReleaseById(releaseId);
            release.updateField(fieldKey, newValue);
        }

        public void submitRelease(String releaseId) {
            Release release = getReleaseById(releaseId);
            release.changeState(State.REVIEW);
        }

        public void publishRelease(String releaseId) {
            Release release = getReleaseById(releaseId);
            release.changeState(State.PUBLISHED);
        }

        public List<String> searchReleasesByTags(Set<String> tags, boolean matchAll) {
            List<String> matchingReleases = new ArrayList<>();
            for (Map.Entry<String, Release> entry : releases.entrySet()) {
                if (matchesTags(entry.getValue().tags, tags, matchAll)) {
                    matchingReleases.add(entry.getKey());
                }
            }
            return matchingReleases;
        }

        private boolean matchesTags(Set<String> releaseTags, Set<String> queryTags, boolean matchAll) {
            if (matchAll) {
                return releaseTags.containsAll(queryTags);
            } else {
                return !Collections.disjoint(releaseTags, queryTags);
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
        final Set<String> tags;
        State state = State.DRAFT;
        final List<Version> versions = new ArrayList<>();
        int nextVersionNumber = 1;

        String headline;
        String body;
        String contact;
        Map<String, String> custom;

        Release(String id, String templateId, String headline, String body, String contact, Map<String, String> custom, Set<String> tags) {
            this.id = id;
            this.templateId = templateId;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = new HashMap<>(custom);
            this.tags = new HashSet<>(tags);
        }

        void snapshot() {
            Version version = new Version(nextVersionNumber++, headline, body, contact, new HashMap<>(custom));
            versions.add(version);
        }

        void updateField(String fieldKey, String newValue) {
            Validator.validateFieldUpdate(fieldKey, newValue);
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
                    break;
            }
            snapshot();
        }

        void changeState(State newState) {
            switch (state) {
                case DRAFT:
                    if (newState == State.REVIEW) {
                        state = newState;
                    } else {
                        throw new IllegalStateException("Invalid transition from DRAFT to " + newState);
                    }
                    break;
                case REVIEW:
                    if (newState == State.PUBLISHED) {
                        state = newState;
                    } else {
                        throw new IllegalStateException("Invalid transition from REVIEW to " + newState);
                    }
                    break;
                case PUBLISHED:
                    throw new IllegalStateException("Cannot transition from PUBLISHED");
                default:
                    throw new IllegalStateException("Unknown state: " + state);
            }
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
        private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@(.+)$");

        static void validateFields(String headline, String body, String contact) {
            if (headline == null || headline.isEmpty()) {
                throw new IllegalArgumentException("Headline cannot be empty");
            }
            if (body == null || body.isEmpty()) {
                throw new IllegalArgumentException("Body cannot be empty");
            }
            if (contact == null || !EMAIL_PATTERN.matcher(contact).matches()) {
                throw new IllegalArgumentException("Contact must be a valid email address");
            }
        }

        static void validateFieldUpdate(String fieldKey, String newValue) {
            if (newValue == null || newValue.isEmpty()) {
                throw new IllegalArgumentException("Field value cannot be empty");
            }
            if ("contact".equals(fieldKey) && !EMAIL_PATTERN.matcher(newValue).matches()) {
                throw new IllegalArgumentException("Contact must be a valid email address");
            }
        }
    }

    private static class PlaceholderEngine {
        static String render(String templateText, Release release) {
            Map<String, String> placeholders = new HashMap<>(release.custom);
            placeholders.put("headline", release.headline);
            placeholders.put("body", release.body);
            placeholders.put("contact", release.contact);

            for (Map.Entry<String, String> entry : placeholders.entrySet()) {
                String regex = "\\{" + Pattern.quote(entry.getKey()) + "\\}";
                templateText = templateText.replaceAll(regex, Matcher.quoteReplacement(entry.getValue()));
            }
            return templateText;
        }
    }

    private enum State {
        DRAFT,
        REVIEW,
        PUBLISHED;
    }
}