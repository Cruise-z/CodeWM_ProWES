import java.util.*;
import java.util.regex.*;

class Main {
    public static final int INITIAL_VERSION = 1;

    public static void main(String[] args) {
        resetInMemoryStore();
    }

    public static void resetInMemoryStore() {
        store.reset();
    }

    public static String apiCreateTemplate(String name, String templateText) {
        String templateId = store.nextTemplateId();
        Template template = new Template(templateId, name, templateText);
        store.templates.put(templateId, template);
        return templateId;
    }

    public static String apiCreateRelease(String headline, String body, String contact,
                                         Map<String, String> customFields, String templateId, Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        String releaseId = store.nextReleaseId();
        Release release = new Release(releaseId, headline, body, contact, customFields, tags, State.DRAFT, templateId);
        store.releases.put(releaseId, release);
        return releaseId;
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = store.releases.get(releaseId);
        Template template = store.templates.get(release.templateId);
        return PlaceholderEngine.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = store.releases.get(releaseId);
        Validator.validateFieldUpdate(release, fieldKey, newValue);
        switch (fieldKey.toLowerCase()) {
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

    public static void apiSubmit(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release.state != State.DRAFT && release.state != State.REVIEW) {
            throw new IllegalArgumentException("Release can only be submitted when it's in DRAFT or REVIEW state");
        }
        release.state = State.REVIEW;
    }

    public static void apiPublish(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release.state != State.REVIEW) {
            throw new IllegalArgumentException("Release can only be published when it's in REVIEW state");
        }
        release.state = State.PUBLISHED;
    }

    public static String apiGetState(String releaseId) {
        return store.releases.get(releaseId).state.name();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        return Collections.unmodifiableList(store.releases.get(releaseId).versions.stream()
                                                                                 .map(version -> version.number)
                                                                                 .collect(Collectors.toList()));
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        List<String> matchingReleases = new ArrayList<>();
        for (Map.Entry<String, Release> entry : store.releases.entrySet()) {
            Release release = entry.getValue();
            Set<String> releaseTags = release.tags;
            if (matchAll ? releaseTags.containsAll(tags) : !Collections.disjoint(releaseTags, tags)) {
                matchingReleases.add(entry.getKey());
            }
        }
        return Collections.unmodifiableList(matchingReleases);
    }

    private static final Store store = new Store();

    enum State {
        DRAFT, REVIEW, PUBLISHED;
    }

    static class Store {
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
            return "T_" + ++templateSeq;
        }

        public String nextReleaseId() {
            return "R_" + ++releaseSeq;
        }
    }

    static class Template {
        private final String id;
        private final String name;
        private final String text;

        private Template(String id, String name, String text) {
            this.id = id;
            this.name = name;
            this.text = text;
        }
    }

    static class Release {
        private final String id;
        private final String templateId;
        private final List<Version> versions = new ArrayList<>();
        private int nextVersionNumber = INITIAL_VERSION;
        private State state;

        private String headline;
        private String body;
        private String contact;
        private final Map<String, String> custom;
        private final Set<String> tags;

        private Release(String id, String headline, String body, String contact,
                       Map<String, String> customFields, Set<String> tags, State state, String templateId) {
            this.id = id;
            this.state = state;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = new HashMap<>(customFields);
            this.tags = new HashSet<>(tags);
            this.templateId = templateId;
            snapshot();
        }

        private void snapshot() {
            if (versions.stream().anyMatch(v -> v.number == nextVersionNumber)) {
                throw new IllegalStateException("Duplicate version number detected.");
            }
            Map<String, String> customCopy = new HashMap<>(custom);
            Version newVersion = new Version(nextVersionNumber++, headline, body, contact, customCopy);
            versions.add(newVersion);
        }
    }

    static class Version {
        private final int number;
        private final String headline;
        private final String body;
        private final String contact;
        private final Map<String, String> customCopy;

        private Version(int number, String headline, String body, String contact, Map<String, String> customFields) {
            this.number = number;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customCopy = new HashMap<>(customFields);
        }
    }

    static class Validator {
        private static final int MIN_LENGTH = 5;

        private static final Pattern EMAIL_PATTERN = Pattern.compile("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$");

        private static final Set<String> ALLOWED_FIELDS = new HashSet<>(Arrays.asList("headline", "body", "contact"));

        private static void validateFieldUpdate(Release release, String fieldKey, String newValue) {
            if (!ALLOWED_FIELDS.contains(fieldKey.toLowerCase())) {
                throw new IllegalArgumentException("Invalid field key: " + fieldKey);
            }
            if (release.state != State.DRAFT && release.state != State.REVIEW) {
                throw new IllegalArgumentException("Field update allowed only when the state is DRAFT or REVIEW");
            }
            validateValue(fieldKey.toLowerCase(), newValue);
        }

        private static void validateValue(String field, String value) {
            if (value == null || value.length() < MIN_LENGTH) {
                throw new IllegalArgumentException(field.toUpperCase() + " must not be less than " + MIN_LENGTH + " characters.");
            }
            if ("contact".equals(field)) {
                Matcher matcher = EMAIL_PATTERN.matcher(value);
                if (!matcher.matches()) {
                    throw new IllegalArgumentException("Invalid contact format. An email address is expected.");
                }
            }
        }

        private static void validateFields(String headline, String body, String contact) {
            validateValue("headline", headline);
            validateValue("body", body);
            validateValue("contact", contact);
        }
    }

    static class PlaceholderEngine {
        private static final Pattern PLACEHOLDER_PATTERN = Pattern.compile("\\$\\{([^}]+)\\}");

        private static String render(String template, Release release) {
            Matcher matcher = PLACEHOLDER_PATTERN.matcher(template);
            StringBuilder renderedText = new StringBuilder();

            int lastAppendEnd = 0;
            while (matcher.find()) {
                // Append the text between the last append end and the current match
                renderedText.append(template.substring(lastAppendEnd, matcher.start()));

                // Determine the replacement string for the current match
                String fieldName = matcher.group(1).trim().toLowerCase();
                String fieldValue;
                switch (fieldName) {
                    case "headline":
                        fieldValue = release.headline;
                        break;
                    case "body":
                        fieldValue = release.body;
                        break;
                    case "contact":
                        fieldValue = release.contact;
                        break;
                    default:
                        // Check custom fields
                        fieldValue = release.custom.get(fieldName);
                        // If not found in custom fields, keep it unchanged
                        if (fieldValue == null) {
                            fieldValue = matcher.group(0);
                        }
                        break;
                }

                // Replace the placeholder with the corresponding field value
                renderedText.append(fieldValue);

                // Move the end marker past this placeholder match
                lastAppendEnd = matcher.end();
            }
            renderedText.append(template.substring(lastAppendEnd));

            return renderedText.toString();
        }
    }
}