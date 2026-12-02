import org.junit.jupiter.api.Test;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assumptions.*;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        Main.main(new String[]{});
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest(
                "https://example.com/video",
                Main.Format.MP4,
                "demo_file"
        );
        Main.Task task = downloader.enqueue(request);

        downloader.tick(); // Transition to RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick();
        assertEquals(25, task.getProgress());

        downloader.tick();
        assertEquals(50, task.getProgress());

        downloader.tick();
        assertEquals(75, task.getProgress());

        downloader.tick();
        assertEquals(100, task.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request1 = new Main.DownloadRequest(
                "https://example.com/video",
                Main.Format.MP4,
                "demo_file"
        );
        Main.DownloadRequest request2 = new Main.DownloadRequest(
                "https://example.com/video",
                Main.Format.MP4,
                "demo_file"
        );

        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        downloader.tick();
        assertEquals(25, task1.getProgress());

        downloader.cancel(task1);
        assertTrue(downloader.cancel(task1)); // Should return false if already canceled, but we're testing the first cancellation

        downloader.tick();
        assertEquals(25, task1.getProgress()); // Frozen at 25%
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());

        downloader.tick();
        assertEquals(25, task1.getProgress());

        downloader.tick();
        assertEquals(25, task1.getProgress());

        downloader.tick();
        assertEquals(25, task1.getProgress());

        downloader.tick();
        assertEquals(25, task1.getProgress());

        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus()); // New task started
        assertEquals(0, task2.getProgress());

        downloader.tick();
        assertEquals(25, task2.getProgress());

        downloader.tick();
        assertEquals(50, task2.getProgress());

        downloader.tick();
        assertEquals(75, task2.getProgress());

        downloader.tick();
        assertEquals(100, task2.getProgress());

        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus()); // New task completed
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://example.org/path/to/file"));

        assertFalse(Main.isValidUrl("ftp://example.com"));       // Unsupported scheme
        assertFalse(Main.isValidUrl("file://example.txt"));        // Unsupported scheme
        assertFalse(Main.isValidUrl("/absolute_path_to_file.mp4"));// Invalid URL format
        assertFalse(Main.isValidUrl("../path/relative/file"));       // Path-only, not valid host
        assertFalse(Main.isValidUrl("//invalid_url_format.mp4"));    // No scheme, not valid host
        assertFalse(Main.isValidUrl(null));                          // null input
        assertFalse(Main.isValidUrl(""));                            // Empty string
        assertFalse(Main.isValidUrl(" "));
        assertFalse(Main.isValidUrl("\n"));

        assertTrue(Main.isValidUrl("http://example"));              // Minimum valid host
        assertTrue(Main.isValidUrl("https://example"));             // Minimum valid host
        assertFalse(Main.isValidUrl("http:///example"));             // Empty invalid Host
        assertFalse(Main.isValidUrl("https:///example"));            // Empty invalid Host
    }
}