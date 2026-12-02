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
    private final Map<String, String> custom;
    private final Set<String> tags;
    private State state;
    private final List<Version> versions;
    private int nextVersionNumber;

    public Release(String id, String templateId, String headline, String body, String contact, Map<String, String> custom, Set<String> tags) {
        this.id = id;
        this.templateId = templateId;
        this.headline = headline;
        this.body = body;
        this.contact = contact;
        this.custom = new HashMap<>(custom);
        this.tags = new HashSet<>(tags);
        this.state = State.DRAFT;
        this.versions = new ArrayList<>();
        this.nextVersionNumber = 0;
        snapshot();
    }

    public void snapshot() {
        versions.add(new Version(nextVersionNumber++, headline, body, contact, new HashMap<>(custom)));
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

    public Map<String, String> getCustom() {
        return new HashMap<>(custom);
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

    public int getNextVersionNumber() {
        return nextVersionNumber;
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
        this.customCopy = new HashMap<>(customCopy);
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
        return new HashMap<>(customCopy);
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
        int pos = 0;
        while (pos < length) {
            if (templateText.charAt(pos) == '{') {
                int startPos = ++pos;
                while (pos < length && templateText.charAt(pos) != '}') {
                    pos++;
                }
                if (pos < length) {
                    String key = templateText.substring(startPos, pos++);
                    String value = release.getCustom().getOrDefault(key, "{" + key + "}");
                    rendered.append(value);
                } else {
                    // Incomplete placeholder, leave it as is
                    rendered.append("{");
                    pos = startPos;
                }
            } else {
                rendered.append(templateText.charAt(pos++));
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
        store.templates.put(templateId, template);
        return templateId;
    }

    public static String apiCreateRelease(String headline, String body, String contact, Map<String, String> custom, String templateId, Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        String releaseId = store.nextReleaseId();
        Release release = new Release(releaseId, templateId, headline, body, contact, custom, tags);
        store.releases.put(releaseId, release);
        return releaseId;
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release ID not found");
        }
        Template template = store.templates.get(release.getTemplateId());
        if (template == null) {
            throw new IllegalStateException("Template not found for release ID");
        }
        return PlaceholderEngine.render(template.getText(), release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = store.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release ID not found");
        }
        if (release.getState() == State.PUBLISHED) {
            throw new IllegalStateException("Cannot update published release");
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
                release.getCustom().put(fieldKey, newValue);
                break;
        }
        Validator.validateFields(release.getHeadline(), release.getBody(), release.getContact());
        release.snapshot();
    }

    public static void apiSubmit(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release ID not found");
        }
        if (release.getState() == State.DRAFT) {
            release.setState(State.REVIEW);
        } else {
            throw new IllegalStateException("Cannot submit non-draft release");
        }
    }

    public static void apiPublish(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release ID not found");
        }
        if (release.getState() == State.REVIEW) {
            release.setState(State.PUBLISHED);
        } else {
            throw new IllegalStateException("Cannot publish from " + release.getState());
        }
    }

    public static String apiGetState(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release ID not found");
        }
        return release.getState().toString();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release ID not found");
        }
        List<Integer> versionNumbers = new ArrayList<>();
        for (Version version : release.getVersions()) {
            versionNumbers.add(version.getNumber());
        }
        return versionNumbers;
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        List<String> matchingReleaseIds = new ArrayList<>();
        for (Map.Entry<String, Release> entry : store.releases.entrySet()) {
            Release release = entry.getValue();
            Set<String> releaseTags = release.getTags();
            if (matchAll ? tags.containsAll(releaseTags) : !Collections.disjoint(tags, releaseTags)) {
                matchingReleaseIds.add(entry.getKey());
            }
        }
        return matchingReleaseIds;
    }
}