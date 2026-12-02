import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.HashSet;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testInitializationAndRendering() {
        String templateId = Main.apiCreateTemplate("DefaultTemplate", "{{headline}}\n\n{{body}}\n\nContact: {{contact}}\n\n{{extra}}");
        String customFieldKey = "extra";
        String customFieldValue = "Extra information";
        
        Map<String, String> customFields = new HashMap<>();
        customFields.put(customFieldKey, customFieldValue);

        String releaseId = Main.apiCreateRelease("Hello World", "This is the body of the release.", 
                                                  "Contact Information", customFields, templateId, 
                                                  Collections.singleton("announcement"));

        String renderedText = Main.apiRenderPlainText(releaseId);
        
        String expectedOutput = String.format("Hello World%n%nThis is the body of the release.%n%n" +
                                              "Contact: Contact Information%n%n" +
                                              "Extra information");
        assertEquals(expectedOutput, renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        String templateId = Main.apiCreateTemplate("DefaultTemplate", "{{headline}}\n\n{{body}}\n\n{{contact}}");
        String customFieldKey = "extra";
        String customFieldValue = "Extra information";
        
        Map<String, String> customFields = new HashMap<>();
        customFields.put(customFieldKey, customFieldValue);

        String releaseId = Main.apiCreateRelease("Hello World", "This is the body of the release.", 
                                                  "Contact Information", customFields, templateId, 
                                                  Collections.singleton("announcement"));
        List<Integer> versions = Main.apiGetVersionNumbers(releaseId);
        
        assertEquals(1, versions.size());

        Main.apiUpdateField(releaseId, "headline", "Hello Universe");

        versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versions.size());

        String expectedOutputAfterSubmit = String.format("Hello Universe%n%nThis is the body of the release.%n%n" +
                                                        "Contact: Contact Information");
        String renderedTextAfterSubmit = Main.apiRenderPlainText(releaseId);
        assertEquals(expectedOutputAfterSubmit, renderedTextAfterSubmit);

        String expectedOutputAfterPublish = String.format("Hello Universe%n%nThis is the body of the release.%n%n" +
                                                         "Contact: Contact Information");
        String renderedTextAfterPublish = Main.apiRenderPlainText(releaseId);
        
        assertEquals(expectedOutputAfterPublish, renderedTextAfterPublish);

        Main.apiSubmit(releaseId);
        String stateAfterSubmit = Main.apiGetState(releaseId);
        
        assertEquals("REVIEW", stateAfterSubmit);

        Main.apiPublish(releaseId);
        String stateAfterPublish = Main.apiGetState(releaseId);
        
        assertEquals("PUBLISHED", stateAfterPublish);

        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "body", "Trying to update in published state"));
        assertThrows(IllegalStateException.class, () -> Main.transitionState(releaseId, Main.State.REVIEW));

    }

    @Test
    public void testAudienceTagSearchSemantics() {
        String templateId = Main.apiCreateTemplate("DefaultTemplate", "{{headline}}\n\n{{body}}\n\n{{contact}}");
        String customFieldKey = "extra";
        String customFieldValue = "Extra information";
        
        Map<String, String> customFields = new HashMap<>();
        customFields.put(customFieldKey, customFieldValue);

        String releaseIdOne = Main.apiCreateRelease("Hello World", "This is the body of the release.", 
                                                   "Contact Information", customFields, templateId, 
                                                   new HashSet<>(Arrays.asList("announcement", "breaking news")));

        String releaseIdTwo = Main.apiCreateRelease("Another Title", "Another Body of the release.", 
                                                   "Another Contact", customFields, templateId, 
                                                   new HashSet<>(Arrays.asList("announcement")));


        List<String> matchedReleasesOr = Main.apiSearchByAudience(Collections.singleton("announcement"), false);

        List<String> matchedReleasesOrExpectation = Arrays.asList(releaseIdOne, releaseIdTwo);
        matchedReleasesOrExpectation.sort(String::compareTo);
        matchedReleasesOr.sort(String::compareTo);
        
        assertEquals(matchedReleasesOrExpectation, matchedReleasesOr);

        List<String> matchedReleasesAnd = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("announcement", "breaking news")), true);

        List<String> matchedReleasesAndExpectation = Arrays.asList(releaseIdOne);
        matchedReleasesAndExpectation.sort(String::compareTo);
        matchedReleasesAnd.sort(String::compareTo);
        
        assertEquals(matchedReleasesAndExpectation, matchedReleasesAnd);
    }
}