
import java.util.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class Main {

    static class Store {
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
            return String.valueOf(++templateSeq);
        }

        String nextReleaseId() {
            return String.valueOf(++releaseSeq);
        }
    }

    static class Template {
        private final String id;
        private final String name;
        private final String text;

        Template(String id, String name, String text) {
            this.id = id;
            this.name = name;
            this.text = text;
        }
    }

    static class Release {
        private final String id;
        private final String templateId;
        private final String headline;
        private final String body;
        private final String contact;
        private final Map<String, String> custom;
        private final Set<String> tags;
        private final State state;
        private final List<Version> versions;
        private int nextVersionNumber = 1;

        Release(String id, String templateId, String headline, String body, String contact, Map<String, String> custom, Set<String> tags, State state) {
            this.id = id;
            this.templateId = templateId;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = custom;
            this.tags = tags;
            this.state = state;
            this.versions = new ArrayList<>();
            snapshot();
        }

        void snapshot() {
            Version version = new Version(nextVersionNumber++, headline, body, contact, new HashMap<>(custom));
            versions.add(version);
        }

        void setState(State newState) {
            if ((newState == State.REVIEW && state != State.DRAFT) ||
                (newState == State.PUBLISHED && state != State.REVIEW)) {
                throw new IllegalArgumentException("Invalid state transition");
            }
            state = newState;
        }
    }

    static class Version {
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
    }

    static class Validator {
        static void validateFields(String headline, String body, String contact) {
            if (headline == null || headline.isEmpty()) {
                throw new IllegalArgumentException("Headline cannot be empty");
            }
            if (body == null || body.isEmpty()) {
                throw new IllegalArgumentException("Body cannot be empty");
            }
            if (contact == null || contact.isEmpty()) {
                throw new IllegalArgumentException("Contact cannot be empty");
            }
        }
    }

    static class PlaceholderEngine {
        static String render(String templateText, Release release) {
            Template template = store.templates.get(release.templateId);
            if (template == null) {
                throw new IllegalArgumentException("Template not found for release");
            }
            StringBuilder renderedText = new StringBuilder();
            int start = 0;
            int openBraceIdx;
            int closeBraceIdx;

            while ((openBraceIdx = template.text.indexOf("{", start)) >= 0 &&
                   (closeBraceIdx = template.text.indexOf("}", openBraceIdx)) >= 0) {
                renderedText.append(template.text.substring(start, openBraceIdx));
                String key = template.text.substring(openBraceIdx + 1, closeBraceIdx);
                renderedText.append(release.custom.getOrDefault(key, "{" + key + "}"));
                start = closeBraceIdx + 1;
            }
            renderedText.append(template.text.substring(start));

            return renderedText.toString();
        }
    }

    static enum State {
        DRAFT, REVIEW, PUBLISHED
    }

    private static final Store store = new Store();

    static void main(String[] args) {
        store.reset();
    }

    static void resetInMemoryStore() {
        store.reset();
    }

    static String apiCreateTemplate(String name, String templateText) {
        Template template = new Template(store.nextTemplateId(), name, templateText);
        store.templates.put(template.id, template);
        return template.id;
    }

    static String apiCreateRelease(String headline, String body, String contact, Map<String, String> customFields, String templateId, Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        Release release = new Release(store.nextReleaseId(), templateId, headline, body, contact, customFields, tags, State.DRAFT);
        store.releases.put(release.id, release);
        return release.id;
    }

    static String apiRenderPlainText(String releaseId) {
        Release release = store.releases.get(releaseId);
        return PlaceholderEngine.render(release.headline, release);
    }

    static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = store.releases.get(releaseId);
        Validator.validateFields(release.headline, release.body, release.contact);
        release.custom.put(fieldKey, newValue);
        release.snapshot();
    }

    static void apiSubmit(String releaseId) {
        Release release = store.releases.get(releaseId);
        release.setState(State.REVIEW);
    }

    static void apiPublish(String releaseId) {
        Release release = store.releases.get(releaseId);
        release.setState(State.PUBLISHED);
    }

    static String apiGetState(String releaseId) {
        return store.releases.get(releaseId).state.toString();
    }

    static List<Integer> apiGetVersionNumbers(String releaseId) {
        List<Integer> versionNumbers = new ArrayList<>();
        for (Version version : store.releases.get(releaseId).versions) {
            versionNumbers.add(version.number);
        }
        return versionNumbers;
    }

    static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        List<String> matchingReleases = new ArrayList<>();
        for (Release release : store.releases.values()) {
            if ((matchAll && tags.containsAll(release.tags)) ||
                (!matchAll && !Collections.disjoint(release.tags, tags))) {
                matchingReleases.add(release.id);
            }
        }
        return matchingReleases;
    }
}