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

    public static String apiCreateRelease(
            String headline, String body, String contact, Map<String, String> custom,
            String templateId, Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        String releaseId = store.nextReleaseId();
        Release release = new Release(
                releaseId, templateId, headline, body, contact, custom, tags);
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
        State state = release.state;
        if (state != State.DRAFT && state != State.REVIEW) {
            throw new IllegalStateException("Cannot update a released or published press release");
        }
        String originalValue = switch (fieldKey) {
            case "headline" -> release.headline;
            case "body" -> release.body;
            case "contact" -> release.contact;
            default -> release.custom.get(fieldKey);
        };

        if (!Objects.equals(originalValue, newValue)) {
            Validator.validatePartialField(fieldKey, newValue);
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
        if (release.state == State.DRAFT) {
            release.state = State.REVIEW;
        } else {
            throw new IllegalStateException("Can only submit a draft press release");
        }
    }

    public static void apiPublish(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release.state == State.REVIEW) {
            release.state = State.PUBLISHED;
        } else {
            throw new IllegalStateException("Can only publish a reviewed press release");
        }
    }

    public static String apiGetState(String releaseId) {
        return store.releases.get(releaseId).state.toString();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        return Collections.unmodifiableList(store.releases.get(releaseId).versions.stream()
                .map(v -> v.number)
                .toList());
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return store.releases.values().stream()
                .filter(release -> matchAll ?
                        release.tags.containsAll(tags) :
                        !Collections.disjoint(release.tags, tags))
                .map(release -> release.id)
                .toList();
    }

    enum State {
        DRAFT,
        REVIEW,
        PUBLISHED
    }

    private static class Store {
        private final Map<String, Template> templates = new HashMap<>();
        private final Map<String, Release> releases = new HashMap<>();
        private int templateSeq = 0;
        private int releaseSeq = 0;

        String nextTemplateId() {
            return Integer.toString(++templateSeq);
        }

        String nextReleaseId() {
            return Integer.toString(++releaseSeq);
        }

        void reset() {
            templates.clear();
            releases.clear();
            templateSeq = 0;
            releaseSeq = 0;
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

        Release(
                String id, String templateId, String headline, String body, String contact,
                Map<String, String> custom, Set<String> tags) {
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
            snapshot();
        }

        void snapshot() {
            Map<String, String> customCopy = new HashMap<>(custom);
            customCopy.remove(null); // remove any removed entries from custom placeholders
            Version version = new Version(nextVersionNumber++, headline, body, contact, customCopy);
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
            Objects.requireNonNull(headline, "Headline cannot be null");
            Objects.requireNonNull(body, "Body cannot be null");
            Objects.requireNonNull(contact, "Contact cannot be null");

            if (headline.trim().isEmpty()) {
                throw new IllegalArgumentException("Headline cannot be empty");
            }
            if (body.trim().isEmpty()) {
                throw new IllegalArgumentException("Body cannot be empty");
            }
            if (contact.trim().isEmpty()) {
                throw new IllegalArgumentException("Contact cannot be empty");
            }
        }

        static void validatePartialField(String fieldKey, String newValue) {
            Objects.requireNonNull(newValue, fieldKey + " cannot be null");
            if (newValue.trim().isEmpty()) {
                throw new IllegalArgumentException(fieldKey + " cannot be empty");
            }
        }
    }

    private static class PlaceholderEngine {
        static String render(String templateText, Release release) {
            StringBuilder stringBuilder = new StringBuilder();
            Map<String, String> allFields = new HashMap<>();

            allFields.put("headline", release.headline);
            allFields.put("body", release.body);
            allFields.put("contact", release.contact);
            allFields.putAll(release.custom);

            Pattern pattern = Pattern.compile("\\{\\{(.*?)\\}\\}");
            Matcher matcher = pattern.matcher(templateText);

            int lastAppendEnd = 0;
            while (matcher.find()) {
                stringBuilder.append(templateText, lastAppendEnd, matcher.start());
                String fieldKey = matcher.group(1).trim();
                String fieldValue = allFields.get(fieldKey);
                if (fieldValue == null) {
                    // If there's no such field, we append unmatched pattern and leave as is.
                    stringBuilder.append(matcher.group(0));
                } else {
                    stringBuilder.append(fieldValue);
                }
                lastAppendEnd = matcher.end();
            }
            stringBuilder.append(templateText.substring(lastAppendEnd));

            return stringBuilder.toString();
        }
    }
}