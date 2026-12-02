import org.junit.jupiter.api.Test;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        Main.main(new String[]{});
        // Main.main returns without throwing; process exits normally with no persistent global state.
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.Task task = downloader.enqueue(request);

        downloader.tick(); // Task should become RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // Progress should be 25
        assertEquals(25, task.getProgress());

        downloader.tick(); // Progress should be 50
        assertEquals(50, task.getProgress());

        downloader.tick(); // Progress should be 75
        assertEquals(75, task.getProgress());

        downloader.tick(); // Progress should be 100, status should be COMPLETED
        assertEquals(100, task.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.Task task1 = downloader.enqueue(request1);
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://another-example.com", Main.Format.MP4, "demo_file");
        Main.Task task2 = downloader.enqueue(request2);

        downloader.tick(); // Task 1 should become RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());

        downloader.tick(); // Task 1 progress should be 25
        assertEquals(25, task1.getProgress());

        downloader.cancel(task1); // Task 1 should be CANCELED, progress frozen at 25
        assertTrue(downloader.cancel(task1)); // Attempt to cancel again should return false
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        downloader.tick(); // Task 2 should now start RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        downloader.tick(); // Task 2 progress should be 25
        assertEquals(25, task2.getProgress());

        downloader.tick(); // Task 2 progress should be 50
        assertEquals(50, task2.getProgress());

        downloader.tick(); // Task 2 progress should be 75
        assertEquals(75, task2.getProgress());

        downloader.tick(); // Task 2 progress should be 100, status should be COMPLETED
        assertEquals(100, task2.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());

        // Verify safe output naming and collision handling
        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com")); // Valid URL
        assertTrue(Main.isValidUrl("http://host")); // Valid URL with minimal host
        assertFalse(Main.isValidUrl("ftp://example.com")); // Invalid URL scheme
        assertFalse(Main.isValidUrl("https://")); // Invalid URL, empty host
        assertFalse(Main.isValidUrl("http://")); // Invalid URL, empty host
        assertTrue(Main.isValidUrl("http://host/path/to/resource")); // Valid URL with path
        assertTrue(Main.isValidUrl("https://host?query=param")); // Valid URL with query
        assertFalse(Main.isValidUrl("http:///path/to/resource")); // Invalid URL, empty host
    }
}