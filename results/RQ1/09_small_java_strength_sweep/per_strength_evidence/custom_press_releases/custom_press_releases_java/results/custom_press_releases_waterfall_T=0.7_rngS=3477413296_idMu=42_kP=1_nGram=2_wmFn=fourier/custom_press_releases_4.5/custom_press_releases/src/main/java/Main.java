import java.util.*;
import org.junit.jupiter.api.*;

enum State {
    DRAFT, REVIEW, PUBLISHED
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
        this.customCopy = new HashMap<>(custom);
    }
}

class Release {
    final String id;
    final String templateId;
    final List<Version> versions;
    final Set<String> tags;
    State state;
    Map<String, String> custom;

    private int nextVersionNumber;

    Release(String id, String templateId, String headline, String body, String contact, Map<String, String> custom, Set<String> tags) {
        this.id = id;
        this.templateId = templateId;
        this.tags = new HashSet<>(tags);
        this.state = State.DRAFT;
        this.custom = new HashMap<>(custom);
        this.nextVersionNumber = 1;
        this.versions = new ArrayList<>();
        snapshot(headline, body, contact, custom);
    }

    void snapshot() {
        snapshot(this.versions.get(versions.size() - 1).headline, 
                 this.versions.get(versions.size() - 1).body, 
                 this.versions.get(versions.size() - 1).contact, 
                 this.custom);
    }

    void snapshot(String headline, String body, String contact, Map<String, String> custom) {
        versions.add(new Version(nextVersionNumber++, headline, body, contact, custom));
    }
}

class Store {
    private final Map<String, Template> templates = new HashMap<>();
    private final Map<String, Release> releases = new HashMap<>();
    private int templateSeq = 0;
    private int releaseSeq = 0;

    void reset() {
        templates.clear();
        releases.clear();
        templateSeq = 0;
        releaseSeq = 0;
    }

    String nextTemplateId() {
        return "template-" + ++templateSeq;
    }

    String nextReleaseId() {
        return "release-" + ++releaseSeq;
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
        StringBuilder rendered = new StringBuilder();
        String[] parts = templateText.split("\\{\\{|\\}\\}");
        for (String part : parts) {
            if (part.startsWith("$")) {
                String key = part.substring(1);
                String value = release.custom.getOrDefault(key, "${" + part + "}");
                rendered.append(value);
            } else {
                rendered.append(part);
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
            throw new NoSuchElementException("Release not found");
        }
        Template template = store.templates.get(release.templateId);
        if (template == null) {
            throw new NoSuchElementException("Template not found");
        }
        return PlaceholderEngine.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = store.releases.get(releaseId);
        if (release == null) {
            throw new NoSuchElementException("Release not found");
        }
        if (release.state != State.DRAFT && release.state != State.REVIEW) {
            throw new IllegalStateException("Cannot update fields in published state");
        }
        switch (fieldKey) {
            case "headline":
                release.custom.put(fieldKey, newValue);
                release.snapshot(newValue, release.body, release.contact, release.custom);
                break;
            case "body":
                release.custom.put(fieldKey, newValue);
                release.snapshot(release.headline, newValue, release.contact, release.custom);
                break;
            case "contact":
                release.custom.put(fieldKey, newValue);
                release.snapshot(release.headline, release.body, newValue, release.custom);
                break;
            default:
                release.custom.put(fieldKey, newValue);
                release.snapshot();
                break;
        }
    }

    public static void apiSubmit(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release == null) {
            throw new NoSuchElementException("Release not found");
        }
        if (release.state == State.DRAFT) {
            release.state = State.REVIEW;
        } else {
            throw new IllegalStateException("Invalid transition: Submit from non-Draft state");
        }
    }

    public static void apiPublish(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release == null) {
            throw new NoSuchElementException("Release not found");
        }
        if (release.state == State.REVIEW) {
            release.state = State.PUBLISHED;
        } else {
            throw new IllegalStateException("Invalid transition: Publish from non-Review state");
        }
    }

    public static String apiGetState(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release == null) {
            throw new NoSuchElementException("Release not found");
        }
        return release.state.name();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release == null) {
            throw new NoSuchElementException("Release not found");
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