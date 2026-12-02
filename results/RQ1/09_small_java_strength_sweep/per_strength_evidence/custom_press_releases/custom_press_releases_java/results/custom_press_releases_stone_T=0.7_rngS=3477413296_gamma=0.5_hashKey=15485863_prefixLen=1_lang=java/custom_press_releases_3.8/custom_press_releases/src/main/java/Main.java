import org.junit.platform.commons.util.StringUtils;

import java.util.*;
import java.util.Map.Entry;
import java.util.concurrent.atomic.AtomicInteger;

class Main {
    private static final Store store = new Store();

    public static void main(String[] args) {
        resetInMemoryStore();
    }

    public static void resetInMemoryStore() {
        store.reset();
    }

    public static String apiCreateTemplate(String name, String templateText) {
        Template template = new Template(store.nextTemplateId(), name, templateText);
        store.addTemplate(template);
        return template.getId();
    }

    public static String apiCreateRelease(
            String headline, String body, String contact,
            Map<String, String> custom,
            String templateId,
            Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        Release release = new Release(
                store.nextReleaseId(),
                templateId,
                headline,
                body,
                contact,
                custom,
                tags);
        store.addRelease(release);
        return release.getId();
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = store.getRelease(releaseId);
        Template template = store.getTemplate(release.getTemplateId());
        return PlaceholderEngine.render(template.getText(), release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = store.getRelease(releaseId);
        if (!release.canModify()) {
            throw new IllegalStateException("Cannot update field in PUBLISHED state.");
        }
        switch (fieldKey) {
            case "headline":
                Validator.validateFields(newValue, release.getBody(), release.getContact());
                release.setHeadline(newValue);
                break;
            case "body":
                Validator.validateFields(release.getHeadline(), newValue, release.getContact());
                release.setBody(newValue);
                break;
            case "contact":
                Validator.validateFields(release.getHeadline(), release.getBody(), newValue);
                release.setContact(newValue);
                break;
            default:
                release.getCustom().put(fieldKey, newValue);
                break;
        }
        release.snapshot();
    }

    public static void apiSubmit(String releaseId) {
        Release release = store.getRelease(releaseId);
        if (release.getState() == State.DRAFT) {
            release.setState(State.REVIEW);
        } else {
            throw new IllegalStateException("Cannot submit from state: " + release.getState());
        }
    }

    public static void apiPublish(String releaseId) {
        Release release = store.getRelease(releaseId);
        if (release.getState() == State.REVIEW) {
            release.setState(State.PUBLISHED);
        } else {
            throw new IllegalStateException("Cannot publish from state: " + release.getState());
        }
    }

    public static String apiGetState(String releaseId) {
        Release release = store.getRelease(releaseId);
        return release.getState().toString();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        Release release = store.getRelease(releaseId);
        List<Integer> versionNumbers = new ArrayList<>();
        for (Version version : release.getVersions()) {
            versionNumbers.add(version.getNumber());
        }
        return versionNumbers;
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        List<String> matchingReleaseIds = new ArrayList<>();
        for (Entry<String, Release> entry : store.getReleases().entrySet()) {
            Release release = entry.getValue();
            Set<String> releaseTags = release.getTags();
            if (matchAll) {
                if (releaseTags.containsAll(tags)) {
                    matchingReleaseIds.add(entry.getKey());
                }
            } else {
                if (!Collections.disjoint(releaseTags, tags)) {
                    matchingReleaseIds.add(entry.getKey());
                }
            }
        }
        return matchingReleaseIds;
    }

    static class Store {
        private final Map<String, Template> templates = new HashMap<>();
        private final Map<String, Release> releases = new HashMap<>();
        private final AtomicInteger templateSeq = new AtomicInteger(1);
        private final AtomicInteger releaseSeq = new AtomicInteger(1);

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
            Template template = templates.get(templateId);
            if (template == null) {
                throw new IllegalArgumentException("Unknown Template Id: " + templateId);
            }
            return template;
        }

        public void addRelease(Release release) {
            releases.put(release.getId(), release);
            release.snapshot();
        }

        public Release getRelease(String releaseId) {
            Release release = releases.get(releaseId);
            if (release == null) {
                throw new IllegalArgumentException("Unknown Release Id: " + releaseId);
            }
            return release;
        }

        public Map<String, Release> getReleases() {
            return releases;
        }
    }

    static class Template {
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

    static class Release {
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

        public void setHeadline(String headline) {
            this.headline = headline;
        }

        public String getBody() {
            return body;
        }

        public void setBody(String body) {
            this.body = body;
        }

        public String getContact() {
            return contact;
        }

        public void setContact(String contact) {
            this.contact = contact;
        }

        public Map<String, String> getCustom() {
            return custom;
        }

        public Set<String> getTags() {
            return tags;
        }

        public State getState() {
            return state;
        }

        public void setState(State state) {
            this.state = state;
        }

        public List<Version> getVersions() {
            return Collections.unmodifiableList(versions);
        }

        public boolean canModify() {
            return state == State.DRAFT || state == State.REVIEW;
        }

        public void snapshot() {
            Version version = new Version(
                    nextVersionNumber++,
                    headline,
                    body,
                    contact,
                    new HashMap<>(custom));
            versions.add(version);
        }
    }

    static class Version {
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
            return customCopy;
        }
    }

    static class Validator {
        public static void validateFields(String headline, String body, String contact) {
            if (StringUtils.isBlank(headline) || StringUtils.isBlank(body) || StringUtils.isBlank(contact)) {
                throw new IllegalArgumentException("headline, body, and contact cannot be blank");
            }
        }
    }

    static class PlaceholderEngine {
        public static String render(String templateText, Release release) {
            String result = templateText;
            for (Map.Entry<String, String> entry : release.getCustom().entrySet()) {
                result = result.replace("${" + entry.getKey() + "}", entry.getValue());
            }
            result = result.replace("${headline}", release.getHeadline())
                          .replace("${body}", release.getBody())
                          .replace("${contact}", release.getContact());
            return result;
        }
    }

    enum State {
        DRAFT, REVIEW, PUBLISHED
    }
}