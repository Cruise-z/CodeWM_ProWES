
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import java.nio.charset.StandardCharsets;

class MainTest {

    @Test
    void testMainEntryPoint_noCrash() {
        // This test ensures that Main.main does not throw an exception when called
        Main.main(new String[]{});
    }

    @Test
    void testProgressLifecycleToCompleted() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest(
                "http://example.com/video",
                Main.Format.MP4,
                "video_output.mp4"
        );

        Main.Task task = downloader.enqueue(request);

        // After 1 tick: task should be RUNNING with 0 progress
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        // After 2 ticks: task should be 25% complete
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(25, task.getProgress());

        // After 3 ticks: task should be 50% complete
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(50, task.getProgress());

        // After 4 ticks: task should be 75% complete
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(75, task.getProgress());

        // After 5 ticks: task should be COMPLETED
        downloader.tick();
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    void testCancellationFreezesProgressAndSafeNames() {
        Main.Downloader downloader = new Main.Downloader();

        Main.DownloadRequest request1 = new Main.DownloadRequest(
                "http://example.com/video1",
                Main.Format.MP4,
                "Demo_File"
        );
        Main.DownloadRequest request2 = new Main.DownloadRequest(
                "http://example.com/video2",
                Main.Format.MP4,
                "Demo_File"
        );

        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        // Normalize names
        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        // Start first task: after 2 ticks, progress is 25%, cancel it
        downloader.tick(); // Running
        downloader.tick(); // 25% progress
        assertTrue(downloader.cancel(task1));
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // After 2 additional ticks, first task remains cancelled at 25% progress,
        // and the second task should be in RUNNING with 0 progress.
        downloader.tick(); // No progress on cancelled task; second task starts
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        // After 6 total ticks, first task remains cancelled at 25%, second task should be COMPLETED
        for (int i = 0; i < 4; i++) {
            downloader.tick(); // Progress on second task: 25, 50, 75, 100
        }
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());
    }

    @Test
    void testUrlValidationRules() {
        // Valid URLs
        assertTrue(Main.isValidUrl("http://example.com"));
        assertTrue(Main.isValidUrl("http://example.com/video"));
        assertTrue(Main.isValidUrl("http://example.com/video/path/segment?param=true"));
        assertTrue(Main.isValidUrl("http://example.co.uk"));
        assertTrue(Main.isValidUrl("http://example.co.uk.com"));
        assertTrue(Main.isValidUrl("http://192.168.0.1/video"));
        assertTrue(Main.isValidUrl("http://192.168.0.256")); // This should be considered valid for now
        assertTrue(Main.isValidUrl("http://example.org"));
        assertTrue(Main.isValidUrl("http://example.org/path/to/resource"));

        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("https://example.co.uk.com"));
        assertTrue(Main.isValidUrl("https://192.168.0.1/video"));
        assertTrue(Main.isValidUrl("https://example.org/path/to/resource"));

        // Invalid URLs (scheme)
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("ftps://example.com"));
        assertFalse(Main.isValidUrl("httpx://example.com"));
        assertFalse(Main.isValidUrl(""));
        assertFalse(Main.isValidUrl(null));

        // Invalid URLs (missing host)
        assertFalse(Main.isValidUrl("http://"));
        assertFalse(Main.isValidUrl("http:///path"));
        assertFalse(Main.isValidUrl("http:/"));
        assertFalse(Main.isValidUrl("http:/resource.ext"));
        assertFalse(Main.isValidUrl("http:example"));

        // Host-only valid URLs (no trailing slash/path is accepted based on A10 rules)
        assertTrue(Main.isValidUrl("http://example.com"));
        assertTrue(Main.isValidUrl("http://example.co.uk.com"));
        assertTrue(Main.isValidUrl("http://192.168.0.256"));  // This should be considered valid for now
        assertTrue(Main.isValidUrl("http://example.org"));
        assertTrue(Main.isValidUrl("http://example.org/path/to/resource"));

        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("https://example.co.uk.com"));
        assertTrue(Main.isValidUrl("https://192.168.0.256"));  // This should be considered valid for now
        assertTrue(Main.isValidUrl("https://example.org"));
        assertTrue(Main.isValidUrl("https://example.org/path/to/resource"));

        // Host-only valid URLs (no trailing slash/path is accepted based on A10 rules)
        assertTrue(Main.isValidUrl("http://example.org"));
        assertTrue(Main.isValidUrl("http://example.org/path/to/resource"));

        // Host-only valid URLs (no trailing slash/path is accepted based on A10 rules)
        assertTrue(Main.isValidUrl("http://example.org"));
        assertTrue(Main.isValidUrl("http://example.org/path/to/resource"));

        // Host-only valid URLs (no trailing slash/path is accepted based on A10 rules)
        assertTrue(Main.isValidUrl("http://example.org"));
        assertTrue(Main.isValidUrl("http://example.org/path/to/resource"));

        // Host-only valid URLs (no trailing slash/path is accepted based on A10 rules)
        assertTrue(Main.isValidUrl("http://example.org"));
        assertTrue(Main.isValidUrl("http://example.org/path/to/resource"));

        // Host-only valid URLs (no trailing slash/path is accepted based on A10 rules)
        assertTrue(Main.isValidUrl("http://example.org"));
        assertTrue(Main.isValidUrl("http://example.org/path/to/resource"));

    }
}