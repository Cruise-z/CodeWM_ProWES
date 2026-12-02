
import java.util.*;
import java.util.regex.*;

class Main {
    private static final Store store = new Store();

    public static void main(String[] args) {
        // Bootstrap the application
        resetInMemoryStore();
    }

    public static void resetInMemoryStore() {
        store.reset();
    }

    public static String apiCreateTemplate(String name, String templateText) {
        return store.registerTemplate(name, templateText);
    }

    public static String apiCreateRelease(String headline, String body, String contact, Map<String, String> custom,
                                          String templateId, Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        return store.registerRelease(new Release(headline, body, contact, custom, templateId, tags));
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = store.getReleaseById(releaseId);
        Template template = store.getTemplateById(release.templateId);
        return PlaceholderEngine.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = store.getReleaseById(releaseId);
        if (release.state != State.DRAFT && release.state != State.REVIEW) {
            throw new IllegalStateException("Can only update fields in DRAFT or REVIEW state");
        }
        switch (fieldKey) {
            case "headline":
                release.headline = newValue;
                break;
            case "body":
                release.body = newValue;
                break;
            case "contact":
                release.contact = newValue;
                break;
            default:
                release.custom.put(fieldKey, newValue);
        }
        release.snapshot();
    }

    public static void apiSubmit(String releaseId) {
        Release release = store.getReleaseById(releaseId);
        if (release.state != State.DRAFT) {
            throw new IllegalStateException("Can only submit a draft");
        }
        release.changeState(State.REVIEW);
    }

    public static void apiPublish(String releaseId) {
        Release release = store.getReleaseById(releaseId);
        if (release.state != State.REVIEW) {
            throw new IllegalStateException("Can only publish after review");
        }
        release.changeState(State.PUBLISHED);
    }

    public static String apiGetState(String releaseId) {
        return store.getReleaseById(releaseId).state.toString();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        return Collections.unmodifiableList(store.getReleaseById(releaseId).getVersionNumbers());
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return Collections.unmodifiableList(store.searchReleasesByTags(tags, matchAll));
    }

    private static class Store {
        private final Map<String, Template> templates;
        private final Map<String, Release> releases;
        private int templateSeq;
        private int releaseSeq;

        public Store() {
            this.templates = new HashMap<>();
            this.releases = new HashMap<>();
            this.templateSeq = 0;
            this.releaseSeq = 0;
        }

        public void reset() {
            templates.clear();
            releases.clear();
            templateSeq = 0;
            releaseSeq = 0;
        }

        public String nextTemplateId() {
            return Integer.toString(++templateSeq);
        }

        public String nextReleaseId() {
            return Integer.toString(++releaseSeq);
        }

        public String registerTemplate(String name, String templateText) {
            String templateId = nextTemplateId();
            templates.put(templateId, new Template(templateId, name, templateText));
            return templateId;
        }

        public String registerRelease(Release release) {
            release.id = nextReleaseId();
            release.changeState(State.DRAFT);
            release.snapshot();
            releases.put(release.id, release);
            return release.id;
        }

        public Template getTemplateById(String templateId) {
            return Optional.ofNullable(templates.get(templateId))
                    .orElseThrow(() -> new NoSuchElementException("Template not found for ID: " + templateId));
        }

        public Release getReleaseById(String releaseId) {
            return Optional.ofNullable(releases.get(releaseId))
                    .orElseThrow(() -> new NoSuchElementException("Release not found for ID: " + releaseId));
        }

        public List<String> searchReleasesByTags(Set<String> tags, boolean matchAll) {
            List<String> matchedIds = new ArrayList<>();
            for (Map.Entry<String, Release> entry : releases.entrySet()) {
                Release release = entry.getValue();
                Set<String> matchedTags = new HashSet<>(release.tags);
                matchedTags.retainAll(tags);
                if ((matchAll && matchedTags.size() == tags.size()) || (!matchAll && matchedTags.size() > 0)) {
                    matchedIds.add(entry.getKey());
                }
            }
            return matchedIds;
        }
    }

    private static class Template {
        final String id;
        final String name;
        final String text;

        public Template(String id, String name, String text) {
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

        public Release(String headline, String body, String contact, Map<String, String> custom,
                       String templateId, Set<String> tags) {
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = new HashMap<>(custom);
            this.templateId = templateId;
            this.tags = new HashSet<>(tags);
            this.versions = new ArrayList<>();
            this.nextVersionNumber = 1;
            this.state = null;
        }

        public void changeState(State newState) {
            switch (this.state) {
                case DRAFT:
                    if (newState != State.REVIEW) {
                        throw new IllegalArgumentException("Invalid transition from DRAFT");
                    }
                    break;
                case REVIEW:
                    if (newState != State.PUBLISHED) {
                        throw new IllegalArgumentException("Invalid transition from REVIEW");
                    }
                    break;
                case PUBLISHED:
                    throw new IllegalStateException("Cannot change state once PUBLISHED");
            }
            this.state = newState;
        }

        public void snapshot() {
            Map<String, String> customCopy = new HashMap<>(custom);
            Version snapshot = new Version(nextVersionNumber++, headline, body, contact, customCopy);
            versions.add(snapshot);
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
        final int number;
        final String headline;
        final String body;
        final String contact;
        final Map<String, String> customCopy;

        public Version(int number, String headline, String body, String contact, Map<String, String> customCopy) {
            this.number = number;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customCopy = new HashMap<>(customCopy);
        }
    }

    private static class Validator {
        public static void validateFields(String headline, String body, String contact) {
            if (headline == null || headline.isBlank()) {
                throw new IllegalArgumentException("Headline cannot be blank");
            }
            if (body == null || body.isBlank()) {
                throw new IllegalArgumentException("Body cannot be blank");
            }
            if (contact == null || contact.isBlank()) {
                throw new IllegalArgumentException("Contact cannot be blank");
            }
        }
    }

    private static class PlaceholderEngine {
        private static final Pattern PLACEHOLDER_PATTERN = Pattern.compile("\\{\\{(.*?)\\}\\}");

        public static String render(String templateText, Release release) {
            Matcher matcher = PLACEHOLDER_PATTERN.matcher(templateText);
            StringBuilder renderedTextBuilder = new StringBuilder();
            int lastAppendEnd = 0;
            while (matcher.find()) {
                renderedTextBuilder.append(templateText, lastAppendEnd, matcher.start());
                lastAppendEnd = matcher.end();
                String placeholderKey = matcher.group(1).trim();
                String replacement = release.custom.getOrDefault(placeholderKey, matcher.group(0)); // Use placeholder as is if no match
                renderedTextBuilder.append(replacement);
            }
            renderedTextBuilder.append(templateText.substring(lastAppendEnd));
            return renderedTextBuilder.toString();
        }
    }

    enum State {
        DRAFT,
        REVIEW,
        PUBLISHED;
    }
}