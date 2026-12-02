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

    public void addTemplate(Template template) {
        templates.put(template.getId(), template);
    }

    public Template getTemplate(String templateId) {
        return templates.get(templateId);
    }

    public void addRelease(Release release) {
        releases.put(release.getId(), release);
    }

    public Release getRelease(String releaseId) {
        return releases.get(releaseId);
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
    private String headline;
    private String body;
    private String contact;
    private final Map<String, String> custom;
    private final Set<String> tags;
    private State state;
    private final List<Version> versions;
    private int nextVersionNumber = 1;

    public Release(String id, String templateId, String headline, String body, String contact, Map<String, String> custom, Set<String> tags) {
        this.id = id;
        this.templateId = templateId;
        this.headline = headline;
        this.body = body;
        this.contact = contact;
        this.custom = custom != null ? new HashMap<>(custom) : new HashMap<>();
        this.tags = tags != null ? new HashSet<>(tags) : new HashSet<>();
        this.state = State.DRAFT;
        this.versions = new ArrayList<>();
        snapshot();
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

    public String getBody() {
        return body;
    }

    public String getContact() {
        return contact;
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

    public List<Version> getVersions() {
        return new ArrayList<>(versions);
    }

    public void setState(State state) {
        this.state = state;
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

    public void snapshot() {
        versions.add(new Version(nextVersionNumber++, headline, body, contact, new HashMap<>(custom)));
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
        StringBuilder result = new StringBuilder();
        int i = 0;
        while (i < templateText.length()) {
            int start = templateText.indexOf("${", i);
            int end = templateText.indexOf("}", start);
            if (start == -1 || end == -1) {
                result.append(templateText.substring(i));
                break;
            }
            result.append(templateText.substring(i, start));
            String placeholder = templateText.substring(start + 2, end);
            switch (placeholder) {
                case "headline":
                    result.append(release.getHeadline());
                    break;
                case "body":
                    result.append(release.getBody());
                    break;
                case "contact":
                    result.append(release.getContact());
                    break;
                default:
                    String customValue = release.getCustom().get(placeholder);
                    result.append(customValue != null ? customValue : "${" + placeholder + "}");
                    break;
            }
            i = end + 1;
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

    public static String apiCreateRelease(String headline, String body, String contact, Map<String, String> custom, String templateId, Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        String releaseId = store.nextReleaseId();
        Release release = new Release(releaseId, templateId, headline, body, contact, custom, tags);
        store.addRelease(release);
        return releaseId;
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = store.getRelease(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release not found");
        }
        Template template = store.getTemplate(release.getTemplateId());
        if (template == null) {
            throw new IllegalArgumentException("Template not found");
        }
        return PlaceholderEngine.render(template.getText(), release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = store.getRelease(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release not found");
        }
        if (release.getState() == State.PUBLISHED) {
            throw new IllegalStateException("Cannot update fields in PUBLISHED state");
        }
        release.updateField(fieldKey, newValue);
    }

    public static void apiSubmit(String releaseId) {
        changeState(releaseId, State.REVIEW);
    }

    public static void apiPublish(String releaseId) {
        changeState(releaseId, State.PUBLISHED);
    }

    private static void changeState(String releaseId, State newState) {
        Release release = store.getRelease(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release not found");
        }
        State currentState = release.getState();
        if (newState == State.REVIEW && currentState != State.DRAFT) {
            throw new IllegalStateException("Can only submit from DRAFT state");
        } else if (newState == State.PUBLISHED && currentState != State.REVIEW) {
            throw new IllegalStateException("Can only publish from REVIEW state");
        }
        release.setState(newState);
    }

    public static String apiGetState(String releaseId) {
        Release release = store.getRelease(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release not found");
        }
        return release.getState().name();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        Release release = store.getRelease(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release not found");
        }
        List<Integer> versionNumbers = new ArrayList<>();
        for (Version version : release.getVersions()) {
            versionNumbers.add(version.getNumber());
        }
        return versionNumbers;
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        List<String> matchingReleaseIds = new ArrayList<>();
        for (Release release : store.getAllReleases()) {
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