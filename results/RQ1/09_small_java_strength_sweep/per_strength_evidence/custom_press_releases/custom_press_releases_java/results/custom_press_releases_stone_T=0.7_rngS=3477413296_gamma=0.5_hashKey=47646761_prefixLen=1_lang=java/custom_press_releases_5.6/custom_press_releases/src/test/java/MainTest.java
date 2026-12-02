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

    private static final String VALID_HEADLINE = "Test Press Release Headline";
    private static final String VALID_BODY = "This is the body of the test press release.";
    private static final String VALID_CONTACT = "contact@example.com";
    private static final String VALID_TEMPLATE_NAME = "Test Template";

    private static final String INVALID_EMPTY_STRING = "";

    private static final String TAG1 = "audience:tech";
    private static final String TAG2 = "audience:business";

    private static final String PLACEHOLDER_TEMPLATE = "Hello {placeholder}";

    private static final String EXPECTED_RENDER_OUTPUT = VALID_HEADLINE + "\n" + VALID_BODY + "\n" + VALID_CONTACT;

    private String testTemplateId;
    private String testReleaseId;

    @BeforeAll
    public void setup() {
        Main.resetInMemoryStore();
        testTemplateId = Main.apiCreateTemplate(VALID_TEMPLATE_NAME, VALID_TEMPLATE_NAME);
        testReleaseId = Main.apiCreateRelease(VALID_HEADLINE, VALID_BODY, VALID_CONTACT, new HashMap<>(), testTemplateId, Set.of(TAG1, TAG2));
    }

    @Test
    public void testMainInitializesInMemoryStore() {
        assertNotNull(testTemplateId);
        assertNotNull(testReleaseId);
        assertEquals(1, Main.apiGetVersionNumbers(testReleaseId).size());
    }

    @Test
    public void testTemplateCreationFailsWithEmptyName() {
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateTemplate(INVALID_EMPTY_STRING, VALID_TEMPLATE_NAME));
    }

    @Test
    public void testTemplateCreationFailsWithEmptyText() {
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateTemplate(VALID_TEMPLATE_NAME, INVALID_EMPTY_STRING));
    }

    @Test
    public void testReleaseCreationFailsWithEmptyHeadline() {
        assertThrows(IllegalArgumentException.class, () -> 
                     Main.apiCreateRelease(
                         INVALID_EMPTY_STRING, VALID_BODY, VALID_CONTACT, new HashMap<>(), testTemplateId, Set.of()
                     )
                 ); 
    }

    @Test
    public void testReleaseCreationFailsWithEmptyBody() {
        assertThrows(IllegalArgumentException.class, () -> 
                     Main.apiCreateRelease(
                         VALID_HEADLINE, INVALID_EMPTY_STRING, VALID_CONTACT, new HashMap<>(), testTemplateId, Set.of()
                     )
                 ); 
    }

    @Test
    public void testReleaseCreationFailsWithEmptyContact() {
        assertThrows(IllegalArgumentException.class, () -> 
                     Main.apiCreateRelease(
                         VALID_HEADLINE, VALID_BODY, INVALID_EMPTY_STRING, new HashMap<>(), testTemplateId, Set.of()
                     )
                 ); 
    }

    @Test
    public void testRenderingPlainText() {
        assertEquals(EXPECTED_RENDER_OUTPUT, Main.apiRenderPlainText(testReleaseId));
    }

    @Test
    public void testPlaceholderSubstitution() {
        String testTemplateWithPlaceholderId = Main.apiCreateTemplate(
            PLACEHOLDER_TEMPLATE, "{name} {greeting}"
        );
        String testReleaseIdWithPlaceholder = Main.apiCreateRelease(
            PLACEHOLDER_TEMPLATE, "Hello", "", Map.of("name", "John", "greeting", "world"), 
            testTemplateWithPlaceholderId, Set.of()
        );
        assertEquals("John world", Main.apiRenderPlainText(testReleaseIdWithPlaceholder));
    }

    @Test
    public void testUnknownPlaceholdersNotReplaced() {
        String testTemplateWithPlaceholderId = Main.apiCreateTemplate(
            PLACEHOLDER_TEMPLATE, "{name} {unknown}"
        );
        String testReleaseIdWithPlaceholder = Main.apiCreateRelease(
            PLACEHOLDER_TEMPLATE, "Hello", "", Map.of("name", "John", "knownField", "world"), 
            testTemplateWithPlaceholderId, Set.of()
        );
        assertEquals("John {unknown}", Main.apiRenderPlainText(testReleaseIdWithPlaceholder));
    }

    @Test
    public void testLifecycleTransitions() {
        assertEquals("DRAFT", Main.apiGetState(testReleaseId));
        Main.apiSubmit(testReleaseId);
        assertEquals("REVIEW", Main.apiGetState(testReleaseId));
        Main.apiPublish(testReleaseId);
        assertEquals("PUBLISHED", Main.apiGetState(testReleaseId));
    }

    @Test
    public void testLifecycleTransitionsFailingInValidStateChanges() {
        assertThrows(IllegalStateException.class, () -> 
                     Main.apiSubmit("nonExistentId")
                 ); 
    }

    @Test
    public void testLifecycleTransitionsFailingInValidStateChangesWhenPublished() {
        assertThrows(IllegalStateException.class, () -> 
                     {
                        String testDraftReleaseId = Main.apiCreateRelease(
                            "Test Draft", 
                            "Test Body", 
                            "Test Contact", 
                            new HashMap<>(), 
                            testTemplateId, Set.of()
                         );
                         Main.apiPublish(testDraftReleaseId); 
                         Main.apiUpdateField(testDraftReleaseId, "headline", "Test Update");  
                     }
                 ); 
    }

    @Test
    public void testVersionHistorySnapshotsOnFieldUpdates() {
        assertEquals(List.of(1), Main.apiGetVersionNumbers(testReleaseId));
        Main.apiUpdateField(testReleaseId, "headline", "Updated Test Press Release Headline");
        assertEquals(List.of(1, 2), Main.apiGetVersionNumbers(testReleaseId));
    }

    @Test
    public void testSearchByAudienceWithTagMatchAllTrue() {
        List<String> matchingIds = Main.apiSearchByAudience(
            new HashSet(Arrays.asList(TAG1, TAG2)), true
        );
        assertEquals(List.of(testReleaseId), matchingIds);
        assertEquals(1, matchingIds.size());
    }

    @Test
    public void testSearchByAudienceWithTagMatchAllFalse() {
        List<String> matchingIds = Main.apiSearchByAudience(
            new HashSet(Arrays.asList(TAG2)), false
        );
        assertEquals(List.of(testReleaseId), matchingIds);
        assertEquals(1, matchingIds.size());
    }

    @Test
    public void testSearchByAudienceWithTagNoMatchesFalse() {
        List<String> matchingIds = Main.apiSearchByAudience(
            new HashSet(Arrays.asList("invalidTag")), false
        );
        assertEquals(List.of(), matchingIds);
        assertEquals(0, matchingIds.size());
    }

    @Test
    public void testSearchByAudienceWithTagNoMatchesTrue() {
        List<String> matchingIds = Main.apiSearchByAudience(
            new HashSet(Arrays.asList(TAG2, "invalidTag")), true
        );
        assertEquals(List.of(), matchingIds);
        assertEquals(0, matchingIds.size());
    }

    @Test
    public void testSearchByAudienceWithTagNoMatchesEmptyInputSet() {
        List<String> matchingIds = Main.apiSearchByAudience(
            new HashSet<>(), true
        );
        assertEquals(List.of(testReleaseId), matchingIds);
        assertEquals(1, matchingIds.size());
    }
}