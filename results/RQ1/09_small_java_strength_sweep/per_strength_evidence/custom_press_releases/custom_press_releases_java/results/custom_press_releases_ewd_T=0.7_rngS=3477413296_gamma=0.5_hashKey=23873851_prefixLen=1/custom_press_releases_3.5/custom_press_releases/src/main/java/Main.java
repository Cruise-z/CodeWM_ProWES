import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

class Main {
    private static final Store STORE = new Store();

    public static void main(String[] args) {
        // Initialize and reset the in-memory store
        STORE.reset();
    }

    public static void resetInMemoryStore() {
        STORE.reset();
    }

    public static String apiCreateTemplate(String name, String templateText) {
        Template template = new Template(STORE.nextTemplateId(), name, templateText);
        STORE.addTemplate(template.getId(), template);
        return template.getId();
    }

    public static String apiCreateRelease(
            String headline, String body, String contact,
            Map<String, String> customFields, String templateId, Set<String> tags) {
        Validator.validateFields(headline, body, contact);

        Template template = STORE.getTemplate(templateId);
        if (template == null) {
            throw new IllegalArgumentException("Template not found.");
        }

        Release release = new Release(
                STORE.nextReleaseId(), templateId, headline, body, contact, customFields, tags);
        release.snapshot();

        STORE.addRelease(release.getId(), release);
        return release.getId();
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = STORE.getRelease(releaseId);
        Template template = STORE.getTemplate(release.getTemplateId());

        if (release == null || template == null) {
            throw new IllegalArgumentException("Release or Template not found.");
        }

        return PlaceholderEngine.render(template.getText(), release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = STORE.getRelease(releaseId);
        Validator.validateFields(fieldKey.equals("headline") ? newValue : release.getHeadline(),
                fieldKey.equals("body") ? newValue : release.getBody(),
                fieldKey.equals("contact") ? newValue : release.getContact());

        if (release.getState() != State.DRAFT && release.getState() != State.REVIEW) {
            throw new IllegalStateException("Cannot update a published release.");
        }

        switch (fieldKey.toLowerCase()) {
            case "headline":
                release.setHeadline(newValue);
                break;
            case "body":
                release.setBody(newValue);
                break;
            case "contact":
                release.setContact(newValue);
                break;
            default:
                release.updateCustomField(fieldKey, newValue);
                break;
        }

        release.snapshot();
    }

    public static void apiSubmit(String releaseId) {
        Release release = STORE.getRelease(releaseId);
        release.setState(State.REVIEW);
    }

    public static void apiPublish(String releaseId) {
        Release release = STORE.getRelease(releaseId);
        if (release.getState() != State.REVIEW) {
            throw new IllegalStateException("Release must be in REVIEW state before publishing.");
        }

        release.setState(State.PUBLISHED);
    }

    public static String apiGetState(String releaseId) {
        Release release = STORE.getRelease(releaseId);
        return release.getState().toString();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        Release release = STORE.getRelease(releaseId);
        return release.getVersionNumbers();
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        List<String> matchedReleases = new ArrayList<>();

        for (Release release : STORE.getAllReleases()) {
            if (matchAll && tags.containsAll(release.getTags())) {
                matchedReleases.add(release.getId());
            } else if (!matchAll && !Collections.disjoint(tags, release.getTags())) {
                matchedReleases.add(release.getId());
            }
        }

        Collections.sort(matchedReleases); // Deterministic ordering
        return matchedReleases;
    }

    private static final class Store {
        private final AtomicInteger templateSeq = new AtomicInteger();
        private final AtomicInteger releaseSeq = new AtomicInteger();
        private final Map<String, Template> templates = new HashMap<>();
        private final Map<String, Release> releases = new HashMap<>();

        public void reset() {
            templateSeq.set(0);
            releaseSeq.set(0);
            templates.clear();
            releases.clear();
        }

        public Template getTemplate(String id) {
            return templates.get(id);
        }

        public void addTemplate(String id, Template template) {
            templates.put(id, template);
        }

        public Release getRelease(String id) {
            return releases.get(id);
        }

        public void addRelease(String id, Release release) {
            releases.put(id, release);
        }

        public Collection<Release> getAllReleases() {
            return releases.values();
        }

        public String nextTemplateId() {
            return "template-" + templateSeq.incrementAndGet();
        }

        public String nextReleaseId() {
            return "release-" + releaseSeq.incrementAndGet();
        }
    }

    private static final class Template {
        private final String id;
        private final String name;
        private final String text;

        public Template(String id, String name, String text) {
            this.id = id;
            this.name = name;
            this.text = text;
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

    private static final class Release {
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

        public Release(String id, String templateId, String headline, String body, String contact,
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
        }

        public void setHeadline(String headline) {
            this.headline = headline;
        }

        public void setBody(String body) {
            this.body = body;
        }

        public void setContact(String contact) {
            this.contact = contact;
        }

        public void setState(State newState) {
            if (state == State.PUBLISHED) {
                throw new IllegalStateException("State cannot be changed from PUBLISHED.");
            }

            if (state == State.DRAFT && newState == State.PUBLISHED) {
                throw new IllegalStateException("State transition DRAFT -> PUBLISHED is invalid, must go through REVIEW first.");
            }

            this.state = newState;
        }

        public void updateCustomField(String key, String newValue) {
            this.custom.put(key, newValue);
        }

        public void snapshot() {
            Version version = new Version(nextVersionNumber++, headline, body, contact, custom);
            versions.add(version);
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

        public String getBody() {
            return body;
        }

        public String getContact() {
            return contact;
        }

        public Map<String, String> getCustom() {
            return custom;
        }

        public Set<String> getTags() {
            return tags;
        }

        public State getState() {
            return state;
        }

        public List<Integer> getVersionNumbers() {
            return versions.stream()
                           .map(Version::getNumber)
                           .collect(Collectors.toList());
        }

        public Map<String, String> getLastVersionFields() {
            return versions.isEmpty() ? Collections.emptyMap() : versions.get(versions.size() - 1).toMap();
        }

        public Map<String, String> getLastVersionFieldsWithCustomCopy() {
            return versions.isEmpty() ? Collections.emptyMap() : versions.get(versions.size() - 1).toMapWithCustomCopy();
        }

        public enum State {
            DRAFT, REVIEW, PUBLISHED
        }

        public static final class Version {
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

            public int getNumber() {
                return number;
            }

            public Map<String, String> toMap() {
                Map<String, String> map = new HashMap<>();
                map.put("headline", headline);
                map.put("body", body);
                map.put("contact", contact);
                return map;
            }

            public Map<String, String> toMapWithCustomCopy() {
                Map<String, String> map = new HashMap<>(customCopy);
                map.put("headline", headline);
                map.put("body", body);
                map.put("contact", contact);
                return map;
            }
        }
    }

    private static final class Validator {
        public static void validateFields(String headline, String body, String contact) {
            if (headline == null || headline.trim().isEmpty()) {
                throw new IllegalArgumentException("Headline cannot be null or empty.");
            }

            if (body == null || body.trim().isEmpty()) {
                throw new IllegalArgumentException("Body cannot be null or empty.");
            }

            if (contact == null || contact.trim().isEmpty()) {
                throw new IllegalArgumentException("Contact cannot be null or empty.");
            }

            if (contact.length() > 255) {
                throw new IllegalArgumentException("Contact cannot exceed 255 characters.");
            }

            if (!contact.matches("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}")) {
                throw new IllegalArgumentException("Contact must be a valid email address.");
            }
        }
    }

    private static final class PlaceholderEngine {
        private static final Pattern PLACEHOLDER_PATTERN = Pattern.compile("\\{([a-z0-9_]+)}", Pattern.CASE_INSENSITIVE);

        public static String render(String template, Release release) {
            Matcher matcher = PLACEHOLDER_PATTERN.matcher(template);
            String result = template;
            while (matcher.find()) {
                String key = matcher.group(1);
                Map<String, String> fields = release.getLastVersionFieldsWithCustomCopy();
                String replacementValue = fields.getOrDefault(key, matcher.group(0));
                result = matcher.replaceAll(Matcher.quoteReplacement(replacementValue));
                matcher.reset(result);
            }

            return result;
        }
    }
}