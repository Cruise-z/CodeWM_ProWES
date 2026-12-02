import java.util.*;
import java.util.regex.*;

class Main {
    private static final Store store = new Store();

    public static void main(String[] args) {
        resetInMemoryStore();
    }

    public static void resetInMemoryStore() {
        store.reset();
    }

    public static String apiCreateTemplate(String name, String templateText) {
        String templateId = store.nextTemplateId();
       (store.templates).put(templateId, new Template(templateId, name, templateText));
        return templateId;
    }

    public static String apiCreateRelease(String headline, String body, String contact, Map<String, String> customFields, String templateId, Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        String releaseId = store.nextReleaseId();
        Release release = new Release(releaseId, templateId, headline, body, contact, customFields, tags);
        store.releases.put(releaseId, release);
        release.snapshot();
        return releaseId;
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = store.releases.get(releaseId);
        Template template = store.templates.get(release.templateId);
        return PlaceholderEngine.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = store.releases.get(releaseId);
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
                break;
        }
        release.snapshot();
    }

    public static void apiSubmit(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release.state != State.DRAFT) {
            throw new IllegalArgumentException("Release can only be submitted when it's in DRAFT state.");
        }
        release.state = State.REVIEW;
    }

    public static void apiPublish(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release.state != State.REVIEW) {
            throw new IllegalArgumentException("Release can only be published when it's in REVIEW state.");
        }
        release.state = State.PUBLISHED;
    }

    public static String apiGetState(String releaseId) {
        return store.releases.get(releaseId).state.name();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        return new ArrayList<>(store.releases.get(releaseId).versions.keySet());
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        List<String> matchingReleases = new ArrayList<>();
        for (Map.Entry<String, Release> entry : store.releases.entrySet()) {
            Set<String> releaseTags = entry.getValue().tags;
            if (matchAll ? (releaseTags.containsAll(tags)) : (!Collections.disjoint(releaseTags, tags))) {
                matchingReleases.add(entry.getKey());
            }
        }
        return matchingReleases;
    }

    static class Store {
        private final Map<String, Template> templates = new HashMap<>();
        private final Map<String, Release> releases = new HashMap<>();
        private int templateSeq = 0;
        private int releaseSeq = 0;

        private void reset() {
            templates.clear();
            releases.clear();
            templateSeq = 0;
            releaseSeq = 0;
        }

        private String nextTemplateId() {
            return "T" + ++templateSeq;
        }

        private String nextReleaseId() {
            return "R" + ++releaseSeq;
        }
    }

    static class Template {
        String id;
        String name;
        String text;

        private Template(String id, String name, String text) {
            this.id = id;
            this.name = name;
            this.text = text;
        }
    }

    static class Release {
        String id;
        String templateId;
        String headline;
        String body;
        String contact;
        Map<String, String> custom;
        Set<String> tags;
        State state;
        Map<Integer, Version> versions = new HashMap<>();
        int nextVersionNumber = 1;

        private Release(String id, String templateId, String headline, String body, String contact, Map<String, String> custom, Set<String> tags) {
            this.id = id;
            this.templateId = templateId;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = new HashMap<>(custom);
            this.tags = new HashSet<>(tags);
            this.state = State.DRAFT;
        }

        private void snapshot() {
            Map<String, String> customCopy = new HashMap<>(custom);
            customCopy.put("headline", headline);
            customCopy.put("body", body);
            customCopy.put("contact", contact);
            versions.put(nextVersionNumber++, new Version(customCopy));
        }
    }

    static class Version {
        int number;
        Map<String, String> customCopy;

        private Version(Map<String, String> customCopy) {
            this.number = this.hashCode(); // Using the hashCode for version number
            this.customCopy = new HashMap<>(customCopy);
        }
    }

    static class Validator {
        private static final Pattern emailPattern = Pattern.compile("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$");
        private static final Pattern phonePattern = Pattern.compile("^\\+?[\\d-() ]{7,15}$");

        private static void validateFields(String headline, String body, String contact) {
            if (headline == null || headline.isEmpty() || headline.length() > 255) {
                throw new IllegalArgumentException("Invalid headline");
            }
            if (body == null || body.isEmpty()) {
                throw new IllegalArgumentException("Invalid body");
            }
            if (contact == null || contact.isEmpty()) {
                throw new IllegalArgumentException("Invalid contact");
            }
            if (!emailPattern.matcher(contact).matches() && !phonePattern.matcher(contact).matches()) {
                throw new IllegalArgumentException("Invalid contact format. Use an email or phone number.");
            }
        }
    }

    static class PlaceholderEngine {
        private static final Pattern placeholderPattern = Pattern.compile("\\$\\{([^}]+)\\}");

        private static String render(String templateText, Release release) {
            Matcher matcher = placeholderPattern.matcher(templateText);
            StringBuffer sb = new StringBuffer();
            while (matcher.find()) {
                String placeholder = matcher.group(1);
                String fieldValue = release.custom.getOrDefault(placeholder, matcher.group(0));
                matcher.appendReplacement(sb, Matcher.quoteReplacement(fieldValue));
            }
            matcher.appendTail(sb);
            return sb.toString();
        }
    }

    enum State {
        DRAFT,
        REVIEW,
        PUBLISHED
    }
}