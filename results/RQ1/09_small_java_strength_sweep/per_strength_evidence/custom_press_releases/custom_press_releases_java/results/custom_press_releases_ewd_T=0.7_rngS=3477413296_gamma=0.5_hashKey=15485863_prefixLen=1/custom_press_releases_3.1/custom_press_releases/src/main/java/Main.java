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
        versions.add(new Version(nextVersionNumber++, headline, body, contact, customCopy));
    }

    public Template getTemplate(Store store) {
        return store.getTemplate(templateId);
    }

    public Collection<Version> getVersions() {
        return versions;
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
        Assertions.assertTrue(!headline.isEmpty(), "Headline cannot be empty");
        Assertions.assertTrue(!body.isEmpty(), "Body cannot be empty");
        Assertions.assertTrue(!contact.isEmpty(), "Contact cannot be empty");
    }
}

class PlaceholderEngine {
    public static String render(String templateText, Release release) {
        StringBuilder result = new StringBuilder();
        int length = templateText.length();
        int index = 0;
        while (index < length) {
            int startPlaceholderIndex = templateText.indexOf("{{", index);
            int endPlaceholderIndex = templateText.indexOf("}}", startPlaceholderIndex + 2);
            if (startPlaceholderIndex != -1 && endPlaceholderIndex != -1) {
                result.append(templateText, index, startPlaceholderIndex);
                String placeholder = templateText.substring(startPlaceholderIndex + 2, endPlaceholderIndex);
                String value = getFieldFromRelease(placeholder, release);
                if (value != null) {
                    result.append(value);
                } else {
                    result.append("{{").append(placeholder).append("}}");
                }
                index = endPlaceholderIndex + 2;
            } else {
                result.append(templateText.substring(index));
                break;
            }
        }
        return result.toString();
    }

    private static String getFieldFromRelease(String field, Release release) {
        switch (field) {
            case "headline":
                return release.getHeadline();
            case "body":
                return release.getBody();
            case "contact":
                return release.getContact();
            default:
                return release.getCustom().getOrDefault(field, null);
        }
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
        Template template = release.getTemplate(store);
        return PlaceholderEngine.render(template.getText(), release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = store.getRelease(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release not found");
        }
        if (release.getState() != State.DRAFT && release.getState() != State.REVIEW) {
            throw new IllegalStateException("Cannot update release in " + release.getState() + " state");
        }
        release.updateField(fieldKey, newValue);
    }

    public static void apiSubmit(String releaseId) {
        changeState(releaseId, State.DRAFT, State.REVIEW);
    }

    public static void apiPublish(String releaseId) {
        changeState(releaseId, State.REVIEW, State.PUBLISHED);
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
        return release.getVersionNumbers();
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        List<String> matchingReleaseIds = new ArrayList<>();
        for (Release release : store.getReleases()) {
            if (matchAll && release.getTags().containsAll(tags)) {
                matchingReleaseIds.add(release.getId());
            } else if (!matchAll && !Collections.disjoint(release.getTags(), tags)) {
                matchingReleaseIds.add(release.getId());
            }
        }
        return matchingReleaseIds;
    }

    private static void changeState(String releaseId, State expectedState, State newState) {
        Release release = store.getRelease(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release not found");
        }
        if (release.getState() != expectedState) {
            throw new IllegalStateException("Cannot move from " + release.getState() + " to " + newState);
        }
        release.setState(newState);
    }
}