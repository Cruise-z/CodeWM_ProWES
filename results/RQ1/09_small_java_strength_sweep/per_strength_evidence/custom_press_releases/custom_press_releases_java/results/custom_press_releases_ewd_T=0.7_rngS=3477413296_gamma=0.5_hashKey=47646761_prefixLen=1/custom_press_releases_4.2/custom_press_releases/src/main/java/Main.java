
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
            if ((newState == State.REVIEW && state != State.DRAFT) || newState == State.PUBLISHED && (state != State.DRAFT && state != State.REVIEW)) {
                throw new IllegalStateException("Invalid state transition");
            }
            state = newState;
            snapshot();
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

    static class PlaceholderEngine {
        private static final String PLACEHOLDER_PATTERN = "%\\{(\\w+)\\}";

        private PlaceholderEngine() {
            // Private to prevent instantiation
        }

        static String render(String templateText, Release release) {
            StringBuilder result = new StringBuilder();
            int startIndex = 0;

            for (int i = templateText.indexOf("{", startIndex); i >= 0; i = templateText.indexOf("{", startIndex)) {
                int endIndex = templateText.indexOf("}", i);

                if (endIndex == -1) break; // Invalid placeholder, break to avoid endless loop

                result.append(templateText.substring(startIndex, i));

                String key = templateText.substring(i + 1, endIndex);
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
                        if (release.custom.containsKey(key)) {
                            result.append(release.custom.get(key));
                        } else {
                            // Unknown placeholders are left unchanged
                            result.append(templateText.substring(i, endIndex + 1));
                        }
                        break;
                }
                startIndex = endIndex + 1;
            }
            result.append(templateText.substring(startIndex, templateText.length()));
            return result.toString();
        }
    }

    static class Validator {
        private static void validateNotEmpty(String fieldValue, String fieldName) {
            if (fieldValue == null || fieldValue.trim().isEmpty()) {
                throw new IllegalArgumentException(fieldName + " must not be empty.");
            }
        }

        private static void validateEmail(String fieldValue) {
            if (!fieldValue.contains("@")) { // Simplistic validation
                throw new IllegalArgumentException("Invalid email address.");
            }
        }

        private static void validateLength(String fieldValue, String fieldName, int maxLength) {
            if (fieldValue != null && fieldValue.length() > maxLength) {
                throw new IllegalArgumentException(fieldName + " must be no longer than " + maxLength + ".");
            }
        }

        private static void validateTags(Set<String> tags, boolean matchAll) {
            if (tags == null) return;

            if ((tags.isEmpty() && matchAll) || tags.isEmpty()) {
                throw new IllegalArgumentException("Tags must be provided when searching for matches with 'all' set to true.");
            }
        }

        private static void validateStateTransition(State currentState, State targetState) {
            if ((targetState == State.REVIEW && currentState != State.DRAFT)
                || (targetState == State.PUBLISHED && currentState != State.REVIEW)) {
                throw new IllegalArgumentException("Invalid state transition.");
            }
        }

        private static void validateIfFieldIsUpdated(Map<String, String> oldValues, Map<String, String> newValues, Set<String> keysToValidate) {
            for (String key : keysToValidate) {
                if (!Objects.equals(oldValues.get(key), newValues.get(key))) {
                    switch (key) {
                        case "headline" -> validateNotEmpty(newValues.get(key), "headline");
                        case "body" -> validateNotEmpty(newValues.get(key), "body");
                        case "contact" -> {
                            validateNotEmpty(newValues.get(key), "contact");
                            validateEmail(newValues.get(key));
                        }
                    }
                }
            }
        }

        private static void validateCustomFields(Release release) {
            if (release == null) return;

            for (Map.Entry<String, String> fieldEntry : release.custom.entrySet()) {
                switch (fieldEntry.getKey().toLowerCase(Locale.ENGLISH)) {
                    case "headline" -> validateNotEmpty(fieldEntry.getValue(), "headline");
                    case "body" -> validateNotEmpty(fieldEntry.getValue(), "body");
                    case "contact" -> {
                        validateNotEmpty(fieldEntry.getValue(), "contact");
                        validateEmail(fieldEntry.getValue());
                    }
                    default -> { /* Allow custom fields without predefined validation */ }
                }
            }
        }

        private static void validateStringLength(String fieldValue, String fieldName, int minLength, int maxLength) {
            if ((fieldValue != null && (fieldValue.length() < minLength || fieldValue.length() > maxLength))) {
                throw new IllegalArgumentException(fieldName + " must be between " + minLength + " and " + maxLength + " characters.");
            }
        }

        private static void validateIfFieldIsUpdatedWithSpecificConstraints(Map<String, String> oldValues, Map<String, String> newValues) {
            for (Map.Entry<String, String> newField : newValues.entrySet()) {
                switch (newField.getKey().toLowerCase(Locale.ENGLISH)) {
                    case "headline" -> validateStringLength(newField.getValue(), "headline", 5, 512);
                    case "body" -> validateStringLength(newField.getValue(), "body", 5, 2000);
                    case "contact" -> {
                        validateNotEmpty(newField.getValue(), "contact");
                        validateEmail(newField.getValue());
                    }
                }
            }
        }

        private static void validateInitialFields(Release release) {
            if (release == null) return;

            validateNotEmpty(release.headline, "headline");
            validateNotEmpty(release.body, "body");
            validateNotEmpty(release.contact, "contact");
            validateEmail(release.contact);
        }

        private static void validateSearchParameters(Set<String> tags, boolean matchAll) {
            if ((tags == null && matchAll) || tags.isEmpty()) {
                throw new IllegalArgumentException("Tags must be provided when searching for matches and matchAll is true.");
            }
        }

        private static void validateIfFieldIsUpdated(Map<String, String> oldValues, Map<String, String> newValues) {
            validateIfFieldIsUpdated(oldValues, newValues, Set.of("headline", "body", "contact"));
            validateIfFieldIsUpdatedWithSpecificConstraints(oldValues, newValues);
        }

        private static void validateInitialFieldsOnReleaseCreate(String headline, String body, String contact) {
            validateNotEmpty(headline, "headline");
            validateNotEmpty(body, "body");
            validateNotEmpty(contact, "contact");
            validateEmail(contact);
        }

        private static void validateStateTransitions(List<Version> versions, State targetState) {
            if (versions.isEmpty()) {
                throw new IllegalStateException("No previous states found to transition.");
            }
            Version latestVersion = versions.get(versions.size() - 1);
            validateStateTransition(latestVersion.getState(), targetState);
        }
    }

    static class State {
        enum StateType {
            DRAFT, REVIEW, PUBLISHED;

            @Override
            public String toString() {
                return super.name();
            }
        }

        private final StateType type;

        private State(StateType type) {
            if (type == null) {
                throw new IllegalArgumentException("State type cannot be null.");
            }
            this.type = type;
        }

        @Override
        public String toString() {
            return type.name();
        }

        private static State draft() {
            return new State(StateType.DRAFT);
        }

        private static State review() {
            return new State(StateType.REVIEW);
        }

        private static State published() {
            return new State(StateType.PUBLISHED);
        }
    }

    private static final Store store = new Store();

    static void main(String[] args) {
        store.reset();
        System.exit(0);
    }

    static void resetInMemoryStore() {
        store.reset();
    }

    static String apiCreateTemplate(String name, String templateText) {
        String id = store.nextTemplateId();
        Template template = new Template(id, name, templateText);
        store.templates.put(id, template);
        return id;
    }

    static String apiCreateRelease(
            String headline,
            String body,
            String contact,
            Map<String, String> customFields,
            String templateId,
            Set<String> tags) {
        Validator.validateInitialFieldsOnReleaseCreate(headline, body, contact);
        Validator.validateTags(tags, false);

        Template template = store.templates.getOrDefault(templateId, null);
        if (template == null) {
            throw new IllegalArgumentException("Template id is invalid.");
        }

        Release release = new Release(store.nextReleaseId(), template.id, headline, body, contact, customFields != null ? new HashMap<>(customFields) : new HashMap<>(), tags, State.draft());
        store.releases.put(release.id, release);
        return release.id;
    }

    static void apiUpdateField(
            String releaseId,
            Map<String, String> updatedFields) {
        Validator.validateIfFieldIsUpdated(updatedFields, updatedFields != null ? new HashMap<>(updatedFields) : new HashMap<>());

        Release release = store.releases.getOrDefault(releaseId, null);
        if (release == null) {
            throw new IllegalArgumentException("Release id is invalid.");
        }

        if (release.state.type != State.StateType.DRAFT && release.state.type != State.StateType.REVIEW) {
            throw new IllegalStateException("Cannot update release in its current state.");
        }

        updatedFields.forEach((key, newValue) -> {
            if ("headline".equals(key.toLowerCase(Locale.ENGLISH))) {
                release.headline = newValue;
            }
            if ("body".equals(key.toLowerCase(Locale.ENGLISH))) {
                release.body = newValue;
            }
            if ("contact".equals(key.toLowerCase(Locale.ENGLISH))) {
                release.contact = newValue;
            }
            release.custom.merge(key.toLowerCase(Locale.ENGLISH), newValue, (vOld, vNew) -> vNew);  // Overwrite existing values
        });
        release.snapshot(); // Create new version snapshot
    }

    static void apiSubmit(String releaseId) {
        Validator.validateIfFieldIsUpdated(store.releases.get(releaseId).custom, new HashMap<>(store.releases.get(releaseId).custom)); 

        Release release = store.releases.getOrDefault(releaseId, null);
        if (release == null) {
            throw new IllegalArgumentException("Release id is invalid.");
        }

        release.setState(State.review());
    }

    static void apiPublish(String releaseId) {
        Validator.validateIfFieldIsUpdated(store.releases.get(releaseId).custom, new HashMap<>(store.releases.get(releaseId).custom)); 

        Release release = store.releases.getOrDefault(releaseId, null);
        if (release == null) {
            throw new IllegalArgumentException("Release id is invalid.");
        }

        release.setState(State.published());
    }

    static String apiGetState(String releaseId) {
        Release release = store.releases.getOrDefault(releaseId, null);
        if (release == null) {
            throw new IllegalArgumentException("Release id is invalid.");
        }
        return release.state.type.toString();
    }

    static List<Integer> apiGetVersionNumbers(String releaseId) {
        Release release = store.releases.getOrDefault(releaseId, null);
        if (release == null) {
            throw new IllegalArgumentException("Release id is invalid.");
        }
        List<Integer> versions = release.versions.stream()
                .map(Version::getNumber)
                .toList();
        return versions;
    }

    static String apiSearchByAudience(
            Set<String> tags, boolean matchAll) {
        Validator.validateTags(tags, matchAll);

        List<String> matchingIds = store.releases.values().stream()
                .filter(release -> (matchAll ? release.tags.containsAll(tags) : release.tags.stream().anyMatch(tags::contains)))
                .map(Release::getId)
                .toList();

        return String.join(",", matchingIds);
    }

    static String apiRenderPlainText(String releaseId) {
        Release release = store.releases.getOrDefault(releaseId, null);
        Template template = store.templates.getOrDefault(release == null ? "" : release.templateId, null);

        if (release == null) {
            throw new IllegalArgumentException("Release id is invalid.");
        }
        if (template == null) {
            throw new IllegalArgumentException("Template associated with the release is invalid.");
        }

        return PlaceholderEngine.render(template.text, release);
    }
}

class MainTest {

    @Test
    void testInitialization() {
        Main.main(new String[]{});
    }

    @Test
    void testTemplateAndReleaseCreation() {
        Main.resetInMemoryStore();
        String templateId = Main.apiCreateTemplate("Test Template", "%{headline}\n%{body}");
        assertNotNull(templateId);

        Map<String, String> customFields = Map.of("custom_field", "Value", "contact", "test@example.com");
        String releaseId = Main.apiCreateRelease("Test Title", "Test Body", "test@example.com", customFields, templateId, Set.of("tech"));
        assertNotNull(releaseId);
        assertEquals("Test Title\nTest Body", Main.apiRenderPlainText(releaseId));
    }

    @Test
    void testLifecycleTransitions() {
        Main.resetInMemoryStore();
        String templateId = Main.apiCreateTemplate("Test Template", "%{headline}\n%{body}");
        assertNotNull(templateId);

        Map<String, String> customFields = Map.of("custom_field", "Value", "contact", "test@example.com");
        String releaseId = Main.apiCreateRelease("Test Title", "Test Body", "test@example.com", customFields, templateId, Set.of("tech"));
        assertNotNull(releaseId);
        assertEquals("Test Title\nTest Body", Main.apiRenderPlainText(releaseId));
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));
        assertThrowsExactly(IllegalArgumentException.class, () -> Main.apiSubmit(releaseId), "Submitting already in REVIEW state.");

        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));
        assertThrowsExactly(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, customFields), "Updates not allowed in PUBLISHED state.");
    }

    @Test
    void testVersionHistoryAndUpdates() {
        Main.resetInMemoryStore();
        String templateId = Main.apiCreateTemplate("Test Template", "%{headline}\n%{body}");
        assertNotNull(templateId);

        Map<String, String> customFields = Map.of("custom_field", "Value", "contact", "test@example.com");
        String releaseId = Main.apiCreateRelease("Test Title", "Test Body", "test@example.com", customFields, templateId, Set.of("tech"));
        assertNotNull(releaseId);
        assertEquals("Test Title\nTest Body", Main.apiRenderPlainText(releaseId));
        assertEquals(1, Main.apiGetVersionNumbers(releaseId).size());

        Map<String, String> updatedFields1 = Map.of("headline", "Updated Title");
        Main.apiUpdateField(releaseId, updatedFields1);
        assertEquals(2, Main.apiGetVersionNumbers(releaseId).size());

        Map<String, String> updatedFields2 = Map.of("custom_field", "Different Value");
        Main.apiUpdateField(releaseId, updatedFields2);
        assertEquals(3, Main.apiGetVersionNumbers(releaseId).size());
    }
}