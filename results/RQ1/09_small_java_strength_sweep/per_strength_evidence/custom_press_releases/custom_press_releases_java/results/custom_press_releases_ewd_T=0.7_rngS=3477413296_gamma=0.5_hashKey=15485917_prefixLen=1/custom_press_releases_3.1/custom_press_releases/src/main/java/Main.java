import java.util.*;
import java.util.stream.Collectors;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class Main {
    public static void main(String[] args) {
        resetInMemoryStore();
    }

    public static void resetInMemoryStore() {
        Store.getInstance().reset();
    }

    public static String apiCreateTemplate(String name, String templateText) {
        return Store.getInstance().createTemplate(new Template(Store.getInstance().nextTemplateId(), name, templateText));
    }

    public static String apiCreateRelease(
            String headline, 
            String body, 
            String contact, 
            Map<String, String> custom, 
            String templateId, 
            Set<String> tags) {
        
        Validator.validateFields(headline, body, contact);
        Release release = new Release(
                Store.getInstance().nextReleaseId(), 
                headline, 
                body, 
                contact, 
                custom, 
                templateId, 
                tags, 
                State.DRAFT
        );
        Store.getInstance().saveRelease(release);
        return release.getId();
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = Store.getInstance().getRelease(releaseId);
        Template template = Store.getInstance().getTemplate(release.getTemplateId());
        return PlaceholderEngine.render(template.getText(), release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = Store.getInstance().getRelease(releaseId);
        if (!release.getState().isEditable()) {
            throw new IllegalStateException("Cannot update fields for a release in the " + release.getState() + " state.");
        }
        switch (fieldKey) {
            case "headline":
                Validator.validateHeadline(newValue);
                release.setHeadline(newValue);
                break;
            case "body":
                Validator.validateBody(newValue);
                release.setBody(newValue);
                break;
            case "contact":
                Validator.validateContact(newValue);
                release.setContact(newValue);
                break;
            default:
                release.getCustom().put(fieldKey, newValue);
                break;
        }
        release.snapshot();
    }

    public static void apiSubmit(String releaseId) {
        Store.getInstance().getStateMachine().transition(releaseId, State.REVIEW);
    }

    public static void apiPublish(String releaseId) {
        Store.getInstance().getStateMachine().transition(releaseId, State.PUBLISHED);
    }

    public static String apiGetState(String releaseId) {
        return Store.getInstance().getRelease(releaseId).getState().toString();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        return Store.getInstance().getRelease(releaseId).getVersions().stream()
                .map(Version::getNumber)
                .collect(Collectors.toList());
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return Store.getInstance().getReleases().values().stream()
                .filter(r -> matchAll ? r.getTags().containsAll(tags) : !Collections.disjoint(r.getTags(), tags))
                .map(Release::getId)
                .sorted()
                .collect(Collectors.toList());
    }

    private static class Store {
        private static final Store INSTANCE = new Store();

        private Map<String, Template> templates;
        private Map<String, Release> releases;
        private int templateSeq;
        private int releaseSeq;

        private Store() {
            reset();
        }

        public static Store getInstance() {
            return INSTANCE;
        }

        public void reset() {
            templates = new HashMap<>();
            releases = new HashMap<>();
            templateSeq = 0;
            releaseSeq = 0;
        }

        public String nextTemplateId() {
            templateSeq++;
            return "template-" + templateSeq;
        }

        public String nextReleaseId() {
            releaseSeq++;
            return "release-" + releaseSeq;
        }

        public String createTemplate(Template template) {
            templates.put(template.getId(), template);
            return template.getId();
        }

        public void saveRelease(Release release) {
            releases.put(release.getId(), release);
        }

        public Template getTemplate(String templateId) {
            return templates.get(templateId);
        }

        public Release getRelease(String releaseId) {
            return releases.get(releaseId);
        }

        public Map<String, Release> getReleases() {
            return releases;
        }

        public StateMachine getStateMachine() {
            return StateMachine.getInstance();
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

    private static class Release {
        private String id;
        private String headline;
        private String body;
        private String contact;
        private Map<String, String> custom;
        private String templateId;
        private Set<String> tags;
        private State state;
        private List<Version> versions;
        private int nextVersionNumber;

        public Release(String id, String headline, String body, String contact, Map<String, String> custom, String templateId, Set<String> tags, State state) {
            this.id = id;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = custom == null ? new HashMap<>() : custom;
            this.templateId = templateId;
            this.tags = tags == null ? new HashSet<>() : tags;
            this.state = state;
            this.versions = new ArrayList<>();
            this.nextVersionNumber = 0;
            snapshot();
        }

        public String getId() {
            return id;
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

        public String getTemplateId() {
            return templateId;
        }

        public Set<String> getTags() {
            return tags;
        }

        public State getState() {
            return state;
        }

        public List<Version> getVersions() {
            return versions;
        }

        public void snapshot() {
            Version version = new Version(
                    ++nextVersionNumber,
                    headline,
                    body,
                    contact,
                    new HashMap<>(custom)
            );
            versions.add(version);
        }
    }

    private static class Version {
        private int number;
        private String headline;
        private String body;
        private String contact;
        private Map<String, String> customCopy;

        public Version(int number, String headline, String body, String contact, Map<String, String> customCopy) {
            this.number = number;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customCopy = customCopy;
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

    private static class Validator {
        private Validator() {}

        public static void validateFields(String headline, String body, String contact) {
            validateHeadline(headline);
            validateBody(body);
            validateContact(contact);
        }

        public static void validateHeadline(String headline) {
            if (headline == null || headline.isBlank()) {
                throw new IllegalArgumentException("Headline cannot be null or blank");
            }
        }

        public static void validateBody(String body) {
            if (body == null || body.isBlank()) {
                throw new IllegalArgumentException("Body cannot be null or blank");
            }
        }

        public static void validateContact(String contact) {
            if (contact == null || contact.isBlank()) {
                throw new IllegalArgumentException("Contact cannot be null or blank");
            }
        }
    }

    private static class PlaceholderEngine {
        private PlaceholderEngine() {}

        public static String render(String templateText, Release release) {
            String result = templateText;
            result = result.replace("${headline}", release.getHeadline());
            result = result.replace("${body}", release.getBody());
            result = result.replace("${contact}", release.getContact());

            for (Map.Entry<String, String> entry : release.getCustom().entrySet()) {
                result = result.replace("${" + entry.getKey() + "}", entry.getValue());
            }
            return result;
        }
    }

    private static class State {
        public static final State DRAFT = new State("DRAFT", false);
        public static final State REVIEW = new State("REVIEW", false);
        public static final State PUBLISHED = new State("PUBLISHED", true);

        private final String name;
        private final boolean editable;

        private State(String name, boolean editable) {
            this.name = name;
            this.editable = editable;
        }

        @Override
        public String toString() {
            return name;
        }

        public boolean isEditable() {
            return editable;
        }
    }

    private static class StateMachine {
        private static final StateMachine INSTANCE = new StateMachine();

        private StateMachine() {}

        public static StateMachine getInstance() {
            return INSTANCE;
        }

        public void transition(String releaseId, State newState) {
            Release release = Store.getInstance().getRelease(releaseId);
            if (!canTransition(release.getState(), newState)) {
                throw new IllegalStateException("Cannot transition from " + release.getState() + " to " + newState);
            }
            release.state = newState;
        }

        private boolean canTransition(State currentState, State newState) {
            switch (currentState) {
                case DRAFT:
                    return newState.equals(State.REVIEW);
                case REVIEW:
                    return newState.equals(State.PUBLISHED);
                case PUBLISHED:
                    return false;
                default:
                    throw new UnsupportedOperationException();
            }
        }
    }
}