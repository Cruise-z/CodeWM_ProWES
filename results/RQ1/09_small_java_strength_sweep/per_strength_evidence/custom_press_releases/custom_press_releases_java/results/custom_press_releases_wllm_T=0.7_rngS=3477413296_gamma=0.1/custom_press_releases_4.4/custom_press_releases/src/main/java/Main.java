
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
        return store.registerTemplate(name, templateText);
    }

    public static String apiCreateRelease(String headline, String body, String contact, Map<String, String> custom, String templateId, Set<String> tags) {
        return store.registerRelease(headline, body, contact, custom, templateId, tags);
    }

    public static String apiRenderPlainText(String releaseId) {
        return PlaceholderEngine.render(store.getTemplateById(store.getReleaseById(releaseId).templateId).text, store.getReleaseById(releaseId));
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        store.updateField(releaseId, fieldKey, newValue);
    }

    public static void apiSubmit(String releaseId) {
        store.transitionState(releaseId, State.REVIEW);
    }

    public static void apiPublish(String releaseId) {
        store.transitionState(releaseId, State.PUBLISHED);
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

        public String registerTemplate(String name, String templateText) {
            String templateId = nextTemplateId();
            templates.put(templateId, new Template(templateId, name, templateText));
            return templateId;
        }

        public String registerRelease(String headline, String body, String contact, Map<String, String> custom, String templateId, Set<String> tags) {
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
            Validator.validateFields(fieldKey.equals("headline") ? newValue : apiGetReleaseById(releaseId).headline,
                                    fieldKey.equals("body")     ? newValue : apiGetReleaseById(releaseId).body,
                                    fieldKey.equals("contact")  ? newValue : apiGetReleaseById(releaseId).contact);
            Release release = getReleaseById(releaseId);
            release.updateField(fieldKey, newValue);
            release.snapshot();
        }

        public void transitionState(String releaseId, State newState) {
            Release release = getReleaseById(releaseId);
            release.changeState(newState);
        }

        public List<String> searchReleasesByTags(Set<String> tags, boolean matchAll) {
            List<String> matches = new ArrayList<>();
            for (Map.Entry<String, Release> entry : releases.entrySet()) {
                Release release = entry.getValue();
                if ((matchAll && release.tags.containsAll(tags)) || (!matchAll && !Collections.disjoint(release.tags, tags))) {
                    matches.add(entry.getKey());
                }
            }
            matches.sort(Comparator.naturalOrder());
            return matches;
        }
    }

    private static class Template {
        private final String id;
        private final String name;
        private final String text;

        public Template(String id, String name, String text) {
            this.id = id;
            this.name = name;
            this.text = text;
        }
    }

    private static class Release {
        private final String id;
        private final String templateId;
        private final List<Version> versions = new ArrayList<>();
        private final Set<String> tags;
        private State state = State.DRAFT;
        private int nextVersionNumber = 1;

        public Release(String id, String templateId, String headline, String body, String contact, Map<String, String> custom, Set<String> tags) {
            this.id = id;
            this.templateId = templateId;
            this.tags = new HashSet<>(tags);
            snapshot(new Version(nextVersionNumber++, headline, body, contact, custom));
        }

        public void snapshot() {
            snapshot(new Version(nextVersionNumber++, headline, body, contact, custom));
        }

        private void snapshot(Version version) {
            versions.add(version);
        }

        public List<Integer> getVersionNumbers() {
            List<Integer> versionNumbers = new ArrayList<>();
            for (Version version : versions) {
                versionNumbers.add(version.number);
            }
            return versionNumbers;
        }

        public void changeState(State newState) {
            switch (newState) {
                case REVIEW:
                    if (state != State.DRAFT) throw new IllegalStateException("Cannot transition from " + state + " to REVIEW");
                    break;
                case PUBLISHED:
                    if (state != State.REVIEW) throw new IllegalStateException("Cannot transition from " + state + " to PUBLISHED");
                    break;
            }
            this.state = newState;
        }

        private String headline;
        private String body;
        private String contact;
        private Map<String, String> custom;

        public void updateField(String field, String newValue) {
            switch (field.toLowerCase()) {
                case "headline":
                    headline = newValue;
                    break;
                case "body":
                    body = newValue;
                    break;
                case "contact":
                    contact = newValue;
                    break;
                default:
                    throw new IllegalArgumentException("Unknown field: " + field);
            }
        }
    }

    private static class Version {
        private final int number;
        private final String headline;
        private final String body;
        private final String contact;
        private final Map<String, String> customCopy;

        public Version(int number, String headline, String body, String contact, Map<String, String> custom) {
            this.number = number;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customCopy = new HashMap<>(custom);
        }
    }

    private static class Validator {
        private static final Pattern EMAIL_PATTERN = Pattern.compile("^[\\w-.]+@([\\w-]+\\.)+[\\w-]{2,}$");

        public static void validateFields(String headline, String body, String contact) {
            if (headline == null || headline.isEmpty()) {
                throw new IllegalArgumentException("Headline cannot be null or empty");
            }
            if (body == null || body.isEmpty()) {
                throw new IllegalArgumentException("Body cannot be null or empty");
            }
            if (contact == null || contact.isEmpty()) {
                throw new IllegalArgumentException("Contact cannot be null or empty");
            }
            if (!EMAIL_PATTERN.matcher(contact).matches()) {
                throw new IllegalArgumentException("Invalid contact email format");
            }
        }
    }

    private static class PlaceholderEngine {
        public static String render(String templateText, Release release) {
            Map<String, String> fieldValueMap = new HashMap<>(release.custom);
            fieldValueMap.put("headline", release.headline);
            fieldValueMap.put("body", release.body);
            fieldValueMap.put("contact", release.contact);

            for (Map.Entry<String, String> entry : fieldValueMap.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();

                // Replace ${key} with value in a case-insensitive manner
                Pattern pattern = Pattern.compile("\\$\\{" + Pattern.quote(key) + "\\}", Pattern.CASE_INSENSITIVE);
                Matcher matcher = pattern.matcher(templateText);
                templateText = matcher.replaceAll(value);
            }

            return templateText;
        }
    }

    private enum State {
        DRAFT,
        REVIEW,
        PUBLISHED;
    }
}