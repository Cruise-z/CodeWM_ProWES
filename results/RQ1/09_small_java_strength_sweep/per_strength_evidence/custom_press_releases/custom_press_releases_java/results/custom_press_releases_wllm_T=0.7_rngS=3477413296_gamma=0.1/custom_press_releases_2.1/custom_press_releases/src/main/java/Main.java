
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
            snapshot(new Version(nextVersionNumber++, headline, body, contact, new HashMap<>(custom)));
        }

        public void snapshot() {
            snapshot(versions.get(versions.size() - 1).deepCopy(nextVersionNumber++));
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

        public void updateField(String fieldKey, String newValue) {
            if (state != State.DRAFT && state != State.REVIEW) {
                throw new IllegalStateException("Cannot update fields in PUBLISHED state");
            }
            switch (fieldKey) {
                case "headline":
                    Validator.validateFields(newValue, versions.get(versions.size() - 1).body, versions.get(versions.size() - 1).contact);
                    snapshot(new Version(nextVersionNumber++, newValue, versions.get(versions.size() - 1).body, versions.get(versions.size() - 1).contact, new HashMap<>(custom)));
                    break;
                case "body":
                    Validator.validateFields(versions.get(versions.size() - 1).headline, newValue, versions.get(versions.size() - 1).contact);
                    snapshot(new Version(nextVersionNumber++, versions.get(versions.size() - 1).headline, newValue, versions.get(versions.size() - 1).contact, new HashMap<>(custom)));
                    break;
                case "contact":
                    Validator.validateFields(versions.get(versions.size() - 1).headline, versions.get(versions.size() - 1).body, newValue);
                    snapshot(new Version(nextVersionNumber++, versions.get(versions.size() - 1).headline, versions.get(versions.size() - 1).body, newValue, new HashMap<>(custom)));
                    break;
                default:
                    custom.put(fieldKey, newValue);
                    snapshot(new Version(nextVersionNumber++, versions.get(versions.size() - 1).headline, versions.get(versions.size() - 1).body, versions.get(versions.size() - 1).contact, new HashMap<>(custom)));
                    break;
            }
        }

        public void submit() {
            if (state != State.DRAFT) {
                throw new IllegalStateException("Cannot submit from " + state);
            }
            state = State.REVIEW;
        }

        public void publish() {
            if (state != State.REVIEW) {
                throw new IllegalStateException("Cannot publish from " + state);
            }
            state = State.PUBLISHED;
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

        public Version deepCopy(int newNumber) {
            return new Version(newNumber, headline, body, contact, new HashMap<>(customCopy));
        }
    }

    private static class Validator {
        private static final Pattern EMAIL_PATTERN = Pattern.compile("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}");
        private static final Pattern CONTACT_PATTERN = Pattern.compile("(\\+\\d{1,3}\\s?)?\\(?(\\d{3})\\)?[-.\\s]?\\d{3}[-.\\s]?\\d{4}");

        public static void validateFields(String headline, String body, String contact) {
            if (headline == null || headline.trim().isEmpty()) {
                throw new IllegalArgumentException("Headline cannot be empty");
            }
            if (body == null || body.trim().isEmpty()) {
                throw new IllegalArgumentException("Body cannot be empty");
            }
            if (!EMAIL_PATTERN.matcher(contact).matches() && !CONTACT_PATTERN.matcher(contact).matches()) {
                throw new IllegalArgumentException("Contact must be a valid email or phone number");
            }
        }
    }

    private static class PlaceholderEngine {
        public static String render(String templateText, Release release) {
            Map<String, String> combinedFields = new HashMap<>(release.custom);
            combinedFields.put("headline", release.versions.get(release.versions.size() - 1).headline);
            combinedFields.put("body", release.versions.get(release.versions.size() - 1).body);
            combinedFields.put("contact", release.versions.get(release.versions.size() - 1).contact);

            for (Map.Entry<String, String> entry : combinedFields.entrySet()) {
                String placeholder = "\\{" + Pattern.quote(entry.getKey()) + "\\}";
                templateText = templateText.replaceAll(placeholder, Matcher.quoteReplacement(entry.getValue()));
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