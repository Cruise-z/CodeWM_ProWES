import org.junit.jupiter.api.Test;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        Main.main(new String[]{});
        // Main.main should return normally without throwing and without persistent state
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.Task task = downloader.enqueue(request);

        downloader.tick(); // First tick: PENDING -> RUNNING at progress 0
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

        // Enqueue first task
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.Task task1 = downloader.enqueue(request1);

        // Enqueue second task with the same desired name
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.Task task2 = downloader.enqueue(request2);

        // Check safe naming collision handling
        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        // Advance the first task to progress 25
        downloader.tick(); // PENDING -> RUNNING at progress 0
        downloader.tick(); // progress 25

        // Cancel the first task
        assertTrue(downloader.cancel(task1));

        // Check that the first task is CANCELED and progress is frozen at 25
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Check that the second task does not start until the first task is canceled
        downloader.tick(); // No change, first task is CANCELED
        assertEquals(Main.TaskStatus.PENDING, task2.getStatus());

        // Start the second task
        downloader.tick(); // PENDING -> RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        // Complete the second task
        downloader.tick(); // progress 25
        downloader.tick(); // progress 50
        downloader.tick(); // progress 75
        downloader.tick(); // progress 100, COMPLETED
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https://"));
        assertFalse(Main.isValidUrl("http://"));
        assertFalse(Main.isValidUrl("http:///path")); // Invalid as host is empty
        assertFalse(Main.isValidUrl("http://.com")); // Invalid as host is empty
        assertFalse(Main.isValidUrl("http://..")); // Invalid as host is empty
        assertFalse(Main.isValidUrl("http://...")); // Invalid as host is empty
        assertFalse(Main.isValidUrl("http://example..com")); // Invalid as host contains consecutive dots
        assertFalse(Main.isValidUrl("http://-example.com")); // Invalid as host starts with a hyphen
        assertFalse(Main.isValidUrl("http://example-.com")); // Invalid as host ends with a hyphen
        assertFalse(Main.isValidUrl("http://example.com:")); // Invalid as port is empty
        assertFalse(Main.isValidUrl("http://example.com:/path")); // Invalid as port is empty
        assertFalse(Main.isValidUrl("http://example.com:port/path")); // Invalid as port is not numeric
        assertFalse(Main.isValidUrl("http://example.com:123456/path")); // Invalid as port is out of range
        assertTrue(Main.isValidUrl("http://example.com/path")); // Valid with path
        assertTrue(Main.isValidUrl("https://example.com?query=string")); // Valid with query string
        assertTrue(Main.isValidUrl("http://example.com#fragment")); // Valid with fragment
        assertTrue(Main.isValidUrl("http://example.com/path?query=string#fragment")); // Valid with path, query, and fragment
        assertTrue(Main.isValidUrl("https://sub.domain.co.uk:8080/path/to/resource?query=param#section")); // Valid complex URL
    }
}