import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    private Main.Downloader downloader;

    @BeforeEach
    void setUp() {
        downloader = new Main.Downloader();
    }

    @Test
    void testMainEntryPoint_noCrash() {
        Main.main(new String[]{});
    }

    @Test
    void testProgressLifecycleToCompleted() {
        Main.DownloadRequest request = new Main.DownloadRequest(
                "https://example.com",
                Main.Format.MP4,
                "demoFile.mp4"
        );

        Main.Task task = downloader.enqueue(request);

        downloader.tick(); // First tick - PENDING -> RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // Progress to 25
        downloader.tick(); // Progress to 50
        downloader.tick(); // Progress to 75
        downloader.tick(); // Progress to 100 - RUNNING -> COMPLETED

        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
        assertEquals("demofile.mp4", task.getOutputName());
    }

    @Test
    void testCancellationFreezesProgressAndSafeNames() {
        Main.DownloadRequest request1 = new Main.DownloadRequest(
                "https://example.com",
                Main.Format.MP4,
                "Demo file 1.MP4"
        );

        Main.DownloadRequest request2 = new Main.DownloadRequest(
                "https://example.com",
                Main.Format.MP4,
                "Demo file 1.MP4"
        );

        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        downloader.tick(); // Start first task - PENDING -> RUNNING at progress 0
        downloader.tick(); // Progress to 25
        assertTrue(downloader.cancel(task1)); // Cancel first task - RUNNING -> CANCELLED

        downloader.tick(); // No progress change for cancelled task
        downloader.tick(); // Start second task - PENDING -> RUNNING at progress 0
        downloader.tick(); // Progress to 25
        downloader.tick(); // Progress to 50
        downloader.tick(); // Progress to 75
        downloader.tick(); // Progress to 100 - RUNNING -> COMPLETED

        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());
        assertEquals("demo_file_1.mp4", task1.getOutputName());

        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());
        assertEquals("demo_file_2.mp4", task2.getOutputName());
    }

    @Test
    void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertTrue(!Main.isValidUrl("ftp://example.com"));
        assertTrue(!Main.isValidUrl("https:///"));
        assertTrue(!Main.isValidUrl("http:////"));
        assertTrue(!Main.isValidUrl("http:///host/path"));
        assertTrue(!Main.isValidUrl("https://example..com"));
        assertTrue(!Main.isValidUrl("https://example/.com"));
        assertTrue(!Main.isValidUrl("https://example//path"));
        assertTrue(!Main.isValidUrl("http://localhost:8080/path/to/resource?query=string#fragment"));
        assertTrue(!Main.isValidUrl("https://user:pass@example.com:8080/path"));
        assertTrue(Main.isValidUrl("https://example.com/"));
        assertTrue(Main.isValidUrl("http://example.co.uk/path-with-dash"));
        assertTrue(!Main.isValidUrl("http:///"));
        assertTrue(!Main.isValidUrl("http:////"));
        assertTrue(!Main.isValidUrl("http:///host/path"));
        assertTrue(!Main.isValidUrl("http:example.com")); // Invalid due to missing slashes after http:
        assertTrue(!Main.isValidUrl("https:example.com")); // Invalid due to missing slashes after https:
        assertTrue(!Main.isValidUrl("http:example..com"));
        assertTrue(!Main.isValidUrl("http:.example.com"));
        assertTrue(!Main.isValidUrl("http:example//path"));
        assertTrue(!Main.isValidUrl("http:localhost:8080/path/to/resource?query=string#fragment"));
        assertTrue(!Main.isValidUrl("https:user:pass@example.com:8080/path"));

        assertTrue(Main.isValidUrl("https://example.com/long/path/to/resource?query=string#fragment"));
        assertTrue(Main.isValidUrl("http://example.org/shortpath?query=value#anchor"));
        assertTrue(Main.isValidUrl("https://another-example.net/complex/path-with/special_chars/?q1=v1&q2=v2&qs3=v3#section-2"));
        assertTrue(Main.isValidUrl("http://yet-another.test/with-query-only?q=abc&def=ghi#final-part"));

        assertTrue(!Main.isValidUrl("https:///invalid-url/with-leading-slashes"));
        assertTrue(!Main.isValidUrl("http:///invalid-url/with-leading-slashes?query=string#fragment"));
        assertTrue(!Main.isValidUrl("http:///invalid-url/with-leading-slashes#anchor"));
        assertTrue(!Main.isValidUrl("https:///invalid-url/with-leading-slashes?query=string#anchor"));
        assertTrue(!Main.isValidUrl("http:///invalid-url/with-leading-slashes?q1=v1&q2=v2&qs3=v3#final-part"));

        assertTrue(Main.isValidUrl("http://localhost:8000/local/path/resource?param=local#test"));
        assertTrue(Main.isValidUrl("https://localhost:8000/local/path/resource?param=local#test"));
        assertTrue(!Main.isValidUrl("ftp://localhost:8000/local/path/resource?param=local#test"));
        assertTrue(!Main.isValidUrl("http:localhost:8000/local/path/resource?param=local#test"));
        assertTrue(!Main.isValidUrl("https:localhost:8000/local/path/resource?param=local#test"));

        assertTrue(Main.isValidUrl("http://example.com:8000/path/resource?param=local#test"));
        assertTrue(Main.isValidUrl("https://example.com:8000/path/resource?param=local#test"));
        assertTrue(!Main.isValidUrl("ftp://example.com:8000/path/resource?param=local#test"));
        assertTrue(!Main.isValidUrl("http:example.com:8000/path/resource?param=local#test"));
        assertTrue(!Main.isValidUrl("https:example.com:8000/path/resource?param=local#test"));

        assertTrue(Main.isValidUrl("http://example.com:8000/path/resource?param=local&anotherParam=remote#test"));
        assertTrue(Main.isValidUrl("https://example.com:8000/path/resource?param=local&anotherParam=remote#test"));
        assertTrue(!Main.isValidUrl("ftp://example.com:8000/path/resource?param=local&anotherParam=remote#test"));
        assertTrue(!Main.isValidUrl("http:example.com:8000/path/resource?param=local&anotherParam=remote#test"));
        assertTrue(!Main.isValidUrl("https:example.com:8000/path/resource?param=local&anotherParam=remote#test"));

        assertTrue(Main.isValidUrl("http://example.com:8000/path/resource?param=local&anotherParam=remote#test?invalid"));
        assertTrue(Main.isValidUrl("https://example.com:8000/path/resource?param=local&anotherParam=remote#test?invalid"));
        assertTrue(!Main.isValidUrl("ftp://example.com:8000/path/resource?param=local&anotherParam=remote#test?invalid"));
        assertTrue(!Main.isValidUrl("http:example.com:8000/path/resource?param=local&anotherParam=remote#test?invalid"));
        assertTrue(!Main.isValidUrl("https:example.com:8000/path/resource?param=local&anotherParam=remote#test?invalid"));

        assertTrue(Main.isValidUrl("http://example.com:8000/path/resource?param=local&anotherParam=remote#test/invalid"));
        assertTrue(Main.isValidUrl("https://example.com:8000/path/resource?param=local&anotherParam=remote#test/invalid"));
        assertTrue(!Main.isValidUrl("ftp://example.com:8000/path/resource?param=local&anotherParam=remote#test/invalid"));
        assertTrue(!Main.isValidUrl("http:example.com:8000/path/resource?param=local&anotherParam=remote#test/invalid"));
        assertTrue(!Main.isValidUrl("https:example.com:8000/path/resource?param=local&anotherParam=remote#test/invalid"));
    }
}