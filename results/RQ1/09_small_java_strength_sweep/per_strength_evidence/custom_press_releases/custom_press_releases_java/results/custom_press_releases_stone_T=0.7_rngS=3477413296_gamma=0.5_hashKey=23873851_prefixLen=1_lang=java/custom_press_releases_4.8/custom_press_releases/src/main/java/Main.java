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
        if (template == null) {
            throw new IllegalArgumentException("Template does not exist.");
        }

        Release release = new Release(releaseId, template, headline, body, contact, custom, tags);
        release.snapshot();  // Initial snapshot
        STORE.releases.put(release.id, release);
        return release.id;
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = STORE.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release does not exist.");
        }

        Template template = STORE.templates.get(release.templateId);
        if (template == null) {
            throw new IllegalArgumentException("Template does not exist.");
        }

        return PlaceholderEngine.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = STORE.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release does not exist.");
        }

        if (!Arrays.asList(State.DRAFT, State.REVIEW).contains(release.state)) {
            throw new IllegalStateException("Can not update a published release.");
        }

        switch (fieldKey) {
            case "headline" -> {
                release.headline = newValue;
            }
            case "body" -> {
                release.body = newValue;
            }
            case "contact" -> {
                release.contact = newValue;
            }
            default -> {
                release.custom.put(fieldKey, newValue);
            }
        }

        Validator.validateFields(release.headline, release.body, release.contact);

        release.snapshot();  // Take a snapshot of changes
    }

    public static void apiSubmit(String releaseId) {
        apiTransitionState(releaseId, State.DRAFT, State.REVIEW);
    }

    public static void apiPublish(String releaseId) {
        apiTransitionState(releaseId, State.REVIEW, State.PUBLISHED);
    }

    private static void apiTransitionState(String releaseId, State from, State to) {
        Release release = STORE.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release does not exist.");
        }

        if (release.state != from) {
            throw new IllegalStateException(String.format("Expected state %s, but found %s.", from, release.state));
        }

        release.state = to;
    }

    public static String apiGetState(String releaseId) {
        Release release = STORE.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release does not exist.");
        }

        return release.state.name();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        Release release = STORE.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release does not exist.");
        }

        List<Integer> versionNumbers = new ArrayList<>();
        for (Version v : release.versions) {
            versionNumbers.add(v.number);
        }
        return versionNumbers;
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        List<String> matchedReleases = new ArrayList<>();

        for (Release release : STORE.releases.values()) {
            if (tags.isEmpty() || (matchAll ? tags.addAll(release.tags) : !tags.disjoint(release.tags))) {
                matchedReleases.add(release.id);
            }
        }

        return matchedReleases;
    }

    private static class Store {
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
            return "tpl-" + templateSeq++;
        }

        String nextReleaseId() {
            return "rel-" + releaseSeq++;
        }
    }

    private static class Template {
        String id;
        String name;
        String text;

        Template(String id, String name, String text) {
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

        Release(String id, Template template, String headline, String body, String contact, Map<String, String> custom, Set<String> tags) {
            this.id = id;
            this.templateId = template.id;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = new HashMap<>(custom != null ? custom : Map.of());
            this.tags = new HashSet<>(tags != null ? tags : Set.of());
            this.state = State.DRAFT;
            this.versions = new LinkedList<>();
            this.nextVersionNumber = 0;
        }

        void snapshot() {
            Version version = new Version(this.nextVersionNumber++, this.headline, this.body, this.contact, new HashMap<>(this.custom));
            versions.add(version);
        }
    }

    private static class Version {
        int number;
        String headline;
        String body;
        String contact;
        Map<String, String> customCopy;

        Version(int number, String headline, String body, String contact, Map<String, String> custom) {
            this.number = number;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customCopy = custom;
        }
    }

    private static class Validator {
        private static final String HEADLINE_REGEX = "^.{1,255}$";
        private static final String BODY_REGEX = "^.{1,4000}$";
        private static final String CONTACT_REGEX = "^.{1,255}$";

        static void validateFields(String headline, String body, String contact) {
            if (headline == null || !Matcher.matches(HEADLINE_REGEX, headline)) {
                throw new IllegalArgumentException("Invalid headline.");
            }

            if (body == null || !Matcher.matches(BODY_REGEX, body)) {
                throw new IllegalArgumentException("Invalid body.");
            }

            if (contact == null || !Matcher.matches(CONTACT_REGEX, contact)) {
                throw new IllegalArgumentException("Invalid contact.");
            }
        }
    }

    private static class PlaceholderEngine {
        static String render(String templateText, Release release) {
            if (release == null || release.headline == null || release.body == null || release.contact == null) {
                throw new NullPointerException("Release or its properties is null");
            }

            String result = templateText.replaceAll("\\{HEADLINE\\}", escapeSpecialChars(release.headline))
                                        .replaceAll("\\{BODY\\}", escapeSpecialChars(release.body))
                                        .replaceAll("\\{CONTACT\\}", escapeSpecialChars(release.contact));

            for (Map.Entry<String, String> entry : release.custom.entrySet()) {
                result = result.replaceAll(String.format("\\{%s\\}", entry.getKey().toUpperCase(Locale.ROOT)), escapeSpecialChars(entry.getValue()));
            }

            return result;
        }

        private static String escapeSpecialChars(String input) {
            return Matcher.replaceAllFrom(Pattern.compile("([\\\\\\$])"), Matcher.quoteReplacement("$0"), input);
        }
    }

    private enum State {
        DRAFT,
        REVIEW,
        PUBLISHED
    }
}