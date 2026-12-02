import java.util.*;
import java.util.stream.Collectors;

class Main {
    private static final Store store = new Store();

    public static void main(String[] args) {
        store.reset();
    }

    public static void resetInMemoryStore() {
        store.reset();
    }

    public static String apiCreateTemplate(String name, String templateText) {
        return store.addTemplate(name, templateText);
    }

    public static String apiCreateRelease(String headline, String body, String contact, Map<String, String> customFields, String templateId, Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        return store.addRelease(headline, body, contact, customFields, templateId, tags);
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
        store.transitionState(releaseId, State.REVIEW);
    }

    public static void apiPublish(String releaseId) {
        store.transitionState(releaseId, State.PUBLISHED);
    }

    public static String apiGetState(String releaseId) {
        return store.getRelease(releaseId).state.name();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        return store.getRelease(releaseId).versions.stream()
                .map(version -> version.number)
                .collect(Collectors.toList());
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return store.searchReleasesByTags(tags, matchAll);
    }

    private static class Store {
        private final Map<String, Template> templates;
        private final Map<String, Release> releases;
        private int templateSeq;
        private int releaseSeq;

        Store() {
            this.templates = new HashMap<>();
            this.releases = new HashMap<>();
            this.templateSeq = 0;
            this.releaseSeq = 0;
        }

        void reset() {
            templates.clear();
            releases.clear();
            templateSeq = 0;
            releaseSeq = 0;
        }

        String nextTemplateId() {
            return "T" + ++templateSeq;
        }

        String nextReleaseId() {
            return "R" + ++releaseSeq;
        }

        String addTemplate(String name, String templateText) {
            String templateId = nextTemplateId();
            templates.put(templateId, new Template(templateId, name, templateText));
            return templateId;
        }

        String addRelease(String headline, String body, String contact, Map<String, String> customFields, String templateId, Set<String> tags) {
            String releaseId = nextReleaseId();
            Release release = new Release(releaseId, templateId, headline, body, contact, customFields, tags);
            release.snapshot();
            releases.put(releaseId, release);
            return releaseId;
        }

        Release getRelease(String releaseId) {
            return releases.get(releaseId);
        }

        Template getTemplate(String templateId) {
            return templates.get(templateId);
        }

        void updateReleaseField(String releaseId, String fieldKey, String newValue) {
            Release release = getRelease(releaseId);
            Validator.validateField(fieldKey, newValue);
            release.updateField(fieldKey, newValue);
            release.snapshot();
        }

        void transitionState(String releaseId, State newState) {
            Release release = getRelease(releaseId);
            release.transitionState(newState);
        }

        List<String> searchReleasesByTags(Set<String> tags, boolean matchAll) {
            return releases.values().stream()
                    .filter(release -> matchAll ? release.tags.containsAll(tags) : !Collections.disjoint(release.tags, tags))
                    .map(release -> release.id)
                    .collect(Collectors.toList());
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
        final Map<String, String> custom;
        final Set<String> tags;
        State state;
        final List<Version> versions;
        int nextVersionNumber;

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

        void snapshot() {
            Version version = new Version(nextVersionNumber++, headline, body, contact, new HashMap<>(custom));
            versions.add(version);
        }

        void updateField(String fieldKey, String newValue) {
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
                    custom.put(fieldKey, newValue);
            }
        }

        void transitionState(State newState) {
            if (!state.isValidTransition(newState)) {
                throw new IllegalArgumentException("Invalid state transition from " + state + " to " + newState);
            }
            state = newState;
        }
    }

    private static class Version {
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
            this.customCopy = new HashMap<>(customCopy);
        }
    }

    private static class Validator {
        static void validateFields(String headline, String body, String contact) {
            validateField("headline", headline);
            validateField("body", body);
            validateField("contact", contact);
        }

        static void validateField(String fieldName, String value) {
            if (value == null || value.trim().isEmpty()) {
                throw new IllegalArgumentException(fieldName + " cannot be null or empty");
            }
        }
    }

    private static class PlaceholderEngine {
        static String render(String templateText, Release release) {
            String result = templateText;
            Map<String, String> allFields = new HashMap<>(release.custom);
            allFields.put("headline", release.headline);
            allFields.put("body", release.body);
            allFields.put("contact", release.contact);

            for (Map.Entry<String, String> entry : allFields.entrySet()) {
                result = result.replace("${" + entry.getKey() + "}", entry.getValue());
            }

            return result;
        }
    }

    private enum State {
        DRAFT(true, State.REVIEW),
        REVIEW(false, State.PUBLISHED),
        PUBLISHED(false);

        final boolean canUpdate;
        final State[] validNextStates;

        State(boolean canUpdate, State... validNextStates) {
            this.canUpdate = canUpdate;
            this.validNextStates = validNextStates;
        }

        boolean isValidTransition(State newState) {
            if (this == newState) {
                return false;
            }
            for (State nextState : validNextStates) {
                if (nextState == newState) {
                    return true;
                }
            }
            return false;
        }
    }
}