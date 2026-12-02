import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    private Main.Downloader downloader;

    @BeforeEach
    public void setUp() {
        downloader = new Main.Downloader();
    }

    @Test
    public void testMainEntryPoint_noCrash() {
        Main.main(new String[]{});
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        String url = "https://example.com/video";
        String desiredOutputName = "output";

        Main.DownloadRequest request = new Main.DownloadRequest(url, Main.Format.MP4, desiredOutputName);
        Main.Task task = downloader.enqueue(request);

        downloader.tick(); // First tick, task transitions from PENDING to RUNNING
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // Progress 0 -> 25
        downloader.tick(); // Progress 25 -> 50
        downloader.tick(); // Progress 50 -> 75
        downloader.tick(); // Progress 75 -> 100
        downloader.tick(); // Status COMPLETED

        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
        assertEquals("output.mp4", task.getOutputName());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        String url = "https://example.com/video";
        String desiredOutputName = "Demo file  with spaces";

        // First Task
        Main.DownloadRequest request1 = new Main.DownloadRequest(url, Main.Format.WEBM, desiredOutputName);
        Main.Task task1 = downloader.enqueue(request1);

        downloader.tick(); // Start first task
        downloader.tick(); // Progress 0 -> 25
        assertTrue(downloader.cancel(task1)); // Cancel the task while at 25%
        downloader.tick(); // No progress on canceled task

        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());
        assertEquals("demo_file.webm", task1.getOutputName());

        // Second Task with same desired name
        String desiredOutputName2 = desiredOutputName;
        Main.DownloadRequest request2 = new Main.DownloadRequest(url, Main.Format.WEBM, desiredOutputName2);
        Main.Task task2 = downloader.enqueue(request2);

        downloader.tick(); // Start second task
        downloader.tick(); // Progress 0 -> 25
        downloader.tick(); // Progress 25 -> 50
        downloader.tick(); // Progress 50 -> 75
        downloader.tick(); // Progress 75 -> 100
        downloader.tick(); // Status COMPLETED

        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());
        assertEquals("demo_file_1.webm", task2.getOutputName());
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com")); // Valid http(s) with non-empty host
        assertTrue(Main.isValidUrl("http://example.org/video")); // Valid http(s) with non-empty host and path
        assertFalse(Main.isValidUrl("ftp://example.com")); // Invalid scheme
        assertFalse(Main.isValidUrl("https://")); // Empty host
    }
}