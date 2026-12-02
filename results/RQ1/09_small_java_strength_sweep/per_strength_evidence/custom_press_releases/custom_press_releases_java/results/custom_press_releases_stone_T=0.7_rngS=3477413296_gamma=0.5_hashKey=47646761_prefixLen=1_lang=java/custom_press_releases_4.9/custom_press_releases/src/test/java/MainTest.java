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
        String templateId = Main.apiCreateTemplate(name, text);
        assertNotNull(templateId);
        assertEquals(6, templateId.length()); // template_1
    }

    @Test
    public void testReleaseCreation() {
        String name = "Test Template";
        String text = "${body} - Contact us: ${contact}";
        String templateId = Main.apiCreateTemplate(name, text);
        String headline = "Test Headline";
        String body = "Test Body";
        String contact = "Test Contact";
        Map<String, String> customFields = Map.of("field1", "value1", "field2", "value2");
        Set<String> tags = Set.of("tag1", "tag2");
        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);
        assertNotNull(releaseId);
        assertEquals(7, releaseId.length()); // release_1
    }

    @Test
    public void testRenderingPlainText() {
        String name = "Test Template";
        String text = "${body} - Contact us: ${contact} - ${field1}";
        String templateId = Main.apiCreateTemplate(name, text);
        String headline = "Test Headline";
        String body = "Test Body";
        String contact = "Test Contact";
        Map<String, String> customFields = Map.of("field1", "value1", "field2", "value2");
        Set<String> tags = Set.of("tag1", "tag2");
        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Test Body - Contact us: Test Contact - value1", renderedText);
    }

    @Test
    public void testFieldUpdate() {
        String name = "Test Template";
        String text = "${body} - Contact us: ${contact} - ${field1}";
        String templateId = Main.apiCreateTemplate(name, text);
        String headline = "Test Headline";
        String body = "Test Body";
        String contact = "Test Contact";
        Map<String, String> customFields = Map.of("field1", "value1", "field2", "value2");
        Set<String> tags = Set.of("tag1", "tag2");
        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);
        List<Integer> initialVersions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(1, initialVersions.size());
        assertEquals(1, initialVersions.get(0).intValue());

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        List<Integer> updatedVersions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, updatedVersions.size());
        assertEquals(1, updatedVersions.get(0).intValue());
        assertEquals(2, updatedVersions.get(1).intValue());
    }

    @Test
    public void testLifecycleTransitions() {
        String name = "Test Template";
        String text = "${body} - Contact us: ${contact} - ${field1}";
        String templateId = Main.apiCreateTemplate(name, text);
        String headline = "Test Headline";
        String body = "Test Body";
        String contact = "Test Contact";
        Map<String, String> customFields = Map.of("field1", "value1", "field2", "value2");
        Set<String> tags = Set.of("tag1", "tag2");
        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        assertThrowsExactly(IllegalStateException.class, () -> Main.apiPublish(releaseId + "_invalid"));
        assertThrowsExactly(IllegalStateException.class, () -> Main.apiSubmit(releaseId + "_invalid"));

        assertThrowsExactly(IllegalStateException.class, () -> Main.apiPublish(releaseId));
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        assertThrowsExactly(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Invalid Update"));
    }

    @Test
    public void testSearchByAudienceAnd() {
        String name = "Test Template 1";
        String text = "${body} - Contact us: ${contact} - ${field1}";
        String templateId1 = Main.apiCreateTemplate(name, text);
        String headline1 = "Test Headline 1";
        String body1 = "Test Body 1";
        String contact1 = "Test Contact 1";
        Map<String, String> customFields1 = Map.of("field1", "value1", "field2", "value2");
        Set<String> tags1 = Set.of("tech", "news");
        String releaseId1 = Main.apiCreateRelease(headline1, body1, contact1, customFields1, templateId1, tags1);

        String name2 = "Test Template 2";
        String text2 = "${body} - Contact us: ${contact} - ${field3}";
        String templateId2 = Main.apiCreateTemplate(name2, text2);
        String headline2 = "Test Headline 2";
        String body2 = "Test Body 2";
        String contact2 = "Test Contact 2";
        Map<String, String> customFields2 = Map.of("field3", "value3", "field4", "value4");
        Set<String> tags2 = Set.of("sports");
        String releaseId2 = Main.apiCreateRelease(headline2, body2, contact2, customFields2, templateId2, tags2);

        String name3 = "Test Template 3";
        String text3 = "${body} - Contact us: ${contact} - ${field5}";
        String templateId3 = Main.apiCreateTemplate(name3, text3);
        String headline3 = "Test Headline 3";
        String body3 = "Test Body 3";
        String contact3 = "Test Contact 3";
        Map<String, String> customFields3 = Map.of("field5", "value5", "field2", "value2");
        Set<String> tags3 = Set.of("tech", "sports");
        String releaseId3 = Main.apiCreateRelease(headline3, body3, contact3, customFields3, templateId3, tags3);

        List<String> matches = Main.apiSearchByAudience(Set.of("tech"), true);
        assertEquals(1, matches.size());
        assertEquals(releaseId1, matches.get(0));

        List<String> matches2 = Main.apiSearchByAudience(Set.of("tech"), false);
        assertEquals(2, matches2.size());
        assertTrue(matches2.contains(releaseId1));
        assertTrue(matches2.contains(releaseId3));

        List<String> matches3 = Main.apiSearchByAudience(Set.of("tech", "sports"), true);
        assertEquals(0, matches3.size());
    }

    @Test
    public void testSearchByAudienceOr() {
        String name = "Test Template 1";
        String text = "${body} - Contact us: ${contact} - ${field1}";
        String templateId1 = Main.apiCreateTemplate(name, text);
        String headline1 = "Test Headline 1";
        String body1 = "Test Body 1";
        String contact1 = "Test Contact 1";
        Map<String, String> customFields1 = Map.of("field1", "value1", "field2", "value2");
        Set<String> tags1 = Set.of("tech", "news");
        String releaseId1 = Main.apiCreateRelease(headline1, body1, contact1, customFields1, templateId1, tags1);

        String name2 = "Test Template 2";
        String text2 = "${body} - Contact us: ${contact} - ${field3}";
        String templateId2 = Main.apiCreateTemplate(name2, text2);
        String headline2 = "Test Headline 2";
        String body2 = "Test Body 2";
        String contact2 = "Test Contact 2";
        Map<String, String> customFields2 = Map.of("field3", "value3", "field4", "value4");
        Set<String> tags2 = Set.of("sports");
        String releaseId2 = Main.apiCreateRelease(headline2, body2, contact2, customFields2, templateId2, tags2);

        String name3 = "Test Template 3";
        String text3 = "${body} - Contact us: ${contact} - ${field5}";
        String templateId3 = Main.apiCreateTemplate(name3, text3);
        String headline3 = "Test Headline 3";
        String body3 = "Test Body 3";
        String contact3 = "Test Contact 3";
        Map<String, String> customFields3 = Map.of("field5", "value5", "field2", "value2");
        Set<String> tags3 = Set.of("tech", "sports");
        String releaseId3 = Main.apiCreateRelease(headline3, body3, contact3, customFields3, templateId3, tags3);

        List<String> matches = Main.apiSearchByAudience(Set.of("tech"), false);
        assertEquals(2, matches.size());
        assertTrue(matches.contains(releaseId1));
        assertTrue(matches.contains(releaseId3));

        List<String> matches2 = Main.apiSearchByAudience(Set.of("tech", "sports"), false);
        assertEquals(3, matches2.size());
        assertTrue(matches2.contains(releaseId1));
        assertTrue(matches2.contains(releaseId2));
        assertTrue(matches2.contains(releaseId3));

        List<String> matches3 = Main.apiSearchByAudience(Collections.emptySet(), false);
        assertEquals(0, matches3.size());
    }

    @Test
    public void testUnknownPlaceholdersRemainUnchanged() {
        String name = "Test Template";
        String text = "${body} - Contact us: ${contact} - ${field1} - ${UNKNOWN}";
        String templateId = Main.apiCreateTemplate(name, text);
        String headline = "Test Headline";
        String body = "Test Body";
        String contact = "Test Contact";
        Map<String, String> customFields = Map.of("field1", "value1", "field2", "value2");
        Set<String> tags = Set.of("tag1", "tag2");
        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Test Body - Contact us: Test Contact - value1 - ${UNKNOWN}", renderedText);
    }

    @Test
    public void testVersionHistorySnapshots() {
        String name = "Test Template";
        String text = "${body} - Contact us: ${contact} - ${field1}";
        String templateId = Main.apiCreateTemplate(name, text);
        String headline = "Test Headline";
        String body = "Test Body";
        String contact = "Test Contact";
        Map<String, String> customFields = Map.of("field1", "value1", "field2", "value2");
        Set<String> tags = Set.of("tag1", "tag2");
        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);
        List<Integer> initialVersions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(1, initialVersions.size());
        assertEquals(1, initialVersions.get(0).intValue());

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        List<Integer> updatedVersions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, updatedVersions.size());
        assertEquals(1, updatedVersions.get(0).intValue());
        assertEquals(2, updatedVersions.get(1).intValue());

        List<String> headlines = updatedVersions.stream()
                .map(number -> store.releases.get(releaseId).versions.get(updatedVersions.indexOf(number)).headline)
                .toList();
        assertEquals("Test Headline", headlines.get(0));
        assertEquals("Updated Headline", headlines.get(1));

        List<String> bodies = updatedVersions.stream()
                .map(number -> store.releases.get(releaseId).versions.get(updatedVersions.indexOf(number)).body)
                .toList();
        assertEquals("Test Body", bodies.get(0));
        assertEquals("Test Body", bodies.get(1));

        List<String> contacts = updatedVersions.stream()
                .map(number -> store.releases.get(releaseId).versions.get(updatedVersions.indexOf(number)).contact)
                .toList();
        assertEquals("Test Contact", contacts.get(0));
        assertEquals("Test Contact", contacts.get(1));

        List<Map<String, String>> customFieldsSnapshots = updatedVersions.stream()
                .map(number -> store.releases.get(releaseId).versions.get(updatedVersions.indexOf(number)).customCopy)
                .toList();
        assertEquals(customFields, customFieldsSnapshots.get(0));
        assertEquals(customFields, customFieldsSnapshots.get(1));

        store.releases.remove(releaseId);  // Clean up after test
    }

    private static class Release {
        final String id;
        final String templateId;
        String headline;
        String body;
        String contact;
        final Map<String, String> custom;
        final Set<String> tags;
        enum State { DRAFT, REVIEW, PUBLISHED }
        State state;
        final List<Version> versions;
        int nextVersionNumber;

        Release(final String id, final String templateId, final String headline, final String body, final String contact, final Map<String, String> custom, final Set<String> tags) {
            this.id = id;
            this.templateId = templateId;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = new LinkedHashMap<>(custom);
            this.tags = new LinkedHashSet<>(tags);
            this.state = State.DRAFT;
            this.versions = new ArrayList<>();
            this.nextVersionNumber = 1;
            snapshot();
        }

        void snapshot() {
            versions.add(new Version(nextVersionNumber++, headline, body, contact, custom));
        }
    }

    private static class Version {
        final int number;
        final String headline;
        final String body;
        final String contact;
        final Map<String, String> customCopy;

        Version(final int number, final String headline, final String body, final String contact, final Map<String, String> customMap) {
            this.number = number;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customCopy = new LinkedHashMap<>(customMap);
        }
    }

    private static class Store {
        final Map<String, Template> templates;
        final Map<String, MainTest.Release> releases;
        int templateSeq;
        int releaseSeq;

        Store() {
            this.templates = new LinkedHashMap<>();
            this.releases = new LinkedHashMap<>();
            this.templateSeq = 1;
            this.releaseSeq = 1;
        }

        void reset() {
            templates.clear();
            releases.clear();
            templateSeq = 1;
            releaseSeq = 1;
        }

        String nextTemplateId() {
            return String.format("template_%d", templateSeq++);
        }

        String nextReleaseId() {
            return String.format("release_%d", releaseSeq++);
        }
    }

    private static class Template {
        final String id;
        final String name;
        final String text;

        Template(final String id, final String name, final String text) {
            this.id = id;
            this.name = name;
            this.text = text;
        }
    }

    private static final Store store = new Store();
}