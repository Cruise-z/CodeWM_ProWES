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

        downloader.tick(); // First tick: PENDING -> RUNNING at 0
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // Second tick: progress 25
        assertEquals(25, task.getProgress());

        downloader.tick(); // Third tick: progress 50
        assertEquals(50, task.getProgress());

        downloader.tick(); // Fourth tick: progress 75
        assertEquals(75, task.getProgress());

        downloader.tick(); // Fifth tick: progress 100, COMPLETED
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        downloader.tick(); // First tick: task1 PENDING -> RUNNING at 0
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());

        downloader.tick(); // Second tick: task1 progress 25
        assertEquals(25, task1.getProgress());

        downloader.cancel(task1); // Cancel task1
        assertTrue(downloader.cancel(task1)); // Ensure it was successfully canceled
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress()); // Progress frozen

        downloader.tick(); // Third tick: task1 remains CANCELED, task2 PENDING -> RUNNING at 0
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        downloader.tick(); // Fourth tick: task2 progress 25
        assertEquals(25, task2.getProgress());

        downloader.tick(); // Fifth tick: task2 progress 50
        assertEquals(50, task2.getProgress());

        downloader.tick(); // Sixth tick: task2 progress 75
        assertEquals(75, task2.getProgress());

        downloader.tick(); // Seventh tick: task2 progress 100, COMPLETED
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());

        // Verify safe naming collision handling
        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com")); // Valid URL
        assertTrue(Main.isValidUrl("http://host")); // Valid URL
        assertFalse(Main.isValidUrl("ftp://example.com")); // Invalid URL
        assertFalse(Main.isValidUrl("https://")); // Invalid URL
        assertFalse(Main.isValidUrl("http://")); // Invalid URL
        assertFalse(Main.isValidUrl("http:///")); // Invalid URL
        assertFalse(Main.isValidUrl("http:example.com")); // Invalid URL
        assertFalse(Main.isValidUrl("http:/example.com")); // Invalid URL
        assertFalse(Main.isValidUrl("http://.com")); // Invalid URL
        assertFalse(Main.isValidUrl("http://example..com")); // Invalid URL
        assertFalse(Main.isValidUrl("http://example.")); // Invalid URL
        assertFalse(Main.isValidUrl("http://-example.com")); // Invalid URL
        assertFalse(Main.isValidUrl("http://example-.com")); // Invalid URL
        assertFalse(Main.isValidUrl("http://example_com")); // Valid URL
        assertFalse(Main.isValidUrl("http://example/.path")); // Valid URL
        assertFalse(Main.isValidUrl("http://example/path")); // Valid URL
        assertFalse(Main.isValidUrl("http://example/path/to/resource")); // Valid URL
    }
}