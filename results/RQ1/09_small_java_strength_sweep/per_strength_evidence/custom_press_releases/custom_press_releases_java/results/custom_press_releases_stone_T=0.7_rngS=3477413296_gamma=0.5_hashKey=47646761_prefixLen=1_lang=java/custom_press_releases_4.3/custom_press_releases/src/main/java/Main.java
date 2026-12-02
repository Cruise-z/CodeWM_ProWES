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
                template.id, 
                headline, 
                body, 
                contact, 
                customFields, 
                tags);
        store.createRelease(release);
        return release.id;
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = store.getRelease(releaseId);
        Template template = store.getTemplate(release.templateId);
        return PlaceholderEngine.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        store.updateReleaseField(releaseId, fieldKey, newValue);
        store.getRelease(releaseId).snapshot();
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
            release.snapshot(); // Create an initial snapshot
            releases.put(release.id, release);
            return release.id;
        }

        public Template getTemplate(String templateId) {
            return templates.getOrDefault(templateId, null);
        }

        public Release getRelease(String releaseId) {
            return releases.getOrDefault(releaseId, null);
        }

        public void updateReleaseField(String releaseId, String fieldKey, String newValue) {
            Release release = releases.get(releaseId);
            if (release == null) {
                throw new IllegalArgumentException("Release not found with ID: " + releaseId);
            }
            switch (fieldKey) {
                case "headline" -> release.headline = newValue;
                case "body" -> release.body = newValue;
                case "contact" -> release.contact = newValue;
                default -> release.custom.put(fieldKey, newValue);
            }
            Validator.validateFields(release.headline, release.body, release.contact);
        }

        public void changeState(String releaseId, State targetState) {
            Release release = releases.get(releaseId);
            if (release == null) {
                throw new IllegalArgumentException("Release not found with ID: " + releaseId);
            }
            release.transitionTo(targetState);
        }

        public List<String> searchReleases(Set<String> tags, boolean matchAll) {
            if (tags.isEmpty()) {
                return new ArrayList<>(releases.keySet());
            }

            List<String> matchedIds = new ArrayList<>();
            for (Release release : releases.values()) {
                if ((matchAll && tags.containsAll(release.tags)) || (!matchAll && !Collections.disjoint(release.tags, tags))) {
                    matchedIds.add(release.id);
                }
            }
            return matchedIds;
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

        public Release(
                String id, 
                String templateId, 
                String headline, 
                String body, 
                String contact, 
                Map<String, String> customFields, 
                Set<String> tags) {
            this.id = id;
            this.templateId = templateId;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = new HashMap<>();
            if (customFields != null) {
                this.custom.putAll(customFields);
            }
            this.tags = new LinkedHashSet<>(tags != null ? tags : Collections.emptyList());
            this.state = State.DRAFT;
            this.versions = new ArrayList<>();
            this.nextVersionNumber = 1;
        }

        public void snapshot() {
            Version version = new Version(
                    nextVersionNumber++, 
                    headline, 
                    body, 
                    contact, 
                    new HashMap<>(this.custom)
            );
            versions.add(version);
        }

        public List<Integer> getVersionNumbers() {
            List<Integer> versionNumbers = new ArrayList<>();
            for (Version version : versions) {
                versionNumbers.add(version.number);
            }
            return versionNumbers;
        }

        public void transitionTo(State targetState) {
            switch (state) {
                case DRAFT:
                    if (targetState == State.REVIEW) {
                        state = State.REVIEW;
                        return;
                    }
                    break;
                case REVIEW:
                    if (targetState == State.PUBLISHED) {
                        state = State.PUBLISHED;
                        return;
                    }
                    break;
                case PUBLISHED:
                    throw new IllegalStateException("Published press release cannot change state.");
                default:
                    throw new IllegalStateException("Invalid release state: " + state);
            }
            throw new IllegalArgumentException("Invalid state transition requested: " + state + " -> " + targetState);
        }
    }

    private static class Version {
        private final int number;
        private final String headline;
        private final String body;
        private final String contact;
        private final Map<String, String> customCopy;

        public Version(int number, String headline, String body, String contact, Map<String, String> customFields) {
            this.number = number;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customCopy = new HashMap<>();
            if (customFields != null) {
                this.customCopy.putAll(customFields);
            }
        }
    }

    private static class PlaceholderEngine {
        public static String render(String templateText, Release release) {
            String renderedText = templateText;
            renderedText = renderedText.replace("{headline}", release.headline);
            renderedText = renderedText.replace("{body}", release.body);
            renderedText = renderedText.replace("{contact}", release.contact);
            for (Map.Entry<String, String> customEntry : release.custom.entrySet()) {
                renderedText = renderedText.replace("{" + customEntry.getKey() + "}", customEntry.getValue());
            }
            return renderedText;
        }
    }

    private static class Validator {
        public static void validateFields(String headline, String body, String contact) {
            if (headline == null || headline.isBlank()) {
                throw new IllegalArgumentException("Headline cannot be null or empty.");
            }
            if (body == null || body.isBlank()) {
                throw new IllegalArgumentException("Body cannot be null or empty.");
            }
            if (contact == null || contact.isBlank()) {
                throw new IllegalArgumentException("Contact details cannot be null or empty.");
            }
            // Add more validation logic here if needed
        }
    }

    private enum State {
        DRAFT,
        REVIEW,
        PUBLISHED
    }

}

// src/test/java/MainTest.java
public class MainTest {

    @Test
    public void testInitialization() {
        Main main = new Main(); // This does nothing as the reset is in static block
    }

    @Test
    public void testTemplateCreation() {
        String name = "Test Template";
        String text = "{headline}\n{body}\nContact: {contact}\n{custom_field}";
        String templateId = Main.apiCreateTemplate(name, text);
        assertNotNull(templateId);
        assertEquals(1, Integer.parseInt(templateId));
    }

    @Test
    public void testReleaseLifeCycle() {
        String headline = "Test Headline";
        String body = "Test Body";
        String contact = "Test Contact";
        Map<String, String> customFields = new HashMap<>();
        customFields.put("custom_field", "Custom Value");
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}");
        Set<String> tags = new HashSet<>(Arrays.asList("TagA", "TagB"));
        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);
        assertNotNull(releaseId);

        assertEquals("DRAFT", Main.apiGetState(releaseId));
        List<Integer> versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(1, versions.size());
        assertEquals(1, versions.get(0).intValue());

        assertThrows(IllegalStateException.class, new Executable() {
            @Override
            public void execute() throws Throwable {
                Main.apiPublish(releaseId);  // Invalid direct transition from DRAFT to PUBLISHED
            }
        });
        assertThrows(IllegalStateException.class, new Executable() {
            @Override
            public void execute() throws Throwable {
                Main.apiUpdateField(releaseId, "headline", "Updated Test Headline");
            }
        }); // Updates not allowed in PUBLISHED state
        
        assertEquals("DRAFT", Main.apiGetState(releaseId));
        versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(1, versions.size());
        assertEquals(1, versions.get(0).intValue());

        Main.apiSubmit(releaseId);  // Submit to REVIEW
        assertEquals("REVIEW", Main.apiGetState(releaseId));
        versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(1, versions.size());
        assertEquals(1, versions.get(0).intValue());

        assertDoesNotThrow(new Executable() {
            @Override
            public void execute() throws Throwable {
                Main.apiUpdateField(releaseId, "headline", "Updated Test Headline");
            }
        }); // Updates are allowed in REVIEW state
        
        versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versions.size());
        assertEquals(2, versions.get(0).intValue());
        
        assertEquals("REVIEW", Main.apiGetState(releaseId));
        assertDoesNotThrow(new Executable() {
            @Override
            public void execute() throws Throwable {
                Main.apiPublish(releaseId);  // Publish from REVIEW
            }
        });
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));
        versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versions.size());
    }

    @Test
    public void testRenderingAndUpdatingField() {
        String headline = "Test Headline";
        String body = "Test Body";
        String contact = "Test Contact";
        Map<String, String> customFields = new HashMap<>();
        customFields.put("custom_field", "Custom Value");
        String templateId = Main.apiCreateTemplate(
            "Test Template", 
            "# {headline}\n\n{custom_field} - {body} - {unknown_placeholder}\nContact: {contact}\n"
            );

        Set<String> tags = new HashSet<>(Arrays.asList("TagA", "TagB", "TagC"));
        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);
        assertNotNull(releaseId);

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("# Test Headline\n\nCustom Value - Test Body - {unknown_placeholder}\nContact: Test Contact\n", renderedText);

        assertDoesNotThrow(() -> Main.apiUpdateField(releaseId, "headline", "Updated Test Headline"));
        renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("# Updated Test Headline\n\nCustom Value - Test Body - {unknown_placeholder}\nContact: Test Contact\n", renderedText);

        assertDoesNotThrow(() -> Main.apiUpdateField(releaseId, "contact", "Updated Test Contact"));
        renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("# Updated Test Headline\n\nCustom Value - Test Body - {unknown_placeholder}\nContact: Updated Test Contact\n", renderedText);

        assertDoesNotThrow(() -> Main.apiUpdateField(releaseId, "new_custom_field", "Value for new custom field"));
        renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("# Updated Test Headline\n\nCustom Value - Test Body - {unknown_placeholder}\nContact: Updated Test Contact\n", renderedText);

        assertDoesNotThrow(() -> Main.apiUpdateField(releaseId, "body", "Updated Test Body"));
        renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("# Updated Test Headline\n\nCustom Value - Updated Test Body - {unknown_placeholder}\nContact: Updated Test Contact\n", renderedText);

        // Verify version history
        List<Integer> versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(4, versions.size());
    }

    @Test
    public void testSearchByAudience() {
        String headline = "Test Headline";
        String body = "Test Body";
        String contact = "Test Contact";

        String templateId = Main.apiCreateTemplate(
            "Test Template",
            "# {headline}\n\n{custom_field} - {body}\nContact: {contact}\n"
            );

        Set<String> tagsRelease1 = new HashSet<>(Arrays.asList("TagA", "TagB", "TagC"));
        String release1Id = Main.apiCreateRelease(headline, body, contact, null, templateId, tagsRelease1);

        Set<String> tagsRelease2 = new HashSet<>(Arrays.asList("TagA", "TagX", "TagY"));
        String release2Id = Main.apiCreateRelease(headline, body, contact, null, templateId, tagsRelease2);
            
        List<String> matchedIds;

        matchedIds = Main.apiSearchByAudience(tagsRelease1, false /*OR Search*/);
        assertEquals(2, matchedIds.size());
        assertTrue(matchedIds.contains(release1Id));
        assertTrue(matchedIds.contains(release2Id));
        assertEquals(Arrays.asList("2", "1"), matchedIds);  // Deterministic order

        matchedIds = Main.apiSearchByAudience(tagsRelease1, true /*AND Search*/);
        assertEquals(0, matchedIds.size());
    }
}