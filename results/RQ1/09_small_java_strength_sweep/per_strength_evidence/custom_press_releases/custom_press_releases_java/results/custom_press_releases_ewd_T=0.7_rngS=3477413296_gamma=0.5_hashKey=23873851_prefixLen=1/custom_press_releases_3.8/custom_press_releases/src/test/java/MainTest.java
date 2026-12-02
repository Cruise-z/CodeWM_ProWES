import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {
    @Test
    public void testBootstrapAndRendering() {
        Main.main(new String[]{});
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}: {body} - Contact {contact}");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact",
                                               Map.of("extraField", "Extra Value"),
                                               templateId, Set.of("testTag"));
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Test Headline: Test Body - Contact Test Contact", renderedText);

        Main.apiUpdateField(releaseId, "contact", "Updated Contact");
        String updatedRenderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Test Headline: Test Body - Contact Updated Contact", updatedRenderedText);

        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");
    }

    @Test
    public void testLifecycleAndVersioning() {
        Main.main(new String[]{});
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}: {body} - Contact {contact}");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact",
                                               Map.of("extraField", "Extra Value"),
                                               templateId, Set.of("testTag"));
        Main.apiSubmit(releaseId);
        Exception e = assertThrows(IllegalArgumentException.class, () -> Main.apiSubmit(releaseId));
        assertTrue(e.getMessage().contains("Invalid state transition: REVIEW->REVIEW"));

        Exception e2 = assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(releaseId));
        assertTrue(e2.getMessage().contains("Invalid state transition: REVIEW->PUBLISHED"));

        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);

        Exception e3 = assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "contact", "Updated Contact"));
        assertTrue(e3.getMessage().contains("Release is already published and cannot be modified"));

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());

        Main.apiUpdateField(releaseId, "extraField", "Updated Extra Value"); // This should throw an exception
        Exception e4 = assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "extraField", "Updated Extra Value"));
        assertTrue(e4.getMessage().contains("Release is already published and cannot be modified"));

        versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size()); // No new version created

        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        Main.main(new String[]{});
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}: {body} - Contact {contact}");

        String releaseId1 = Main.apiCreateRelease("Test Headline 1", "Test Body 1", "Test Contact 1",
                                               Map.of("extraField1", "Extra Value 1"),
                                               templateId, Set.of("testTag1"));

        String releaseId2 = Main.apiCreateRelease("Test Headline 2", "Test Body 2", "Test Contact 2",
                                               Map.of("extraField2", "Extra Value 2"),
                                               templateId, Set.of("testTag2"));

        String releaseId3 = Main.apiCreateRelease("Test Headline 3", "Test Body 3", "Test Contact 3",
                                               Map.of("extraField3", "Extra Value 3"),
                                               templateId, Set.of("testTag3"));

        List<String> result = Main.apiSearchByAudience(Set.of("testTag2"), false);
        assertEquals(2, result.size()); // releaseId2, releaseId1/2/3 because of OR

        result = Main.apiSearchByAudience(Set.of("testTag2"), true);
        assertEquals(1, result.size()); // releaseId2

        Main.apiSubmit(releaseId2);
        Main.apiSubmit(releaseId1);
        Main.apiSubmit(releaseId3);

        Main.apiPublish(releaseId2);

        result = Main.apiSearchByAudience(Set.of("testTag2"), false);
        assertEquals(2, result.size()); // releaseId2, releaseId1/2/3 because of OR

        result = Main.apiSearchByAudience(Set.of("testTag2"), true);
        assertEquals(1, result.size()); // releaseId2

        result = Main.apiSearchByAudience(Set.of("testTag2", "testTag3"), false);
        assertEquals(2, result.size()); // releaseId2, releaseId3 because of OR

        result = Main.apiSearchByAudience(Set.of("testTag2", "testTag3"), true);
        assertEquals(0, result.size()); // no release with both tags in DRAFT or REVIEW state
    }

    @Test
    public void testResetInMemoryStore() {
        Main.main(new String[]{});
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}: {body} - Contact {contact}");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact",
                                               Map.of("extraField", "Extra Value"),
                                               templateId, Set.of("testTag"));
        assertNotNull(Main.STORE.templates.get(templateId));
        assertNotNull(Main.STORE.releases.get(releaseId));

        Main.resetInMemoryStore();
        assertNull(Main.STORE.templates.get(templateId));
        assertNull(Main.STORE.releases.get(releaseId));
    }

    @Test
    public void testInvalidUpdatesInPublishedState() {
        Main.main(new String[]{});
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}: {body} - Contact {contact}");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact",
                                               Map.of("extraField", "Extra Value"),
                                               templateId, Set.of("testTag"));
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);

        Exception e = assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "contact", "Updated Contact"));
        assertTrue(e.getMessage().contains("Release is already published and cannot be modified"));

        Exception e2 = assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "extraField2", "Updated Extra Value"));
        assertTrue(e2.getMessage().contains("Release is already published and cannot be modified"));

        Exception e3 = assertThrows(IllegalArgumentException.class, () -> Main.apiSubmit(releaseId));
        assertTrue(e3.getMessage().contains("Invalid state transition: PUBLISHED->REVIEW"));

        Exception e4 = assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(releaseId));
        assertTrue(e4.getMessage().contains("Invalid state transition: PUBLISHED->PUBLISHED"));
    }
}