import org.junit.platform.commons.util.StringUtils;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

enum State {
    DRAFT, REVIEW, PUBLISHED
}

class Store {
    private final Map<String, Template> templates = new HashMap<>();
    private final Map<String, Release> releases = new HashMap<>();
    private final AtomicInteger templateSeq = new AtomicInteger(1);
    private final AtomicInteger releaseSeq = new AtomicInteger(1);

    void reset() {
        templates.clear();
        releases.clear();
        templateSeq.set(1);
        releaseSeq.set(1);
    }

    String nextTemplateId() {
        return Integer.toString(templateSeq.getAndIncrement());
    }

    String nextReleaseId() {
        return Integer.toString(releaseSeq.getAndIncrement());
    }

    Template getTemplate(String templateId) {
        return templates.get(templateId);
    }

    Release getRelease(String releaseId) {
        return releases.get(releaseId);
    }

    void addTemplate(Template template) {
        templates.put(template.getId(), template);
    }

    void addRelease(Release release) {
        releases.put(release.getId(), release);
    }
}

class Template {
    private final String id;
    private final String name;
    private final String text;

    Template(String id, String name, String text) {
        this.id = id;
        this.name = name;
        this.text = text;
    }

    String getId() {
        return id;
    }

    String getName() {
        return name;
    }

    String getText() {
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

    Release(String id, String templateId, String headline, String body, String contact, Map<String, String> custom, Set<String> tags) {
        this.id = id;
        this.templateId = templateId;
        this.headline = headline;
        this.body = body;
        this.contact = contact;
        this.custom = custom;
        this.tags = tags;
        this.state = State.DRAFT;
        this.versions = new Versions();
        this.nextVersionNumber = 1;
        snapshot();
    }

    String getId() {
        return id;
    }

    String getState() {
        return state.toString();
    }

    int getNextVersionNumber() {
        return nextVersionNumber;
    }

    List<Integer> getVersionNumbers() {
        return versions.stream()
                       .map(Version::getNumber)
                       .collect(Collectors.toList());
    }

    void updateField(String fieldKey, String newValue) {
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

    void submit() {
        if (state == State.DRAFT) {
            state = State.REVIEW;
        } else {
            throw new IllegalStateException("Cannot submit from state: " + state);
        }
    }

    void publish() {
        if (state == State.REVIEW) {
            state = State.PUBLISHED;
        } else {
            throw new IllegalStateException("Cannot publish from state: " + state);
        }
    }

    private void snapshot() {
        Version version = new Version(nextVersionNumber++, headline, body, contact, new HashMap<>(custom));
        ((Versions) versions).add(version);
    }

    String render(PlaceholderEngine engine, Template template) {
        return engine.render(template.getText(), this);
    }
}

class Versions extends java.util.ArrayList<Version> {
}

class Version {
    private final int number;
    private final String headline;
    private final String body;
    private final String contact;
    private final Map<String, String> customCopy;

    Version(int number, String headline, String body, String contact, Map<String, String> customCopy) {
        this.number = number;
        this.headline = headline;
        this.body = body;
        this.contact = contact;
        this.customCopy = customCopy;
    }

    int getNumber() {
        return number;
    }

    String getHeadline() {
        return headline;
    }

    String getBody() {
        return body;
    }

    String getContact() {
        return contact;
    }

    Map<String, String> getCustomCopy() {
        return customCopy;
    }
}

class Validator {
    static void validateFields(String headline, String body, String contact) {
        if (StringUtils.isBlank(headline) || StringUtils.isBlank(body) || StringUtils.isBlank(contact)) {
            throw new IllegalArgumentException("Headline, body, and contact cannot be blank.");
        }
    }
}

class PlaceholderEngine {
    static String render(String templateText, Release release) {
        String result = templateText;
        result = result.replace("${headline}", release.headline);
        result = result.replace("${body}", release.body);
        result = result.replace("${contact}", release.contact);
        for (Map.Entry<String, String> entry : release.custom.entrySet()) {
            result = result.replace("${" + entry.getKey() + "}", entry.getValue());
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
        Template template = store.getTemplate(release.getTemplateId());
        return PlaceholderEngine.render(template.getText(), release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = store.getRelease(releaseId);
        if (release.getState().equals(State.PUBLISHED.toString())) {
            throw new IllegalStateException("Cannot update published release.");
        }
        release.updateField(fieldKey, newValue);
    }

    public static void apiSubmit(String releaseId) {
        Release release = store.getRelease(releaseId);
        release.submit();
    }

    public static void apiPublish(String releaseId) {
        Release release = store.getRelease(releaseId);
        release.publish();
    }

    public static String apiGetState(String releaseId) {
        Release release = store.getRelease(releaseId);
        return release.getState();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        Release release = store.getRelease(releaseId);
        return release.getVersionNumbers();
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return store.releases.values().stream()
                           .filter(r -> matchTags(r.getTags(), tags, matchAll))
                           .map(Release::getId)
                           .collect(Collectors.toList());
    }

    private static boolean matchTags(Set<String> tags, Set<String> criteria, boolean matchAll) {
        if (matchAll) {
            return criteria.stream().allMatch(tags::contains);
        } else {
            return criteria.stream().anyMatch(tags::contains);
        }
    }
}