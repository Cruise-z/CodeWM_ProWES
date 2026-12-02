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
        Template template = store.getTemplate(release.templateId());
        return PlaceholderEngine.render(template.text(), release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        store.updateReleaseField(releaseId, fieldKey, newValue);
    }

    public static void apiSubmit(String releaseId) {
        store.changeState(releaseId, State.REVIEW);
    }

    public static void apiPublish(String releaseId) {
        store.changeState(releaseId, State.PUBLISHED);
    }

    public static String apiGetState(String releaseId) {
        return store.getRelease(releaseId).state().toString();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        return store.getVersionNumbers(releaseId);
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
            return Integer.toString(++templateSeq);
        }

        String nextReleaseId() {
            return Integer.toString(++releaseSeq);
        }

        String createTemplate(Template template) {
            templates.put(template.id(), template);
            return template.id();
        }

        String createRelease(Release release) {
            releases.put(release.id(), release);
            release.snapshot();
            return release.id();
        }

        Release getRelease(String releaseId) {
            return releases.get(releaseId);
        }

        Template getTemplate(String templateId) {
            return templates.get(templateId);
        }

        void updateReleaseField(String releaseId, String fieldKey, String newValue) {
            Release release = releases.get(releaseId);
            if (release == null) {
                throw new IllegalArgumentException("Release not found");
            }
            if (!release.update(fieldKey, newValue)) {
                throw new IllegalArgumentException("Invalid field to update");
            }
            release.snapshot();
        }

        void changeState(String releaseId, State targetState) {
            Release release = releases.get(releaseId);
            if (release == null) {
                throw new IllegalArgumentException("Release not found");
            }
            release.setState(targetState);
        }

        List<Integer> getVersionNumbers(String releaseId) {
            Release release = releases.get(releaseId);
            if (release == null) {
                throw new IllegalArgumentException("Release not found");
            }
            List<Integer> versions = new ArrayList<>();
            for (Version version : release.versions()) {
                versions.add(version.number());
            }
            return versions;
        }

        List<String> searchReleases(Set<String> tags, boolean matchAll) {
            List<String> matchingIds = new ArrayList<>();
            for (Release release : releases.values()) {
                if (matchesCriteria(release.tags(), tags, matchAll)) {
                    matchingIds.add(release.id());
                }
            }
            return matchingIds;
        }

        private boolean matchesCriteria(Set<String> releaseTags, Set<String> criteriaTags, boolean matchAll) {
            if (criteriaTags.isEmpty()) {
                return true;
            }
            if (matchAll) {
                return releaseTags.containsAll(criteriaTags);
            }
            for (String criterion : criteriaTags) {
                if (releaseTags.contains(criterion)) {
                    return true;
                }
            }
            return false;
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

        String id() {
            return id;
        }

        String name() {
            return name;
        }

        String text() {
            return text;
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

        Release(String id, String templateId, String headline, String body, String contact, Map<String, String> custom, Set<String> tags) {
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

        String id() {
            return id;
        }

        String templateId() {
            return templateId;
        }

        List<Version> versions() {
            return versions;
        }

        boolean update(String fieldKey, String newValue) {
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
                    if (custom.containsKey(fieldKey)) {
                        custom.put(fieldKey, newValue);
                    } else {
                        return false;
                    }
            }
            return true;
        }

        void setState(State newState) {
            switch (newState) {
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
            state = newState;
        }

        State state() {
            return state;
        }

        void snapshot() {
            Map<String, String> customCopy = new HashMap<>(custom);
            Version newVersion = new Version(nextVersionNumber++, headline, body, contact, customCopy);
            versions.add(newVersion);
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
            this.customCopy = customCopy;
        }

        int number() {
            return number;
        }
    }

    private static class Validator {
        static void validateFields(String headline, String body, String contact) {
            if (headline == null || headline.isEmpty()) {
                throw new IllegalArgumentException("Invalid headline");
            }
            if (body == null || body.isEmpty()) {
                throw new IllegalArgumentException("Invalid body");
            }
            if (contact == null || contact.isEmpty()) {
                throw new IllegalArgumentException("Invalid contact");
            }
        }
    }

    private static class PlaceholderEngine {
        static String render(String templateText, Release release) {
            String result = templateText;
            result = result.replace("{headline}", release.headline);
            result = result.replace("{body}", release.body);
            result = result.replace("{contact}", release.contact);
            for (Map.Entry<String, String> entry : release.custom.entrySet()) {
                result = result.replace("{" + entry.getKey() + "}", entry.getValue());
            }
            return result;
        }
    }

    private enum State {
        DRAFT, REVIEW, PUBLISHED
    }
}