import java.util.*;
import java.util.stream.Collectors;
import java.nio.charset.StandardCharsets;

class Main {
    public static final Store store = new Store();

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
        switch (fieldKey.toLowerCase(Locale.ROOT)) {
            case "headline":
                Validator.validateHeadline(newValue);
                release.headline = newValue;
                release.snapshot();
                break;
            case "body":
                Validator.validateBody(newValue);
                release.body = newValue;
                release.snapshot();
                break;
            case "contact":
                Validator.validateContact(newValue);
                release.contact = newValue;
                release.snapshot();
                break;
            default:
                release.custom.put(fieldKey, newValue);
                release.snapshot();
                break;
        }
    }

    public static void apiSubmit(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release.state != State.DRAFT) {
            throw new IllegalArgumentException("Can only submit from DRAFT state");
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
        Release release = store.releases.get(releaseId);
        return release.state.name();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        Release release = store.releases.get(releaseId);
        return release.versions.stream()
                              .map(version -> version.number)
                              .collect(Collectors.toList());
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return store.releases.values().stream()
                              .filter(release -> matchTags(release.tags, tags, matchAll))
                              .map(release -> release.id)
                              .collect(Collectors.toList());
    }

    private static boolean matchTags(Set<String> releaseTags, Set<String> queryTags, boolean matchAll) {
        return matchAll ? releaseTags.containsAll(queryTags) : !queryTags.stream()
                                                                          .allMatch(t -> !releaseTags.contains(t));
    }

    static class Store {
        private final Map<String, Template> templates = new HashMap<>();
        private final Map<String, Release> releases = new HashMap<>();
        private int templateSeq = 0;
        private int releaseSeq = 0;

        private void reset() {
            templates.clear();
            releases.clear();
            templateSeq = 0;
            releaseSeq = 0;
        }

        private String nextTemplateId() {
            return "TEMPLATE-" + (templateSeq++);
        }

        private String nextReleaseId() {
            return "RELEASE-" + (releaseSeq++);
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
        private int nextVersionNumber = 0;
        private State state;

        private String headline;
        private String body;
        private String contact;
        private final Map<String, String> custom;
        private final Set<String> tags;

        private Release(String id, String headline, String body, String contact,
                       Map<String, String> customFields, Set<String> tags, State initialState, String templateId) {
            this.id = id;
            this.templateId = templateId;
            this.state = initialState;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = new HashMap<>(customFields);
            this.tags = new HashSet<>(tags);
            snapshot();
        }

        private void snapshot() {
            if (state != State.PUBLISHED && nextVersionNumber++ > 0) {
                versions.add(new Version(this));
            }
        }
    }

    static class Version {
        private final int number;
        private final String headline;
        private final String body;
        private final String contact;
        private final Map<String, String> customCopy;

        private Version(Release release) {
            this.number = release.nextVersionNumber;
            this.headline = release.headline;
            this.body = release.body;
            this.contact = release.contact;
            this.customCopy = new HashMap<>(release.custom);
        }
    }

    static class Validator {
        private static final int MIN_HEADLINE_LENGTH = 10;
        private static final int MIN_BODY_LENGTH = 20;
        private static final int MIN_CONTACT_LENGTH = 5;

        private static void validateFields(String headline, String body, String contact) {
            validateHeadline(headline);
            validateBody(body);
            validateContact(contact);
        }

        private static void validateHeadline(String headline) {
            if (headline.length() < MIN_HEADLINE_LENGTH) {
                throw new IllegalArgumentException("Invalid headline length");
            }
        }

        private static void validateBody(String body) {
            if (body.length() < MIN_BODY_LENGTH) {
                throw new IllegalArgumentException("Invalid body length");
            }
        }

        private static void validateContact(String contact) {
            if (contact.length() < MIN_CONTACT_LENGTH) {
                throw new IllegalArgumentException("Invalid contact length");
            }
        }
    }

    static class PlaceholderEngine {
        private static final StandardCharsets CHARSET = StandardCharsets.UTF_8;

        private static String render(String templateText, Release release) {
            StringBuilder output = new StringBuilder();
            StringBuilder keyBuffer = new StringBuilder();
            boolean inKey = false;

            for (char c : templateText.toCharArray()) {
                if (c == '{') {
                    if (inKey) {
                        keyBuffer.append(c); // nested brace
                    } else {
                        inKey = true; // open placeholder key
                    }
                } else if (c == '}') {
                    if (inKey) {
                        String key = keyBuffer.toString().trim();
                        String resolvedValue = resolveKey(key, release);
                        output.append(resolvedValue);
                        keyBuffer.setLength(0);
                        inKey = false;
                    } else {
                        keyBuffer.append(c); // close placeholder key
                    }
                } else if (inKey) {
                    keyBuffer.append(c); // accumulate key
                } else {
                    output.append(c); // normal text
                }
            }
            return output.toString();
        }

        private static String resolveKey(String key, Release release) {
            switch (key.toLowerCase(Locale.ROOT)) {
                case "headline":
                    return escapeOutput(release.headline);
                case "body":
                    return escapeOutput(release.body);
                case "contact":
                    return escapeOutput(release.contact);
                default:
                    return escapeOutput(release.custom.getOrDefault(key, "{" + key + "}"));
            }
        }

        private static String escapeOutput(String str) {
            return Optional.ofNullable(str)
                           .map(s -> s.replace("&", "&amp;")
                                       .replace("<", "&lt;")
                                       .replace(">", "&gt;")
                                       .replace("\"", "&quot;")
                                       .replace("'", "&#x27;"))
                           .orElse("");
        }
    }

    enum State {
        DRAFT,
        REVIEW,
        PUBLISHED;
    }
}