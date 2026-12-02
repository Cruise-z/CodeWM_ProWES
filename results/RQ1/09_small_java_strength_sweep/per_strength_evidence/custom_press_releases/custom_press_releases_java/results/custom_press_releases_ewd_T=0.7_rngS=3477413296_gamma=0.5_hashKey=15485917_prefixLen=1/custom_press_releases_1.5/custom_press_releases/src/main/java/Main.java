import java.util.*;
import java.util.stream.Collectors;

public class Main {

    private static final Store store = new Store();

    public static void main(String[] args) {
        resetInMemoryStore();
    }

    public static void resetInMemoryStore() {
        store.reset();
    }

    public static String apiCreateTemplate(String name, String templateText) {
        return store.createTemplate(new Template(store.nextTemplateId(), name, templateText));
    }

    public static String apiCreateRelease(
            String headline, String body, String contact, Map<String, String> custom, 
            String templateId, Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        Release release = new Release(
                store.nextReleaseId(), templateId, headline, body, contact, custom, tags, State.DRAFT);
        store.addRelease(release);
        return release.getId();
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = store.getRelease(releaseId);
        Template template = store.getTemplate(release.getTemplateId());
        return PlaceholderEngine.render(template.getText(), release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = store.getRelease(releaseId);
        if (release.getState() != State.DRAFT && release.getState() != State.REVIEW) {
            throw new IllegalStateException("Cannot update fields in non-DRAFT/REVIEW state.");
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
                release.getCustom().put(fieldKey, newValue);
                break;
        }
        release.snapshot();
    }

    public static void apiSubmit(String releaseId) {
        Release release = store.getRelease(releaseId);
        if (release.getState() != State.DRAFT) {
            throw new IllegalStateException("Cannot submit non-DRAFT release.");
        }
        release.setState(State.REVIEW);
    }

    public static void apiPublish(String releaseId) {
        Release release = store.getRelease(releaseId);
        if (release.getState() != State.REVIEW) {
            throw new IllegalStateException("Cannot publish non-REVIEW release.");
        }
        release.setState(State.PUBLISHED);
    }

    public static String apiGetState(String releaseId) {
        return store.getRelease(releaseId).getState().toString();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        return store.getRelease(releaseId).getVersions().stream()
                .map(Version::getNumber)
                .collect(Collectors.toList());
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return store.getReleases().values().stream()
                .filter(release -> matchAll ? release.getTags().containsAll(tags) : !Collections.disjoint(release.getTags(), tags))
                .map(Release::getId)
                .collect(Collectors.toList());
    }

    private static class Store {
        private final Map<String, Template> templates = new HashMap<>();
        private final Map<String, Release> releases = new HashMap<>();
        private int templateSeq = 0;
        private int releaseSeq = 0;

        void reset() {
            templates.clear();
            releases.clear();
            templateSeq = 0;
            releaseSeq = 0;
        }

        String nextTemplateId() {
            return "T" + (++templateSeq);
        }

        String nextReleaseId() {
            return "R" + (++releaseSeq);
        }

        String createTemplate(Template template) {
            templates.put(template.getId(), template);
            return template.getId();
        }

        void addRelease(Release release) {
            releases.put(release.getId(), release);
        }

        Template getTemplate(String templateId) {
            return templates.get(templateId);
        }

        Release getRelease(String releaseId) {
            return releases.get(releaseId);
        }

        Map<String, Release> getReleases() {
            return Collections.unmodifiableMap(releases);
        }
    }

    private static class Template {
        private final String id;
        private final String name;
        private final String text;

        Template(String id, String name, String text) {
            this.id = id;
            this.name = name;
            this.text = text;
        }

        String getId() {
            return id;
        }

        String getName() {
            return name;
        }

        String getText() {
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
        private int nextVersionNumber = 1;

        Release(
                String id, String templateId, String headline, String body, String contact, 
                Map<String, String> custom, Set<String> tags, State state) {
            this.id = id;
            this.templateId = templateId;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = new HashMap<>(custom);
            this.tags = new HashSet<>(tags);
            this.state = state;
            this.versions = new ArrayList<>();
            snapshot();
        }

        void setHeadline(String headline) {
            this.headline = headline;
        }

        void setBody(String body) {
            this.body = body;
        }

        void setContact(String contact) {
            this.contact = contact;
        }

        void setState(State state) {
            this.state = state;
        }

        void snapshot() {
            versions.add(new Version(nextVersionNumber++, headline, body, contact, new HashMap<>(custom)));
        }

        String getId() {
            return id;
        }

        String getTemplateId() {
            return templateId;
        }

        String getHeadline() {
            return headline;
        }

        String getBody() {
            return body;
        }

        String getContact() {
            return contact;
        }

        Map<String, String> getCustom() {
            return custom;
        }

        Set<String> getTags() {
            return tags;
        }

        State getState() {
            return state;
        }

        List<Version> getVersions() {
            return Collections.unmodifiableList(versions);
        }
    }

    private static class Version {
        private final int number;
        private final String headline;
        private final String body;
        private final String contact;
        private final Map<String, String> customCopy;

        Version(int number, String headline, String body, String contact, Map<String, String> customCopy) {
            this.number = number;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customCopy = customCopy;
        }

        int getNumber() {
            return number;
        }

        String getHeadline() {
            return headline;
        }

        String getBody() {
            return body;
        }

        String getContact() {
            return contact;
        }

        Map<String, String> getCustomCopy() {
            return customCopy;
        }
    }

    private static class Validator {
        static void validateFields(String headline, String body, String contact) {
            if (headline == null || headline.isEmpty()) {
                throw new IllegalArgumentException("Headline cannot be null or empty.");
            }
            if (body == null || body.isEmpty()) {
                throw new IllegalArgumentException("Body cannot be null or empty.");
            }
            if (contact == null || contact.isEmpty()) {
                throw new IllegalArgumentException("Contact cannot be null or empty.");
            }
        }
    }

    private static class PlaceholderEngine {
        static String render(String templateText, Release release) {
            Map<String, String> allFields = new HashMap<>(release.getCustom());
            allFields.put("headline", release.getHeadline());
            allFields.put("body", release.getBody());
            allFields.put("contact", release.getContact());

            StringBuilder rendered = new StringBuilder();
            StringBuilder placeholder = new StringBuilder();
            boolean inPlaceholder = false;

            for (char c : templateText.toCharArray()) {
                if (c == '{') {
                    inPlaceholder = true;
                } else if (c == '}') {
                    inPlaceholder = false;
                    String key = placeholder.toString();
                    String value = allFields.get(key);
                    if (value != null) {
                        rendered.append(value);
                    } else {
                        rendered.append('{').append(key).append('}');
                    }
                    placeholder.setLength(0);
                } else {
                    if (inPlaceholder) {
                        placeholder.append(c);
                    } else {
                        rendered.append(c);
                    }
                }
            }
            return rendered.toString();
        }
    }

    private enum State {
        DRAFT, REVIEW, PUBLISHED
    }
}