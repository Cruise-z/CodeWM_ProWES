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
        this.tags = tags;
        this.state = State.DRAFT;
        this.versions = new ArrayList<>();
        this.nextVersionNumber = 1;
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

    public void snapshot() {
        this.versions.add(new Version(nextVersionNumber++, this));
    }

    public List<Integer> getVersionNumbers() {
        return versions.stream()
                       .map(Version::getNumber)
                       .collect(Collectors.toList());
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

    public Map<String, String> getCustomCopy() {
        return new HashMap<>(this.custom);
    }

    public Set<String> getTags() {
        return Set.copyOf(tags);
    }

    public List<Version> getVersions() {
        return new ArrayList<>(this.versions);
    }
}

class Version {
    private final int number;
    private final String headline;
    private final String body;
    private final String contact;
    private final Map<String, String> customCopy;

    public Version(int number, Release release) {
        this.number = number;
        this.headline = release.getHeadline();
        this.body = release.getBody();
        this.contact = release.getContact();
        this.customCopy = new HashMap<>(release.getCustomCopy());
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

class Store {
    private final Map<String, Template> templates;
    private final Map<String, Release> releases;
    private final AtomicInteger templateSeq;
    private final AtomicInteger releaseSeq;

    public Store() {
        this.templates = new HashMap<>();
        this.releases = new HashMap<>();
        this.templateSeq = new AtomicInteger(1);
        this.releaseSeq = new AtomicInteger(1);
    }

    public void reset() {
        templates.clear();
        releases.clear();
        templateSeq.set(1);
        releaseSeq.set(1);
    }

    public String nextTemplateId() {
        return Integer.toString(templateSeq.getAndIncrement());
    }

    public String nextReleaseId() {
        return Integer.toString(releaseSeq.getAndIncrement());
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

    public List<String> searchByAudience(Set<String> tags, boolean matchAll) {
        return releases.values()
                       .stream()
                       .filter(r -> matchTags(r.getTags(), tags, matchAll))
                       .map(Release::getId)
                       .sorted()
                       .collect(Collectors.toList());
    }

    private boolean matchTags(Set<String> tags, Set<String> criteria, boolean matchAll) {
        if (matchAll) {
            return criteria.stream().allMatch(tags::contains);
        } else {
            return criteria.stream().anyMatch(tags::contains);
        }
    }
}

class Validator {
    public static void validateFields(String headline, String body, String contact) {
        if (StringUtils.isBlank(headline) || StringUtils.isBlank(body) || StringUtils.isBlank(contact)) {
            throw new IllegalArgumentException("headline, body, and contact cannot be blank");
        }
        // Additional validation rules can be added here
    }
}

class PlaceholderEngine {
    public static String render(String templateText, Release release) {
        String result = templateText.replace("${headline}", release.getHeadline())
                                    .replace("${body}", release.getBody())
                                    .replace("${contact}", release.getContact());

        for (Map.Entry<String, String> entry : release.getCustomCopy().entrySet()) {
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
            throw new IllegalStateException("Cannot update release in " + release.getState());
        }
        release.updateField(fieldKey, newValue);
    }

    public static void apiSubmit(String releaseId) {
        changeState(releaseId, State.DRAFT, State.REVIEW);
    }

    public static void apiPublish(String releaseId) {
        changeState(releaseId, State.REVIEW, State.PUBLISHED);
    }

    private static void changeState(String releaseId, State fromState, State toState) {
        Release release = store.getRelease(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release not found");
        }
        if (release.getState() != fromState) {
            throw new IllegalStateException("Cannot move from " + release.getState() + " to " + toState);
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
        return store.searchByAudience(tags, matchAll);
    }
}