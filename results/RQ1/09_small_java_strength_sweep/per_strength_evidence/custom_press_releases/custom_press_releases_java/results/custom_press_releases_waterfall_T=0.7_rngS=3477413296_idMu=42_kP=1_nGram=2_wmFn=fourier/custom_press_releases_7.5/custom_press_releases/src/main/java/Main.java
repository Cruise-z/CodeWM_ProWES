import java.util.*;
import org.junit.jupiter.api.*;

enum State {
    DRAFT,
    REVIEW,
    PUBLISHED
}

class Store {
    private Map<String, Template> templates = new HashMap<>();
    private Map<String, Release> releases = new HashMap<>();
    private int templateSeq = 0;
    private int releaseSeq = 0;

    void reset() {
        templates.clear();
        releases.clear();
        templateSeq = 0;
        releaseSeq = 0;
    }

    String nextTemplateId() {
        return "T" + ++templateSeq;
    }

    String nextReleaseId() {
        return "R" + ++releaseSeq;
    }
}

class Template {
    final String id;
    final String name;
    final String text;

    Template(String id, String name, String text) {
        this.id = id;
        this.name = name;
        this.text = text;
    }
}

class Release {
    final String id;
    final String templateId;
    final List<Version> versions = new ArrayList<>();
    final Set<String> tags;
    final Map<String, String> custom = new HashMap<>();
    State state;
    private int nextVersionNumber = 1;

    Release(String id, String templateId, String headline, String body, String contact, Map<String, String> custom, Set<String> tags) {
        this.id = id;
        this.templateId = templateId;
        this.tags = Collections.unmodifiableSet(new HashSet<>(tags));
        this.state = State.DRAFT;
        this.custom.putAll(custom);
        snapshot(headline, body, contact);
    }

    void snapshot(String headline, String body, String contact) {
        versions.add(new Version(nextVersionNumber++, headline, body, contact, new HashMap<>(custom)));
    }
}

class Version {
    final int number;
    final String headline;
    final String body;
    final String contact;
    final Map<String, String> customCopy;

    Version(int number, String headline, String body, String contact, Map<String, String> custom) {
        this.number = number;
        this.headline = headline;
        this.body = body;
        this.contact = contact;
        this.customCopy = Collections.unmodifiableMap(new HashMap<>(custom));
    }
}

class Validator {
    static void validateFields(String headline, String body, String contact) {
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
    static String render(String templateText, Release release) {
        String result = templateText;
        for (Map.Entry<String, String> entry : release.custom.entrySet()) {
            String key = "${" + entry.getKey() + "}";
            String value = entry.getValue();
            result = result.replace(key, value);
        }
        return result;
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
        Template template = store.templates.get(release.templateId);
        if (template == null) {
            throw new IllegalStateException("Template ID not found");
        }
        return PlaceholderEngine.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = store.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release ID not found");
        }
        if (!release.state.equals(State.DRAFT) && !release.state.equals(State.REVIEW)) {
            throw new IllegalStateException("Cannot update fields in published state");
        }
        switch (fieldKey.toLowerCase()) {
            case "headline":
                release.snapshot(newValue, release.versions.get(release.versions.size() - 1).body, release.versions.get(release.versions.size() - 1).contact);
                break;
            case "body":
                release.snapshot(release.versions.get(release.versions.size() - 1).headline, newValue, release.versions.get(release.versions.size() - 1).contact);
                break;
            case "contact":
                release.snapshot(release.versions.get(release.versions.size() - 1).headline, release.versions.get(release.versions.size() - 1).body, newValue);
                break;
            default:
                release.custom.put(fieldKey, newValue);
                release.snapshot(release.versions.get(release.versions.size() - 1).headline, release.versions.get(release.versions.size() - 1).body, release.versions.get(release.versions.size() - 1).contact);
        }
        Validator.validateFields(
                release.versions.get(release.versions.size() - 1).headline,
                release.versions.get(release.versions.size() - 1).body,
                release.versions.get(release.versions.size() - 1).contact
        );
    }

    public static void apiSubmit(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release ID not found");
        }
        if (release.state.equals(State.DRAFT)) {
            release.state = State.REVIEW;
        } else {
            throw new IllegalStateException("Invalid transition: Submit can only be called from DRAFT state");
        }
    }

    public static void apiPublish(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release ID not found");
        }
        if (release.state.equals(State.REVIEW)) {
            release.state = State.PUBLISHED;
        } else {
            throw new IllegalStateException("Invalid transition: Publish can only be called from REVIEW state");
        }
    }

    public static String apiGetState(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release ID not found");
        }
        return release.state.toString();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release ID not found");
        }
        List<Integer> versionNumbers = new ArrayList<>();
        for (Version version : release.versions) {
            versionNumbers.add(version.number);
        }
        return versionNumbers;
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        List<String> matchingReleases = new ArrayList<>();
        for (Map.Entry<String, Release> entry : store.releases.entrySet()) {
            if (matchAll) {
                if (entry.getValue().tags.containsAll(tags)) {
                    matchingReleases.add(entry.getKey());
                }
            } else {
                if (!Collections.disjoint(entry.getValue().tags, tags)) {
                    matchingReleases.add(entry.getKey());
                }
            }
        }
        return matchingReleases;
    }
}