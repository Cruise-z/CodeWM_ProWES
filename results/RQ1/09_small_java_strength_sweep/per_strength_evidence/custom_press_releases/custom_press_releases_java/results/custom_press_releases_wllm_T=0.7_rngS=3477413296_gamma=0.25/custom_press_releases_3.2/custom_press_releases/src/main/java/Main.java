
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
        return store.createTemplate(name, templateText);
    }

    public static String apiCreateRelease(String headline, String body, String contact, Map<String, String> custom, String templateId, Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        return store.createRelease(new Release(headline, body, contact, custom, templateId, tags));
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = store.getReleaseById(releaseId);
        Template template = store.getTemplateById(release.templateId);
        return PlaceholderEngine.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = store.getReleaseById(releaseId);
        if (release.state != State.DRAFT && release.state != State.REVIEW) {
            throw new IllegalStateException("Cannot update a release that is not in DRAFT or REVIEW state.");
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
        Validator.validateFields(release.headline, release.body, release.contact);
        release.snapshot();
    }

    public static void apiSubmit(String releaseId) {
        Release release = store.getReleaseById(releaseId);
        if (release.state != State.DRAFT) {
            throw new IllegalStateException("Can only submit a release that is in DRAFT state.");
        }
        release.state = State.REVIEW;
    }

    public static void apiPublish(String releaseId) {
        Release release = store.getReleaseById(releaseId);
        if (release.state != State.REVIEW) {
            throw new IllegalStateException("Can only publish a release that is in REVIEW state.");
        }
        release.state = State.PUBLISHED;
    }

    public static String apiGetState(String releaseId) {
        return store.getReleaseById(releaseId).state.toString();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        return Collections.unmodifiableList(store.getReleaseById(releaseId).versions.stream()
                .map(version -> version.number)
                .collect(Collectors.toList()));
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return store.searchReleasesByTags(tags, matchAll).stream()
                .map(Release::getId)
                .collect(Collectors.toList());
    }

    enum State {
        DRAFT,
        REVIEW,
        PUBLISHED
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
            return "T_" + (++templateSeq);
        }

        public String nextReleaseId() {
            return "R_" + (++releaseSeq);
        }

        public String createTemplate(String name, String templateText) {
            String templateId = nextTemplateId();
            templates.put(templateId, new Template(templateId, name, templateText));
            return templateId;
        }

        public String createRelease(Release release) {
            String releaseId = nextReleaseId();
            release.id = releaseId;
            release.snapshot();
            releases.put(releaseId, release);
            return releaseId;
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

        public List<Release> searchReleasesByTags(Set<String> tags, boolean matchAll) {
            if (tags.isEmpty()) {
                return Collections.emptyList();
            }

            return releases.values().stream()
                    .filter(release -> matchAll ?
                            release.tags.containsAll(tags) :
                            !Collections.disjoint(release.tags, tags))
                    .collect(Collectors.toList());
        }
    }

    private static class Template {
        private final String id;
        private final String name;
        private final String text;

        private Template(String id, String name, String text) {
            this.id = id;
            this.name = name;
            this.text = text;
        }

        public String getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public String getText() {
            return text;
        }
    }

    private static class Release {
        private final String templateId;
        private String headline;
        private String body;
        private String contact;
        private final Map<String, String> custom;
        private final Set<String> tags;
        private State state;
        private final List<Version> versions = new ArrayList<>();
        private int nextVersionNumber = 1;

        private Release(String headline, String body, String contact, Map<String, String> custom, String templateId, Set<String> tags) {
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = new HashMap<>(custom);
            this.templateId = templateId;
            this.tags = new HashSet<>(tags);
            this.state = State.DRAFT;
            snapshot();
        }

        public String getId() {
            return this.id;
        }

        private void snapshot() {
            Map<String, String> customCopy = new HashMap<>(custom);
            versions.add(new Version(nextVersionNumber++, headline, body, contact, customCopy));
        }
    }

    private static class Version {
        private final int number;
        private final String headline;
        private final String body;
        private final String contact;
        private final Map<String, String> customCopy;

        private Version(int number, String headline, String body, String contact, Map<String, String> customCopy) {
            this.number = number;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customCopy = new HashMap<>(customCopy);
        }
    }

    private static class Validator {
        private static final Pattern EMAIL_PATTERN = Pattern.compile("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}");
        private static final int MIN_FIELD_LENGTH = 10;
        private static final int MAX_FIELD_LENGTH = 1000;

        public static void validateFields(String headline, String body, String contact) {
            validateLength("headline", headline);
            validateLength("body", body);
            validateContact(contact);
        }

        private static void validateLength(String field, String value) {
            if (value.length() < MIN_FIELD_LENGTH || value.length() > MAX_FIELD_LENGTH) {
                throw new IllegalArgumentException(field + " must be between " + MIN_FIELD_LENGTH + " and " + MAX_FIELD_LENGTH + " characters.");
            }
        }

        private static void validateContact(String contact) {
            if (!EMAIL_PATTERN.matcher(contact).matches()) {
                throw new IllegalArgumentException("Invalid contact format, must be a valid email address.");
            }
        }
    }

    private static class PlaceholderEngine {
        private static final Pattern PLACEHOLDER_PATTERN = Pattern.compile("\\{([^}]+)}");

        public static String render(String templateText, Release release) {
            Matcher matcher = PLACEHOLDER_PATTERN.matcher(templateText);
            StringBuilder result = new StringBuilder();
            int lastEnd = 0;
            while (matcher.find()) {
                result.append(templateText, lastEnd, matcher.start());
                String fieldKey = matcher.group(1);
                String fieldValue = getFieldFromRelease(fieldKey, release);
                result.append(fieldValue != null ? fieldValue : matcher.group(0)); // Leave unknown placeholders unchanged
                lastEnd = matcher.end();
            }
            result.append(templateText.substring(lastEnd));
            return result.toString();
        }

        private static String getFieldFromRelease(String fieldKey, Release release) {
            switch (fieldKey) {
                case "headline":
                    return release.headline;
                case "body":
                    return release.body;
                case "contact":
                    return release.contact;
                default:
                    return release.custom.getOrDefault(fieldKey, null);
            }
        }
    }
}