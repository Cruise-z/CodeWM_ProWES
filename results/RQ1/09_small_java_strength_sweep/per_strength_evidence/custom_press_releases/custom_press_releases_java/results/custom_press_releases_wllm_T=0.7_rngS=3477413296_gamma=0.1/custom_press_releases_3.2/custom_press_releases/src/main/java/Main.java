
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
        return store.searchByTags(tags, matchAll);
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

        public void updateField(String releaseId, String fieldKey, String newValue) {
            Release release = getReleaseById(releaseId);
            Validator.validateIfApplicable(fieldKey, newValue);
            release.updateField(fieldKey, newValue);
            release.snapshot();
        }

        public void transitionState(String releaseId, State newState) {
            Release release = getReleaseById(releaseId);
            release.changeState(newState);
        }

        public Template getTemplateById(String templateId) {
            return templates.get(templateId);
        }

        public Release getReleaseById(String releaseId) {
            return releases.get(releaseId);
        }

        public List<String> searchByTags(Set<String> tags, boolean matchAll) {
            List<String> matchingReleases = new ArrayList<>();
            for (Map.Entry<String, Release> entry : releases.entrySet()) {
                Release release = entry.getValue();
                if (matchAll ? release.tags.containsAll(tags) : !Collections.disjoint(release.tags, tags)) {
                    matchingReleases.add(entry.getKey());
                }
            }
            Collections.sort(matchingReleases); // Ensuring deterministic ordering
            return matchingReleases;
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
        private final Set<String> tags;
        private String headline;
        private String body;
        private String contact;
        private final Map<String, String> custom;
        private State state;
        private final List<Version> versions;
        private int nextVersionNumber;

        public Release(String id, String templateId, String headline, String body, String contact, Map<String, String> custom, Set<String> tags) {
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

        public void snapshot() {
            Map<String, String> customCopy = new HashMap<>(custom);
            versions.add(new Version(nextVersionNumber++, headline, body, contact, customCopy));
        }

        public void updateField(String fieldKey, String newValue) {
            switch (fieldKey) {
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
                    custom.put(fieldKey, newValue);
            }
        }

        public void changeState(State newState) {
            switch (state) {
                case DRAFT:
                    if (newState == State.REVIEW) {
                        state = newState;
                    } else {
                        throw new IllegalStateException("Cannot transition from DRAFT to " + newState);
                    }
                    break;
                case REVIEW:
                    if (newState == State.PUBLISHED) {
                        state = newState;
                    } else {
                        throw new IllegalStateException("Cannot transition from REVIEW to " + newState);
                    }
                    break;
                case PUBLISHED:
                    throw new IllegalStateException("Cannot transition from PUBLISHED");
                default:
                    throw new IllegalStateException("Unknown state: " + state);
            }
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
        private final int number;
        private final String headline;
        private final String body;
        private final String contact;
        private final Map<String, String> customCopy;

        public Version(int number, String headline, String body, String contact, Map<String, String> customCopy) {
            this.number = number;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customCopy = new HashMap<>(customCopy);
        }
    }

    private static class Validator {
        private static final Pattern EMAIL_PATTERN = Pattern.compile("^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$");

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

        public static void validateIfApplicable(String fieldKey, String newValue) {
            if ("contact".equals(fieldKey) && !EMAIL_PATTERN.matcher(newValue).matches()) {
                throw new IllegalArgumentException("Invalid contact email format");
            }
        }
    }

    private static class PlaceholderEngine {
        public static String render(String templateText, Release release) {
            Map<String, String> placeholders = new HashMap<>(release.custom);
            placeholders.put("HEADLINE", release.headline);
            placeholders.put("BODY", release.body);
            placeholders.put("CONTACT", release.contact);

            for (Map.Entry<String, String> entry : placeholders.entrySet()) {
                String key = "\\$" + Pattern.quote(entry.getKey()) + "\\$";
                String regex = "\\$" + Pattern.quote(entry.getKey()) + "\\\\$";
                templateText = templateText.replaceAll(regex, Matcher.quoteReplacement(entry.getValue()));
            }

            return templateText;
        }
    }

    private enum State {
        DRAFT,
        REVIEW,
        PUBLISHED
    }
}