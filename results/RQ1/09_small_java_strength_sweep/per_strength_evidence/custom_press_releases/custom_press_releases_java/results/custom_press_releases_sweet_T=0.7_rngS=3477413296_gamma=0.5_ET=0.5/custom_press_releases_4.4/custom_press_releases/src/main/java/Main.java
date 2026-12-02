import java.util.*;
import java.util.regex.*;

class Main {
    private static final Store store = new Store();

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

    public static String apiCreateRelease(String headline, String body, String contact, Map<String, String> customFields, String templateId, Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        String releaseId = store.nextReleaseId();
        Release release = new Release(releaseId, templateId, headline, body, contact, customFields, tags);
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
        switch (fieldKey) {
            case "headline":
                Validator.validateHeadline(newValue);
                release.headline = newValue;
                break;
            case "body":
                Validator.validateBody(newValue);
                release.body = newValue;
                break;
            case "contact":
                Validator.validateContact(newValue);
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
            throw new IllegalArgumentException("Release can only be submitted from DRAFT state");
        }
        release.state = State.REVIEW;
    }

    public static void apiPublish(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release.state != State.REVIEW) {
            throw new IllegalArgumentException("Release can only be published from REVIEW state");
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
            return "T" + ++templateSeq;
        }

        String nextReleaseId() {
            return "R" + ++releaseSeq;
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
        Map<String, String> custom = new HashMap<>();
        Set<String> tags;
        State state;
        List<Version> versions = new ArrayList<>();
        int nextVersionNumber = 1;

        Release(String id, String templateId, String headline, String body, String contact, Map<String, String> customFields, Set<String> tags) {
            this.id = id;
            this.templateId = templateId;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom.putAll(customFields);
            this.tags = tags;
            this.state = State.DRAFT;
            snapshot();
        }

        void snapshot() {
            Map<String, String> customCopy = new HashMap<>(custom);
            customCopy.put("headline", headline);
            customCopy.put("body", body);
            customCopy.put("contact", contact);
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
            this.customCopy = customCopy;
        }
    }

    static class Validator {
        static final Pattern EMAIL_PATTERN = Pattern.compile("^[\\w.-]+@[^\\w.-]+$");

        static void validateFields(String headline, String body, String contact) {
            validateHeadline(headline);
            validateBody(body);
            validateContact(contact);
        }

        static void validateHeadline(String headline) {
            if (headline == null || headline.isEmpty()) {
                throw new IllegalArgumentException("Headline cannot be null or empty");
            }
        }

        static void validateBody(String body) {
            if (body == null || body.isEmpty()) {
                throw new IllegalArgumentException("Body cannot be null or empty");
            }
        }

        static void validateContact(String contact) {
            if (contact == null || contact.isEmpty()) {
                throw new IllegalArgumentException("Contact cannot be null or empty");
            }
            Matcher matcher = EMAIL_PATTERN.matcher(contact);
            if (!matcher.matches()) {
                throw new IllegalArgumentException("Invalid contact email format");
            }
        }
    }

    static class PlaceholderEngine {
        static String render(String templateText, Release release) {
            StringBuilder renderedText = new StringBuilder();
            Matcher matcher = Pattern.compile("\\{([^}]+)\\}").matcher(templateText);
            int lastPos = 0;
            while (matcher.find()) {
                renderedText.append(templateText.substring(lastPos, matcher.start()));
                String placeholder = matcher.group(1);
                if (release.custom.containsKey(placeholder)) {
                    renderedText.append(release.custom.get(placeholder));
                } else {
                    renderedText.append("{" + placeholder + "}"); // Leave unknown placeholders unchanged
                }
                lastPos = matcher.end();
            }
            renderedText.append(templateText.substring(lastPos));
            return renderedText.toString();
        }
    }

    enum State {
        DRAFT, REVIEW, PUBLISHED
    }
}