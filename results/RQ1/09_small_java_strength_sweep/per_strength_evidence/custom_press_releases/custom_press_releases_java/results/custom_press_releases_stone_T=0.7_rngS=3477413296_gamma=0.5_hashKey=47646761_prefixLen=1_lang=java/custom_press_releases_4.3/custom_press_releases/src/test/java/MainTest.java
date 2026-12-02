import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setup() {
        // Ensure the in-memory store is reset before each test
        Main.resetInMemoryStore();
    }

    @Test
    public void testTemplateCreation() {
        String name = "Test Template";
        String text = "{headline}\n{body}\nContact: {contact}\n{custom_field}";
        String templateId = Main.apiCreateTemplate(name, text);
        assertNotNull(templateId);
        assertEquals("1", templateId);  // Assuming the first template ID is '1'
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
        assertEquals(Collections.singletonList(1), versions);

        assertThrows(IllegalStateException.class, new Executable() {
            @Override
            public void execute() throws Throwable {
                Main.apiPublish(releaseId);  // Invalid direct transition from DRAFT to PUBLISHED
            }
        });
        assertThrows(IllegalArgumentException.class, new Executable() {
            @Override
            public void execute() throws Throwable {
                Main.apiUpdateField(releaseId, "headline", "");  // Invalid new headline
            }
        });
        assertThrows(IllegalArgumentException.class, new Executable() {
            @Override
            public void execute() throws Throwable {
                Main.apiUpdateField(releaseId, "contact", "");  // Invalid new contact
            }
        });
        assertThrows(IllegalArgumentException.class, new Executable() {
            @Override
            public void execute() throws Throwable {
                Main.apiUpdateField(releaseId, "contact", null);  // Null contact
            }
        });
        assertThrows(IllegalArgumentException.class, new Executable() {
            @Override
            public void execute() throws Throwable {
                Main.apiUpdateField(releaseId, "contact", "\t");  // Blank contact
            }
        });
        assertThrows(NullPointerException.class, new Executable() {
            @Override
            public void execute() throws Throwable {
                Main.apiUpdateField(null, "headline", "Updated Test Headline");
            }
        });
        assertThrows(NullPointerException.class, new Executable() {
            @Override
            public void execute() throws Throwable {
                Main.apiUpdateField(releaseId, null, "Updated Test Headline");
            }
        });
        assertThrows(NullPointerException.class, new Executable() {
            @Override
            public void execute() throws Throwable {
                Main.apiUpdateField(releaseId, "headline", null);
            }
        });
        assertThrows(NullPointerException.class, new Executable() {
            @Override
            public void execute() throws Throwable {
                Main.apiUpdateField(null, null, null);
            }
        });

        assertEquals("DRAFT", Main.apiGetState(releaseId));
        versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(Collections.singletonList(1), versions);

        Main.apiSubmit(releaseId);  // Submit to REVIEW
        assertEquals("REVIEW", Main.apiGetState(releaseId));
        versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(1, versions.size());
        assertEquals(Integer.valueOf(1), versions.get(0));

        assertDoesNotThrow(new Executable() {
            @Override
            public void execute() throws Throwable {
                Main.apiUpdateField(releaseId, "headline", "Updated Test Headline");
            }
        }); // Updates are allowed in REVIEW state
        
        versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versions.size());
        assertEquals(Integer.valueOf(2), versions.get(0));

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
        assertEquals(Arrays.asList(4, 3, 2, 1), versions);  // Latest versions are listed first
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