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
            releases.put(releaseId, release);
            release.snapshot();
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
            updateFields(headline, body, contact);
        }

        public void updateFields(String headline, String body, String contact) {
            custom.put("headline", headline);
            custom.put("body", body);
            custom.put("contact", contact);
        }

        public void snapshot() {
            Map<String, String> customCopy = new HashMap<>(custom);
            versions.add(new Version(nextVersionNumber++, customCopy.get("headline"), customCopy.get("body"), customCopy.get("contact"), customCopy));
        }

        public List<Integer> getVersionNumbers() {
            List<Integer> versionNumbers = new ArrayList<>();
            for (Version version : versions) {
                versionNumbers.add(version.number);
            }
            return versionNumbers;
        }

        public void updateField(String fieldKey, String newValue) {
            Validator.validateField(fieldKey, newValue);
            custom.put(fieldKey, newValue);
            snapshot();
        }

        public void submit() {
            if (state == State.DRAFT) {
                state = State.REVIEW;
            } else {
                throw new IllegalStateException("Cannot submit from state: " + state);
            }
        }

        public void publish() {
            if (state == State.REVIEW) {
                state = State.PUBLISHED;
            } else {
                throw new IllegalStateException("Cannot publish from state: " + state);
            }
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
        private static final Pattern FIELD_PATTERN = Pattern.compile("^\\w+$");
        private static final int MAX_LENGTH = 255;

        public static void validateFields(String headline, String body, String contact) {
            validateField("headline", headline);
            validateField("body", body);
            validateField("contact", contact);
        }

        public static void validateField(String fieldKey, String fieldValue) {
            if (!FIELD_PATTERN.matcher(fieldKey).matches()) {
                throw new IllegalArgumentException("Invalid field key: " + fieldKey);
            }
            if (fieldValue == null || fieldValue.length() > MAX_LENGTH) {
                throw new IllegalArgumentException("Invalid field value for " + fieldKey + ": " + fieldValue);
            }
        }
    }

    private static class PlaceholderEngine {
        private static final Pattern PLACEHOLDER_PATTERN = Pattern.compile("\\{\\{(\\w+)\\}\\}");

        public static String render(String templateText, Release release) {
            Matcher matcher = PLACEHOLDER_PATTERN.matcher(templateText);
            StringBuffer result = new StringBuffer();
            while (matcher.find()) {
                String placeholder = matcher.group(1);
                String replacement = release.custom.getOrDefault(placeholder, matcher.group(0));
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