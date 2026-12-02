import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

public class Main {
    private static final Store store = new Store();
    
    public static void main(String[] args) {
        store.reset();
    }

    public static void resetInMemoryStore() {
        store.reset();
    }

    public static String apiCreateTemplate(String name, String templateText) {
        return store.createTemplate(new Template(store.nextTemplateId(), name, templateText));
    }

    public static String apiCreateRelease(
            String headline, 
            String body, 
            String contact, 
            Map<String, String> customFields, 
            String templateId, 
            Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        Template template = store.getTemplate(templateId);
        Release release = new Release(
            store.nextReleaseId(), 
            headline, 
            body, 
            contact, 
            customFields, 
            template, 
            tags
        );
        store.createRelease(release);
        return release.getId();
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = store.getRelease(releaseId);
        Template template = store.getTemplate(release.getTemplateId());
        return PlaceholderEngine.render(template.getText(), release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        store.getRelease(releaseId).updateField(fieldKey, newValue);
        store.getRelease(releaseId).snapshot();
        Validator.validateFields(
            store.getRelease(releaseId).getHeadline(),
            store.getRelease(releaseId).getBody(),
            store.getRelease(releaseId).getContact()
        );
    }

    public static void apiSubmit(String releaseId) {
        store.getRelease(releaseId).setState(State.REVIEW);
    }

    public static void apiPublish(String releaseId) {
        store.getRelease(releaseId).setState(State.PUBLISHED);
    }

    public static String apiGetState(String releaseId) {
        return store.getRelease(releaseId).getState().toString();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        return store.getRelease(releaseId).getVersionNumbers();
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return store.searchReleases(tags, matchAll);
    }

    private static class Store {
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
            return String.format("TEMPLATE-%d", ++templateSeq);
        }

        String nextReleaseId() {
            return String.format("RELEASE-%d", ++releaseSeq);
        }

        String createTemplate(Template template) {
            templates.put(template.id, template);
            return template.id;
        }

        Template getTemplate(String templateId) {
            return templates.getOrDefault(templateId, null);
        }

        void createRelease(Release release) {
            releases.put(release.getId(), release);
        }

        Release getRelease(String releaseId) {
            return releases.getOrDefault(releaseId, null);
        }

        List<String> searchReleases(Set<String> tags, boolean matchAll) {
            List<String> matchedReleases = new ArrayList<>();
            for (Release release : releases.values()) {
                if (tags.isEmpty()) {
                    continue;
                }
                if (release.matchTags(tags, matchAll)) {
                    matchedReleases.add(release.getId());
                }
            }
            return matchedReleases;
        }
    }

    private static class Template {
        private final String id;
        private final String name;
        private final String text;

        Template(String id, String name, String text) {
            this.id = id;
            this.name = name;
            this.text = text;
        }

        String getText() {
            return text;
        }

        String getId() {
            return id;
        }
    }

    private static class Release {
        private final String id;
        private final Template template;
        private String headline;
        private String body;
        private String contact;
        private final Map<String, String> custom;
        private final Set<String> tags;
        private State state;
        private final List<Version> versions;
        private int nextVersionNumber = 1;

        Release(
            String id, 
            String headline, 
            String body, 
            String contact, 
            Map<String, String> custom, 
            Template template, 
            Set<String> tags) {
            this.id = id;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.template = template;
            this.custom = new HashMap<>(custom);
            this.tags = new LinkedHashSet<>(tags);
            this.state = State.DRAFT;
            this.versions = new ArrayList<>();
            snapshot();
        }

        void setState(State newState) {
            switch (newState) {
                case DRAFT:
                    throw new IllegalStateException("Invalid transition");
                case REVIEW:
                    if (state != State.DRAFT) {
                        throw new IllegalStateException("Invalid transition");
                    }
                    break;
                case PUBLISHED:
                    if (state != State.REVIEW) {
                        throw new IllegalStateException("Invalid transition");
                    }
                    break;
                default:
                    throw new IllegalArgumentException("Invalid state");
            }
            this.state = newState;
        }

        void snapshot() {
            Version newVersion = new Version(
                    nextVersionNumber++, 
                    headline, 
                    body, 
                    contact, 
                    new LinkedHashMap<>(this.custom)
                );
            versions.add(newVersion);
        }

        void updateField(String key, String value) {
            if (key == null || value == null) {
                throw new IllegalArgumentException("Key and Value must be non-null");
            }
            switch (key) {
                case "headline":
                    headline = value;
                    break;
                case "body":
                    body = value;
                    break;
                case "contact":
                    contact = value;
                    break;
                default:
                    throw new IllegalArgumentException("Invalid key");
            }
            if (!state.isMutable()) {
                throw new IllegalStateException("Release is in an immutable state.");
            }
            custom.put(key, value);
        }

        List<Integer> getVersionNumbers() {
            List<Integer> numbers = new ArrayList<>();
            for (int i = 0; i < nextVersionNumber; i++) {
                numbers.add(i);
            }
            return numbers;
        }

        boolean matchTags(Set<String> tags, boolean matchAll) {
            if (tags.isEmpty()) {
                return false;
            }
            if (tags.stream().noneMatch(this.tags::contains)) {
                return false;
            }
            return (matchAll && tags.size() == this.tags.size()) || !matchAll;
        }

        State getState() {
            return state;
        }

        String getId() {
            return id;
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

        String getTemplateId() {
            return template.id;
        }
    }

    private static class Version {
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
            this.customCopy = new LinkedHashMap<>(customCopy);
        }
    }

    private static class PlaceholderEngine {
        static String render(String templateText, Release release) {
            String rendered = templateText;
            rendered = rendered.replace("{headline}", release.getHeadline());
            rendered = rendered.replace("{body}", release.getBody());
            rendered = rendered.replace("{contact}", release.getContact());
            for (Map.Entry<String, String> field : release.custom.entrySet()) {
                rendered = rendered.replace(String.format("{%s}", field.getKey()), field.getValue());
            }
            return rendered;
        }
    }

    private static class Validator {
        static void validateFields(String headline, String body, String contact) {
            if (headline == null || headline.isEmpty()) {
                throw new IllegalArgumentException("Headline cannot be empty or null");
            }
            if (body == null || body.isEmpty()) {
                throw new IllegalArgumentException("Body cannot be empty or null");
            }
            if (contact == null || contact.isEmpty()) {
                throw new IllegalArgumentException("Contact cannot be empty or null");
            }
            // Add more validation as needed
        }
    }

    private enum State {
        DRAFT(true), 
        REVIEW(true), 
        PUBLISHED(false);

        private final boolean mutable;

        State(boolean mutable) {
            this.mutable = mutable;
        }

        boolean isMutable() {
            return mutable;
        }
    }

}