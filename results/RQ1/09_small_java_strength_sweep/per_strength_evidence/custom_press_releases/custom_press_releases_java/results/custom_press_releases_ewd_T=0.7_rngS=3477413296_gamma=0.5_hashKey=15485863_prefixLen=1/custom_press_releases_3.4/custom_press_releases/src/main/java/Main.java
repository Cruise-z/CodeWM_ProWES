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

    public void submit() {
        if (state == State.DRAFT) {
            state = State.REVIEW;
        } else {
            throw new IllegalStateException("Cannot submit from state: " + state);
        }
    }

    public void publish() {
        if (state == State.REVIEW) {
            state = State.PUBLISHED;
        } else {
            throw new IllegalStateException("Cannot publish from state: " + state);
        }
    }

    public void snapshot() {
        Version version = new Version(nextVersionNumber++, headline, body, contact, new HashMap<>(custom));
        versions.add(version);
    }

    public Template getTemplate(Store store) {
        return store.getTemplate(templateId);
    }

    public Map<String, String> getFields() {
        Map<String, String> fields = new HashMap<>();
        fields.put("headline", headline);
        fields.put("body", body);
        fields.put("contact", contact);
        fields.putAll(custom);
        return fields;
    }

    public Set<String> getTags() {
        return Collections.unmodifiableSet(tags);
    }

    public List<Version> getVersions() {
        return Collections.unmodifiableList(versions);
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
        return Collections.unmodifiableMap(customCopy);
    }
}

class Validator {
    public static void validateFields(String headline, String body, String contact) {
        if (headline == null || headline.isEmpty()) {
            throw new IllegalArgumentException("Headline cannot be null or empty");
        }
        if (body == null || body.isEmpty()) {
            throw new IllegalArgumentException("Body cannot be null or empty");
        }
        if (contact == null || contact.isEmpty()) {
            throw new IllegalArgumentException("Contact cannot be null or empty");
        }
    }
}

class PlaceholderEngine {
    public static String render(String templateText, Release release) {
        StringBuilder rendered = new StringBuilder();
        int length = templateText.length();
        int index = 0;
        while (index < length) {
            int startIndex = templateText.indexOf("${", index);
            int endIndex = templateText.indexOf("}", startIndex);
            if (startIndex != -1 && endIndex != -1 && startIndex < endIndex) {
                rendered.append(templateText, index, startIndex);
                String key = templateText.substring(startIndex + 2, endIndex);
                String value = release.getFields().get(key);
                rendered.append(value != null ? value : "${" + key + "}");
                index = endIndex + 1;
            } else {
                rendered.append(templateText.substring(index));
                break;
            }
        }
        return rendered.toString();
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
            throw new IllegalStateException("Cannot update released press release with ID: " + releaseId);
        }
        release.updateField(fieldKey, newValue);
    }

    public static void apiSubmit(String releaseId) {
        Release release = store.getRelease(releaseId);
        release.submit();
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
        for (Release release : store.getReleases()) {
            Set<String> releaseTags = release.getTags();
            if (matchAll && releaseTags.containsAll(tags)) {
                matchingReleaseIds.add(release.getId());
            } else if (!matchAll && !Collections.disjoint(releaseTags, tags)) {
                matchingReleaseIds.add(release.getId());
            }
        }
        return matchingReleaseIds;
    }
}