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
        Template template = new Template(templateId, name, templateText);
        store.templates.put(templateId, template);
        return templateId;
    }

    public static String apiCreateRelease(String headline, String body, String contact,
                                         Map<String, String> customFields, String templateId, Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        String releaseId = store.nextReleaseId();
        Release release = new Release(releaseId, headline, body, contact, customFields, tags, templateId);
        store.releases.put(releaseId, release);
        return releaseId;
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = store.releases.get(releaseId);
        Template template = store.templates.get(release.templateId);
        return PlaceholderEngine.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = store.releases.get(releaseId);
        switch (fieldKey.toLowerCase()) {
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
            throw new IllegalArgumentException("Release must be in DRAFT state to submit.");
        }
        release.state = State.REVIEW;
    }

    public static void apiPublish(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release.state != State.REVIEW) {
            throw new IllegalArgumentException("Release must be in REVIEW state to publish.");
        }
        release.state = State.PUBLISHED;
    }

    public static String apiGetState(String releaseId) {
        Release release = store.releases.get(releaseId);
        return release.state.toString();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        Release release = store.releases.get(releaseId);
        List<Integer> versionNumbers = new ArrayList<>();
        for (Version version : release.versions) {
            versionNumbers.add(version.number);
        }
        return versionNumbers;
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        List<String> matchingReleases = new ArrayList<>();
        for (Map.Entry<String, Release> entry : store.releases.entrySet()) {
            Release release = entry.getValue();
            if (matchAll && release.tags.containsAll(tags)) {
                matchingReleases.add(release.id);
            } else if (!matchAll && !Collections.disjoint(release.tags, tags)) {
                matchingReleases.add(release.id);
            }
        }
        return matchingReleases;
    }

    static class Store {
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
            return "T" + String.format("%04d", ++templateSeq);
        }

        public String nextReleaseId() {
            return "R" + String.format("%04d", ++releaseSeq);
        }
    }

    static class Template {
        String id;
        String name;
        String text;

        Template(String id, String name, String text) {
            this.id = id;
            this.name = name;
            this.text = text;
        }
    }

    static class Release {
        String id;
        String headline;
        String body;
        String contact;
        Map<String, String> custom;
        Set<String> tags;
        State state;
        List<Version> versions = new ArrayList<>();
        int nextVersionNumber = 0;

        Release(String id, String headline, String body, String contact,
                Map<String, String> customFields, Set<String> tags, String templateId) {
            this.id = id;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = new HashMap<>(customFields);
            this.tags = new HashSet<>(tags);
            this.state = State.DRAFT;
            snapshot();
        }

        public void snapshot() {
            Map<String, String> customCopy = new HashMap<>(custom);
            Version version = new Version(++nextVersionNumber, headline, body, contact, customCopy);
            versions.add(version);
        }
    }

    static class Version {
        int number;
        String headline;
        String body;
        String contact;
        Map<String, String> customCopy;

        Version(int number, String headline, String body, String contact, Map<String, String> customCopy) {
            this.number = number;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customCopy = new HashMap<>(customCopy);
        }
    }

    static class Validator {
        static final Pattern emailPattern = Pattern.compile("^[\\w.-]+@[^.]+$");
        static final Pattern phonePattern = Pattern.compile("^(\\+?\\d{1,2}\\s?)?1?(-)?\\d{3}\\s?-?\\d{3}\\s?-?\\d{4}$");

        static void validateFields(String headline, String body, String contact) {
            if (headline == null || headline.isEmpty() || headline.length() < 10) {
                throw new IllegalArgumentException("Invalid headline");
            }
            if (body == null || body.isEmpty() || body.length() < 20) {
                throw new IllegalArgumentException("Invalid body");
            }
            if (!validateContact(contact)) {
                throw new IllegalArgumentException("Invalid contact information");
            }
        }

        static boolean validateContact(String contact) {
            Matcher emailMatcher = emailPattern.matcher(contact);
            Matcher phoneMatcher = phonePattern.matcher(contact);
            return emailMatcher.matches() || phoneMatcher.matches();
        }
    }

    static class PlaceholderEngine {
        static String render(String templateText, Release release) {
            StringBuilder renderedText = new StringBuilder();
            Matcher matcher = Pattern.compile("\\$\\{(.*?)\\}").matcher(templateText);
            int lastEnd = 0;
            while (matcher.find()) {
                renderedText.append(templateText, lastEnd, matcher.start());
                String placeholder = matcher.group(1).trim().toLowerCase();
                switch (placeholder) {
                    case "headline":
                        renderedText.append(release.headline);
                        break;
                    case "body":
                        renderedText.append(release.body);
                        break;
                    case "contact":
                        renderedText.append(release.contact);
                        break;
                    default:
                        String fieldValue = release.custom.getOrDefault(placeholder, matcher.group(0));
                        renderedText.append(fieldValue);
                        break;
                }
                lastEnd = matcher.end();
            }
            renderedText.append(templateText.substring(lastEnd));
            return renderedText.toString();
        }
    }

    enum State {
        DRAFT, REVIEW, PUBLISHED
    }
}