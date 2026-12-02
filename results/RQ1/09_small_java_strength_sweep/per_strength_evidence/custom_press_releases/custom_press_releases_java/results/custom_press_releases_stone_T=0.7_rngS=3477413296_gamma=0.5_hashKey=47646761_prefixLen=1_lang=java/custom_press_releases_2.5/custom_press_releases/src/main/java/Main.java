import java.util.*;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class Main {

    public static void main(String[] args) {
        resetInMemoryStore();
    }

    private static final Store store = new Store();

    public static void resetInMemoryStore() {
        store.reset();
    }

    public static String apiCreateTemplate(String name, String templateText) {
        return store.createTemplate(new Template(store.nextTemplateId(), name, templateText));
    }

    public static String apiCreateRelease(
            String headline, String body, String contact, Map<String, String> custom, String templateId, Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        return store.createRelease(new Release(store.nextReleaseId(), templateId, headline, body, contact, custom, tags));
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = store.getRelease(releaseId);
        Template template = store.getTemplate(release.templateId);
        return PlaceholderEngine.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        store.updateField(releaseId, fieldKey, newValue);
    }

    public static void apiSubmit(String releaseId) {
        store.changeState(releaseId, State.REVIEW);
    }

    public static void apiPublish(String releaseId) {
        store.changeState(releaseId, State.PUBLISHED);
    }

    public static String apiGetState(String releaseId) {
        return store.getRelease(releaseId).state.toString();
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

        public void reset() {
            templates.clear();
            releases.clear();
            templateSeq = 0;
            releaseSeq = 0;
        }

        public String nextTemplateId() {
            return String.valueOf(++templateSeq);
        }

        public String nextReleaseId() {
            return String.valueOf(++releaseSeq);
        }

        public String createTemplate(Template template) {
            templates.put(template.id, template);
            return template.id;
        }

        public String createRelease(Release release) {
            releases.put(release.id, release);
            release.snapshot();
            return release.id;
        }

        public Release getRelease(String releaseId) {
            return releases.get(releaseId);
        }

        public Template getTemplate(String templateId) {
            return templates.get(templateId);
        }

        public void updateField(String releaseId, String fieldKey, String newValue) {
            Release release = releases.get(releaseId);
            if (release.state == State.PUBLISHED) {
                throw new IllegalStateException("Cannot update a PUBLISHED release.");
            }
            switch (fieldKey) {
                case "headline" -> Validator.validateFields(newValue, release.body, release.contact);
                case "body" -> Validator.validateFields(release.headline, newValue, release.contact);
                case "contact" -> Validator.validateFields(release.headline, release.body, newValue);
                default -> throw new IllegalArgumentException("Invalid field key");
            }
            release.updateField(fieldKey, newValue);
        }

        public void changeState(String releaseId, State newState) {
            Release release = releases.get(releaseId);
            switch (newState) {
                case REVIEW:
                    if (release.state != State.DRAFT) {
                        throw new IllegalStateException("Invalid state transition.");
                    }
                    break;
                case PUBLISHED:
                    if (release.state != State.REVIEW) {
                        throw new IllegalStateException("Invalid state transition.");
                    }
                    break;
                default:
                    throw new IllegalArgumentException("Unsupported state.");
            }
            release.state = newState;
        }

        public List<String> searchReleasesByTags(Set<String> tags, boolean matchAll) {
            List<String> matchingReleases = new ArrayList<>();
            for (Release release : releases.values()) {
                if (matchAll ? release.tags.containsAll(tags) : !Collections.disjoint(release.tags, tags)) {
                    matchingReleases.add(release.id);
                }
            }
            return matchingReleases;
        }
    }

    private static class Template {
        public final String id;
        public final String name;
        public final String text;

        public Template(String id, String name, String text) {
            this.id = id;
            this.name = name;
            this.text = text;
        }
    }

    private static class Release {
        public final String id;
        public final String templateId;
        public String headline;
        public String body;
        public String contact;
        public final Map<String, String> custom;
        public final Set<String> tags;
        public State state;
        public final List<Version> versions = new ArrayList<>();
        private int nextVersionNumber = 1;

        public Release(String id, String templateId, String headline, String body, String contact, Map<String, String> custom, Set<String> tags) {
            this.id = id;
            this.templateId = templateId;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = custom;
            this.tags = tags;
            this.state = State.DRAFT;
            snapshot();
        }

        public void snapshot() {
            Map<String, String> customCopy = new HashMap<>(custom);
            Version version = new Version(nextVersionNumber++, headline, body, contact, customCopy);
            versions.add(version);
        }

        public List<Integer> getVersionNumbers() {
            List<Integer> versionNumbers = new ArrayList<>();
            for (Version version : versions) {
                versionNumbers.add(version.number);
            }
            return versionNumbers;
        }

        public void updateField(String fieldKey, String newValue) {
            switch (fieldKey) {
                case "headline" -> headline = newValue;
                case "body" -> body = newValue;
                case "contact" -> contact = newValue;
                default -> throw new IllegalArgumentException("Invalid field key");
            }
            snapshot();
        }
    }

    private static class Version {
        public final int number;
        public final String headline;
        public final String body;
        public final String contact;
        public final Map<String, String> customCopy;

        public Version(int number, String headline, String body, String contact, Map<String, String> customCopy) {
            this.number = number;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customCopy = customCopy;
        }
    }

    private static class Validator {
        public static void validateFields(String headline, String body, String contact) {
            if (headline == null || headline.isEmpty()) {
                throw new IllegalArgumentException("Headline cannot be null or empty.");
            }
            if (body == null || body.isEmpty()) {
                throw new IllegalArgumentException("Body cannot be null or empty.");
            }
            if (contact == null || contact.isEmpty()) {
                throw new IllegalArgumentException("Contact cannot be null or empty.");
            }
        }
    }

    private static class PlaceholderEngine {
        public static String render(String templateText, Release release) {
            StringBuilder result = new StringBuilder();
            int i = 0;
            while (i < templateText.length()) {
                char currentChar = templateText.charAt(i);
                if (currentChar == '{') {
                    int closeIndex = templateText.indexOf('}', i);
                    if (closeIndex != -1) {
                        String key = templateText.substring(i + 1, closeIndex);
                        String value = release.custom.getOrDefault(key, "{" + key + "}");
                        result.append(value);
                        i = closeIndex + 1;
                        continue;
                    }
                }
                result.append(currentChar);
                i++;
            }
            return result.toString();
        }
    }

    public enum State {
        DRAFT,
        REVIEW,
        PUBLISHED
    }
}