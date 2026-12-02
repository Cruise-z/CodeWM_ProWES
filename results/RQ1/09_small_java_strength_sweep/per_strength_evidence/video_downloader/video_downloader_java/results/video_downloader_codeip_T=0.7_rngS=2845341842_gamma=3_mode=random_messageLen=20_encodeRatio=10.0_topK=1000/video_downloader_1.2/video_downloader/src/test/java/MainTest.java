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

        downloader.tick(); // Task becomes RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // Progress becomes 25
        assertEquals(25, task.getProgress());

        downloader.tick(); // Progress becomes 50
        assertEquals(50, task.getProgress());

        downloader.tick(); // Progress becomes 75
        assertEquals(75, task.getProgress());

        downloader.tick(); // Progress becomes 100, status becomes COMPLETED
        assertEquals(100, task.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo file");
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo file");

        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        downloader.tick(); // Task 1 becomes RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());

        downloader.tick(); // Progress for task 1 becomes 25
        assertEquals(25, task1.getProgress());

        downloader.cancel(task1); // Task 1 is canceled
        assertTrue(downloader.cancel(task1)); // Ensure it returns true on successful transition

        downloader.tick(); // Task 1 remains CANCELED with progress 25
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        downloader.tick(); // Task 2 becomes RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        assertEquals("demo_file.mp4", task1.getOutputName()); // Ensure safe naming and collision handling
        assertEquals("demo_file_1.mp4", task2.getOutputName());
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com")); // Valid https URL
        assertTrue(Main.isValidUrl("http://host")); // Valid http URL with minimal host
        assertFalse(Main.isValidUrl("ftp://example.com")); // Invalid URL scheme
        assertFalse(Main.isValidUrl("https://")); // Invalid URL without host
        assertFalse(Main.isValidUrl("http://")); // Invalid URL without host
        assertTrue(Main.isValidUrl("http://host/path/to/resource")); // Valid URL with path
        assertTrue(Main.isValidUrl("https://host?query=param")); // Valid URL with query
        assertTrue(Main.isValidUrl("http://host#fragment")); // Valid URL with fragment
        assertTrue(Main.isValidUrl("https://host/path?query=param#fragment")); // Valid URL with path, query, and fragment
    }
}