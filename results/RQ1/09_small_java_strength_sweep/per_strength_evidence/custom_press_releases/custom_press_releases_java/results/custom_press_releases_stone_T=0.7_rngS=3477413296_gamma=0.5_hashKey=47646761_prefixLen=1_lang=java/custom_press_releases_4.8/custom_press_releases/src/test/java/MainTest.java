import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @BeforeEach
    void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    void testDeterministicBootstrapAndRendering() {
        Main.main(new String[]{});
        Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}\nExtra: {extra}");
        
        String testHeadline = "Test Headline";
        String testBody = "Test Body";
        String testContact = "Test Contact";

        assertThrows(
            IllegalArgumentException.class, 
            () -> Main.apiCreateRelease(
                        testHeadline, 
                        testBody, 
                        testContact, 
                        null, 
                        "INVALID_TEMPLATE_ID",
                        Collections.singleton("TestTag")
                     )
        );
        
        String testTemplateID = Main.apiCreateTemplate(
            "Test Template", 
            "{headline}\n{body}\nContact: {contact}\nExtra: {extra}"
        );
        String testReleaseId = Main.apiCreateRelease(
            testHeadline, 
            testBody, 
            testContact, 
            Collections.singletonMap("extra", "Extra Info"),
            testTemplateID,
            Collections.singleton("TestTag")
        );
        assertEquals("Test Template", Main.store.getTemplate(testTemplateID).getName());
        assertEquals("Test Template", Main.store.getTemplate(testTemplateID).getText());
        assertEquals("DRAFT", Main.apiGetState(testReleaseId));
        assertEquals(1, Main.apiGetVersionNumbers(testReleaseId).size());

        assertEquals("Test Headline\nTest Body\nContact: Test Contact\nExtra: Extra Info", Main.apiRenderPlainText(testReleaseId));
    }

    @Test
    void testLifecycleAndUpdate() {
        String testTemplateID = Main.apiCreateTemplate(
            "Test Template", 
            "{headline}\n{body}\nContact: {contact}\nExtra: {extra}"
        );
        String testHeadline = "Test Headline";
        String testBody = "Test Body";
        String testContact = "Test Contact";

        String testReleaseId = Main.apiCreateRelease(
            testHeadline, 
            testBody, 
            testContact, 
            Collections.singletonMap("extra", "Extra Info"),
            testTemplateID,
            Collections.singleton("TestTag")
        );
        assertEquals("Test Template", Main.store.getTemplate(testTemplateID).getName());
        assertEquals("Test Template", Main.store.getTemplate(testTemplateID).getText());
        assertEquals("DRAFT", Main.apiGetState(testReleaseId));
        assertEquals(1, Main.apiGetVersionNumbers(testReleaseId).size());

        Main.apiUpdateField(testReleaseId, "headline", "Updated Test Headline");
        assertEquals("Updated Test Headline", Main.store.getRelease(testReleaseId).getHeadline());
        assertEquals(2, Main.apiGetVersionNumbers(testReleaseId).size());

        Main.apiSubmit(testReleaseId);
        assertEquals("REVIEW", Main.apiGetState(testReleaseId));
        assertThrows(
            IllegalArgumentException.class, 
            () -> Main.apiUpdateField(testReleaseId, "headline", "Will Not Be Set")
        );
        assertEquals("Updated Test Headline", Main.store.getRelease(testReleaseId).getHeadline());

        Main.apiPublish(testReleaseId);
        assertEquals("PUBLISHED", Main.apiGetState(testReleaseId));
        assertThrows(
            IllegalArgumentException.class, 
            () -> Main.apiUpdateField(testReleaseId, "headline", "Will Not Be Set")
        );
        assertEquals("Updated Test Headline", Main.store.getRelease(testReleaseId).getHeadline());
    }

    @Test
    void testSearch() {
        String testTemplateID = Main.apiCreateTemplate(
            "Test Template", 
            "{headline}\n{body}\nContact: {contact}\nExtra: {extra}"
        );
        String testHeadline = "Test Headline";
        String testBody = "Test Body";
        String testContact = "Test Contact";

        String testFirstReleaseId = Main.apiCreateRelease(
            testHeadline, 
            testBody, 
            testContact, 
            Collections.singletonMap("extra", "Extra Info"),
            testTemplateID,
            Collections.singleton("TestTag")
        );
        String testSecondReleaseId = Main.apiCreateRelease(
            testHeadline, 
            testBody, 
            testContact, 
            Collections.singletonMap("extra", "Extra Info"),
            testTemplateID,
            Collections.singleton("OtherTag")
        );
        String testThirdReleaseId = Main.apiCreateRelease(
            testHeadline, 
            testBody, 
            testContact, 
            Collections.singletonMap("extra", "Extra Info"),
            testTemplateID,
            new HashSet<>(Set.of("TestTag", "OtherTag"))
        );

        assertEquals(
            new HashSet<>(Collections.singleton(testThirdReleaseId)),
            new HashSet<>(Main.apiSearchByAudience(Collections.singleton("TestTag"), true))
        );
        assertEquals(
            new HashSet<>(Collections.singleton(testThirdReleaseId)),
            new HashSet<>(Main.apiSearchByAudience(Collections.singleton("OtherTag"), true))
        );
        assertEquals(
            new HashSet<>(Set.of(testThirdReleaseId, testFirstReleaseId)),
            new HashSet<>(Main.apiSearchByAudience(Collections.singleton("TestTag"), false))
        );
        assertEquals(
            new HashSet<>(Set.of(testThirdReleaseId, testSecondReleaseId)),
            new HashSet<>(Main.apiSearchByAudience(Collections.singleton("OtherTag"), false))
        );
        assertEquals(
            new HashSet<>(Set.of(testThirdReleaseId)),
            new HashSet<>(Main.apiSearchByAudience(Collections.unmodifiableSet(new HashSet<>(Set.of("TestTag", "OtherTag"))), true))
        );
        assertEquals(
            new HashSet<>(Set.of(testThirdReleaseId, testFirstReleaseId, testSecondReleaseId)),
            new HashSet<>(Main.apiSearchByAudience(Collections.unmodifiableSet(new HashSet<>(Set.of("TestTag", "OtherTag"))), false))
        );
    }
}