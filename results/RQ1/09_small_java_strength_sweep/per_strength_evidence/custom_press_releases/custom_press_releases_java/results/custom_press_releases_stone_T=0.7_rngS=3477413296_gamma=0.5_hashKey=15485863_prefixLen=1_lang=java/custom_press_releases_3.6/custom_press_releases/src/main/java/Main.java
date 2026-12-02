import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

enum State {
    DRAFT, REVIEW, PUBLISHED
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
        this.nextVersionNumber = 1;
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

    public int getNextVersionNumber() {
        return nextVersionNumber;
    }

    public void updateField(String fieldKey, String newValue) {
        switch (fieldKey) {
            case "headline":
                headline = newValue;
                break;
            case "body":
                body = newValue;
                break;
            case "contact":
                contact = newValue;
                break;
            default:
                throw new IllegalArgumentException("Unknown field key: " + fieldKey);
        }
        snapshot();
    }

    public void transitionState(State newState) {
        switch (newState) {
            case DRAFT:
                if (state != State.REVIEW) {
                    throw new IllegalStateException("Cannot move back to DRAFT from " + state);
                }
                state = State.DRAFT;
                break;
            case REVIEW:
                if (state != State.DRAFT) {
                    throw new IllegalStateException("Cannot move to REVIEW from " + state);
                }
                state = State.REVIEW;
                break;
            case PUBLISHED:
                if (state != State.REVIEW) {
                    throw new IllegalStateException("Cannot move to PUBLISHED from " + state);
                }
                state = State.PUBLISHED;
                break;
            default:
                throw new IllegalArgumentException("Unknown state: " + newState);
        }
    }

    private void snapshot() {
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

class Store {
    private final Map<String, Template> templates;
    private final Map<String, Release> releases;
    private int templateSeq;
    private int releaseSeq;

    public Store() {
        this.templates = new HashMap<>();
        this.releases = new HashMap<>();
        this.templateSeq = 0;
        this.releaseSeq = 0;
    }

    public void reset() {
        templates.clear();
        releases.clear();
        templateSeq = 0;
        releaseSeq = 0;
    }

    public String nextTemplateId() {
        return Integer.toString(templateSeq++);
    }

    public String nextReleaseId() {
        return Integer.toString(releaseSeq++);
    }

    public Template addTemplate(String name, String text) {
        String id = nextTemplateId();
        Template template = new Template(id, name, text);
        templates.put(id, template);
        return template;
    }

    public Release addRelease(String templateId, String headline, String body, String contact, Map<String, String> custom, Set<String> tags) {
        String id = nextReleaseId();
        Release release = new Release(id, templateId, headline, body, contact, custom, tags);
        releases.put(id, release);
        return release;
    }

    public Template getTemplate(String templateId) {
        return templates.get(templateId);
    }

    public Release getRelease(String releaseId) {
        return releases.get(releaseId);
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
        StringBuilder sb = new StringBuilder();
        int start = 0;
        while (start < templateText.length()) {
            int openIndex = templateText.indexOf("${", start);
            if (openIndex == -1) {
                sb.append(templateText.substring(start));
                break;
            }
            int closeIndex = templateText.indexOf("}", openIndex);
            if (closeIndex == -1) {
                throw new IllegalArgumentException("Unterminated placeholder at position " + openIndex);
            }
            sb.append(templateText.substring(start, openIndex));

            String field = templateText.substring(openIndex + 2, closeIndex);
            String value = getFieldFromRelease(field, release);
            sb.append(value);
            start = closeIndex + 1;
        }
        return sb.toString();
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
                return "${" + field + "}"; // Unknown placeholders are left unchanged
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
        return store.addTemplate(name, templateText).getId();
    }

    public static String apiCreateRelease(String headline, String body, String contact, Map<String, String> custom, String templateId, Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        return store.addRelease(templateId, headline, body, contact, custom, tags).getId();
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = store.getRelease(releaseId);
        Template template = store.getTemplate(release.getTemplateId());
        return PlaceholderEngine.render(template.getText(), release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = store.getRelease(releaseId);
        if (release.getState() != State.DRAFT && release.getState() != State.REVIEW) {
            throw new IllegalStateException("Cannot update release in " + release.getState());
        }
        release.updateField(fieldKey, newValue);
    }

    public static void apiSubmit(String releaseId) {
        Release release = store.getRelease(releaseId);
        release.transitionState(State.REVIEW);
    }

    public static void apiPublish(String releaseId) {
        Release release = store.getRelease(releaseId);
        release.transitionState(State.PUBLISHED);
    }

    public static String apiGetState(String releaseId) {
        return store.getRelease(releaseId).getState().toString();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        return store.getRelease(releaseId).getVersions().stream()
                .map(Version::getNumber)
                .sorted()
                .toList();
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return store.getReleases().values().stream()
                .filter(r -> matchTags(r.getTags(), tags, matchAll))
                .map(Release::getId)
                .sorted()
                .toList();
    }

    private static boolean matchTags(Set<String> releaseTags, Set<String> tags, boolean matchAll) {
        if (matchAll) {
            return releaseTags.containsAll(tags);
        } else {
            return !releaseTags.stream().noneMatch(tags::contains);
        }
    }
}