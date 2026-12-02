
import java.util.*;
import java.util.regex.*;

class Main {
    private static final Store store = new Store();

    public static void main(String[] args) {
        // Bootstrap any necessary components if needed
        resetInMemoryStore();
    }

    public static void resetInMemoryStore() {
        store.reset();
    }

    public static String apiCreateTemplate(String name, String templateText) {
        String templateId = store.nextTemplateId();
        store.templates.put(templateId, new Template(templateId, name, templateText));
        return templateId;
    }

    public static String apiCreateRelease(String headline, String body, String contact, Map<String, String> custom, String templateId, Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        String releaseId = store.nextReleaseId();
        Release release = new Release(releaseId, headline, body, contact, custom, templateId, tags);
        store.releases.put(release.id, release);
        return release.id;
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = store.releases.get(releaseId);
        Template template = store.templates.get(release.templateId);
        return PlaceholderEngine.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = store.releases.get(releaseId);
        if (release.state != State.DRAFT && release.state != State.REVIEW) {
            throw new IllegalStateException("Can only update fields in DRAFT or REVIEW state.");
        }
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
            throw new IllegalStateException("Can only submit a draft.");
        }
        release.state = State.REVIEW;
    }

    public static void apiPublish(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release.state != State.REVIEW) {
            throw new IllegalStateException("Can only publish after review.");
        }
        release.state = State.PUBLISHED;
    }

    public static String apiGetState(String releaseId) {
        return store.releases.get(releaseId).state.name();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        return Collections.unmodifiableList(store.releases.get(releaseId).versions.stream()
                                                                                  .map(version -> version.number)
                                                                                  .toList());
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return store.releases.values().stream()
                              .filter(release -> matchTags(release.tags, tags, matchAll))
                              .map(release -> release.id)
                              .toList();
    }

    private static boolean matchTags(Set<String> actualTags, Set<String> queryTags, boolean matchAll) {
        return matchAll ? actualTags.containsAll(queryTags) : !Collections.disjoint(actualTags, queryTags);
    }

    enum State {
        DRAFT, REVIEW, PUBLISHED;
    }

    static class Store {
        final Map<String, Template> templates = new HashMap<>();
        final Map<String, Release> releases = new HashMap<>();
        int templateSeq = 0;
        int releaseSeq = 0;

        void reset() {
            templates.clear();
            releases.clear();
            templateSeq = 0;
            releaseSeq = 0;
        }

        String nextTemplateId() {
            return Integer.toString(++templateSeq);
        }

        String nextReleaseId() {
            return Integer.toString(++releaseSeq);
        }
    }

    static class Template {
        final String id;
        final String name;
        final String text;

        Template(String id, String name, String text) {
            this.id = id;
            this.name = name;
            this.text = text;
        }
    }

    static class Release {
        final String id;
        String templateId;
        String headline;
        String body;
        String contact;
        final Map<String, String> custom;
        final Set<String> tags;
        State state;
        final List<Version> versions = new ArrayList<>();
        int nextVersionNumber = 1;

        Release(String id, String headline, String body, String contact, Map<String, String> custom, String templateId, Set<String> tags) {
            this.id = id;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = new HashMap<>(custom);
            this.templateId = templateId;
            this.tags = new HashSet<>(tags);
            this.state = State.DRAFT;
            snapshot();
        }

        void snapshot() {
            Map<String, String> customCopy = new HashMap<>(custom);
            customCopy.remove(null); // Avoid null in key set due to placeholder replacement

            versions.add(new Version(nextVersionNumber++, headline, body, contact, customCopy));
        }
    }

    static class Version {
        final int number;
        final String headline;
        final String body;
        final String contact;
        final Map<String, String> customCopy;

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
            validateHeadline(headline);
            validateBody(body);
            validateContact(contact);
        }

        static void validateHeadline(String headline) {
            Objects.requireNonNull(headline);
            if (headline.trim().isEmpty()) {
                throw new IllegalArgumentException("Headline cannot be empty.");
            }
        }

        static void validateBody(String body) {
            Objects.requireNonNull(body);
            if (body.trim().isEmpty()) {
                throw new IllegalArgumentException("Body cannot be empty.");
            }
        }

        static void validateContact(String contact) {
            Objects.requireNonNull(contact);
            if (contact.trim().isEmpty()) {
                throw new IllegalArgumentException("Contact cannot be empty.");
            }
        }
    }

    static class PlaceholderEngine {
        static String render(String templateText, Release release) {
            Map<String, String> context = new HashMap<>(release.custom);
            context.put("HEADLINE", release.headline);
            context.put("BODY", release.body);
            context.put("CONTACT", release.contact);

            StringBuilder stringBuilder = new StringBuilder();
            Pattern pattern = Pattern.compile("\\{(\\w*)}");
            Matcher matcher = pattern.matcher(templateText);

            int end = 0;
            while (matcher.find()) {
                stringBuilder.append(templateText, end, matcher.start());
                String field = matcher.group(1).toUpperCase();
                String replacement = context.getOrDefault(field, matcher.group(0)); // Use placeholder itself if no replace available
                stringBuilder.append(replacement);
                end = matcher.end();
            }
            stringBuilder.append(templateText.substring(end));

            return stringBuilder.toString();
        }
    }
}