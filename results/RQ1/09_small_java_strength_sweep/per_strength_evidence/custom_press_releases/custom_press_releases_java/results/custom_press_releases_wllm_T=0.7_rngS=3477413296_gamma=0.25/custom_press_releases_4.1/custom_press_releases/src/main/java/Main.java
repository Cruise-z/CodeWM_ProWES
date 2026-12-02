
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
        return store.registerTemplate(name, templateText);
    }

    public static String apiCreateRelease(String headline, String body, String contact, Map<String, String> custom,
                                          String templateId, Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        return store.registerRelease(new Release(headline, body, contact, custom, templateId, tags));
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = store.getReleaseById(releaseId);
        Template template = store.getTemplateById(release.templateId);
        return PlaceholderEngine.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = store.getReleaseById(releaseId);
        if (release.state != State.DRAFT && release.state != State.REVIEW) {
            throw new IllegalStateException("Can only update fields in DRAFT or REVIEW state");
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
        }
        // Validate updated fields
        Validator.validateFields(release.headline, release.body, release.contact);
        // Snapshot the update as a new version
        release.snapshot();
    }

    public static void apiSubmit(String releaseId) {
        Release release = store.getReleaseById(releaseId);
        if (release.state != State.DRAFT) {
            throw new IllegalStateException("Can only transition from DRAFT to REVIEW");
        }
        release.state = State.REVIEW;
    }

    public static void apiPublish(String releaseId) {
        Release release = store.getReleaseById(releaseId);
        if (release.state != State.REVIEW) {
            throw new IllegalStateException("Can only transition from REVIEW to PUBLISHED");
        }
        release.state = State.PUBLISHED;
    }

    public static String apiGetState(String releaseId) {
        return store.getReleaseById(releaseId).state.toString();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        return Collections.unmodifiableList(store.getReleaseById(releaseId).versions.stream()
                .map(v -> v.number)
                .toList());
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return Collections.unmodifiableList(store.searchReleasesByTags(tags, matchAll));
    }

    enum State {
        DRAFT, REVIEW, PUBLISHED;
    }

    static class Store {
        private final Map<String, Template> templates = new HashMap<>();
        private final Map<String, Release> releases = new HashMap<>();
        private int templateSeq = 0;
        private int releaseSeq = 0;

        String nextTemplateId() {
            return "T_" + String.format("%09d", templateSeq++);
        }

        String nextReleaseId() {
            return "R_" + String.format("%09d", releaseSeq++);
        }

        String registerTemplate(String name, String templateText) {
            String templateId = nextTemplateId();
            templates.put(templateId, new Template(templateId, name, templateText));
            return templateId;
        }

        String registerRelease(Release release) {
            release.id = nextReleaseId();
            release.snapshot();
            releases.put(release.id, release);
            return release.id;
        }

        Release getReleaseById(String releaseId) {
            Release release = releases.get(releaseId);
            if (release == null) {
                throw new IllegalArgumentException("Invalid Release Id");
            }
            return release;
        }

        Template getTemplateById(String templateId) {
            Template template = templates.get(templateId);
            if (template == null) {
                throw new IllegalArgumentException("Invalid Template Id");
            }
            return template;
        }

        void reset() {
            templates.clear();
            releases.clear();
            templateSeq = 0;
            releaseSeq = 0;
        }

        List<String> searchReleasesByTags(Set<String> tags, boolean matchAll) {
            return releases.values().stream()
                    .filter(rel -> matchAll ?
                            rel.tags.containsAll(tags) :
                            !Collections.disjoint(rel.tags, tags))
                    .map(rel -> rel.id)
                    .toList();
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
        String templateId;
        String headline;
        String body;
        String contact;
        Map<String, String> custom;
        Set<String> tags;
        State state;
        List<Version> versions = new ArrayList<>();
        int nextVersionNumber = 1;

        Release(String headline, String body, String contact, Map<String, String> custom,
                String templateId, Set<String> tags) {
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = new HashMap<>(custom == null ? Collections.emptyMap() : custom);
            this.templateId = templateId;
            this.tags = new HashSet<>(tags == null ? Collections.emptySet() : tags);
            this.state = State.DRAFT;
            snapshot();
        }

        void snapshot() {
            Map<String, String> customCopy = new HashMap<>(custom);
            customCopy.remove(null); // Avoid null entries in copy
            versions.add(new Version(nextVersionNumber++, headline, body, contact, customCopy));
        }
    }

    static class Version {
        int number;
        String headline;
        String body;
        String contact;
        Map<String, String> customCopy;

        Version(int number, String headline, String body, String contact, Map<String, String> customCopy) {
            this.number = number;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customCopy = new HashMap<>(customCopy);
        }
    }

    static class Validator {
        static void validateFields(String headline, String body, String contact) {
            Objects.requireNonNull(headline);
            Objects.requireNonNull(body);
            Objects.requireNonNull(contact);
            // Simple validation checks for non-empty strings and valid email
            if (headline.trim().isEmpty()) {
                throw new IllegalArgumentException("Invalid headline");
            }
            if (body.trim().isEmpty()) {
                throw new IllegalArgumentException("Invalid body");
            }
            if (!Pattern.matches("^[\\w.-]+@[^@]+\\.[^@]+$", contact)) {
                throw new IllegalArgumentException("Invalid contact email");
            }
        }
    }

    static class PlaceholderEngine {
        static String render(String templateText, Release release) {
            Map<String, String> allFields = new HashMap<>(release.custom);
            allFields.put("headline", release.headline);
            allFields.put("body", release.body);
            allFields.put("contact", release.contact);

            StringBuilder result = new StringBuilder();
            for (String segment : templateText.split("{{(?![^{}]*}})", -1)) {
                Matcher m = Pattern.compile("\\{\\{(\\w+)\\}\\}").matcher(segment);
                while (m.find()) {
                    String fieldKey = m.group(1);
                    String replacement = allFields.getOrDefault(fieldKey, segment); // Replace or unchanged
                    segment = segment.replaceFirst(Pattern.quote(m.group(0)), Matcher.quoteReplacement(replacement));
                }
                result.append(segment);
            }
            return result.toString();
        }
    }
}