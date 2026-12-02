import java.util.*;
import java.util.stream.Collectors;

class Template {
    String id;
    String name;
    String text;

    Template(String id, String name, String text) {
        this.id = id;
        this.name = name;
        this.text = text;
    }
}

class Version {
    int number;
    String headline;
    String body;
    String contact;
    Map<String, String> customCopy;

    Version(int number, String headline, String body, String contact, Map<String, String> custom) {
        this.number = number;
        this.headline = headline;
        this.body = body;
        this.contact = contact;
        this.customCopy = new HashMap<>(custom);
    }
}

class Release {
    String id;
    String templateId;
    String headline;
    String body;
    String contact;
    Map<String, String> custom;
    Set<String> tags;
    State state;
    List<Version> versions;
    int nextVersionNumber;

    Release(String id, String templateId, String headline, String body, String contact, Map<String, String> custom, Set<String> tags) {
        this.id = id;
        this.templateId = templateId;
        this.headline = headline;
        this.body = body;
        this.contact = contact;
        this.custom = new HashMap<>(custom == null ? Collections.emptyMap() : custom);
        this.tags = new HashSet<>(tags == null ? Collections.emptySet() : tags);
        this.state = State.DRAFT;
        this.versions = new ArrayList<>();
        this.nextVersionNumber = 1;
    }

    void snapshot() {
        versions.add(new Version(nextVersionNumber++, headline, body, contact, custom));
    }
}

enum State {
    DRAFT, REVIEW, PUBLISHED
}

class Store {
    Map<String, Template> templates;
    Map<String, Release> releases;
    int templateSeq;
    int releaseSeq;

    Store() {
        templates = new HashMap<>();
        releases = new HashMap<>();
        templateSeq = 0;
        releaseSeq = 0;
    }

    void reset() {
        templates.clear();
        releases.clear();
        templateSeq = 0;
        releaseSeq = 0;
    }

    String nextTemplateId() {
        return String.valueOf(templateSeq++);
    }

    String nextReleaseId() {
        return String.valueOf(releaseSeq++);
    }
}

class Validator {
    static void validateFields(String headline, String body, String contact) {
        if (headline == null || body == null || contact == null) {
            throw new IllegalArgumentException("Headline, body, and contact are required.");
        }
    }
}

class PlaceholderEngine {
    static String render(String templateText, Release release) {
        String renderedText = templateText;
        renderedText = replacePlaceholder(renderedText, "headline", release.headline);
        renderedText = replacePlaceholder(renderedText, "body", release.body);
        renderedText = replacePlaceholder(renderedText, "contact", release.contact);
        for (Map.Entry<String, String> entry : release.custom.entrySet()) {
            renderedText = replacePlaceholder(renderedText, entry.getKey(), entry.getValue());
        }
        return renderedText;
    }

    private static String replacePlaceholder(String text, String key, String value) {
        return text.replace("${" + key + "}", value);
    }
}

public class Main {
    private static final Store STORE = new Store();

    public static void main(String[] args) {
        STORE.reset();
    }

    public static void resetInMemoryStore() {
        STORE.reset();
    }

    public static String apiCreateTemplate(String name, String templateText) {
        String templateId = STORE.nextTemplateId();
        Template template = new Template(templateId, name, templateText);
        STORE.templates.put(templateId, template);
        return templateId;
    }

    public static String apiCreateRelease(
            String headline, String body, String contact, Map<String, String> custom, String templateId, Set<String> tags) {
        if (!STORE.templates.containsKey(templateId)) {
            throw new IllegalArgumentException("Invalid template ID.");
        }
        Validator.validateFields(headline, body, contact);
        String releaseId = STORE.nextReleaseId();
        Release release = new Release(releaseId, templateId, headline, body, contact, custom, tags);
        release.snapshot();
        STORE.releases.put(releaseId, release);
        return releaseId;
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = STORE.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Invalid release ID.");
        }
        Template template = STORE.templates.get(release.templateId);
        return PlaceholderEngine.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = STORE.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Invalid release ID.");
        }
        if (release.state != State.DRAFT && release.state != State.REVIEW) {
            throw new IllegalArgumentException("Cannot update a published release.");
        }
        switch (fieldKey) {
            case "headline":
                release.headline = newValue;
                break;
            case "body":
                release.body = newValue;
                break;
            case "contact":
                release.contact = newValue;
                break;
            default:
                release.custom.put(fieldKey, newValue);
                break;
        }
        release.snapshot();
    }

    public static void apiSubmit(String releaseId) {
        transitionState(releaseId, State.DRAFT, State.REVIEW);
    }

    public static void apiPublish(String releaseId) {
        transitionState(releaseId, State.REVIEW, State.PUBLISHED);
    }

    private static void transitionState(String releaseId, State expectedState, State newState) {
        Release release = STORE.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Invalid release ID.");
        }
        if (release.state != expectedState) {
            throw new IllegalArgumentException("Invalid transition from " + release.state + " to " + newState + ".");
        }
        release.state = newState;
    }

    public static String apiGetState(String releaseId) {
        Release release = STORE.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Invalid release ID.");
        }
        return release.state.name();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        Release release = STORE.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Invalid release ID.");
        }
        return release.versions.stream().map(v -> v.number).collect(Collectors.toList());
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        if (matchAll) {
            return STORE.releases.entrySet()
                    .stream()
                    .filter(e -> e.getValue().tags.containsAll(tags))
                    .map(Map.Entry::getKey)
                    .collect(Collectors.toList());
        } else {
            return STORE.releases.entrySet()
                    .stream()
                    .filter(e -> !Collections.disjoint(e.getValue().tags, tags))
                    .map(Map.Entry::getKey)
                    .collect(Collectors.toList());
        }
    }
}