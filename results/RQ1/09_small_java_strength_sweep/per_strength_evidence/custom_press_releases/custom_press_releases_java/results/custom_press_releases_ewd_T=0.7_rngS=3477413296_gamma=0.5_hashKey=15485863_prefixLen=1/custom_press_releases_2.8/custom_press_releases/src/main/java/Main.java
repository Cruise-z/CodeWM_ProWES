import java.util.*;
import org.junit.jupiter.api.Assertions;

enum State {
    DRAFT, REVIEW, PUBLISHED
}

class Store {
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
        return "template_" + templateSeq++;
    }

    public String nextReleaseId() {
        return "release_" + releaseSeq++;
    }

    public Template getTemplate(String templateId) {
        return templates.get(templateId);
    }

    public Release getRelease(String releaseId) {
        return releases.get(releaseId);
    }

    public void addTemplate(Template template) {
        templates.put(template.getId(), template);
    }

    public void addRelease(Release release) {
        releases.put(release.getId(), release);
    }

    public Collection<Release> getAllReleases() {
        return releases.values();
    }
}

class Template {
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

class Release {
    private final String id;
    private final String templateId;
    private final List<Version> versions = new ArrayList<>();
    private State state;
    private int nextVersionNumber = 1;

    public Release(String id, String templateId) {
        this.id = id;
        this.templateId = templateId;
        this.state = State.DRAFT;
    }

    public String getId() {
        return id;
    }

    public String getTemplateId() {
        return templateId;
    }

    public State getState() {
        return state;
    }

    public List<Integer> getVersionNumbers() {
        List<Integer> versionNumbers = new ArrayList<>();
        for (Version version : versions) {
            versionNumbers.add(version.getNumber());
        }
        return versionNumbers;
    }

    public void setHeadline(String headline) {
        createSnapshot();
        versions.get(versions.size() - 1).setHeadline(headline);
    }

    public void setBody(String body) {
        createSnapshot();
        versions.get(versions.size() - 1).setBody(body);
    }

    public void setContact(String contact) {
        createSnapshot();
        versions.get(versions.size() - 1).setContact(contact);
    }

    public void setCustomField(String key, String value) {
        createSnapshot();
        versions.get(versions.size() - 1).setCustomField(key, value);
    }

    public void setTags(Set<String> tags) {
        createSnapshot();
        versions.get(versions.size() - 1).setTags(tags);
    }

    public void setState(State state) {
        this.state = state;
    }

    public Version getCurrentVersion() {
        return versions.get(versions.size() - 1);
    }

    public void createSnapshot() {
        Version lastVersion = versions.isEmpty() ? null : versions.get(versions.size() - 1);
        Version newVersion = lastVersion == null ?
                new Version(nextVersionNumber++, getCurrentVersion()) :
                lastVersion.copy(nextVersionNumber++);
        versions.add(newVersion);
    }

    public void submitForReview() throws IllegalArgumentException {
        if (state != State.DRAFT) {
            throw new IllegalArgumentException("Cannot submit for review unless in DRAFT state.");
        }
        state = State.REVIEW;
    }

    public void publish() throws IllegalArgumentException {
        if (state != State.REVIEW) {
            throw new IllegalArgumentException("Cannot publish unless in REVIEW state.");
        }
        state = State.PUBLISHED;
    }

    public boolean hasAllTags(Set<String> tags) {
        return getCurrentVersion().getTags().containsAll(tags);
    }

    public boolean hasAnyTags(Set<String> tags) {
        return !Collections.disjoint(getCurrentVersion().getTags(), tags);
    }

    public static class Version {
        private final int number;
        private String headline;
        private String body;
        private String contact;
        private Map<String, String> customCopy;
        private Set<String> tags;

        public Version(int number, String headline, String body, String contact, Map<String, String> customCopy, Set<String> tags) {
            this.number = number;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customCopy = customCopy;
            this.tags = tags;
        }

        private Version(int number, Version previousVersion) {
            this.number = number;
            this.headline = previousVersion.headline;
            this.body = previousVersion.body;
            this.contact = previousVersion.contact;
            this.customCopy = new HashMap<>(previousVersion.customCopy);
            this.tags = new HashSet<>(previousVersion.tags);
        }

        private Version copy(int number) {
            return new Version(number, this);
        }

        public int getNumber() {
            return number;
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

        public Map<String, String> getCustomCopy() {
            return customCopy;
        }

        public void setCustomField(String key, String value) {
            customCopy.put(key, value);
        }

        public Set<String> getTags() {
            return tags;
        }

        public void setTags(Set<String> tags) {
            this.tags = tags;
        }
    }
}

class Validator {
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
    }
}

class PlaceholderEngine {
    public static String render(String templateText, Release release) {
        StringBuilder result = new StringBuilder();
        int length = templateText.length();
        int i = 0;
        while (i < length) {
            if (templateText.charAt(i) == '{') {
                int start = ++i;
                while (i < length && templateText.charAt(i) != '}') {
                    i++;
                }
                if (i >= length) {
                    result.append("{"); // Incomplete placeholder, leave unchanged
                } else {
                    String placeholder = templateText.substring(start, i++);
                    String value = release.getCurrentVersion().getCustomCopy().get(placeholder);
                    result.append(value != null ? value : "{" + placeholder + "}");
                }
            } else {
                result.append(templateText.charAt(i++));
            }
        }
        return result.toString();
    }
}

public class Main {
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
        store.addTemplate(template);
        return templateId;
    }

    public static String apiCreateRelease(String headline, String body, String contact, Map<String, String> customFields, String templateId, Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        Release release = new Release(store.nextReleaseId(), templateId);
        release.setHeadline(headline);
        release.setBody(body);
        release.setContact(contact);
        release.setTags(tags);
        customFields.forEach(release::setCustomField);
        release.createSnapshot();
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
            throw new IllegalArgumentException("Cannot update fields in PUBLISHED state.");
        }
        switch (fieldKey) {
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
                release.setCustomField(fieldKey, newValue);
                break;
        }
    }

    public static void apiSubmit(String releaseId) {
        Release release = store.getRelease(releaseId);
        release.submitForReview();
    }

    public static void apiPublish(String releaseId) {
        Release release = store.getRelease(releaseId);
        release.publish();
    }

    public static String apiGetState(String releaseId) {
        Release release = store.getRelease(releaseId);
        return release.getState().toString();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        Release release = store.getRelease(releaseId);
        return release.getVersionNumbers();
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        List<String> matchingReleaseIds = new ArrayList<>();
        for (Release release : store.getAllReleases()) {
            if ((matchAll && release.hasAllTags(tags)) || (!matchAll && release.hasAnyTags(tags))) {
                matchingReleaseIds.add(release.getId());
            }
        }
        return matchingReleaseIds;
    }
}