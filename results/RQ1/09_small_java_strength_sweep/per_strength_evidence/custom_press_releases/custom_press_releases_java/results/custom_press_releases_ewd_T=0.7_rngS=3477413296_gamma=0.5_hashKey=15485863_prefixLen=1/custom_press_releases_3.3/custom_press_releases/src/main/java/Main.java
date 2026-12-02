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
        return Integer.toString(++templateSeq);
    }

    public String nextReleaseId() {
        return Integer.toString(++releaseSeq);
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

    public Collection<Release> getReleases() {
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
    private String headline;
    private String body;
    private String contact;
    private final Map<String, String> custom = new HashMap<>();
    private final Set<String> tags;
    private State state;
    private final List<Version> versions = new ArrayList<>();
    private int nextVersionNumber = 1;

    public Release(String id, String templateId, String headline, String body, String contact, Map<String, String> custom, Set<String> tags) {
        this.id = id;
        this.templateId = templateId;
        this.headline = headline;
        this.body = body;
        this.contact = contact;
        this.custom.putAll(custom);
        this.tags = tags;
        this.state = State.DRAFT;
        snapshot();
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

    public void updateField(String fieldKey, String newValue) {
        switch (fieldKey) {
            case "headline":
                this.headline = newValue;
                break;
            case "body":
                this.body = newValue;
                break;
            case "contact":
                this.contact = newValue;
                break;
            default:
                this.custom.put(fieldKey, newValue);
                break;
        }
        snapshot();
    }

    public void setState(State newState) {
        this.state = newState;
    }

    public void snapshot() {
        Map<String, String> customCopy = new HashMap<>(this.custom);
        versions.add(new Version(nextVersionNumber++, this.headline, this.body, this.contact, customCopy));
    }

    public Map<String, String> getFields() {
        Map<String, String> fields = new HashMap<>();
        fields.put("headline", this.headline);
        fields.put("body", this.body);
        fields.put("contact", this.contact);
        fields.putAll(this.custom);
        return fields;
    }

    public Template getTemplate(Store store) {
        return store.getTemplate(this.templateId);
    }

    public Collection<String> getTags() {
        return Collections.unmodifiableSet(this.tags);
    }
}

class Version {
    private final int number;
    private final String headline;
    private final String body;
    private final String contact;
    private final Map<String, String> customCopy;

    public Version(int number, String headline, String body, String contact, Map<String, String> customCopy) {
        this.number = number;
        this.headline = headline;
        this.body = body;
        this.contact = contact;
        this.customCopy = customCopy;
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

    public Map<String, String> getCustomCopy() {
        return customCopy;
    }
}

class Validator {
    public static void validateFields(String headline, String body, String contact) {
        Assertions.assertNotNull(headline, "Headline cannot be null");
        Assertions.assertNotNull(body, "Body cannot be null");
        Assertions.assertNotNull(contact, "Contact cannot be null");
    }
}

class PlaceholderEngine {
    public static String render(String templateText, Release release) {
        Map<String, String> fields = release.getFields();
        StringBuilder result = new StringBuilder();
        int index = 0;
        int startIdx = templateText.indexOf("${", index);
        while (startIdx != -1) {
            int endIdx = templateText.indexOf("}", startIdx + 2);
            if (endIdx == -1) {
                break;
            }
            String key = templateText.substring(startIdx + 2, endIdx);
            String value = fields.getOrDefault(key, "${" + key + "}");
            result.append(templateText, index, startIdx).append(value);
            index = endIdx + 1;
            startIdx = templateText.indexOf("${", index);
        }
        result.append(templateText.substring(index));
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

    public static String apiCreateRelease(String headline, String body, String contact, Map<String, String> custom, String templateId, Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        String releaseId = store.nextReleaseId();
        Release release = new Release(releaseId, templateId, headline, body, contact, custom, tags);
        store.addRelease(release);
        return releaseId;
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = store.getRelease(releaseId);
        Template template = release.getTemplate(store);
        return PlaceholderEngine.render(template.getText(), release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = store.getRelease(releaseId);
        if (release.getState() == State.PUBLISHED) {
            throw new IllegalStateException("Cannot update released press release");
        }
        Validator.validateFields(
                fieldKey.equals("headline") ? newValue : release.getHeadline(),
                fieldKey.equals("body") ? newValue : release.getBody(),
                fieldKey.equals("contact") ? newValue : release.getContact()
        );
        release.updateField(fieldKey, newValue);
    }

    public static void apiSubmit(String releaseId) {
        Release release = store.getRelease(releaseId);
        if (release.getState() != State.DRAFT) {
            throw new IllegalStateException("Cannot submit non-draft press release");
        }
        release.setState(State.REVIEW);
    }

    public static void apiPublish(String releaseId) {
        Release release = store.getRelease(releaseId);
        if (release.getState() != State.REVIEW) {
            throw new IllegalStateException("Cannot publish press release not in review");
        }
        release.setState(State.PUBLISHED);
    }

    public static String apiGetState(String releaseId) {
        Release release = store.getRelease(releaseId);
        return release.getState().name();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        Release release = store.getRelease(releaseId);
        return release.getVersionNumbers();
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        List<String> matchingReleaseIds = new ArrayList<>();
        for (Release release : store.getReleases()) {
            Set<String> releaseTags = new HashSet<>(release.getTags());
            releaseTags.retainAll(tags);
            if ((matchAll && releaseTags.size() == tags.size()) || (!matchAll && releaseTags.size() > 0)) {
                matchingReleaseIds.add(release.getId());
            }
        }
        return matchingReleaseIds;
    }
}