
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
        return releaseId;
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
                Validator.validateFields(newValue, release.body, release.contact);
                release.headline = newValue;
                release.snapshot();
                break;
            case "body":
                Validator.validateFields(release.headline, newValue, release.contact);
                release.body = newValue;
                release.snapshot();
                break;
            case "contact":
                Validator.validateFields(release.headline, release.body, newValue);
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
        if (release.state == State.DRAFT) {
            release.state = State.REVIEW;
        } else {
            throw new IllegalStateException("Can only transition from DRAFT to REVIEW.");
        }
    }

    public static void apiPublish(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release.state == State.REVIEW) {
            release.state = State.PUBLISHED;
        } else {
            throw new IllegalStateException("Can only transition from REVIEW to PUBLISHED.");
        }
    }

    public static String apiGetState(String releaseId) {
        return store.releases.get(releaseId).state.toString();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        return Collections.unmodifiableList(store.releases.get(releaseId).versions.stream()
                                                                          .map(version -> version.number)
                                                                          .collect(Collectors.toList()));
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return Collections.unmodifiableList(store.releases.values().stream()
                                                      .filter(release -> matchTags(release.tags, tags, matchAll))
                                                      .map(release -> release.id)
                                                      .collect(Collectors.toList()));
    }

    private static boolean matchTags(Set<String> actualTags, Set<String> queryTags, boolean matchAll) {
        return matchAll ? actualTags.containsAll(queryTags) : !Collections.disjoint(actualTags, queryTags);
    }

    enum State {
        DRAFT, REVIEW, PUBLISHED;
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
        List<Version> versions = new LinkedList<>();
        int nextVersionNumber = 1;

        Release(String id, String headline, String body, String contact, Map<String, String> custom, String templateId, Set<String> tags) {
            this.id = id;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = new HashMap<>(custom != null ? custom : Collections.emptyMap());
            this.templateId = templateId;
            this.tags = new HashSet<>(tags != null ? tags : Collections.emptySet());
            this.state = State.DRAFT;
            snapshot();
        }

        void snapshot() {
            Map<String, String> customCopy = new HashMap<>(custom);
            customCopy.remove(null); // Avoid null keys if any mistakenly included
            customCopy.remove("");   // Avoid empty keys if any mistakenly included
            customCopy.remove(null); // Avoid null values if any mistakenly included
            customCopy.remove("");   // Avoid empty values if any mistakenly included
            Version snapshot = new Version(nextVersionNumber++, headline, body, contact, customCopy);
            versions.add(snapshot);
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

    static class Store {
        Map<String, Template> templates = new HashMap<>();
        Map<String, Release> releases = new HashMap<>();
        int templateSeq = 1;
        int releaseSeq = 1;

        String nextTemplateId() {
            return Integer.toString(templateSeq++);
        }

        String nextReleaseId() {
            return Integer.toString(releaseSeq++);
        }

        void reset() {
            templates.clear();
            releases.clear();
            templateSeq = 1;
            releaseSeq = 1;
        }
    }

    static class Validator {
        static void validateFields(String headline, String body, String contact) {
            Objects.requireNonNull(headline);
            Objects.requireNonNull(body);
            Objects.requireNonNull(contact);
            if (headline.trim().isEmpty()) {
                throw new IllegalArgumentException("Headline cannot be blank.");
            }
            if (body.trim().isEmpty()) {
                throw new IllegalArgumentException("Body cannot be blank.");
            }
            if (contact.trim().isEmpty()) {
                throw new IllegalArgumentException("Contact cannot be blank.");
            }
        }
    }

    static class PlaceholderEngine {
        static String render(String templateText, Release release) {
            StringBuilder stringBuilder = new StringBuilder();
            Matcher matcher = Pattern.compile("\\{\\{(.*?)\\}\\}").matcher(templateText);
            int lastPos = 0;
            while (matcher.find()) {
                stringBuilder.append(templateText, lastPos, matcher.start());
                lastPos = matcher.end();
                String fieldKey = matcher.group(1).trim();
                Object fieldValue = switch (fieldKey) {
                    case "headline" -> release.headline;
                    case "body" -> release.body;
                    case "contact" -> release.contact;
                    default -> release.custom.getOrDefault(fieldKey, matcher.group(0)); // If custom is missing or null, keep original placeholder
                };
                stringBuilder.append(fieldValue);
            }
            stringBuilder.append(templateText.substring(lastPos));
            return stringBuilder.toString();
        }
    }
}