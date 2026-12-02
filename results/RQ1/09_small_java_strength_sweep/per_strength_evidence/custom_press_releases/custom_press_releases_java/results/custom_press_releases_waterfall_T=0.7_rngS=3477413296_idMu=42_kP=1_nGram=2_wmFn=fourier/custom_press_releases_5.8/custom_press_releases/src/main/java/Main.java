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
    final String headline;
    final String body;
    final String contact;
    final Map<String, String> custom;
    final Set<String> tags;
    State state;
    final List<Version> versions;
    int nextVersionNumber;

    Release(String id, String templateId, String headline, String body, String contact, Map<String, String> custom, Set<String> tags) {
        this.id = id;
        this.templateId = templateId;
        this.headline = headline;
        this.body = body;
        this.contact = contact;
        this.custom = custom != null ? new HashMap<>(custom) : new HashMap<>();
        this.tags = tags != null ? new HashSet<>(tags) : new HashSet<>();
        this.state = State.DRAFT;
        this.versions = new ArrayList<>();
        this.nextVersionNumber = 1;
        snapshot();
    }

    void snapshot() {
        versions.add(new Version(nextVersionNumber++, headline, body, contact, new HashMap<>(custom)));
    }
}

class Version {
    final int number;
    final String headline;
    final String body;
    final String contact;
    final Map<String, String> customCopy;

    Version(int number, String headline, String body, String contact, Map<String, String> customCopy) {
        this.number = number;
        this.headline = headline;
        this.body = body;
        this.contact = contact;
        this.customCopy = new HashMap<>(customCopy);
    }
}

class Validator {
    static void validateFields(String headline, String body, String contact) {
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
    static String render(String templateText, Release release) {
        StringBuilder rendered = new StringBuilder(templateText);
        for (Map.Entry<String, String> entry : release.custom.entrySet()) {
            String placeholder = "${" + entry.getKey() + "}";
            String value = entry.getValue();
            int index = 0;
            while ((index = rendered.indexOf(placeholder, index)) != -1) {
                rendered.replace(index, index + placeholder.length(), value);
                index += value.length();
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
        Template template = store.templates.get(templateId);
        if (template == null) {
            throw new IllegalArgumentException("Template ID not found.");
        }
        Release release = new Release(releaseId, templateId, headline, body, contact, custom, tags);
        store.releases.put(releaseId, release);
        return releaseId;
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release ID not found.");
        }
        Template template = store.templates.get(release.templateId);
        if (template == null) {
            throw new IllegalStateException("Template for release not found.");
        }
        return PlaceholderEngine.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = store.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release ID not found.");
        }
        if (release.state == State.PUBLISHED) {
            throw new IllegalStateException("Cannot update fields of a published release.");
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
        if ("headline".equals(fieldKey) || "body".equals(fieldKey) || "contact".equals(fieldKey)) {
            Validator.validateFields(release.headline, release.body, release.contact);
        }
        release.snapshot();
    }

    public static void apiSubmit(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release ID not found.");
        }
        if (release.state == State.DRAFT) {
            release.state = State.REVIEW;
        } else {
            throw new IllegalStateException("Can only submit a DRAFT release.");
        }
    }

    public static void apiPublish(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release ID not found.");
        }
        if (release.state == State.REVIEW) {
            release.state = State.PUBLISHED;
        } else {
            throw new IllegalStateException("Can only publish a REVIEW release.");
        }
    }

    public static String apiGetState(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release ID not found.");
        }
        return release.state.name();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release ID not found.");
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