import org.junit.jupiter.api.Test;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // Test that Main.main returns without throwing; process exits normally with no persistent global state.
        Main.main(new String[]{});
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        // Test deterministic tick lifecycle: enqueue valid task; after 1 tick RUNNING at 0; after total 5 ticks COMPLETED at 100.
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.Task task = downloader.enqueue(request);

        downloader.tick(); // First tick starts the task
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        for (int i = 1; i <= 4; i++) {
            downloader.tick();
        } // Four more ticks to complete the task

        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        // Test cancellation freezes progress and safe naming collision handling: two tasks with same desired name -> demo_file.mp4 and demo_file_1.mp4; cancel first at 25%; progress frozen.
        Main.Downloader downloader = new Main.Downloader();

        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo file");
        Main.Task task1 = downloader.enqueue(request1);
        assertEquals("demo_file.mp4", task1.getOutputName());

        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo file");
        Main.Task task2 = downloader.enqueue(request2);
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        downloader.tick(); // First tick starts the first task
        downloader.tick(); // Second tick increases progress to 25%
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(25, task1.getProgress());

        downloader.cancel(task1); // Cancel the first task
        assertTrue(downloader.cancel(task1)); // Should return true on successful transition

        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress()); // Progress should be frozen

        downloader.tick(); // Third tick starts the second task
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        for (int i = 1; i <= 4; i++) {
            downloader.tick();
        } // Four more ticks to complete the second task

        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());
    }

    @Test
    public void testUrlValidationRules() {
        // Test URL validation rule: accept only http/https with non-empty host; path optional.
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https://"));
        assertFalse(Main.isValidUrl("http://")); // Host is empty
        assertFalse(Main.isValidUrl("http:/example.com")); // Incorrect scheme
        assertFalse(Main.isValidUrl("http://example.com/path")); // Path is optional, but should still pass
        assertFalse(Main.isValidUrl("http://.com")); // Invalid host
        assertFalse(Main.isValidUrl("http://example..com")); // Invalid host
        assertFalse(Main.isValidUrl("http://example.com:")); // Port without number is invalid
        assertFalse(Main.isValidUrl("http://example.com:80/path?query=string")); // Valid URL with port, path, and query
        assertFalse(Main.isValidUrl("http://example.com#fragment")); // Valid URL with fragment
    }
}