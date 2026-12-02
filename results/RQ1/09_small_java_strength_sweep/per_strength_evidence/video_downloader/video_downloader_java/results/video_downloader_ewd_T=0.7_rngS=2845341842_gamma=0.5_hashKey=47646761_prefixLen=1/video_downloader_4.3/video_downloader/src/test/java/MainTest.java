
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This test checks that Main.main does not crash
        Main.main(new String[]{});
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        // Test task progression from PENDING to RUNNING (0%) and finally COMPLETED (100%) over ticks
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "test_video");
        Main.Task task = downloader.enqueue(request);

        assertEquals(Main.TaskStatus.PENDING, task.getStatus(), "Task status should be PENDING after enqueue");
        assertEquals(0, task.getProgress(), "Task progress should be 0 after enqueue");

        downloader.tick(); // First tick should start the task
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus(), "Task status should be RUNNING after first tick");
        assertEquals(0, task.getProgress(), "Task progress should be 0 after first tick");

        for (int i = 1; i <= 4; i++) { // Next 4 ticks should increase progress to 100%
            downloader.tick();
        }

        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus(), "Task status should be COMPLETED after 5 ticks (1 start + 4 progress)");
        assertEquals(100, task.getProgress(), "Task progress should be 100 after 5 ticks (1 start + 4 progress)");
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        // Test task cancellation freezes progress and safe name normalization and collision handling
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo file.mp4");
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo file.mp4");
        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        assertEquals("demo_file.mp4", task1.getOutputName(), "Task1 output name should be normalized and safe");
        assertEquals("demo_file_1.mp4", task2.getOutputName(), "Task2 output name should have a suffix to handle name collision");

        downloader.tick(); // Start task1
        assertEquals(0, task1.getProgress(), "Task1 progress should be 0 after first tick");

        for (int i = 1; i <= 2; i++) { // Run 2 ticks to reach progress 50%
            downloader.tick();
        }

        assertEquals(25, task1.getProgress(), "Task1 progress should be 25 after 2 ticks");

        boolean canceled = downloader.cancel(task1); // Cancel the task
        assertTrue(canceled, "Canceling the task should return true");

        assertEquals(25, task1.getProgress(), "Task1 progress should remain at 25 after cancellation");
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus(), "Task1 status should be CANCELED after cancellation");

        for (int i = 1; i <= 5; i++) { // Run 5 ticks to check task2 progression after task1 cancellation
            downloader.tick();
        }

        assertEquals(0, task2.getProgress(), "Task2 progress should be 0 after first tick (post task1 cancellation)");
        assertEquals(100, task2.getProgress(), "Task2 progress should be 100 after 5 ticks (1 start + 4 progress)");
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus(), "Task2 status should be COMPLETED after 5 ticks (1 start + 4 progress)");
    }

    @Test
    public void testUrlValidationRules() {
        // Test URL validation according to specified rules
        assertTrue(Main.isValidUrl("https://example.com"), "Valid URL https://example.com should return true");
        assertTrue(Main.isValidUrl("http://host"), "Valid URL http://host should return true");
        assertFalse(Main.isValidUrl("ftp://example.com"), "Invalid URL ftp://example.com should return false");
        assertFalse(Main.isValidUrl("https:///"), "Invalid URL https:/// should return false due to empty host");
        assertFalse(Main.isValidUrl(""), "Invalid URL '' should return false due to being empty");
        assertFalse(Main.isValidUrl(null), "Invalid URL 'null' should return false due to being null");
        assertFalse(Main.isValidUrl("http://.com"), "Invalid URL http://.com should return false due to empty host");
        assertFalse(Main.isValidUrl("http:///resource/path"), "Invalid URL http:///resource/path should return false due to empty host");
        assertTrue(Main.isValidUrl("http://localhost:8080/resource/path"), "Valid URL http://localhost:8080/resource/path should return true");
        assertTrue(Main.isValidUrl("https://example.com/path/to/resource?param=abc"), "Valid URL https://example.com/path/to/resource?param=abc should return true");
        assertTrue(Main.isValidUrl("http://example.com#fragment"), "Valid URL http://example.com#fragment should return true");
        assertFalse(Main.isValidUrl("//missing.protocol.com"), "Invalid URL missing.protocol.com should return false due to missing scheme");
        assertFalse(Main.isValidUrl("/absolute/local/path"), "Invalid URL /absolute/local/path should return false due to lacking scheme and host");
        assertFalse(Main.isValidUrl("./relative/local/path"), "Invalid URL ./relative/local/path should return false due to lacking scheme and host");
        assertFalse(Main.isValidUrl("../parent/relative/path"), "Invalid URL ../parent/relative/path should return false due to lacking scheme and host");
        assertFalse(Main.isValidUrl("..///invalid/path"), "Invalid URL ..///invalid/path should return false due to lacking scheme and host");
        assertFalse(Main.isValidUrl(".///invalid/path"), "Invalid URL .///invalid/path should return false due to lacking scheme and host");
        assertFalse(Main.isValidUrl("/"), "Invalid URL / should return false due to lacking scheme and host");
        assertFalse(Main.isValidUrl(""), "Invalid URL '' should return false due to lacking scheme and host");
        assertFalse(Main.isValidUrl(null), "Invalid URL 'null' should return false due to lacking scheme and host");
        assertFalse(Main.isValidUrl("https:example.com/"), "Invalid URL https:example.com/ should return false due to incorrect colon usage instead of double slashes");
        assertFalse(Main.isValidUrl("http:/example.com/"), "Invalid URL http:/example.com/ should return false due to incorrect slash usage instead of double slashes");
        assertFalse(Main.isValidUrl("http:/example.com/"), "Invalid URL http:/example.com/ should return false due to incorrect slash usage instead of double slashes");

        try {
            new Main.DownloadRequest("invalid_url", Main.Format.WEBM, "video");
            fail("Invalid URL 'invalid_url' should throw an exception but it didn't.");
        } catch (IllegalArgumentException e) {
            assertEquals("Invalid URL: invalid_url", e.getMessage(), "Exception message should indicate invalid URL.");
        }

        try {
            new Main.DownloadRequest("http:", Main.Format.WEBM, "video");
            fail("Invalid URL 'http:' should throw an exception but it didn't.");
        } catch (IllegalArgumentException e) {
            assertEquals("Invalid URL: http:", e.getMessage(), "Exception message should indicate invalid URL.");
        }

        try {
            new Main.DownloadRequest("http:///resource/path", Main.Format.WEBM, "video");
            fail("Invalid URL 'http:///resource/path' should throw an exception but it didn't.");
        } catch (IllegalArgumentException e) {
            assertEquals("Invalid URL: http:///resource/path", e.getMessage(), "Exception message should indicate invalid URL.");
        }

        try {
            new Main.DownloadRequest("http:.example.com", Main.Format.WEBM, "video");
            fail("Invalid URL 'http:.example.com' should throw an exception but it didn't.");
        } catch (IllegalArgumentException e) {
            assertEquals("Invalid URL: http:.example.com", e.getMessage(), "Exception message should indicate invalid URL.");
        }

        try {
            new Main.DownloadRequest("http:/example.com", Main.Format.WEBM, "video");
            fail("Invalid URL 'http:/example.com' should throw an exception but it didn't.");
        } catch (IllegalArgumentException e) {
            assertEquals("Invalid URL: http:/example.com", e.getMessage(), "Exception message should indicate invalid URL.");
        }

        try {
            new Main.DownloadRequest("http:/example.com/path/to/resource?param=abc", Main.Format.WEBM, "video");
            fail("Invalid URL 'http:/example.com/path/to/resource?param=abc' should throw an exception but it didn't.");
        } catch (IllegalArgumentException e) {
            assertEquals("Invalid URL: http:/example.com/path/to/resource?param=abc", e.getMessage(), "Exception message should indicate invalid URL.");
        }
    }
}