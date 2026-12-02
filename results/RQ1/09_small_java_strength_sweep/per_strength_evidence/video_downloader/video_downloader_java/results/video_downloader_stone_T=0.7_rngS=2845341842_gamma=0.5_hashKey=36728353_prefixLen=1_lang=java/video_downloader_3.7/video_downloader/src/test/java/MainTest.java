import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    private Main.Downloader downloader;
    private Main.DownloadRequest request1;
    private Main.DownloadRequest request2;

    @BeforeEach
    public void setUp() {
        downloader = new Main.Downloader();
        request1 = new Main.DownloadRequest("http://example.com/video", Main.Format.MP4, "Demo File");
        request2 = new Main.DownloadRequest("https://example.com/video", Main.Format.WEBM, "Demo File");
    }

    @Test
    public void testMainEntryPoint_noCrash() {
        Main.main(new String[]{});
        // If this method returns without throwing, it passes the test.
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        Main.Task task = downloader.enqueue(request1);
        
        downloader.tick(); // PENDING -> RUNNING
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // Progress to 25%
        assertEquals(25, task.getProgress());

        downloader.tick(); // Progress to 50%
        assertEquals(50, task.getProgress());

        downloader.tick(); // Progress to 75%
        assertEquals(75, task.getProgress());

        downloader.tick(); // Progress to 100%, COMPLETED
        assertEquals(100, task.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        downloader.tick(); // PENDING -> RUNNING
        assertTrue(downloader.cancel(task1)); // Cancel the first task while it's RUNNING
        downloader.tick(); // No progress change for task1

        assertEquals(25, task1.getProgress()); // Progress stays at 25%
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());

        downloader.tick(); // task2 should start
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        downloader.tick(); // Progress to 25%
        downloader.tick(); // Progress to 50%
        downloader.tick(); // Progress to 75%
        downloader.tick(); // Progress to 100%, COMPLETED

        assertEquals(25, task1.getProgress()); // task1's progress remains frozen
        assertEquals(100, task2.getProgress());
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());

        // Check safe normalization and collision handling
        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.webm", task2.getOutputName());
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));

        assertFalse(Main.isValidUrl("ftp://example.com")); // Scheme is not http/https
        assertFalse(Main.isValidUrl("https://")); // Empty host
    }

    @Test
    public void testEnqueueWithInvalidUrlThrowsException() {
        Main.DownloadRequest badRequest = new Main.DownloadRequest("ftp://example.com", Main.Format.MP4, "Bad Request");
        assertThrows(IllegalArgumentException.class, () -> {
            downloader.enqueue(badRequest);
        });
    }
}