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
                throw new IllegalStateException("Invalid release state");
        }
    }

    public static void apiSubmit(String releaseId) {
        Release release = STORE.getReleaseById(releaseId);
        if (release.state == State.DRAFT) {
            release.state = State.REVIEW;
            release.snapshot();
        } else {
            throw new IllegalStateException("Cannot submit a release that is not in DRAFT state");
        }
    }

    public static void apiPublish(String releaseId) {
        Release release = STORE.getReleaseById(releaseId);
        if (release.state == State.REVIEW) {
            release.state = State.PUBLISHED;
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
            Release release = new Release(releaseId, templateId, headline, body, contact, custom, tags);
            releases.put(releaseId, release);
            release.snapshot();
            return releaseId;
        }

        public Template getTemplateById(String templateId) {
            Template template = templates.get(templateId);
            if (template == null) {
                throw new NoSuchElementException("No template found with id: " + templateId);
            }
            return template;
        }

        public Release getReleaseById(String releaseId) {
            Release release = releases.get(releaseId);
            if (release == null) {
                throw new NoSuchElementException("No release found with id: " + releaseId);
            }
            return release;
        }

        public String nextTemplateId() {
            return String.valueOf(++templateSeq);
        }

        public String nextReleaseId() {
            return String.valueOf(++releaseSeq);
        }

        public void updateReleaseField(String releaseId, String fieldKey, String newValue) {
            Release release = releases.get(releaseId);
            if (release == null) {
                throw new NoSuchElementException("No release found with id: " + releaseId);
            }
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

        public List<String> searchReleasesByTags(Set<String> tags, boolean matchAll) {
            List<String> matchingReleaseIds = new ArrayList<>();
            for (Map.Entry<String, Release> entry : releases.entrySet()) {
                if (tags.isEmpty() || (matchAll && entry.getValue().tags.containsAll(tags)) || (!matchAll && !Collections.disjoint(entry.getValue().tags, tags))) {
                    matchingReleaseIds.add(entry.getKey());
                }
            }
            Collections.sort(matchingReleaseIds);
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
        int nextVersionNumber;

        Release(String id, String templateId, String headline, String body, String contact, Map<String, String> custom, Set<String> tags) {
            this.id = id;
            this.templateId = templateId;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = new HashMap<>(custom);
            this.tags = new HashSet<>(tags);
            this.state = State.DRAFT;
            this.versions = new ArrayList<>();
            this.nextVersionNumber = 0;
            snapshot();
        }

        void snapshot() {
            if (nextVersionNumber > 0) {
                for (Map.Entry<String, String> entry : custom.entrySet()) {
                    if (!Objects.equals(versions.get(nextVersionNumber - 1).customCopy.get(entry.getKey()), entry.getValue())) {
                        snapshot();
                        break;
                    }
                }
            }
            if (nextVersionNumber == 0 || !Objects.equals(versions.get(nextVersionNumber - 1), new Version(nextVersionNumber, headline, body, contact, new HashMap<>(custom)))) {
                versions.add(new Version(++nextVersionNumber, headline, body, contact, new HashMap<>(custom)));
            }
        }

        List<Integer> getVersionNumbers() {
            List<Integer> versionNumbers = new ArrayList<>();
            for (int i = 0; i < versions.size(); i++) {
                versionNumbers.add(versions.get(i).number);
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

        Version(int number, String headline, String body, String contact, Map<String, String> custom) {
            this.number = number;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customCopy = new HashMap<>(custom);
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Version version = (Version) o;
            return headline.equals(version.headline) && body.equals(version.body) && contact.equals(version.contact) && customCopy.equals(version.customCopy);
        }

        @Override
        public int hashCode() {
            return Objects.hash(headline, body, contact, customCopy);
        }
    }

    private static class Validator {
        private static final Pattern VALID_EMAIL = Pattern.compile("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}");

        static void validateFields(String headline, String body, String contact) {
            if (headline == null || headline.trim().isEmpty() || body == null || body.trim().isEmpty() || contact == null || contact.trim().isEmpty()) {
                throw new IllegalArgumentException("Headline, body, and contact must not be empty");
            }
            Matcher emailMatcher = VALID_EMAIL.matcher(contact);
            if (!emailMatcher.matches()) {
                throw new IllegalArgumentException("Contact must be a valid email address");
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
            String rendered = template.text;
            for (Map.Entry<String, String> entry : release.custom.entrySet()) {
                String regex = "\\{" + Pattern.quote(entry.getKey()) + "\\}";
                rendered = rendered.replaceAll(regex, Matcher.quoteReplacement(entry.getValue()));
            }
            return rendered;
        }
    }

    private enum State {
        DRAFT, REVIEW, PUBLISHED
    }
}