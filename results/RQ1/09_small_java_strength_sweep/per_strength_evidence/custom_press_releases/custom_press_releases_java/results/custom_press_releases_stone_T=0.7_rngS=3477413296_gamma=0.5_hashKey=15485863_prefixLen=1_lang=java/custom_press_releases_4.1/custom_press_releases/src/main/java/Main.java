import org.junit.platform.commons.util.StringUtils;

import java.util.*;
import java.util.Map.Entry;
import java.util.concurrent.atomic.AtomicInteger;

class Main {
    private static final AtomicInteger templateCounter = new AtomicInteger(1);
    private static final AtomicInteger releaseCounter = new AtomicInteger(1);
    private static final Store store = new Store();

    public static void main(String[] args) {
        resetInMemoryStore();
    }

    public static void resetInMemoryStore() {
        templateCounter.set(1);
        releaseCounter.set(1);
        store.templates.clear();
        store.releases.clear();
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
        release.snapshot();
        store.releases.put(releaseId, release);
        return releaseId;
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = store.releases.get(releaseId);
        Template template = store.templates.get(release.templateId);
        return PlaceholderEngine.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = store.releases.get(releaseId);
        if (release.state == State.PUBLISHED) {
            throw new IllegalStateException("Cannot update published release.");
        }
        switch (fieldKey) {
            case "headline":
                if (!Objects.equals(release.headline, newValue)) {
                    release.headline = newValue;
                    release.snapshot();
                    Validator.validateFields(newValue, release.body, release.contact);
                }
                break;
            case "body":
                if (!Objects.equals(release.body, newValue)) {
                    release.body = newValue;
                    release.snapshot();
                    Validator.validateFields(release.headline, newValue, release.contact);
                }
                break;
            case "contact":
                if (!Objects.equals(release.contact, newValue)) {
                    release.contact = newValue;
                    release.snapshot();
                    Validator.validateFields(release.headline, release.body, newValue);
                }
                break;
            default:
                release.custom.put(fieldKey, newValue);
                release.snapshot();
                break;
        }
    }

    public static void apiSubmit(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release.state != State.DRAFT) {
            throw new IllegalStateException("Release not in DRAFT state.");
        }
        release.state = State.REVIEW;
    }

    public static void apiPublish(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release.state != State.REVIEW) {
            throw new IllegalStateException("Release not in REVIEW state.");
        }
        release.state = State.PUBLISHED;
    }

    public static String apiGetState(String releaseId) {
        Release release = store.releases.get(releaseId);
        return release.state.toString();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        Release release = store.releases.get(releaseId);
        List<Integer> versionNumbers = new ArrayList<>();
        for (Version version : release.versions) {
            versionNumbers.add(version.number);
        }
        return versionNumbers;
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        List<String> matchingReleaseIds = new ArrayList<>();
        for (Entry<String, Release> entry : store.releases.entrySet()) {
            Release release = entry.getValue();
            if (matchAll && release.tags.containsAll(tags)) {
                matchingReleaseIds.add(entry.getKey());
            } else if (!matchAll && !Collections.disjoint(release.tags, tags)) {
                matchingReleaseIds.add(entry.getKey());
            }
        }
        return matchingReleaseIds;
    }

    private static class Store {
        private final Map<String, Template> templates = new LinkedHashMap<>();
        private final Map<String, Release> releases = new LinkedHashMap<>();

        public void reset() {
            resetInMemoryStore();
        }

        public String nextTemplateId() {
            return "template-" + templateCounter.getAndIncrement();
        }

        public String nextReleaseId() {
            return "release-" + releaseCounter.getAndIncrement();
        }
    }

    private static class Template {
        private final String id;
        private final String name;
        private final String text;

        public Template(String id, String name, String text) {
            this.id = id;
            this.name = name;
            this.text = text;
        }
    }

    private static class Release {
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
            this.custom = new LinkedHashMap<>(custom);
            this.tags = new LinkedHashSet<>(tags);
            this.state = State.DRAFT;
            this.versions = new ArrayList<>();
            this.nextVersionNumber = 1;
        }

        public void snapshot() {
            Version version = new Version(nextVersionNumber++, headline, body, contact, new LinkedHashMap<>(custom));
            versions.add(version);
        }
    }

    private static class Version {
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
            this.customCopy = new LinkedHashMap<>(customCopy);
        }
    }

    private static class Validator {
        public static void validateFields(String headline, String body, String contact) {
            if (StringUtils.isBlank(headline) || StringUtils.isBlank(body) || StringUtils.isBlank(contact)) {
                throw new IllegalArgumentException("Headline, body, and contact cannot be blank.");
            }
        }
    }

    private static class PlaceholderEngine {
        public static String render(String templateText, Release release) {
            String rendered = templateText;
            rendered = rendered.replace("${headline}", release.headline);
            rendered = rendered.replace("${body}", release.body);
            rendered = rendered.replace("${contact}", release.contact);
            for (Map.Entry<String, String> entry : release.custom.entrySet()) {
                rendered = rendered.replace("${" + entry.getKey() + "}", entry.getValue());
            }
            return rendered;
        }
    }

    private enum State {
        DRAFT,
        REVIEW,
        PUBLISHED
    }
}