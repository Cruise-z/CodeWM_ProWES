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
        store.updateReleaseField(releaseId, fieldKey, newValue);
    }

    public static void apiSubmit(String releaseId) {
        store.changeState(releaseId, State.REVIEW);
    }

    public static void apiPublish(String releaseId) {
        store.changeState(releaseId, State.PUBLISHED);
    }

    public static String apiGetState(String releaseId) {
        return store.getRelease(releaseId).state.name();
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

        public void reset() {
            templates.clear();
            releases.clear();
            templateSeq = 0;
            releaseSeq = 0;
        }

        public String nextTemplateId() {
            return String.format("T%03d", ++templateSeq);
        }

        public String nextReleaseId() {
            return String.format("R%03d", ++releaseSeq);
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

        public void updateReleaseField(String releaseId, String fieldKey, String newValue) {
            Release release = releases.get(releaseId);
            Validator.validateFields(release.headline, release.body, release.contact);
            switch (fieldKey) {
                case "headline":
                    release.headline = newValue;
                    break;
                case "body":
                    release.body = newValue;
                    break;
                case "contact":
                    release.contact = newValue;
                    break;
                default:
                    release.custom.put(fieldKey, newValue);
                    break;
            }
            release.snapshot();
        }

        public void changeState(String releaseId, State newState) {
            Release release = releases.get(releaseId);
            switch (newState) {
                case REVIEW:
                    if (release.state != State.DRAFT) {
                        throw new IllegalStateException("Cannot transition from " + release.state + " to REVIEW");
                    }
                    break;
                case PUBLISHED:
                    if (release.state != State.REVIEW) {
                        throw new IllegalStateException("Cannot transition from " + release.state + " to PUBLISHED");
                    }
                    break;
                default:
                    throw new IllegalArgumentException("Invalid state transition");
            }
            release.state = newState;
        }

        public List<Integer> getVersionNumbers(String releaseId) {
            return releases.get(releaseId).versions.stream()
                    .map(v -> v.number)
                    .collect(Collectors.toList());
        }

        public List<String> searchReleases(Set<String> tags, boolean matchAll) {
            return releases.values().stream()
                    .filter(r -> matchTags(r.tags, tags, matchAll))
                    .map(r -> r.id)
                    .collect(Collectors.toList());
        }

        private boolean matchTags(Set<String> releaseTags, Set<String> searchTags, boolean matchAll) {
            if (matchAll) {
                return releaseTags.containsAll(searchTags);
            } else {
                return !Collections.disjoint(releaseTags, searchTags);
            }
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
        public final List<Version> versions;
        public int nextVersionNumber = 1;

        public Release(String id, String templateId, String headline, String body, String contact, Map<String, String> custom, Set<String> tags) {
            this.id = id;
            this.templateId = templateId;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = custom;
            this.tags = tags;
            this.state = State.DRAFT;
            this.versions = new ArrayList<>();
        }

        public void snapshot() {
            Map<String, String> customCopy = new HashMap<>(custom);
            Version version = new Version(nextVersionNumber++, headline, body, contact, customCopy);
            versions.add(version);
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

    private static class PlaceholderEngine {
        public static String render(String templateText, Release release) {
            String rendered = templateText;
            rendered = rendered.replace("{headline}", release.headline);
            rendered = rendered.replace("{body}", release.body);
            rendered = rendered.replace("{contact}", release.contact);
            for (Map.Entry<String, String> entry : release.custom.entrySet()) {
                rendered = rendered.replace("{" + entry.getKey() + "}", entry.getValue());
            }
            return rendered;
        }
    }

    private static enum State {
        DRAFT, REVIEW, PUBLISHED
    }
}