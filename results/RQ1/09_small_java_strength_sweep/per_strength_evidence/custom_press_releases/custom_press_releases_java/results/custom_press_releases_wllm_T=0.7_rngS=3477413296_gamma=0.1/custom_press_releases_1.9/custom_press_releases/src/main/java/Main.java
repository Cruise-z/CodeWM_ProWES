
import java.util.*;
import java.util.regex.*;

class Main {
    private static final Store store = new Store();

    public static void main(String[] args) {
        store.reset();
    }

    public static void resetInMemoryStore() {
        store.reset();
    }

    public static String apiCreateTemplate(String name, String templateText) {
        return store.createTemplate(name, templateText);
    }

    public static String apiCreateRelease(String headline, String body, String contact, Map<String, String> custom, String templateId, Set<String> tags) {
        return store.createRelease(headline, body, contact, custom, templateId, tags);
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = store.getReleaseById(releaseId);
        Template template = store.getTemplateById(release.templateId);
        return PlaceholderEngine.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        store.updateField(releaseId, fieldKey, newValue);
    }

    public static void apiSubmit(String releaseId) {
        store.submitRelease(releaseId);
    }

    public static void apiPublish(String releaseId) {
        store.publishRelease(releaseId);
    }

    public static String apiGetState(String releaseId) {
        return store.getReleaseById(releaseId).state.toString();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        return store.getReleaseById(releaseId).getVersionNumbers();
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return store.searchReleasesByTags(tags, matchAll);
    }

    private static class Store {
        private final Map<String, Template> templates = new HashMap<>();
        private final Map<String, Release> releases = new HashMap<>();
        private int templateSeq = 0;
        private int releaseSeq = 0;

        public void reset() {
            templates.clear();
            releases.clear();
            templateSeq = 0;
            releaseSeq = 0;
        }

        public String nextTemplateId() {
            return "T" + (++templateSeq);
        }

        public String nextReleaseId() {
            return "R" + (++releaseSeq);
        }

        public String createTemplate(String name, String templateText) {
            String templateId = nextTemplateId();
            templates.put(templateId, new Template(templateId, name, templateText));
            return templateId;
        }

        public String createRelease(String headline, String body, String contact, Map<String, String> custom, String templateId, Set<String> tags) {
            Validator.validateFields(headline, body, contact);
            String releaseId = nextReleaseId();
            Release release = new Release(releaseId, templateId, headline, body, contact, custom, tags);
            release.snapshot();
            releases.put(releaseId, release);
            return releaseId;
        }

        public Template getTemplateById(String templateId) {
            return templates.get(templateId);
        }

        public Release getReleaseById(String releaseId) {
            return releases.get(releaseId);
        }

        public void updateField(String releaseId, String fieldKey, String newValue) {
            Release release = getReleaseById(releaseId);
            release.updateField(fieldKey, newValue);
        }

        public void submitRelease(String releaseId) {
            Release release = getReleaseById(releaseId);
            release.submit();
        }

        public void publishRelease(String releaseId) {
            Release release = getReleaseById(releaseId);
            release.publish();
        }

        public List<String> searchReleasesByTags(Set<String> tags, boolean matchAll) {
            List<String> matchingReleases = new ArrayList<>();
            for (Map.Entry<String, Release> entry : releases.entrySet()) {
                if (matchAll ? entry.getValue().tags.containsAll(tags) : !Collections.disjoint(entry.getValue().tags, tags)) {
                    matchingReleases.add(entry.getKey());
                }
            }
            return matchingReleases;
        }
    }

    private static class Template {
        public final String id;
        public final String name;
        public final String text;

        public Template(String id, String name, String text) {
            this.id = id;
            this.name = name;
            this.text = text;
        }
    }

    private static class Release {
        public final String id;
        public final String templateId;
        public final Map<String, String> custom;
        public final Set<String> tags;
        public State state;
        public final List<Version> versions;
        public int nextVersionNumber = 1;

        public Release(String id, String templateId, String headline, String body, String contact, Map<String, String> custom, Set<String> tags) {
            this.id = id;
            this.templateId = templateId;
            this.custom = new HashMap<>(custom);
            this.tags = new HashSet<>(tags);
            this.state = State.DRAFT;
            this.versions = new ArrayList<>();
            snapshot(headline, body, contact);
        }

        public void snapshot() {
            snapshot(custom.get("headline"), custom.get("body"), custom.get("contact"));
        }

        private void snapshot(String headline, String body, String contact) {
            Map<String, String> customCopy = new HashMap<>(custom);
            customCopy.put("headline", headline);
            customCopy.put("body", body);
            customCopy.put("contact", contact);
            versions.add(new Version(nextVersionNumber++, headline, body, contact, customCopy));
        }

        public void updateField(String fieldKey, String newValue) {
            Validator.validateFieldsIfApplicable(fieldKey, newValue);
            custom.put(fieldKey, newValue);
            snapshot();
        }

        public void submit() {
            if (state != State.DRAFT) {
                throw new IllegalStateException("Cannot submit non-draft release");
            }
            state = State.REVIEW;
        }

        public void publish() {
            if (state != State.REVIEW) {
                throw new IllegalStateException("Cannot publish non-review release");
            }
            state = State.PUBLISHED;
        }

        public List<Integer> getVersionNumbers() {
            List<Integer> versionNumbers = new ArrayList<>();
            for (Version version : versions) {
                versionNumbers.add(version.number);
            }
            return versionNumbers;
        }
    }

    private static class Version {
        public final int number;
        public final String headline;
        public final String body;
        public final String contact;
        public final Map<String, String> customCopy;

        public Version(int number, String headline, String body, String contact, Map<String, String> customCopy) {
            this.number = number;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customCopy = new HashMap<>(customCopy);
        }
    }

    private static class Validator {
        private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$");

        public static void validateFields(String headline, String body, String contact) {
            if (headline == null || headline.isEmpty()) {
                throw new IllegalArgumentException("Headline cannot be empty");
            }
            if (body == null || body.isEmpty()) {
                throw new IllegalArgumentException("Body cannot be empty");
            }
            if (contact == null || contact.isEmpty()) {
                throw new IllegalArgumentException("Contact cannot be empty");
            }
            if (!EMAIL_PATTERN.matcher(contact).matches()) {
                throw new IllegalArgumentException("Invalid contact email format");
            }
        }

        public static void validateFieldsIfApplicable(String fieldKey, String newValue) {
            switch (fieldKey) {
                case "headline":
                    if (newValue == null || newValue.isEmpty()) {
                        throw new IllegalArgumentException("Headline cannot be empty");
                    }
                    break;
                case "body":
                    if (newValue == null || newValue.isEmpty()) {
                        throw new IllegalArgumentException("Body cannot be empty");
                    }
                    break;
                case "contact":
                    if (newValue == null || newValue.isEmpty()) {
                        throw new IllegalArgumentException("Contact cannot be empty");
                    }
                    if (!EMAIL_PATTERN.matcher(newValue).matches()) {
                        throw new IllegalArgumentException("Invalid contact email format");
                    }
                    break;
            }
        }
    }

    private static class PlaceholderEngine {
        public static String render(String templateText, Release release) {
            Map<String, String> context = new HashMap<>(release.custom);
            Matcher matcher = Pattern.compile("\\{([^}]+)}").matcher(templateText);
            StringBuffer result = new StringBuffer();
            while (matcher.find()) {
                String placeholder = matcher.group(1);
                String replacement = context.getOrDefault(placeholder, matcher.group(0));
                matcher.appendReplacement(result, Matcher.quoteReplacement(replacement));
            }
            matcher.appendTail(result);
            return result.toString();
        }
    }

    private enum State {
        DRAFT,
        REVIEW,
        PUBLISHED
    }
}