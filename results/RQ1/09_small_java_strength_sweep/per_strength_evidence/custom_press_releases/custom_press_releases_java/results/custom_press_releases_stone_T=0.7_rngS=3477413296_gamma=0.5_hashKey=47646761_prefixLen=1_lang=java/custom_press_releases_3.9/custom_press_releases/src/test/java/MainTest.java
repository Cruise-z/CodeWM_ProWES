import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    void testInitializationAndRendering() {
        Main.main(new String[]{});
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}\nExtra: {extra}");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", Map.of("extra", "Extra Info"), templateId, new HashSet<>(Set.of("TagA")));
        assertEquals("Test Headline\nTest Body\nContact: Test Contact\nExtra: Extra Info", Main.apiRenderPlainText(releaseId));
    }

    @Test
    void testLifecycleTransitionsAndVersioning() {
        Main.main(new String[]{});
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}");
        String releaseId = Main.apiCreateRelease("Initial", "Content", "Test Contact", Map.of(), templateId, new HashSet<>());

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals("DRAFT", Main.apiGetState(releaseId));
        assertEquals(List.of(1, 2), Main.apiGetVersionNumbers(releaseId));

        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));
        assertThrowsExactly(IllegalStateException.class, (Executable) () -> Main.apiUpdateField(releaseId, "headline", "Invalid Update"));
        assertEquals(List.of(1, 2), Main.apiGetVersionNumbers(releaseId));

        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));
        assertThrowsExactly(IllegalStateException.class, (Executable) () -> Main.apiSubmit(releaseId));
    }

    @Test
    void testSearchByAudience() {
        Main.main(new String[]{});
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}");
        String release1 = Main.apiCreateRelease("Test 1", "", "Test Contact 1", Map.of(), templateId, new HashSet<>(Set.of("TagA", "TagB")));
        String release2 = Main.apiCreateRelease("Test 2", "", "Test Contact 2", Map.of(), templateId, new HashSet<>(Set.of("TagA")));
        String release3 = Main.apiCreateRelease("Test 3", "", "Test Contact 3", Map.of(), templateId, new HashSet<>(Set.of("TagC")));
        String release4 = Main.apiCreateRelease("Test 4", "", "Test Contact 4", Map.of(), templateId, new HashSet<>());

        assertEquals(List.of(release1, release2), Main.apiSearchByAudience(new HashSet<>(Set.of("TagA")), false));
        assertEquals(List.of(release1), Main.apiSearchByAudience(new HashSet<>(Set.of("TagA", "TagB")), true));
        assertEquals(List.of(release3), Main.apiSearchByAudience(new HashSet<>(Set.of("TagC")), true));
        assertEquals(List.of(release1, release2, release3, release4), Main.apiSearchByAudience(Collections.emptySet(), false));
    }
}