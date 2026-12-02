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
        private final String id;
        private String headline;
        private String body;
        private String contact;
        private Map<String, String> custom;
        private final String templateId;
        private Set<String> tags;
        private State state;
        private List<Version> versions;
        private int nextVersionNumber;

        public Release(
                String id, 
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
            this.custom = custom;
            this.templateId = templateId;
            this.tags = tags;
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

        public void setTags(Set<String> tags) {
            this.tags = tags;
        }

        public State getState() {
            return state;
        }

        public List<Version> getVersions() {
            return versions;
        }

        public void setVersions(List<Version> versions) {
            this.versions = versions;
        }

        public void snapshot() {
            nextVersionNumber++;
            Version version = new Version(
                    nextVersionNumber, 
                    this.headline, 
                    this.body, 
                    this.contact, 
                    new HashMap<>(this.custom)
            );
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
            StringBuilder renderedText = new StringBuilder(templateText);
            // Replace placeholders
            String headline = release.getHeadline();
            String body = release.getBody();
            String contact = release.getContact();
            Map<String, String> custom = release.getCustom();

            replacePlaceholder(renderedText, "{{HEADLINE}}", headline);
            replacePlaceholder(renderedText, "{{BODY}}", body);
            replacePlaceholder(renderedText, "{{CONTACT}}", contact);
            custom.forEach((key, value) -> replacePlaceholder(renderedText, "{{" + key + "}}", value));

            return renderedText.toString();
        }

        private static void replacePlaceholder(StringBuilder renderedText, String placeholder, String replacement) {
            int index;
            while ((index = renderedText.indexOf(placeholder)) != -1) {
                renderedText.replace(index, index + placeholder.length(), replacement);
            }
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
            switch (release.getState()) {
                case DRAFT:
                    if (newState == State.REVIEW) {
                        release.setState(newState);
                    } else {
                        throw new IllegalStateException("Invalid transition from DRAFT to " + newState);
                    }
                    break;
                case REVIEW:
                    if (newState == State.PUBLISHED) {
                        release.setState(newState);
                    } else {
                        throw new IllegalStateException("Invalid transition from REVIEW to " + newState);
                    }
                    break;
                case PUBLISHED:
                    throw new IllegalStateException("Cannot transition from PUBLISHED to " + newState);
                default:
                    throw new IllegalStateException("Unknown state: " + release.getState());
            }
        }
    }

    public enum State {
        DRAFT(true),
        REVIEW(true),
        PUBLISHED(false);

        private final boolean editable;

        State(boolean editable) {
            this.editable = editable;
        }

        public boolean isEditable() {
            return editable;
        }

        @Override
        public String toString() {
            return super.toString();
        }
    }
}

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {
    @Test
    public void testBasicLifecycleAndRendering() {
        Main.resetInMemoryStore();
        String templateId = Main.apiCreateTemplate("Test Template", "{{HEADLINE}}\n{{BODY}}\nContact: {{CONTACT}}\nCustomField: {{CUSTOM_FIELD}}");
        String releaseId = Main.apiCreateRelease(
                "Test Headline", 
                "Test Body", 
                "Test Contact", 
                Collections.singletonMap("CUSTOM_FIELD", "Test Custom Value"), 
                templateId, 
                Collections.singleton("audienceA")
        );

        assertEquals(State.DRAFT.toString(), Main.apiGetState(releaseId));
        Main.apiSubmit(releaseId);
        assertEquals(State.REVIEW.toString(), Main.apiGetState(releaseId));
        Main.apiPublish(releaseId);
        assertEquals(State.PUBLISHED.toString(), Main.apiGetState(releaseId));

        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Updated Headline"));

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Test Headline\nTest Body\nContact: Test Contact\nCustomField: Test Custom Value", renderedText);
    }

    @Test
    public void testVersionHistory() {
        Main.resetInMemoryStore();
        String templateId = Main.apiCreateTemplate("Test Template", "{{HEADLINE}}\n{{BODY}}\nContact: {{CONTACT}}\nCustomField: {{CUSTOM_FIELD}}");
        String releaseId = Main.apiCreateRelease(
                "Initial Headline", 
                "Initial Body", 
                "Initial Contact", 
                Collections.singletonMap("CUSTOM_FIELD", "Initial Custom Value"), 
                templateId, 
                Collections.singleton("audienceA")
        );

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        List<Integer> versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versions.size());
        assertEquals(1, versions.get(0).intValue());
        assertEquals(2, versions.get(1).intValue());
        assertEquals(3, versions.get(2).intValue());
    }

    @Test
    public void testTagSearch() {
        Main.resetInMemoryStore();
        String templateId = Main.apiCreateTemplate("Test Template", "{{HEADLINE}}\n{{BODY}}\nContact: {{CONTACT}}\nCustomField: {{CUSTOM_FIELD}}");

        Main.apiCreateRelease(
                "Headline A", 
                "Body A", 
                "Contact A", 
                Collections.emptyMap(), 
                templateId, 
                new HashSet<>(Arrays.asList("audienceA", "audienceB"))
        );
        Main.apiCreateRelease(
                "Headline B", 
                "Body B", 
                "Contact B", 
                Collections.emptyMap(), 
                templateId, 
                new HashSet<>(Arrays.asList("audienceB", "audienceC"))
        );
        Main.apiCreateRelease(
                "Headline C", 
                "Body C", 
                "Contact C", 
                Collections.emptyMap(), 
                templateId, 
                new HashSet<>(Arrays.asList("audienceA"))
        );

        List<String> resultsAnd = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("audienceA", "audienceB")), true);
        assertEquals(1, resultsAnd.size());

        List<String> resultsOr = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("audienceA", "audienceB")), false);
        assertEquals(2, resultsOr.size());
    }
}