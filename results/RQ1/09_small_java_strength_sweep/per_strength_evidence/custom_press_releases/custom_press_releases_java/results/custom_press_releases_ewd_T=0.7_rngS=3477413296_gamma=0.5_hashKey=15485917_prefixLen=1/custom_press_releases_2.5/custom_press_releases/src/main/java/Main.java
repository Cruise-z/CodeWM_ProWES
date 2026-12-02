import java.util.*;
import java.util.stream.Collectors;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class Main {
    private static final Store store = new Store();

    public static void main(String[] args) {
        resetInMemoryStore();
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
            Map<String, String> custom, 
            String templateId, 
            Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        return store.createRelease(new Release(
                store.nextReleaseId(), 
                headline, 
                body, 
                contact, 
                custom, 
                templateId, 
                tags, 
                State.DRAFT
        ));
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = store.getRelease(releaseId);
        Template template = store.getTemplate(release.templateId);
        return PlaceholderEngine.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = store.getRelease(releaseId);
        switch (release.state) {
            case DRAFT:
            case REVIEW:
                break;
            case PUBLISHED:
                throw new IllegalStateException("Cannot update fields in a PUBLISHED release.");
            default:
                throw new IllegalStateException("Unknown state: " + release.state);
        }

        switch (fieldKey) {
            case "headline":
                Validator.validateHeadline(newValue);
                release.headline = newValue;
                break;
            case "body":
                Validator.validateBody(newValue);
                release.body = newValue;
                break;
            case "contact":
                Validator.validateContact(newValue);
                release.contact = newValue;
                break;
            default:
                release.custom.put(fieldKey, newValue);
                break;
        }

        release.snapshot();
    }

    public static void apiSubmit(String releaseId) {
        Release release = store.getRelease(releaseId);
        if (release.state != State.DRAFT) {
            throw new IllegalStateException("Cannot submit non-DRAFT release.");
        }
        release.state = State.REVIEW;
        release.snapshot();
    }

    public static void apiPublish(String releaseId) {
        Release release = store.getRelease(releaseId);
        if (release.state != State.REVIEW) {
            throw new IllegalStateException("Cannot publish non-REVIEW release.");
        }
        release.state = State.PUBLISHED;
        release.snapshot();
    }

    public static String apiGetState(String releaseId) {
        return store.getRelease(releaseId).state.name();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        return store.getRelease(releaseId).getVersionNumbers();
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return store.searchReleasesByTags(tags, matchAll);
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
            return "T" + (++templateSeq);
        }

        String nextReleaseId() {
            return "R" + (++releaseSeq);
        }

        String createTemplate(Template template) {
            templates.put(template.id, template);
            return template.id;
        }

        String createRelease(Release release) {
            releases.put(release.id, release);
            release.snapshot();
            return release.id;
        }

        Template getTemplate(String id) {
            if (!templates.containsKey(id)) {
                throw new IllegalArgumentException("Unknown template ID: " + id);
            }
            return templates.get(id);
        }

        Release getRelease(String id) {
            if (!releases.containsKey(id)) {
                throw new IllegalArgumentException("Unknown release ID: " + id);
            }
            return releases.get(id);
        }

        List<String> searchReleasesByTags(Set<String> tags, boolean matchAll) {
            if (matchAll) {
                return releases.values().stream()
                        .filter(r -> r.tags.containsAll(tags))
                        .map(r -> r.id)
                        .collect(Collectors.toList());
            } else {
                return releases.values().stream()
                        .filter(r -> !Collections.disjoint(r.tags, tags))
                        .map(r -> r.id)
                        .collect(Collectors.toList());
            }
        }
    }

    private static class Template {
        final String id;
        final String name;
        final String text;

        Template(String id, String name, String text) {
            this.id = id;
            this.name = name;
            this.text = text;
        }
    }

    private static class Release {
        final String id;
        final String templateId;
        String headline;
        String body;
        String contact;
        Map<String, String> custom;
        final Set<String> tags;
        State state;
        final List<Version> versions;
        int nextVersionNumber;

        Release(String id, 
                String headline, 
                String body, 
                String contact, 
                Map<String, String> custom, 
                String templateId, 
                Set<String> tags, 
                State state) {
            this.id = id;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = custom == null ? Collections.emptyMap() : new HashMap<>(custom);
            this.templateId = templateId;
            this.tags = tags == null ? Collections.emptySet() : new HashSet<>(tags);
            this.state = state;
            this.versions = new ArrayList<>();
            this.nextVersionNumber = 0;
        }

        void snapshot() {
            versions.add(new Version(
                    ++nextVersionNumber, 
                    headline, 
                    body, 
                    contact, 
                    new HashMap<>(custom)
            ));
        }

        List<Integer> getVersionNumbers() {
            return versions.stream()
                    .map(v -> v.number)
                    .collect(Collectors.toList());
        }
    }

    private static class Version {
        final int number;
        final String headline;
        final String body;
        final String contact;
        final Map<String, String> customCopy;

        Version(int number, 
                String headline, 
                String body, 
                String contact, 
                Map<String, String> customCopy) {
            this.number = number;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customCopy = customCopy;
        }
    }

    private static class Validator {
        static void validateFields(String headline, String body, String contact) {
            validateHeadline(headline);
            validateBody(body);
            validateContact(contact);
        }

        static void validateHeadline(String headline) {
            if (headline == null || headline.isEmpty()) {
                throw new IllegalArgumentException("Headline cannot be null or empty.");
            }
        }

        static void validateBody(String body) {
            if (body == null || body.isEmpty()) {
                throw new IllegalArgumentException("Body cannot be null or empty.");
            }
        }

        static void validateContact(String contact) {
            if (contact == null || contact.isEmpty()) {
                throw new IllegalArgumentException("Contact cannot be null or empty.");
            }
        }
    }

    private static class PlaceholderEngine {
        static String render(String templateText, Release release) {
            StringBuilder rendered = new StringBuilder();
            int i = 0, start = 0, end = 0;
            String placeholderPrefix = "{", placeholderSuffix = "}";
            while ((start = templateText.indexOf(placeholderPrefix, i)) != -1 &&
                   (end = templateText.indexOf(placeholderSuffix, start + 1)) != -1) {
                rendered.append(templateText, i, start);
                String key = templateText.substring(start + 1, end);
                switch (key) {
                    case "headline":
                        rendered.append(release.headline);
                        break;
                    case "body":
                        rendered.append(release.body);
                        break;
                    case "contact":
                        rendered.append(release.contact);
                        break;
                    default:
                        rendered.append(release.custom.getOrDefault(key, templateText.substring(start, end + 1)));
                        break;
                }
                i = end + 1;
            }
            if (i < templateText.length()) {
                rendered.append(templateText.substring(i));
            }
            return rendered.toString();
        }
    }

    private enum State {
        DRAFT,
        REVIEW,
        PUBLISHED
    }
}