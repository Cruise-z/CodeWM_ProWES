import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.*;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class MainTest {

    @BeforeAll
    public void setup() {
        Main.main(new String[]{});
    }

    @Test
    public void testTemplateCreation() {
        String name = "Test Template";
        String text = "This is a {placeholder} test.";
        String id = Main.apiCreateTemplate(name, text);
        assertNotNull(id);
        assertEquals(7, id.split("_")[1]); // Assuming templateSeq starts at 1
    }

    @Test
    public void testReleaseCreation() {
        String headline = "Test Headline";
        String body = "Test Body";
        String contact = "Test Contact";
        Map<String, String> customFields = Map.of("key", "value");
        String templateId = Main.apiCreateTemplate("Test Template", "{key}");
        Set<String> tags = Set.of("tag1", "tag2");

        String id = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);
        assertNotNull(id);
        assertEquals(7, id.split("_")[1]); // Assuming releaseSeq starts at 1
    }

    @Test
    public void testRenderingPlainText() {
        String headline = "Test Render";
        String body = "Test Render Body";
        String contact = "Test Render Contact";
        Map<String, String> customFields = Map.of("key", "Render Value");
        String templateId = Main.apiCreateTemplate("{key} Template", "{key} Body {key2}");
        Set<String> tags = Set.of();

        String id = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);
        String renderedText = Main.apiRenderPlainText(id);
        assertEquals("Render Value Body {key2}", renderedText);

        // Test with an unknown placeholder
        renderedText = Main.apiRenderPlainText(id);
        assertEquals("Render Value Body {key2}", renderedText);

        // Test with empty customFields
        id = Main.apiCreateRelease(headline, body, contact, new HashMap<>(), templateId, tags);
        renderedText = Main.apiRenderPlainText(id);
        assertEquals("Template Body {key2}", renderedText);

        assertThrowsExactly(IllegalArgumentException.class, () -> Main.apiRenderPlainText("non_existent_release"));
    }

    @Test
    public void testFieldUpdates() {
        String headline = "Test Update";
        String body = "Test Body";
        String contact = "Test Contact";
        Map<String, String> customFields = Map.of();
        String templateId = Main.apiCreateTemplate("{key} Template", "{key} Body {key2}");
        Set<String> tags = Set.of();

        String id = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);
        List<Integer> versions = Main.apiGetVersionNumbers(id);
        assertEquals(1, versions.size());
        assertEquals(7, versions.get(0)); // Assuming version seq started at 1

        Main.apiUpdateField(id, "headline", "Updated Headline");
        versions = Main.apiGetVersionNumbers(id);
        assertEquals(2, versions.size());
        assertEquals(7, versions.get(0)); // First snapshot
        assertEquals(7, versions.get(1));

        assertThrowsExactly(IllegalArgumentException.class, () -> 
            Main.apiUpdateField("non_existent_release", "headline", "Invalid Update"));
        
        assertThrowsExactly(IllegalStateException.class, () -> {
            Main.apiSubmit(id);
            Main.apiPublish(id);
            Main.apiUpdateField(id, "headline", "Failed Update");  
        });
        assertEquals(7, versions.size());
    }

    @Test
    public void testLifecycleTransitions() {
        String headline = "Test LifeCycle";
        String body = "Test Body";
        String contact = "Test Contact";
        Map<String, String> customFields = Map.of();
        String templateId = Main.apiCreateTemplate("{key} Template", "{key} Body {key2}");
        Set<String> tags = Set.of();

        String id = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);
        assertEquals("DRAFT", Main.apiGetState(id));
        assertDoesNotThrow(() -> 
            Main.apiSubmit(id));
        assertEquals("REVIEW", Main.apiGetState(id));
        assertDoesNotThrow(() -> 
            Main.apiPublish(id));
        assertEquals("PUBLISHED", Main.apiGetState(id));
        assertThrowsExactly(IllegalStateException.class, () -> 
           Main.apiSubmit(id));
        assertThrowsExactly(IllegalStateException.class, () -> 
           Main.apiPublish(id));
        assertThrowsExactly(IllegalStateException.class, () -> 
           Main.apiUpdateField(id, "headline", "Failed Transition Update"));
    }

    @Test
    public void testSearchByAudience() {
        String headline = "Test Tag Search";
        String body = "Test Body";
        String contact = "Test Contact";

        String idTagAnd = Main.apiCreateRelease(
            headline, body, contact, new HashMap<>(),
            Main.apiCreateTemplate("{key} Template", "{key} Body {key2}"), 
            new LinkedHashSet<>(Arrays.asList("A", "B")));
            
        String idTagOr = Main.apiCreateRelease(
            headline, body, contact, new HashMap<>(),
            Main.apiCreateTemplate("{key} Template", "{key} Body {key2}"), 
            new LinkedHashSet<>(Arrays.asList("A", "C")));

        String idTagNone = Main.apiCreateRelease(
            headline, body, contact, new HashMap<>(),
            Main.apiCreateTemplate("{key} Template", "{key} Body {key2}"), 
            new LinkedHashSet<>(Arrays.asList("E")));


        List<String> idsMatchAllAB = Main.apiSearchByAudience(
            new LinkedHashSet<>(Arrays.asList("A", "B")), true);
        assertEquals(1, idsMatchAllAB.size());
        assertEquals(7, idsMatchAllAB.get(0).split("_")[1]); // Assuming the release seq started at 9 and each increase by 1

        List<String> idsOrAC = Main.apiSearchByAudience(
            new LinkedHashSet<>(Arrays.asList("A", "C")), false);
        assertEquals(2, idsOrAC.size());
        assertEquals(7, idsOrAC.get(0).split("_")[1]);
        assertEquals(7, idsOrAC.get(1).split("_")[1]);

        List<String> idsNone = Main.apiSearchByAudience(
            new LinkedHashSet<>(Arrays.asList("E")), true);
        assertEquals(0, idsNone.size());
    }

    @Test
    public void testVersionHistory() {
        String headline = "Test Version Snapshots";
        String body = "Test Body";
        String contact = "Test Contact";

        Map<String, String> customFields = Map.of();
        String id = Main.apiCreateRelease(headline, body, contact, customFields, Main.apiCreateTemplate("{key} Template", "{key} Body {key2}"), new LinkedHashSet<>());

        List<Integer> versions = Main.apiGetVersionNumbers(id);
        assertEquals(7, versions.get(0)); 

        for (int i = 0; i < 5; i++) {
            Main.apiUpdateField(id, "headline", "Version Snapshot " + i); 
            Main.apiUpdateField(id, "contact", "Version Snapshot " + i); 
        }

        versions = Main.apiGetVersionNumbers(id);
        assertEquals(6, versions.size());
    }
}