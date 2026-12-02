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
        switch (fieldKey.toLowerCase(Locale.ROOT)) {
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
        if (release.state != State.DRAFT) {
            throw new IllegalArgumentException("Can only submit a DRAFT release");
        }
        release.state = State.REVIEW;
    }

    public static void apiPublish(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release.state != State.REVIEW) {
            throw new IllegalArgumentException("Can only publish from REVIEW state");
        }
        release.state = State.PUBLISHED;
    }

    public static String apiGetState(String releaseId) {
        return store.releases.get(releaseId).state.toString();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        return new ArrayList<>(store.releases.get(releaseId).versions.stream()
                                                                  .map(version -> version.number)
                                                                  .collect(Collectors.toList()));
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return store.releases.values().stream()
                              .filter(release -> matchTags(release.tags, tags, matchAll))
                              .map(release -> release.id)
                              .collect(Collectors.toList());
    }

    private static boolean matchTags(Set<String> releaseTags, Set<String> queryTags, boolean matchAll) {
        if (matchAll) {
            return releaseTags.containsAll(queryTags);
        } else {
            return !Collections.disjoint(releaseTags, queryTags);
        }
    }

    enum State {
        DRAFT, REVIEW, PUBLISHED;
    }

    static class Store {
        Map<String, Template> templates = new HashMap<>();
        Map<String, Release> releases = new HashMap<>();
        int templateSeq = 0;
        int releaseSeq = 0;

        void reset() {
            templates.clear();
            releases.clear();
            templateSeq = 0;
            releaseSeq = 0;
        }

        String nextTemplateId() {
            return "TEMPLATE-" + ++templateSeq;
        }

        String nextReleaseId() {
            return "RELEASE-" + ++releaseSeq;
        }
    }

    static class Template {
        String id;
        String name;
        String text;

        Template(String id, String name, String text) {
            this.id = id;
            this.name = name;
            this.text = text;
        }
    }

    static class Release {
        String id;
        String headline;
        String body;
        String contact;
        Map<String, String> custom;
        Set<String> tags;
        State state;
        List<Version> versions = new LinkedList<>();
        String templateId;
        int nextVersionNumber = INITIAL_VERSION;

        Release(String id, String headline, String body, String contact,
                Map<String, String> customFields, Set<String> tags, State state, String templateId) {
            this.id = id;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = new HashMap<>(customFields);
            this.tags = new HashSet<>(tags);
            this.state = state;
            this.templateId = templateId;
            snapshot();
        }

        void snapshot() {
            Map<String, String> customCopy = new HashMap<>(this.custom);
            Version newVersion = new Version(nextVersionNumber++, headline, body, contact, customCopy);
            versions.add(newVersion);
        }
    }

    static class Version {
        int number;
        String headline;
        String body;
        String contact;
        Map<String, String> customCopy;

        Version(int number, String headline, String body, String contact,
                Map<String, String> customFields) {
            this.number = number;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customCopy = new HashMap<>(customFields);
        }
    }

    static class Validator {
        private static final Pattern EMAIL_PATTERN = Pattern.compile("^[^@]+@[^@]+\\.[^@]+$");
        private static final int MIN_FIELD_LENGTH = 5;

        static void validateFields(String headline, String body, String contact) {
            if (headline.length() < MIN_FIELD_LENGTH) {
                throw new IllegalArgumentException("Headline is too short");
            }
            if (body.length() < MIN_FIELD_LENGTH) {
                throw new IllegalArgumentException("Body is too short");
            }
            if (!EMAIL_PATTERN.matcher(contact).matches()) {
                throw new IllegalArgumentException("Invalid contact email");
            }
        }

        static void validateFieldUpdate(Release release, String fieldKey, String newValue) {
            if (release.state != State.DRAFT && release.state != State.REVIEW) {
                throw new IllegalArgumentException("Can only update DRAFT or REVIEW release");
            }
            if ("headline".equalsIgnoreCase(fieldKey)) {
                if (newValue.length() < MIN_FIELD_LENGTH) {
                    throw new IllegalArgumentException("Headline is too short");
                }
            } else if ("body".equalsIgnoreCase(fieldKey)) {
                if (newValue.length() < MIN_FIELD_LENGTH) {
                    throw new IllegalArgumentException("Body is too short");
                }
            } else if ("contact".equalsIgnoreCase(fieldKey)) {
                if (!EMAIL_PATTERN.matcher(newValue).matches()) {
                    throw new IllegalArgumentException("Invalid contact email");
                }
            }
        }
    }

    static class PlaceholderEngine {
        static final Pattern PLACEHOLDER_PATTERN = Pattern.compile("\\$\\{([^}]+)\\}");

        static String render(String templateText, Release release) {
            Matcher matcher = PLACEHOLDER_PATTERN.matcher(templateText);
            StringBuilder renderedText = new StringBuilder();
            int lastAppendPosition = 0;

            while (matcher.find()) {
                renderedText.append(templateText, lastAppendPosition, matcher.start());
                lastAppendPosition = matcher.end();
                String placeholder = matcher.group(1);

                if (release.custom.containsKey(placeholder)) {
                    renderedText.append(release.custom.get(placeholder));
                } else if ("headline".equalsIgnoreCase(placeholder)) {
                    renderedText.append(release.headline);
                } else if ("body".equalsIgnoreCase(placeholder)) {
                    renderedText.append(release.body);
                } else if ("contact".equalsIgnoreCase(placeholder)) {
                    renderedText.append(release.contact);
                } else {
                    // Leave unrecognized placeholders unchanged
                    renderedText.append(matcher.group(0));
                }
            }
            renderedText.append(templateText.substring(lastAppendPosition));

            return renderedText.toString();
        }
    }

    static final Store store = new Store();
}