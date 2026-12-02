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

    public Release(String id, String templateId, String headline, String body, String contact, Map<String, String> custom, Set<String> tags) {
        this.id = id;
        this.templateId = templateId;
        this.state = State.DRAFT;
        snapshot(headline, body, contact, custom, tags);
    }

    public void snapshot(String headline, String body, String contact, Map<String, String> custom, Set<String> tags) {
        Version version = new Version(nextVersionNumber++, headline, body, contact, custom);
        versions.add(version);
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

    public Version getCurrentVersion() {
        return versions.get(versions.size() - 1);
    }

    public void setState(State state) {
        this.state = state;
    }

    public void updateField(String fieldKey, String newValue) {
        Version currentVersion = getCurrentVersion();
        Map<String, String> customCopy = new HashMap<>(currentVersion.getCustomCopy());
        customCopy.put(fieldKey, newValue);
        snapshot(currentVersion.getHeadline(), currentVersion.getBody(), currentVersion.getContact(), customCopy, getCurrentVersion().getTags());
    }

    public Set<String> getTags() {
        return getCurrentVersion().getTags();
    }
}

class Version {
    private final int number;
    private final String headline;
    private final String body;
    private final String contact;
    private final Map<String, String> customCopy;
    private final Set<String> tags;

    public Version(int number, String headline, String body, String contact, Map<String, String> custom) {
        this.number = number;
        this.headline = headline;
        this.body = body;
        this.contact = contact;
        this.customCopy = new HashMap<>(custom);
        this.tags = new HashSet<>();
    }

    public Version(int number, String headline, String body, String contact, Map<String, String> custom, Set<String> tags) {
        this.number = number;
        this.headline = headline;
        this.body = body;
        this.contact = contact;
        this.customCopy = new HashMap<>(custom);
        this.tags = new HashSet<>(tags);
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

    public Set<String> getTags() {
        return tags;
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
        Version currentVersion = release.getCurrentVersion();
        String renderedText = templateText;
        renderedText = replacePlaceholder(renderedText, "headline", currentVersion.getHeadline());
        renderedText = replacePlaceholder(renderedText, "body", currentVersion.getBody());
        renderedText = replacePlaceholder(renderedText, "contact", currentVersion.getContact());

        for (Map.Entry<String, String> entry : currentVersion.getCustomCopy().entrySet()) {
            renderedText = replacePlaceholder(renderedText, entry.getKey(), entry.getValue());
        }

        return renderedText;
    }

    private static String replacePlaceholder(String text, String placeholderKey, String replacementValue) {
        return text.replaceAll("\\{" + placeholderKey + "\\}", replacementValue);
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
        String releaseId = store.nextReleaseId();
        Release release = new Release(releaseId, templateId, headline, body, contact, customFields, tags);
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
        if (release.getState() != State.DRAFT && release.getState() != State.REVIEW) {
            throw new IllegalStateException("Cannot update fields in " + release.getState() + " state");
        }
        release.updateField(fieldKey, newValue);
    }

    public static void apiSubmit(String releaseId) {
        transitionState(releaseId, State.DRAFT, State.REVIEW);
    }

    public static void apiPublish(String releaseId) {
        transitionState(releaseId, State.REVIEW, State.PUBLISHED);
    }

    private static void transitionState(String releaseId, State fromState, State toState) {
        Release release = store.getRelease(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release not found");
        }
        if (release.getState() != fromState) {
            throw new IllegalStateException("Invalid transition from " + release.getState() + " to " + toState);
        }
        release.setState(toState);
    }

    public static String apiGetState(String releaseId) {
        Release release = store.getRelease(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release not found");
        }
        return release.getState().toString();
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
        for (Release release : store.getAllReleases()) {
            Set<String> releaseTags = release.getTags();
            if ((matchAll && releaseTags.containsAll(tags)) || (!matchAll && !Collections.disjoint(releaseTags, tags))) {
                matchingReleaseIds.add(release.getId());
            }
        }
        return matchingReleaseIds;
    }
}