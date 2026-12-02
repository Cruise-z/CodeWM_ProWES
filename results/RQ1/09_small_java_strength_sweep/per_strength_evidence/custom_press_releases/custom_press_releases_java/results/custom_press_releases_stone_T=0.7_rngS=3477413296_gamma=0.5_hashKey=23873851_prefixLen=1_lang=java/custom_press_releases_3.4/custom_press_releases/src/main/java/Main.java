import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

class Main {
    private static final Store STORE = new Store();

    public static void main(String[] args) {
        STORE.reset();
    }

    public static void resetInMemoryStore() {
        STORE.reset();
    }

    public static String apiCreateTemplate(String name, String templateText) {
        String templateId = STORE.nextTemplateId();
        Template template = new Template(templateId, name, templateText);
        STORE.templates.put(templateId, template);
        return templateId;
    }

    public static String apiCreateRelease(
            String headline, String body, String contact,
            Map<String, String> customFields, String templateId,
            Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        String releaseId = STORE.nextReleaseId();
        Template template = STORE.templates.get(templateId);
        Release release = new Release(releaseId, template, headline, body, contact, customFields, tags);
        release.snapshot();
        STORE.releases.put(releaseId, release);
        return releaseId;
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = STORE.releases.get(releaseId);
        Template template = STORE.templates.get(release.templateId);
        return PlaceholderEngine.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = STORE.releases.get(releaseId);
        if (release.state == State.DRAFT || release.state == State.REVIEW) {
            switch (fieldKey) {
                case "headline":
                    Validator.validateFields(newValue, release.body, release.contact);
                    release.headline = newValue;
                    break;
                case "body":
                    Validator.validateFields(release.headline, newValue, release.contact);
                    release.body = newValue;
                    break;
                case "contact":
                    Validator.validateFields(release.headline, release.body, newValue);
                    release.contact = newValue;
                    break;
                default:
                    release.custom.put(fieldKey, newValue);
            }
            release.snapshot();
        } else {
            throw new IllegalStateException("Cannot update a PUBLISHED release");
        }
    }

    public static void apiSubmit(String releaseId) {
        Release release = STORE.releases.get(releaseId);
        if (release.state == State.DRAFT) {
            release.state = State.REVIEW;
        } else {
            throw new IllegalStateException("Can only submit a DRAFT release");
        }
    }

    public static void apiPublish(String releaseId) {
        Release release = STORE.releases.get(releaseId);
        if (release.state == State.REVIEW) {
            release.state = State.PUBLISHED;
        } else {
            throw new IllegalStateException("Can only publish a REVIEW release");
        }
    }

    public static String apiGetState(String releaseId) {
        return STORE.releases.get(releaseId).state.name();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        return new ArrayList<>(STORE.releases.get(releaseId).versions.keySet());
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        List<String> matchedReleases = new ArrayList<>();
        for (Release release : STORE.releases.values()) {
            Set<String> releaseTags = release.tags;
            if (matchAll && tags.size() <= releaseTags.size() && tags.containsAll(releaseTags)) {
                matchedReleases.add(release.id);
            } else if (!matchAll && !Collections.disjoint(tags, releaseTags)) {
                matchedReleases.add(release.id);
            }
        }
        return matchedReleases;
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
    }

    private static class Template {
        final String id;
        final String name;
        final String text;

        Template(String id, String name, String text) {
            this.id = id;
            this.name = name;
            this.text = text;
        }
    }

    private static class Release {
        final String id;
        final String templateId;
        String headline;
        String body;
        String contact;
        final Map<String, String> custom;
        final Set<String> tags;
        State state;
        final TreeMap<Integer, Version> versions;
        private int nextVersionNumber = 0;

        Release(String id, Template template, String headline, String body, String contact, Map<String, String> custom, Set<String> tags) {
            this.id = id;
            this.templateId = template.id;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = new HashMap<>(custom);
            this.tags = new HashSet<>(tags);
            this.state = State.DRAFT;
            this.versions = new TreeMap<>();
            snapshot();
        }

        public void snapshot() {
            versions.put(nextVersionNumber++, new Version(this));
        }
    }

    private static class Version {
        final int number;
        final String headline;
        final String body;
        final String contact;
        final Map<String, String> customCopy;

        Version(Release release) {
            this.number = release.nextVersionNumber;
            this.headline = release.headline;
            this.body = release.body;
            this.contact = release.contact;
            this.customCopy = new HashMap<>(release.custom);
        }
    }

    private static class Validator {
        private static final String EMAIL_PATTERN = "^[\\w.-]+@([\\w.-]+\\.)+[a-zA-Z]{2,}$";
        private static final String PHONE_PATTERN = "^\\+?\\d{1,15}$";

        private static final Pattern VALID_EMAIL = Pattern.compile(EMAIL_PATTERN);
        private static final Pattern VALID_PHONE = Pattern.compile(PHONE_PATTERN);

        static void validateFields(String headline, String body, String contact) {
            if (headline == null || headline.trim().isEmpty()) {
                throw new IllegalArgumentException("Headline cannot be empty");
            }
            if (body == null || body.trim().isEmpty()) {
                throw new IllegalArgumentException("Body cannot be empty");
            }
            if (contact == null || contact.trim().isEmpty()) {
                throw new IllegalArgumentException("Contact cannot be empty");
            }
            Matcher emailMatcher = VALID_EMAIL.matcher(contact);
            Matcher phoneMatcher = VALID_PHONE.matcher(contact);
            if (!emailMatcher.matches() && !phoneMatcher.matches()) {
                throw new IllegalArgumentException("Contact must be a valid email or phone number");
            }
        }
    }

    private static class PlaceholderEngine {
        static String render(String templateText, Release release) {
            String result = templateText;
            Matcher matcher = Pattern.compile("\\{([a-zA-Z_][a-zA-Z0-9_]*)\\}").matcher(result);
            StringBuffer buffer = new StringBuffer();
            while (matcher.find()) {
                String key = matcher.group(1);
                String replacement = switch (key) {
                    case "headline" -> release.headline;
                    case "body" -> release.body;
                    case "contact" -> release.contact;
                    default -> release.custom.getOrDefault(key, matcher.group(0));
                };
                matcher.appendReplacement(buffer, replacement);
            }
            matcher.appendTail(buffer);
            return buffer.toString();
        }
    }

    private enum State {
        DRAFT,
        REVIEW,
        PUBLISHED
    }
}