import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

class Main {
    private static final Store store = new Store();

    public static void main(String[] args) {
        // Initialize store in a clean state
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
            Validator.validatePartialChange(fieldKey, newValue);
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

    private static boolean matchTags(Set<String> releaseTags, Set<String> queryTags, boolean matchAll) {
        if (matchAll) {
            return releaseTags.containsAll(queryTags);
        } else {
            return !Collections.disjoint(releaseTags, queryTags);
        }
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
        List<Version> versions = new ArrayList<>();
        int nextVersionNumber = 1;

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
        }

        void snapshot() {
            Map<String, String> customCopy = new HashMap<>(custom);
            customCopy.remove(null); // remove null entries due to removals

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
        static void validateFields(String headline, String body, String contact) {
            Objects.requireNonNull(headline, "Headline cannot be null");
            Objects.requireNonNull(body, "Body cannot be null");
            Objects.requireNonNull(contact, "Contact cannot be null");

            if (headline.isBlank()) {
                throw new IllegalArgumentException("Headline cannot be blank");
            }
            if (body.isBlank()) {
                throw new IllegalArgumentException("Body cannot be blank");
            }
            if (contact.isBlank()) {
                throw new IllegalArgumentException("Contact cannot be blank");
            }
        }

        static void validatePartialChange(String fieldKey, String newValue) {
            Objects.requireNonNull(newValue, fieldKey + " cannot be null during update");
            if (newValue.isBlank()) {
                throw new IllegalArgumentException(fieldKey + " cannot be blank during update");
            }
        }
    }

    static class PlaceholderEngine {
        static String render(String templateText, Release release) {
            Map<String, String> allFields = new HashMap<>();

            allFields.put("headline", release.headline);
            allFields.put("body", release.body);
            allFields.put("contact", release.contact);
            allFields.putAll(release.custom);

            StringBuilder replaced = new StringBuilder();
            StringBuilder tempGroup = new StringBuilder();
            for (char c : templateText.toCharArray()) {
                if (c == '{') {
                    replaced.append(tempGroup.toString());
                    tempGroup.setLength(0);
                } else if (c == '}') {
                    String field = tempGroup.toString();
                    String resolved = allFields.getOrDefault(field, "{" + field + "}");
                    replaced.append(resolved);
                    tempGroup.setLength(0);
                } else {
                    tempGroup.append(c);
                }
            }

            replaced.append(tempGroup);

            return replaced.toString();
        }
    }
}