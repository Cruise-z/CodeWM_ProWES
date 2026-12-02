import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

class Main {
    private static final Store STORE = new Store();

    public static void main(String[] args) {
        // Initialize and reset the in-memory store
        STORE.reset();
    }

    public static void resetInMemoryStore() {
        STORE.reset();
    }

    public static String apiCreateTemplate(String name, String templateText) {
        String templateId = STORE.nextTemplateId();
        Template template = new Template(templateId, name, templateText);
        STORE.templates.put(template.id, template);
        return template.id;
    }

    public static String apiCreateRelease(String headline, String body, String contact, Map<String, String> custom, String templateId, Set<String> tags) {
        Validator.validateFields(headline, body, contact);

        String releaseId = STORE.nextReleaseId();
        Template template = STORE.templates.get(templateId);
        Release release = new Release(releaseId, template, headline, body, contact, custom, tags);
        release.snapshot();

        STORE.releases.put(release.id, release);
        return release.id;
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = STORE.releases.get(releaseId);
        Template template = STORE.templates.get(release.templateId);
        return PlaceholderEngine.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = STORE.releases.get(releaseId);
        if (release.state == State.DRAFT || release.state == State.REVIEW) {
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
            }
            Validator.validateFields(release.headline, release.body, release.contact);
            release.snapshot();
        } else {
            throw new IllegalStateException("Cannot update a published release");
        }
    }

    public static void apiSubmit(String releaseId) {
        Release release = STORE.releases.get(releaseId);
        if (release.state == State.DRAFT) {
            release.state = State.REVIEW;
        } else {
            throw new IllegalStateException("Can only submit a draft");
        }
    }

    public static void apiPublish(String releaseId) {
        Release release = STORE.releases.get(releaseId);
        if (release.state == State.REVIEW) {
            release.state = State.PUBLISHED;
        } else {
            throw new IllegalStateException("Can only publish from review state");
        }
    }

    public static String apiGetState(String releaseId) {
        Release release = STORE.releases.get(releaseId);
        return release.state.name();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        Release release = STORE.releases.get(releaseId);
        List<Integer> versionNumbers = new ArrayList<>();
        for (Version version : release.versions) {
            versionNumbers.add(version.number);
        }
        return versionNumbers;
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        List<String> matchedReleases = new ArrayList<>();

        for (Release release : STORE.releases.values()) {
            if (release.tags.containsAll(tags) || !matchAll && !Collections.disjoint(release.tags, tags)) {
                matchedReleases.add(release.id);
            }
        }

        return matchedReleases;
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
            return "tpl-" + (++templateSeq);
        }

        public String nextReleaseId() {
            return "rel-" + (++releaseSeq);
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
        public State state;
        public final List<Version> versions;
        public int nextVersionNumber;

        public Release(String id, Template template, String headline, String body, String contact, Map<String, String> custom, Set<String> tags) {
            this.id = id;
            this.templateId = template.id;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = custom;
            this.tags = tags;
            this.state = State.DRAFT;
            this.versions = new ArrayList<>();
            this.nextVersionNumber = 0;
        }

        public void snapshot() {
            Version version = new Version(++nextVersionNumber, this.headline, this.body, this.contact, new HashMap<>(this.custom));
            versions.add(version);
        }
    }

    private static class Version {
        public final int number;
        public final String headline;
        public final String body;
        public final String contact;
        public final Map<String, String> customCopy;

        public Version(int number, String headline, String body, String contact, Map<String, String> custom) {
            this.number = number;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customCopy = Collections.unmodifiableMap(new HashMap<>(custom));
        }
    }

    private static class Validator {
        private static final Set<Character> FORBIDDEN_CHARS = new HashSet<>(Arrays.asList('<', '>', '&', '"', '\''));

        public static void validateFields(String headline, String body, String contact) {
            if (containsForbiddenChars(headline) || containsForbiddenChars(body) || containsForbiddenChars(contact)) {
                throw new IllegalArgumentException("Input contains forbidden characters");
            }
        }

        private static boolean containsForbiddenChars(String input) {
            for (char c : input.toCharArray()) {
                if (FORBIDDEN_CHARS.contains(c)) {
                    return true;
                }
            }
            return false;
        }
    }

    private static class PlaceholderEngine {
        private static final Pattern PLACEHOLDER_PATTERN = Pattern.compile("\\{\\{(.*?)\\}\\}");

        public static String render(String templateText, Release release) {
            Matcher matcher = PLACEHOLDER_PATTERN.matcher(templateText);

            StringBuffer sb = new StringBuffer();
            while (matcher.find()) {
                String key = matcher.group(1).strip();
                String replacement = switch (key) {
                    case "headline" -> release.headline;
                    case "body" -> release.body;
                    case "contact" -> release.contact;
                    default -> release.custom.getOrDefault(key, "{{" + key + "}}");
                };
                matcher.appendReplacement(sb, replacement.replace("$", "\\$"));  // Handle regex $ sign
            }
            matcher.appendTail(sb);

            return sb.toString();
        }
    }

    private enum State {
        DRAFT,
        REVIEW,
        PUBLISHED
    }
}