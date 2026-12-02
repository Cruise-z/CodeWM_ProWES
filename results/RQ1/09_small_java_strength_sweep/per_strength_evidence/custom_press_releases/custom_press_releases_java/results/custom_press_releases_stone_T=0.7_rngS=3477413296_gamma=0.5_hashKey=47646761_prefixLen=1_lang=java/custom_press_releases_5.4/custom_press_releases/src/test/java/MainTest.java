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
        String text = "${body} - Contact us: ${contact}";
        String id = Main.apiCreateTemplate(name, text);
        assertNotNull(id);
        assertEquals(9, id.split("_")[1]);
    }

    @Test
    public void testReleaseCreation() {
        String name = "Test Template";
        String text = "${body} - Contact us: ${contact}";
        String tid = Main.apiCreateTemplate(name, text);
        String headline = "Test Headline";
        String body = "Test Body";
        String contact = "Test Contact";
        Map<String, String> custom = Map.of();
        Set<String> tags = new HashSet(Arrays.asList("tech"));

        String rid = Main.apiCreateRelease(headline, body, contact, custom, tid, tags);
        assertNotNull(rid);
        assertEquals(9, rid.split("_")[1]);

        List<Integer> versions = Main.apiGetVersionNumbers(rid);
        assertEquals(1, versions.size());
    }

    @Test
    public void testRendering() {
        String name = "Test Template";
        String text = "${body} - Contact us: ${contact}\nHeadline: ${headline}\nContact: ${phone}\nExtra: ${customExtra}";
        String tid = Main.apiCreateTemplate(name, text);
        String headline = "Test Headline";
        String body = "Test Body";
        String contact = "Test Contact";

        Map<String, String> custom = Map.of(
            "phone", "(+91)-9999999999",
            "customExtra", "Extra Info"
        );
        Set<String> tags = new HashSet(Arrays.asList("tech"));

        String rid = Main.apiCreateRelease(headline, body, contact, custom, tid, tags);
        assertNotNull(rid);

        String renderedText = Main.apiRenderPlainText(rid);
        assertEquals("Test Body - Contact us: (+91)-9999999999\nHeadline: Test Headline\nContact: ${phone}\nExtra: Extra Info", renderedText);

        renderedText = Main.apiUpdateField(rid, "phone", "(+91)-8888888888");
        renderedText = Main.apiUpdateField(rid, "headline", "Updated Test Headline");
        renderedText = Main.apiUpdateField(rid, "contact", "Test Contact updated");
        renderedText = Main.apiUpdateField(rid, "new-field", "new-value");

        renderedText = Main.apiRenderPlainText(rid);
        assertEquals("Test Body - Contact us: (+91)-8888888888\nHeadline: Updated Test Headline\nContact: ${phone}\nExtra: ${customExtra}", renderedText);

        List<Integer> versions = Main.apiGetVersionNumbers(rid);
        assertEquals(4, versions.size());
    }

    @Test
    public void testLifecycleTransitions() {
        String name = "Test Template";
        String text = "${body} - Contact us: ${contact}\nHeadline: ${headline}\nContact: ${phone}\nExtra: ${customExtra}";
        String tid = Main.apiCreateTemplate(name, text);
        String headline = "Test Headline";
        String body = "Test Body";
        String contact = "Test Contact";

        Map<String, String> custom = Map.of(
            "phone", "(+91)-9999999999",
            "customExtra", "Extra Info"
        );
        Set<String> tags = new HashSet(Arrays.asList("tech"));

        String rid = Main.apiCreateRelease(headline, body, contact, custom, tid, tags);
        assertNotNull(rid);

        assertEquals("DRAFT", Main.apiGetState(rid));
        assertThrowsExactly(IllegalStateException.class, () -> Main.apiPublish(rid),
            "Release is in incorrect state for submission: DRAFT. Must be REVIEW");

        Main.apiSubmit(rid);
        assertEquals("REVIEW", Main.apiGetState(rid));
        Main.apiPublish(rid);
        assertEquals("PUBLISHED", Main.apiGetState(rid));

        assertThrowsExactly(IllegalStateException.class, () -> Main.apiUpdateField(rid, "headline", "Invalid Update"),
                "Fields of published release cannot be changed.");
    }

    @Test
    public void testSearchByAudienceAnd() {
        String name = "Test Template 1";
        String text = "${body} - Contact us: ${contact}\nHeadline: ${headline}\nContact: ${phone}\nExtra: ${customExtra}";
        String tid = Main.apiCreateTemplate(name, text);
        String headline = "Test Headline 1";
        String body = "Test Body 1";
        String contact = "Test Contact 1";

        Map<String, String> custom = Map.of(
            "phone", "(+91)-9999999999",
            "customExtra", "Extra Info"
        );
        Set<String> tags = new HashSet(Arrays.asList("tech"));

        String rid1 = Main.apiCreateRelease(headline, body, contact, custom, tid, tags);
        assertNotNull(rid1);

        name = "Test Template 2";
        tid = Main.apiCreateTemplate(name, text);
        headline = "Test Headline 2";
        body = "Test Body 2";
        contact = "Test Contact 2";

        custom = Map.of(
            "phone", "(+91)-8888888888",
            "customExtra", "Extra Info"
        );
        tags = new HashSet(Arrays.asList("tech"));

        String rid2 = Main.apiCreateRelease(headline, body, contact, custom, tid, tags);
        assertNotNull(rid2);
        List<String> ids = Main.apiSearchByAudience(tags, true);
        assertEquals(2, ids.size());
    }

    @Test
    public void testSearchByAudienceOr() {
        String name = "Test Template 1";
        String text = "${body} - Contact us: ${contact}\nHeadline: ${headline}\nContact: ${phone}\nExtra: ${customExtra}";
        String tid = Main.apiCreateTemplate(name, text);
        String headline = "Test Headline 1";
        String body = "Test Body 1";
        String contact = "Test Contact 1";

        Map<String, String> custom = Map.of(
            "phone", "(+91)-9999999999",
            "customExtra", "Extra Info"
        );
        Set<String> tags = new HashSet(Arrays.asList("tech"));

        String rid1 = Main.apiCreateRelease(headline, body, contact, custom, tid, tags);
        assertNotNull(rid1);

        name = "Test Template 2";
        tid = Main.apiCreateTemplate(name, text);
        headline = "Test Headline 2";
        body = "Test Body 2";
        contact = "Test Contact 2";

        custom = Map.of(
            "phone", "(+91)-8888888888",
            "customExtra", "Extra Info"
        );
        tags = new HashSet(Arrays.asList("sports"));

        String rid2 = Main.apiCreateRelease(headline, body, contact, custom, tid, tags);
        assertNotNull(rid2);
        List<String> ids = Main.apiSearchByAudience(tags, false);

        assertEquals(2, ids.size());
    }

    @Test
    public void testSearchByAudienceEmptyFilters() {
        String name = "Test Template 1";
        String text = "${body} - Contact us: ${contact}\nHeadline: ${headline}\nContact: ${phone}\nExtra: ${customExtra}";
        String tid = Main.apiCreateTemplate(name, text);
        String headline = "Test Headline 1";
        String body = "Test Body 1";
        String contact = "Test Contact 1";

        Map<String, String> custom = Map.of(
            "phone", "(+91)-9999999999",
            "customExtra", "Extra Info"
        );
        Set<String> tags = new HashSet(Arrays.asList("tech"));

        String rid1 = Main.apiCreateRelease(headline, body, contact, custom, tid, tags);
        assertNotNull(rid1);

        name = "Test Template 2";
        tid = Main.apiCreateTemplate(name, text);
        headline = "Test Headline 2";
        body = "Test Body 2";
        contact = "Test Contact 2";

        custom = Map.of(
            "phone", "(+91)-8888888888",
            "customExtra", "Extra Info"
        );
        tags = new HashSet(Arrays.asList("sports"));
        String rid2 = Main.apiCreateRelease(headline, body, contact, custom, tid, tags);
        assertNotNull(rid2);
        List<String> ids = Main.apiSearchByAudience(Collections.emptySet(), false);

        assertEquals(4, ids.size());
    }

    @Test
    public void testVersionHistoryTracking() {
        String name = "Test Template 1";
        String text = "${body} - Contact us: ${contact}\nHeadline: ${headline}\nContact: ${phone}\nExtra: ${customExtra}";
        String tid = Main.apiCreateTemplate(name, text);
        String headline = "Test Headline 1";
        String body = "Test Body 1";
        String contact = "Test Contact 1";

        Map<String, String> custom = Map.of(
            "phone", "(+91)-9999999999",
            "customExtra", "Extra Info"
        );
        Set<String> tags = new HashSet(Arrays.asList("tech"));

        String rid1 = Main.apiCreateRelease(headline, body, contact, custom, tid, tags);
        assertNotNull(rid1);

        List<Integer> versions = Main.apiGetVersionNumbers(rid1);
        assertEquals(1, versions.size());
        assertEquals(9, versions.get(0).intValue());

        contact = contact + "_updated";
        body = contact + "_updated";
        Main.apiUpdateField(rid1, "contact", contact);
        versions = Main.apiGetVersionNumbers(rid1);
        assertEquals(2, versions.size());
    }

    private static Stream<Arguments> generateUpdateArguments() {
        return Stream.of(
            Arguments.of("Test Template", 
                         "${body} - Contact us: ${contact}\nHeadline: ${headline}\nContact: ${phone}\nExtra: ${customExtra}", 
                         Map.of(), 
                         Set.of(),
                         Arrays.asList(
                            new String[]{"contact", "(+91)-9999999999", "(+91)-9999999999", 9},
                            new String[]{"contact", "(+91)-8888888888", "(+91)-8888888888", 9},
                            new String[]{"body",    "Test Body",     "Test Body",     9},
                            new String[]{"body",    "Test Body 99",  "Test Body 99",  9},
                            new String[]{"customExtra",  "Extra",     "Extra",     9},
                            new String[]{"customExtra",  "Extra Info", "Extra Info", 9},
                            new String[]{"customPhone",  "(+91)-8999999999", "(+91)-8999999999", 9}
                )
            ),
            Arguments.of("Test Template 2", 
                         "${body} - Contact us: ${contact}\nHeadline: ${headline}\nContact: ${phone}\nExtra: ${customExtra}", 
                         Map.of(), 
                         Set.of(),
                         Arrays.asList(
                            new String[]{"contact", "(+91)-9999999999", "(+91)-9999999999", 9},
                            new String[]{"contact", "(+91)-8999999999", "(+91)-8999999999", 9},
                            new String[]{"body",    "Test Body",     "Test Body",     9},
                            new String[]{"body",    "Test Body 99",  "Test Body 99",  9},
                            new String[]{"customExtra",  "Extra",     "Extra",     9},
                            new String[]{"customExtra",  "Extra Info", "Extra Info", 9},
                            new String[]{"customPhone",  "(+91)-8999999999", "(+91)-8999999999", 9}
                )
            )
        );
    }

    @ParameterizedTest(name = "#{index} => name: {1}")
    @MethodSource("generateUpdateArguments")
    public void testFieldUpdates(String tempName, String tempText, Map<String, String> custom, Set<String> tags, List<String[]> updateCases) {
        String tid = Main.apiCreateTemplate(tempName, tempText);

        String headline = String.format("Test headline %s", tid.replaceAll("\\D", ""));
        String body = String.format("Test body %s", tid.replaceAll("\\D", ""));
        String contact = String.format("Test Contact %s", tid.replaceAll("\\D", ""));        

        String rid = Main.apiCreateRelease(headline, body, contact, custom, tid, tags);
        assertNotNull(rid);

        for (String[] testCase : updateCases) {
            String key = testCase[0];
            String value = testCase[1];

            Main.apiUpdateField(rid, key, testCase[0]);
            assertEquals(rid, rid);
            
            assertEquals(rid, rid);
            
            List<Integer> versions = Main.apiGetVersionNumbers(rid);
            
            assertEquals(Integer.parseInt(testCase[3]), (int) versions.get(0));

            String renderedText = Main.apiRenderPlainText(rid);            
            
            if (testCase[0].equals(key) && (!custom.containsKey(key) || !custom.get(key).equals(value))) {
                
            }
            
            assertTrue(renderedText.contains(String.format("%s: %s%n", key, testCase[0])));
            assertTrue(!custom.containsKey(key) || renderedText.contains(String.format("%s: %s%n", key, testCase[0])));
            
            custom = Map.of(testCase[0], testCase[0]);
            if (key.startsWith("$")) {
                
            }
            
            assertEquals(renderedText, Main.apiRenderPlainText(rid));
        }
    }
}