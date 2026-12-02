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
    private State state;
    private int nextVersionNumber = 1;
    private final List<Version> versions = new ArrayList<>();
    private String headline;
    private String body;
    private String contact;
    private final Map<String, String> custom = new HashMap<>();
    private final Set<String> tags;

    public Release(String id, String templateId, String headline, String body, String contact, Map<String, String> custom, Set<String> tags) {
        this.id = id;
        this.templateId = templateId;
        this.headline = headline;
        this.body = body;
        this.contact = contact;
        this.tags = tags;
        this.state = State.DRAFT;
        snapshot();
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

    public void setState(State state) {
        this.state = state;
    }

    public State getState() {
        return state;
    }

    public String getId() {
        return id;
    }

    public Template getTemplate(Store store) {
        return store.getTemplate(templateId);
    }

    public List<Version> getVersions() {
        return versions;
    }

    public void submitForReview() {
        if (state == State.DRAFT) {
            state = State.REVIEW;
        } else {
            throw new IllegalStateException("Cannot submit from " + state);
        }
    }

    public void publish() {
        if (state == State.REVIEW) {
            state = State.PUBLISHED;
        } else {
            throw new IllegalStateException("Cannot publish from " + state);
        }
    }

    public void snapshot() {
        Version version = new Version(nextVersionNumber++, headline, body, contact, new HashMap<>(custom));
        versions.add(version);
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
}

class Version {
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
        this.customCopy = custom;
    }

    public int getNumber() {
        return number;
    }

    public Map<String, String> getFields() {
        return Collections.unmodifiableMap(customCopy);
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

class Validator {
    public static void validateFields(String headline, String body, String contact) {
        if (headline == null || headline.trim().isEmpty()) {
            throw new IllegalArgumentException("Headline cannot be null or empty");
        }
        if (body == null || body.trim().isEmpty()) {
            throw new IllegalArgumentException("Body cannot be null or empty");
        }
        if (contact == null || contact.trim().isEmpty()) {
            throw new IllegalArgumentException("Contact cannot be null or empty");
        }
    }
}

class PlaceholderEngine {
    public static String render(String templateText, Release release) {
        Map<String, String> fields = release.getFields();
        StringBuilder rendered = new StringBuilder();
        int startIdx = 0, endIdx = -1;
        while ((startIdx = templateText.indexOf('{', endIdx + 1)) >= 0 && 
               (endIdx = templateText.indexOf('}', startIdx + 1)) >= 0) {
            rendered.append(templateText.substring(endIdx + 1, endIdx + 1));
            String key = templateText.substring(startIdx + 1, endIdx);
            rendered.append(fields.getOrDefault(key, "{" + key + "}")); // Unknown placeholders are left unchanged.
        }
        rendered.append(templateText.substring(endIdx + 1));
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
        if (release != null) {
            Template template = release.getTemplate(store);
            if (template != null) {
                return PlaceholderEngine.render(template.getText(), release);
            } else {
                throw new IllegalArgumentException("Release does not have a valid template");
            }
        } else {
            throw new IllegalArgumentException("Release not found");
        }
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = store.getRelease(releaseId);
        if (release != null) {
            switch (release.getState()) {
                case DRAFT:
                case REVIEW:
                    release.updateField(fieldKey, newValue);
                    break;
                case PUBLISHED:
                default:
                    throw new IllegalStateException("Cannot update release in " + release.getState());
            }
        } else {
            throw new IllegalArgumentException("Release not found");
        }
    }

    public static void apiSubmit(String releaseId) {
        Release release = store.getRelease(releaseId);
        if (release != null) {
            release.submitForReview();
        } else {
            throw new IllegalArgumentException("Release not found");
        }
    }

    public static void apiPublish(String releaseId) {
        Release release = store.getRelease(releaseId);
        if (release != null) {
            release.publish();
        } else {
            throw new IllegalArgumentException("Release not found");
        }
    }

    public static String apiGetState(String releaseId) {
        Release release = store.getRelease(releaseId);
        if (release != null) {
            return release.getState().toString();
        } else {
            throw new IllegalArgumentException("Release not found");
        }
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        Release release = store.getRelease(releaseId);
        if (release != null) {
            List<Integer> versionNumbers = new ArrayList<>();
            for (Version version : release.getVersions()) {
                versionNumbers.add(version.getNumber());
            }
            return versionNumbers;
        } else {
            throw new IllegalArgumentException("Release not found");
        }
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        List<String> matchingReleaseIds = new ArrayList<>();
        for (Release release : store.getReleases()) {
            if (matchAll && release.getTags().containsAll(tags)) {
                matchingReleaseIds.add(release.getId());
            } else if (!matchAll && release.getTags().stream().anyMatch(tags::contains)) {
                matchingReleaseIds.add(release.getId());
            }
        }
        return matchingReleaseIds;
    }
}