
import java.util.*;
import org.junit.jupiter.api.Assertions;

public class Main {

    private static final Store store = new Store();
    
    public static void main(String[] args) {
        resetInMemoryStore();
    }

    public static void resetInMemoryStore() {
        store.reset();
    }

    public static String apiCreateTemplate(String name, String templateText) {
        return store.createTemplate(name, templateText);
    }

    public static String apiCreateRelease(String headline, String body, String contact, Map<String, String> customFields, String templateId, Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        return store.createRelease(headline, body, contact, customFields, templateId, tags);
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
        return store.getRelease(releaseId).state.name();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        return store.getRelease(releaseId).getVersionNumbers();
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return store.searchByTags(tags, matchAll);
    }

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
            return "T" + (++templateSeq);
        }

        String nextReleaseId() {
            return "R" + (++releaseSeq);
        }

        String createTemplate(String name, String text) {
            Template template = new Template(nextTemplateId(), name, text);
            templates.put(template.id, template);
            return template.id;
        }

        String createRelease(String headline, String body, String contact, Map<String, String> customFields, String templateId, Set<String> tags) {
            Release release = new Release(nextReleaseId(), templateId, headline, body, contact, customFields, tags);
            releases.put(release.id, release);
            release.snapshot();
            return release.id;
        }

        void updateField(String releaseId, String fieldKey, String newValue) {
            Release release = releases.get(releaseId);
            release.updateField(fieldKey, newValue);
            release.snapshot();
        }

        void changeState(String releaseId, State newState) {
            Release release = releases.get(releaseId);
            release.changeState(newState);
        }

        Template getTemplate(String templateId) {
            return templates.get(templateId);
        }

        Release getRelease(String releaseId) {
            return releases.get(releaseId);
        }

        List<String> searchByTags(Set<String> tags, boolean matchAll) {
            List<String> matchingReleases = new ArrayList<>();
            for (Release release : releases.values()) {
                Set<String> releaseTags = release.tags;
                if ((matchAll && releaseTags.containsAll(tags)) || (!matchAll && !Collections.disjoint(releaseTags, tags))) {
                    matchingReleases.add(release.id);
                }
            }
            Collections.sort(matchingReleases);
            return matchingReleases;
        }
    }

    static class Template {
        final String id;
        final String name;
        final String text;

        Template(String id, String name, String text) {
            this.id = id;
            this.name = name;
            this.text = text;
        }
    }

    static class Release {
        final String id;
        final String templateId;
        private String headline;
        private String body;
        private String contact;
        private final Map<String, String> custom;
        private final Set<String> tags;
        private State state;
        private final List<Version> versions;
        private int nextVersionNumber = 1;

        Release(String id, String templateId, String headline, String body, String contact, Map<String, String> customFields, Set<String> tags) {
            this.id = id;
            this.templateId = templateId;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = new HashMap<>(customFields);
            this.tags = new HashSet<>(tags);
            this.state = State.DRAFT;
            this.versions = new ArrayList<>();
        }

        void snapshot() {
            Version version = new Version(nextVersionNumber++, headline, body, contact, new HashMap<>(custom));
            versions.add(version);
        }

        List<Integer> getVersionNumbers() {
            List<Integer> versionNumbers = new ArrayList<>();
            for (Version version : versions) {
                versionNumbers.add(version.number);
            }
            return versionNumbers;
        }

        void updateField(String fieldKey, String newValue) {
            if ("headline".equals(fieldKey)) {
                this.headline = newValue;
            } else if ("body".equals(fieldKey)) {
                this.body = newValue;
            } else if ("contact".equals(fieldKey)) {
                this.contact = newValue;
            } else {
                this.custom.put(fieldKey, newValue);
            }
        }

        void changeState(State newState) {
            if (state == State.PUBLISHED) {
                throw new IllegalStateException("Cannot change state of a PUBLISHED release.");
            }
            if (newState == State.PUBLISHED && state != State.REVIEW) {
                throw new IllegalStateException("Release must be in REVIEW state before being published.");
            }
            state = newState;
        }
    }

    static class Version {
        final int number;
        final String headline;
        final String body;
        final String contact;
        final Map<String, String> customCopy;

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
                throw new IllegalArgumentException("Headline cannot be empty.");
            }
            if (body == null || body.isEmpty()) {
                throw new IllegalArgumentException("Body cannot be empty.");
            }
            if (contact == null || contact.isEmpty()) {
                throw new IllegalArgumentException("Contact cannot be empty.");
            }
        }
    }

    static class PlaceholderEngine {
        static String render(String templateText, Release release) {
            StringBuilder result = new StringBuilder();
            int openIndex = templateText.indexOf("{");
            int closeIndex = templateText.indexOf("}");
            int lastIndex = 0;

            while (openIndex != -1 && closeIndex != -1 && openIndex < closeIndex) {
                result.append(templateText, lastIndex, openIndex);
                String key = templateText.substring(openIndex + 1, closeIndex);
                switch (key) {
                    case "headline":
                        result.append(release.headline);
                        break;
                    case "body":
                        result.append(release.body);
                        break;
                    case "contact":
                        result.append(release.contact);
                        break;
                    default:
                        String customValue = release.custom.get(key);
                        if (customValue != null) {
                            result.append(customValue);
                        } else {
                            result.append(templateText, openIndex, closeIndex + 1); // Leave unchanged
                        }
                }
                lastIndex = closeIndex + 1;
                openIndex = templateText.indexOf("{", lastIndex);
                closeIndex = templateText.indexOf("}", lastIndex);
            }
            result.append(templateText.substring(lastIndex));
            return result.toString();
        }
    }

    static enum State {
        DRAFT, REVIEW, PUBLISHED
    }
}