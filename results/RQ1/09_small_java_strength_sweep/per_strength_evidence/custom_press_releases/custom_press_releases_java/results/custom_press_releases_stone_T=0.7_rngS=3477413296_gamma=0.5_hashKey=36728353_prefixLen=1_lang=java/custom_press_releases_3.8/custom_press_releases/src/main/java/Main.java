import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

class Main {
    private static final Store STORE = new Store();
    private static final Pattern PLACEHOLDER_PATTERN = Pattern.compile("\\{\\{(\\w+)\\}\\}");

    public static void main(String[] args) {
        resetInMemoryStore();
    }

    public static void resetInMemoryStore() {
        STORE.reset();
    }

    public static String apiCreateTemplate(String name, String templateText) {
        return STORE.createTemplate(new Template(STORE.nextTemplateId(), name, templateText)).getId();
    }

    public static String apiCreateRelease(String headline, String body, String contact, Map<String, String> custom, String templateId, Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        String releaseId = STORE.nextReleaseId();
        Release release = new Release(releaseId, templateId, headline, body, contact, custom, tags, State.DRAFT);
        STORE.createRelease(release);
        return releaseId;
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = STORE.getRelease(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release not found");
        }
        Template template = STORE.getTemplate(release.getTemplateId());
        if (template == null) {
            throw new IllegalStateException("Template not found for release");
        }
        return PlaceholderEngine.render(template.getText(), release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = STORE.getRelease(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release not found");
        }
        if (release.getState() != State.DRAFT && release.getState() != State.REVIEW) {
            throw new IllegalStateException("Cannot update fields for published release");
        }
        switch (fieldKey) {
            case "headline":
                Validator.validateFields(newValue, release.getBody(), release.getContact());
                release.setHeadline(newValue);
                break;
            case "body":
                Validator.validateFields(release.getHeadline(), newValue, release.getContact());
                release.setBody(newValue);
                break;
            case "contact":
                Validator.validateFields(release.getHeadline(), release.getBody(), newValue);
                release.setContact(newValue);
                break;
            default:
                release.setCustomField(fieldKey, newValue);
                break;
        }
        release.snapshot();
    }

    public static void apiSubmit(String releaseId) {
        transitionState(releaseId, State.REVIEW);
    }

    public static void apiPublish(String releaseId) {
        transitionState(releaseId, State.PUBLISHED);
    }

    public static String apiGetState(String releaseId) {
        Release release = STORE.getRelease(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release not found");
        }
        return release.getState().toString();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        Release release = STORE.getRelease(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release not found");
        }
        List<Integer> versions = new ArrayList<>();
        for (Version version : release.getVersions()) {
            versions.add(version.getNumber());
        }
        return versions;
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return STORE.searchReleases(tags, matchAll);
    }

    private static void transitionState(String releaseId, State targetState) {
        Release release = STORE.getRelease(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release not found");
        }
        switch (targetState) {
            case DRAFT:
                if (release.getState() != State.REVIEW) {
                    throw new IllegalStateException("Cannot transition directly to DRAFT");
                }
                release.setState(State.DRAFT);
                break;
            case REVIEW:
                if (release.getState() != State.DRAFT) {
                    throw new IllegalStateException("Cannot transition directly to REVIEW from " + release.getState());
                }
                release.setState(State.REVIEW);
                break;
            case PUBLISHED:
                if (release.getState() != State.REVIEW) {
                    throw new IllegalStateException("Cannot transition directly to PUBLISHED from " + release.getState());
                }
                release.setState(State.PUBLISHED);
                break;
            default:
                throw new UnsupportedOperationException("Unsupported state transition");
        }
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
            this.templates.clear();
            this.releases.clear();
            this.templateSeq = 0;
            this.releaseSeq = 0;
        }

        public String nextTemplateId() {
            return "TEMPLATE_" + ++templateSeq;
        }

        public String nextReleaseId() {
            return "RELEASE_" + ++releaseSeq;
        }

        public Template createTemplate(Template template) {
            templates.put(template.getId(), template);
            return template;
        }

        public Release createRelease(Release release) {
            releases.put(release.getId(), release);
            release.snapshot(); // Initial snapshot
            return release;
        }

        public Template getTemplate(String templateId) {
            return templates.get(templateId);
        }

        public Release getRelease(String releaseId) {
            return releases.get(releaseId);
        }

        public List<String> searchReleases(Set<String> tags, boolean matchAll) {
            List<String> matchedReleases = new ArrayList<>();
            for (Release release : releases.values()) {
                if (matchAll) {
                    if (release.getTags().containsAll(tags)) {
                        matchedReleases.add(release.getId());
                    }
                } else {
                    if (!Collections.disjoint(release.getTags(), tags)) {
                        matchedReleases.add(release.getId());
                    }
                }
            }
            return matchedReleases;
        }
    }

    private static class Template {
        private final String id;
        private final String name;
        private final String text;

        public Template(String id, String name, String text) {
            this.id = Objects.requireNonNull(id);
            this.name = Objects.requireNonNull(name);
            this.text = Objects.requireNonNull(text);
        }

        public String getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public String getText() {
            return text;
        }
    }

    private static class Release {
        private final String id;
        private final String templateId;
        private String headline;
        private String body;
        private String contact;
        private final Map<String, String> custom;
        private final Set<String> tags;
        private State state;
        private final List<Version> versions;
        private int nextVersionNumber;

        public Release(String id, String templateId, String headline, String body, String contact, Map<String, String> custom, Set<String> tags, State state) {
            this.id = Objects.requireNonNull(id);
            this.templateId = Objects.requireNonNull(templateId);
            this.headline = Objects.requireNonNull(headline);
            this.body = Objects.requireNonNull(body);
            this.contact = Objects.requireNonNull(contact);
            this.custom = new HashMap<>(Objects.requireNonNull(custom));
            this.tags = new HashSet<>(Objects.requireNonNull(tags));
            this.state = Objects.requireNonNull(state);
            this.versions = new ArrayList<>();
            this.nextVersionNumber = 0;
            snapshot();
        }

        public String getId() {
            return id;
        }

        public String getTemplateId() {
            return templateId;
        }

        public String getHeadline() {
            return headline;
        }

        public void setHeadline(String headline) {
            this.headline = headline;
        }

        public String getBody() {
            return body;
        }

        public void setBody(String body) {
            this.body = body;
        }

        public String getContact() {
            return contact;
        }

        public void setContact(String contact) {
            this.contact = contact;
        }

        public String getCustomField(String key) {
            return custom.get(key);
        }

        public void setCustomField(String key, String value) {
            custom.put(key, value);
        }

        public Set<String> getTags() {
            return new HashSet<>(tags);
        }

        public State getState() {
            return state;
        }

        public void setState(State state) {
            this.state = state;
        }

        public List<Version> getVersions() {
            return new ArrayList<>(versions);
        }

        public void snapshot() {
            Map<String, String> snapshotCustom = new HashMap<>(custom);
            versions.add(new Version(++nextVersionNumber, headline, body, contact, snapshotCustom));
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
            this.headline = Objects.requireNonNull(headline);
            this.body = Objects.requireNonNull(body);
            this.contact = Objects.requireNonNull(contact);
            this.customCopy = new HashMap<>(Objects.requireNonNull(custom));
        }

        public int getNumber() {
            return number;
        }

        public String getHeadline() {
            return headline;
        }

        public String getBody() {
            return body;
        }

        public String getContact() {
            return contact;
        }

        public String getCustomField(String key) {
            return customCopy.get(key);
        }
    }

    private static class Validator {
        public static void validateFields(String headline, String body, String contact) {
            if (headline == null || headline.trim().isEmpty() || body == null || body.trim().isEmpty() || contact == null || contact.trim().isEmpty()) {
                throw new IllegalArgumentException("Headline, body, and contact must not be empty");
            }
            // Additional validation rules can be added here
        }
    }

    private static class PlaceholderEngine {
        public static String render(String templateText, Release release) {
            Matcher matcher = PLACEHOLDER_PATTERN.matcher(templateText);
            StringBuffer rendered = new StringBuffer();
            while (matcher.find()) {
                String key = matcher.group(1);
                String replacement = getReplacement(key, release);
                if (replacement != null) {
                    matcher.appendReplacement(rendered, Matcher.quoteReplacement(replacement));
                } else {
                    matcher.appendReplacement(rendered, Matcher.quoteReplacement(matcher.group())); // Leave unknown placeholders unchanged
                }
            }
            matcher.appendTail(rendered);
            return rendered.toString();
        }

        private static String getReplacement(String key, Release release) {
            switch (key) {
                case "headline":
                    return release.getHeadline();
                case "body":
                    return release.getBody();
                case "contact":
                    return release.getContact();
                default:
                    return release.getCustomField(key);
            }
        }
    }

    private enum State {
        DRAFT,
        REVIEW,
        PUBLISHED
    }
}