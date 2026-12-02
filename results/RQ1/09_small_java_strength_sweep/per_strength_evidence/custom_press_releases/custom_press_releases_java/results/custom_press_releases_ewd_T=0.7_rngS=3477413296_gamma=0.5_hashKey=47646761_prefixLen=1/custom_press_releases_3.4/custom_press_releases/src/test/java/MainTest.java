
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    void testInitialization() {
        String templateId = Main.apiCreateTemplate("Template Name", "{headline}\n{body}\nContact: {contact}");
        assertNotNull(templateId);

        String releaseId = Main.apiCreateRelease(
            "Test Headline", 
            "Test Body", 
            "Test Contact", 
            new HashMap<>(), 
            templateId, 
            Collections.singleton("TagA")
        );
        assertNotNull(releaseId);

        assertEquals(0, Main.apiGetVersionNumbers(releaseId).size());
    }

    @Test
    void testLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate("Template Name", "{headline}\n{body}\nContact: {contact}");
        String releaseId = Main.apiCreateRelease(
            "Test Headline", 
            "Test Body", 
            "Test Contact", 
            new HashMap<>(), 
            templateId, 
            Collections.singleton("TagA")
        );

        assertEquals("DRAFT", Main.apiGetState(releaseId));
        assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(releaseId));
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "New Headline"));
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));
        assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    void testRenderingAndUpdates() {
        String templateId = Main.apiCreateTemplate(
            "Template Name", 
            "{headline}\n{body}\nContact: {contact}\nLocation: {location}"
        );
        String releaseId = Main.apiCreateRelease(
            "Test Headline", 
            "Test Body", 
            "Test Contact", 
            new HashMap<>(), 
            templateId, 
            Collections.singleton("TagA")
        );

        assertEquals("Test Headline\nTest Body\nContact: Test Contact\nLocation: {location}", Main.apiRenderPlainText(releaseId));
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals("Updated Headline\nTest Body\nContact: Test Contact\nLocation: {location}", Main.apiRenderPlainText(releaseId));
        assertEquals(2, Main.apiGetVersionNumbers(releaseId).size());

        Main.apiUpdateField(releaseId, "contact", "Updated Contact");
        assertEquals("Updated Headline\nTest Body\nContact: Updated Contact\nLocation: {location}", Main.apiRenderPlainText(releaseId));
        assertEquals(3, Main.apiGetVersionNumbers(releaseId).size());
    }

    @Test
    void testSearchByAudience() {
        String templateId = Main.apiCreateTemplate(
            "Template Name", 
            "{headline}\n{body}\nContact: {contact}\nLocation: {location}"
        );
        String releaseId1 = Main.apiCreateRelease(
            "Test Headline 1", 
            "Test Body 1", 
            "Test Contact 1", 
            new HashMap<>(), 
            templateId, 
            new HashSet<>(Arrays.asList("TagA", "TagB"))
        );
        String releaseId2 = Main.apiCreateRelease(
            "Test Headline 2", 
            "Test Body 2", 
            "Test Contact 2", 
            new HashMap<>(), 
            templateId, 
            new HashSet<>(Arrays.asList("TagA", "TagC"))
        );
        String releaseId3 = Main.apiCreateRelease(
            "Test Headline 3", 
            "Test Body 3", 
            "Test Contact 3", 
            new HashMap<>(), 
            templateId, 
            new HashSet<>(Arrays.asList("TagX"))
        );

        assertEquals(Arrays.asList(releaseId1, releaseId2), Main.apiSearchByAudience(Collections.singleton("TagA"), false));
        assertEquals(Arrays.asList(releaseId1), Main.apiSearchByAudience(new HashSet<>(Arrays.asList("TagA", "TagB")), true));
        assertEquals(Arrays.asList(releaseId2), Main.apiSearchByAudience(new HashSet<>(Arrays.asList("TagA", "TagC")), true));
        assertEquals(Arrays.asList(releaseId3), Main.apiSearchByAudience(Collections.singleton("TagX"), true));
        assertEquals(Arrays.asList(), Main.apiSearchByAudience(Collections.singleton("TagY"), true));
    }
}