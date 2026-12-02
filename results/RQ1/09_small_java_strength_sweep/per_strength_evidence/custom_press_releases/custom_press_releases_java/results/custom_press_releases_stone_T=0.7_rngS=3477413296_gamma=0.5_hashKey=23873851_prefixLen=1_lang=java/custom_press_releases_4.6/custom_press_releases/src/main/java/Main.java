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
            throw new IllegalArgumentException("Template with provided ID not found.");
        }

        Release release = new Release(releaseId, template, headline, body, contact, custom, tags);
        release.snapshot();
        STORE.releases.put(release.id, release);
        return release.id;
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = STORE.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release with provided ID not found.");
        }

        Template template = STORE.templates.get(release.templateId);
        if (template == null) {
            throw new IllegalArgumentException("Template for release with provided ID not found.");
        }

        return PlaceholderEngine.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = STORE.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release with provided ID not found.");
        }

        if (release.state != State.DRAFT && release.state != State.REVIEW) {
            throw new IllegalStateException("Release can not be modified in its current state: " + release.state);
        }

        switch (fieldKey) {
            case "headline" -> {
                Validator.validateFields(newValue, release.body, release.contact);
                release.headline = newValue;
            }
            case "body" -> {
                Validator.validateFields(release.headline, newValue, release.contact);
                release.body = newValue;
            }
            case "contact" -> {
                Validator.validateFields(release.headline, release.body, newValue);
                release.contact = newValue;
            }
            default -> release.custom.put(fieldKey, newValue);
        }

        release.snapshot();
    }

    public static void apiSubmit(String releaseId) {
        Release release = STORE.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release with provided ID not found.");
        }

        if (release.state != State.DRAFT) {
            throw new IllegalStateException("Release can not transition from " + release.state + " to SUBMIT.");
        }

        release.state = State.REVIEW;
    }

    public static void apiPublish(String releaseId) {
        Release release = STORE.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release with provided ID not found.");
        }

        if (release.state != State.REVIEW) {
            throw new IllegalStateException("Release can not transition from " + release.state + " to PUBLISH.");
        }

        release.state = State.PUBLISHED;
    }

    public static String apiGetState(String releaseId) {
        Release release = STORE.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release with provided ID not found.");
        }

        return release.state.name();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        Release release = STORE.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release with provided ID not found.");
        }

        List<Integer> versionNumbers = new ArrayList<>();
        for (Version version : release.versions) {
            versionNumbers.add(version.number);
        }
        return versionNumbers;
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        List<String> matchedReleases = new ArrayList<>();

        for (Release release : STORE.releases.values()) {
            if (tags.isEmpty() || (matchAll ? tags.size() == release.tags.retainAll(tags) : !release.tags.retainAll(tags).isEmpty())) {
                matchedReleases.add(release.id);
            }
        }

        Collections.sort(matchedReleases);
        return matchedReleases;
    }

    private static class Store {
        private final Map<String, Template> templates = new HashMap<>();
        private final Map<String, Release> releases = new HashMap<>();
        private int templateSeq = 0;
        private int releaseSeq = 0;

        void reset() {
            templates.clear();
            releases.clear();
            templateSeq = 0;
            releaseSeq = 0;
        }

        String nextTemplateId() {
            return "tpl-" + (++templateSeq);
        }

        String nextReleaseId() {
            return "rel-" + (++releaseSeq);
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

        Release(String id, Template template, String headline, String body, String contact, Map<String, String> custom, Set<String> tags) {
            this.id = id;
            this.templateId = template.id;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = new HashMap<>(custom);
            this.tags = new HashSet<>(tags);
            this.state = State.DRAFT;
            this.versions = new ArrayList<>();
            this.nextVersionNumber = 0;
        }

        void snapshot() {
            Version version = new Version(++nextVersionNumber, headline, body, contact, new HashMap<>(custom));
            versions.add(version);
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
    }

    private static class Validator {
        private static final String EMAIL_PATTERN = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
        private static final String PHONE_PATTERN = "^\\+?\\d{5,15}$";

        static void validateFields(String headline, String body, String contact) {
            if (headline == null || headline.trim().length() < 10) {
                throw new IllegalArgumentException("Headline must be at least 10 characters long and not null.");
            }
            if (body == null || body.trim().length() < 20) {
                throw new IllegalArgumentException("Body must be at least 20 characters long and not null.");
            }
            if (contact == null || !(Pattern.matches(EMAIL_PATTERN, contact) || Pattern.matches(PHONE_PATTERN, contact))) {
                throw new IllegalArgumentException("Contact must be a valid email or phone number and not null.");
            }
        }
    }

    private static class PlaceholderEngine {
        private static final Pattern PLACEHOLDER_PATTERN = Pattern.compile("\\{(\\w+)}");

        static String render(String templateText, Release release) {
            Matcher matcher = PLACEHOLDER_PATTERN.matcher(templateText);
            StringBuffer buffer = new StringBuffer();

            while (matcher.find()) {
                String key = matcher.group(1);
                String replacement = switch (key) {
                    case "headline" -> release.headline;
                    case "body" -> release.body;
                    case "contact" -> release.contact;
                    default -> release.custom.getOrDefault(key, matcher.group());
                };
                matcher.appendReplacement(buffer, replacement);
            }
            matcher.appendTail(buffer);

            return buffer.toString();
        }
    }

    private enum State {
        DRAFT,
        REVIEW,
        PUBLISHED
    }
}