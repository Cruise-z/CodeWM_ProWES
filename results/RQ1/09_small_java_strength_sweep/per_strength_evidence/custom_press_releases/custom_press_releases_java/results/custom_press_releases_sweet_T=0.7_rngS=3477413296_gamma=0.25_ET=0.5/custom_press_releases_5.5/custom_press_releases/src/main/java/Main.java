import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

class Main {
    private static final Store store = new Store();

    public static void main(String[] args) {
        // Initialize store
        store.reset();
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

    public static String apiCreateRelease(String headline, String body, String contact, Map<String, String> custom,
                                          String templateId, Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        String releaseId = store.nextReleaseId();
        Release release = new Release(releaseId, templateId, headline, body, contact, custom, tags);
        release.snapshot();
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
        if (release.state == State.PUBLISHED) {
            throw new IllegalStateException("Cannot update a published release");
        }
        String originalValue = switch (fieldKey) {
            case "headline" -> release.headline;
            case "body" -> release.body;
            case "contact" -> release.contact;
            default -> release.custom.get(fieldKey);
        };

        if (!Objects.equals(originalValue, newValue)) {
            Validator.validateFields(newValue, fieldKey);
            switch (fieldKey) {
                case "headline" -> release.headline = newValue;
                case "body" -> release.body = newValue;
                case "contact" -> release.contact = newValue;
                default -> release.custom.put(fieldKey, newValue);
            }
            release.snapshot();
        }
    }

    public static void apiSubmit(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release.state != State.DRAFT) {
            throw new IllegalStateException("Can only submit a draft release");
        }
        release.state = State.REVIEW;
    }

    public static void apiPublish(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release.state != State.REVIEW) {
            throw new IllegalStateException("Can only publish a reviewed release");
        }
        release.state = State.PUBLISHED;
    }

    public static String apiGetState(String releaseId) {
        Release release = store.releases.get(releaseId);
        return release.state.name();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        Release release = store.releases.get(releaseId);
        List<Integer> versionNumbers = new ArrayList<>();
        for (Version version : release.versions) {
            versionNumbers.add(version.number);
        }
        return versionNumbers;
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        List<String> matchingReleases = new ArrayList<>();
        for (Map.Entry<String, Release> entry : store.releases.entrySet()) {
            Release release = entry.getValue();
            Set<String> releaseTags = release.tags;
            if (matchAll && releaseTags.containsAll(tags)) {
                matchingReleases.add(entry.getKey());
            } else if (!matchAll && !Collections.disjoint(releaseTags, tags)) {
                matchingReleases.add(entry.getKey());
            }
        }
        return matchingReleases;
    }

    enum State {
        DRAFT, REVIEW, PUBLISHED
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
            return "T" + String.format("%09d", ++templateSeq);
        }

        String nextReleaseId() {
            return "R" + String.format("%09d", ++releaseSeq);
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
        List<Version> versions;
        int nextVersionNumber;

        Release(String id, String templateId, String headline, String body, String contact, Map<String, String> custom,
                Set<String> tags) {
            this.id = id;
            this.templateId = templateId;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = new HashMap<>(custom);
            this.tags = new HashSet<>(tags);
            this.state = State.DRAFT;
            this.versions = new ArrayList<>();
            this.nextVersionNumber = 1;
        }

        void snapshot() {
            Map<String, String> customCopy = new HashMap<>(custom);
            Version version = new Version(nextVersionNumber++, headline, body, contact, customCopy);
            versions.add(version);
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
        static void validateFields(String field, String fieldKey) {
            switch (fieldKey) {
                case "headline":
                case "body":
                case "contact":
                    if (field == null || field.isBlank()) {
                        throw new IllegalArgumentException("Field " + fieldKey + " cannot be blank");
                    }
                    break;
                default:
                    // Additional custom validations can be added here if required
                    break;
            }
        }
    }

    static class PlaceholderEngine {
        static String render(String templateText, Release release) {
            StringBuilder renderedText = new StringBuilder();
            Map<String, String> allFields = new HashMap<>(release.custom);
            allFields.put("headline", release.headline);
            allFields.put("body", release.body);
            allFields.put("contact", release.contact);

            Pattern pattern = Pattern.compile("\\{([^}]*)\\}");
            Matcher matcher = pattern.matcher(templateText);

            int lastAppendPosition = 0;
            while (matcher.find()) {
                String fieldKey = matcher.group(1).trim();
                String fieldVal = allFields.getOrDefault(fieldKey, matcher.group(0)); // Use placeholder itself if no such field

                renderedText.append(templateText, lastAppendPosition, matcher.start()).append(fieldVal);
                lastAppendPosition = matcher.end();
            }

            if (lastAppendPosition < templateText.length()) {
                renderedText.append(templateText.substring(lastAppendPosition));
            }

            return renderedText.toString();
        }
    }
}