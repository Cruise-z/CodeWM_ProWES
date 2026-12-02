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
        return STORE.searchReleases(tags, matchAll).stream()
                     .map(Release::getId)
                     .collect(Collectors.toList());
    }

    private static final class Store {
        private final Map<String, Template> templates = new HashMap<>();
        private final Map<String, Release> releases = new HashMap<>();

        private final AtomicInteger templateSeq = new AtomicInteger(1);
        private final AtomicInteger releaseSeq = new AtomicInteger(1);

        public void reset() {
            templates.clear();
            releases.clear();
            templateSeq.set(1);
            releaseSeq.set(1);
        }

        public String nextTemplateId() {
            return "T-" + templateSeq.getAndIncrement();
        }

        public String nextReleaseId() {
            return "R-" + releaseSeq.getAndIncrement();
        }

        public void addTemplate(String id, Template template) {
            templates.put(id, template);
        }

        public Template getTemplate(String id) {
            return templates.get(id);
        }

        public void addRelease(String id, Release release) {
            releases.put(id, release);
        }

        public Release getRelease(String id) {
            return releases.get(id);
        }

        public Collection<Release> searchReleases(Set<String> tags, boolean matchAll) {
            return releases.values().stream()
                          .filter(r -> matchAll ?
                                    r.getTags().containsAll(tags) :
                                    !r.getTags().disjoint(tags))
                          .collect(Collectors.toList());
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
            switch (state) {
                case DRAFT:
                    if (newState != State.REVIEW) {
                        throw new IllegalArgumentException("Illegal state transition.");
                    }
                    state = State.REVIEW;
                    break;
                case REVIEW:
                    if (newState != State.PUBLISHED) {
                        throw new IllegalArgumentException("Illegal state transition.");
                    }
                    state = State.PUBLISHED;
                    break;
                case PUBLISHED:
                    throw new UnsupportedOperationException("Cannot change a published release's state.");
                default:
                    throw new UnsupportedOperationException("Unexpected state encountered.");
            }
        }

        public void updateCustomField(String key, String newValue) {
            this.custom.put(key, newValue);
        }

        public void snapshot() {
            Version version = new Version(nextVersionNumber++, headline, body, contact, custom);
            versions.add(version);
        }

        public List<Integer> getVersionNumbers() {
            return versions.stream()
                           .map(Version::getNumber)
                           .collect(Collectors.toList());
        }

        public String getId() {
            return id;
        }

        public String getTemplateId() {
            return templateId;
        }

        public Set<String> getTags() {
            return tags;
        }

        public State getState() {
            return state;
        }

        public Map<String, String> getCustom() {
            return custom;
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

            public Map<String, String> getCustomCopy() {
                return customCopy;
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
        }
    }

    private static final class Validator {
        public static void validateFields(String headline, String body, String contact) {
            if (headline == null || headline.isEmpty() || body == null || body.isEmpty() || contact == null || contact.isEmpty()) {
                throw new IllegalArgumentException("Headline, body, and contact cannot be null or empty.");
            }

            if (contact.length() > 255) {
                throw new IllegalArgumentException("Contact cannot exceed 255 characters.");
            }

            if (headline.length() > 255) {
                throw new IllegalArgumentException("Headline cannot exceed 255 characters.");
            }

            if (body.length() > 2048) {
                throw new IllegalArgumentException("Body cannot exceed 2048 characters.");
            }

            String validContactPattern = "^[_a-z0-9-+]+(?:\\.[_a-z0-9-+]+)*@[a-z0-9-+]+(?:\\.[a-z0-9-+]+)*(?:\\.[a-z]{2,})$|^\\+?\\d{9,15}$";
            if (!contact.matches(validContactPattern)) {
                throw new IllegalArgumentException("Contact does not meet email or phone number requirements.");
            }

            if (headline.chars().anyMatch(c -> !Character.isLetterOrDigit(c) && c != ' ') ||
                body.chars().anyMatch(c -> !Character.isLetterOrDigit(c) && c != ' ') ||
                contact.chars().anyMatch(c -> !Character.isLetterOrDigit(c) && c != '@' && c != '+' && c != '-' && c != ' ') ||
                contact.chars().anyMatch(c -> !Character.isLetterOrDigit(c) && c != '.') ||
                contact.chars().anyMatch(c -> !Character.isLetterOrDigit(c) && c != '_')) {
                throw new IllegalArgumentException("Special characters found.");
            }
        }
    }

    private static final class PlaceholderEngine {
        public static String render(String templateText, Release release) {
            String result = templateText;
            Pattern placeholderRegex = Pattern.compile("\\{([a-zA-Z0-9._%+-]+)}");
            Matcher matcher = placeholderRegex.matcher(result);

            while (matcher.find()) {
                String key = matcher.group(1);
                String replacement;

                switch (key.toLowerCase()) {
                    case "headline":
                        replacement = release.getHeadline();
                        break;
                    case "body":
                        replacement = release.getBody();
                        break;
                    case "contact":
                        replacement = release.getContact();
                        break;
                    default:
                        replacement = release.getCustom().getOrDefault(key, matcher.group(0));
                        break;
                }

                result = matcher.replaceFirst(Matcher.quoteReplacement(replacement));
                matcher = pattern.matcher(result);
            }

            return result;
        }
    }

    private enum State {
        DRAFT, REVIEW, PUBLISHED
    }
}