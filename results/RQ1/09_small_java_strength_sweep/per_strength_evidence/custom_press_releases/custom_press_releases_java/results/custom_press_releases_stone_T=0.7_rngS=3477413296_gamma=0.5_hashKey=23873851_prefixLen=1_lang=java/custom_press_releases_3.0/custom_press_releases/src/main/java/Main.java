import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

class Main {
    private static final Store STORE = new Store();

    public static void main(String[] args) {
        STORE.reset();
    }

    public static void resetInMemoryStore() {
        STORE.reset();
    }

    public static String apiCreateTemplate(String name, String templateText) {
        String templateId = STORE.nextTemplateId();
        Template template = new Template(templateId, name, templateText);
        STORE.templates.put(templateId, template);
        return templateId;
    }

    public static String apiCreateRelease(
            String headline, String body, String contact,
            Map<String, String> customFields, String templateId,
            Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        String releaseId = STORE.nextReleaseId();
        Template template = STORE.templates.get(templateId);
        Release release = new Release(releaseId, template, headline, body, contact, customFields, tags);
        STORE.releases.put(releaseId, release);
        release.snapshot();
        return releaseId;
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
                    Validator.validateFields(newValue, release.body, release.contact);
                    release.headline = newValue;
                    break;
                case "body":
                    Validator.validateFields(release.headline, newValue, release.contact);
                    release.body = newValue;
                    break;
                case "contact":
                    Validator.validateFields(release.headline, release.body, newValue);
                    release.contact = newValue;
                    break;
                default:
                    release.custom.put(fieldKey, newValue);
            }
            release.snapshot();
        } else {
            throw new IllegalStateException("Cannot update fields after publication.");
        }
    }

    public static void apiSubmit(String releaseId) {
        Release release = STORE.releases.get(releaseId);
        if (release.state == State.DRAFT) {
            release.state = State.REVIEW;
        } else {
            throw new IllegalStateException("Can only submit from DRAFT state.");
        }
    }

    public static void apiPublish(String releaseId) {
        Release release = STORE.releases.get(releaseId);
        if (release.state == State.REVIEW) {
            release.state = State.PUBLISHED;
        } else {
            throw new IllegalStateException("Can only publish from REVIEW state.");
        }
    }

    public static String apiGetState(String releaseId) {
        return STORE.releases.get(releaseId).state.name();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        List<Integer> versionNumbers = new ArrayList<>();
        for (Version version : STORE.releases.get(releaseId).versions) {
            versionNumbers.add(version.number);
        }
        return versionNumbers;
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        List<String> matchingReleases = new ArrayList<>();
        for (Map.Entry<String, Release> entry : STORE.releases.entrySet()) {
            if (matchesTags(entry.getValue().tags, tags, matchAll)) {
                matchingReleases.add(entry.getKey());
            }
        }
        return matchingReleases;
    }

    private static boolean matchesTags(Set<String> releaseTags, Set<String> queryTags, boolean matchAll) {
        if (matchAll) {
            return releaseTags.containsAll(queryTags);
        } else {
            for (String tag : queryTags) {
                if (releaseTags.contains(tag)) {
                    return true;
                }
            }
            return false;
        }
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
            return "template-" + (++templateSeq);
        }

        String nextReleaseId() {
            return "release-" + (++releaseSeq);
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

    private static class Validator {
        static void validateFields(String headline, String body, String contact) {
            if (headline == null || headline.trim().isEmpty()) {
                throw new IllegalArgumentException("Headline cannot be null or empty.");
            }
            if (body == null || body.trim().isEmpty()) {
                throw new IllegalArgumentException("Body cannot be null or empty.");
            }
            if (contact == null || contact.trim().isEmpty()) {
                throw new IllegalArgumentException("Contact cannot be null or empty.");
            }
        }
    }

    private static class PlaceholderEngine {
        static String render(String templateText, Release release) {
            String result = templateText;
            Matcher matcher = Pattern.compile("\\{\\{(.*?)\\}\\}").matcher(result);
            while (matcher.find()) {
                String key = matcher.group(1).trim();
                String replacement = getReplacementValue(key, release);
                result = matcher.replaceFirst(Matcher.quoteReplacement(replacement));
                matcher = matcher.reset(result);
            }
            return result;
        }

        private static String getReplacementValue(String key, Release release) {
            switch (key) {
                case "headline":
                    return release.headline;
                case "body":
                    return release.body;
                case "contact":
                    return release.contact;
                default:
                    return release.custom.getOrDefault(key, "{{" + key + "}}");
            }
        }
    }

    private enum State {
        DRAFT, REVIEW, PUBLISHED
    }
}