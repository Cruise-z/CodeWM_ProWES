
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    void setup() {
        Main.resetInMemoryStore();
    }

    @Test
    void testInitialization() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}");
        String releaseId = Main.apiCreateRelease("Test headline", "Test body", "Test contact", new HashMap<>(), templateId, Collections.singleton("TestTag"));
        assertEquals(0, Main.apiGetVersionNumbers(releaseId).size());
    }

    @Test
    void testLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}");
        String releaseId = Main.apiCreateRelease("Test headline", "Test body", "Test contact", new HashMap<>(), templateId, Collections.singleton("TestTag"));
        assertEquals(Main.State.DRAFT, Main.apiGetState(releaseId));
        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW, Main.apiGetState(releaseId));
        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED, Main.apiGetState(releaseId));
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "Updated headline"));
    }

    @Test
    void testVersionHistoryAndRendering() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}");
        String releaseId = Main.apiCreateRelease("Initial headline", "Initial body", "Test contact", new HashMap<>(), templateId, Collections.singleton("TestTag"));
        assertEquals("Initial headline\nInitial body", Main.apiRenderPlainText(releaseId));
        assertEquals(1, Main.apiGetVersionNumbers(releaseId).size());

        Main.apiUpdateField(releaseId, "headline", "Updated headline");
        assertEquals("Updated headline\nInitial body", Main.apiRenderPlainText(releaseId));
        assertEquals(2, Main.apiGetVersionNumbers(releaseId).size());
    }

    @Test
    void testSearchByAudience() {
        String tag1 = "tag1";
        String tag2 = "tag2";
        String tag3 = "tag3";
        
        String r1Id = Main.apiCreateRelease("Release with tag1", "Test body 1", "Test contact", new HashMap<>(), Main.apiCreateTemplate("Test Template 1", "{headline}\n{body}"), Collections.singleton(tag1));
        String r2Id = Main.apiCreateRelease("Release with tag1 and tag2", "Test body 2", "Test contact", new HashMap<>(), Main.apiCreateTemplate("Test Template 2", "{headline}\n{body}"), Set.of(tag1, tag2));
        String r3Id = Main.apiCreateRelease("Release with tag3", "Test body 3", "Test contact", new HashMap<>(), Main.apiCreateTemplate("Test Template 3", "{headline}\n{body}"), Collections.singleton(tag3));

        List<String> expectedOrSearch = List.of(r1Id, r2Id); 
        List<String> expectedAndSearch = List.of(r2Id); 
        assertEquals(expectedOrSearch, Main.apiSearchByAudience(Set.of(tag1, tag3), false));
        assertEquals(expectedAndSearch, Main.apiSearchByAudience(Set.of(tag1, tag3), true));
    }
}