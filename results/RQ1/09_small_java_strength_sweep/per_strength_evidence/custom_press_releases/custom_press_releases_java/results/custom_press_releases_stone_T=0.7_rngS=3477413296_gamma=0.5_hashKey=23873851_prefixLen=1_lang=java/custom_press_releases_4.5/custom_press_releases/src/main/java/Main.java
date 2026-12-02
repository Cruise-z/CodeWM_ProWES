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
            throw new IllegalStateException("Cannot update a published release.");
        }

        switch (fieldKey) {
            case "headline" -> Validator.validateFields(newValue, release.body, release.contact);
            case "body" -> Validator.validateFields(release.headline, newValue, release.contact);
            case "contact" -> Validator.validateFields(release.headline, release.body, newValue);
            default -> throw new IllegalArgumentException("Invalid field key");
        }

        release.updateField(fieldKey, newValue);
        release.snapshot();
    }

    public static void apiSubmit(String releaseId) {
        STATE_MACHINE.transitionToReview(releaseId);
    }

    public static void apiPublish(String releaseId) {
        STATE_MACHINE.transitionToPublished(releaseId);
    }

    public static String apiGetState(String releaseId) {
        Release release = STORE.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release with provided ID not found.");
        }
        return release.state.toString();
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
            if (matchAll) {
                if (release.tags.containsAll(tags)) {
                    matchedReleases.add(release.id);
                }
            } else {
                if (release.tags.stream().anyMatch(tags::contains)) {
                    matchedReleases.add(release.id);
                }
            }
        }

        Collections.sort(matchedReleases); // Deterministic ordering
        return matchedReleases;
    }

    private static final class STATE_MACHINE {
        private static void transitionToReview(String releaseId) {
            Release release = STORE.releases.get(releaseId);
            if (release == null) {
                throw new IllegalArgumentException("Release with provided ID not found.");
            }
            if (release.state != State.DRAFT) {
                throw new IllegalStateException("Can only submit a DRAFT to REVIEW state");
            }
            release.setState(State.REVIEW);
        }

        private static void transitionToPublished(String releaseId) {
            Release release = STORE.releases.get(releaseId);
            if (release == null) {
                throw new IllegalArgumentException("Release with provided ID not found.");
            }
            if (release.state != State.REVIEW) {
                throw new IllegalStateException("Can only publish from REVIEW state");
            }
            release.setState(State.PUBLISHED);
        }
    }

    private static final class Store {
        final Map<String, Template> templates = new HashMap<>();
        final Map<String, Release> releases = new HashMap<>();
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

    private static final class Template {
        final String id;
        final String name;
        final String text;

        Template(String id, String name, String text) {
            this.id = id;
            this.name = name;
            this.text = text;
        }
    }

    private static final class Release {
        final String id;
        final String templateId;
        String headline;
        String body;
        String contact;
        final Map<String, String> custom;
        final Set<String> tags;
        State state;
        final List<Version> versions = new ArrayList<>();
        int nextVersionNumber = 0;

        Release(String id, Template template, String headline, String body, String contact, Map<String, String> custom, Set<String> tags) {
            this.id = id;
            this.templateId = template.id;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = custom != null ? new HashMap<>(custom) : new HashMap<>();
            this.tags = new HashSet<>(tags);
            this.state = State.DRAFT;
        }

        void setState(State newState) {
            this.state = newState;
        }

        void updateField(String key, String newValue) {
            switch (key) {
                case "headline" -> this.headline = newValue;
                case "body" -> this.body = newValue;
                case "contact" -> this.contact = newValue;
            }
        }

        void snapshot() {
            Version version = new Version(++nextVersionNumber, this.headline, this.body, this.contact, new HashMap<>(this.custom));
            versions.add(version);
        }
    }

    private static final class Version {
        final int number;
        final String headline;
        final String body;
        final String contact;
        final Map<String, String> custom;

        Version(int number, String headline, String body, String contact, Map<String, String> custom) {
            this.number = number;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = new HashMap<>(custom);
        }
    }

    private static final class Validator {
        private static final Pattern VALID_FIELD_PATTERN = Pattern.compile("^[\\w ,.-]+$"); // Simplified validation

        static void validateFields(String headline, String body, String contact) {
            if (headline == null || !isValidField(headline) ||
                body == null || !isValidField(body) ||
                contact == null || !isValidField(contact)) {
                throw new IllegalArgumentException("Invalid field input");
            }
        }

        private static boolean isValidField(String value) {
            Matcher matcher = VALID_FIELD_PATTERN.matcher(value);
            return matcher.matches();
        }
    }

    private static final class PlaceholderEngine {
        static String render(String templateText, Release release) {
            String result = templateText.replace("${headline}", release.headline)
                                       .replace("${body}", release.body)
                                       .replace("${contact}", release.contact);

            for (Map.Entry<String, String> entry : release.custom.entrySet()) {
                result = result.replace("${custom[" + entry.getKey() + "]}", entry.getValue());
            }

            return result;
        }
    }

    private enum State {
        DRAFT, REVIEW, PUBLISHED
    }
}