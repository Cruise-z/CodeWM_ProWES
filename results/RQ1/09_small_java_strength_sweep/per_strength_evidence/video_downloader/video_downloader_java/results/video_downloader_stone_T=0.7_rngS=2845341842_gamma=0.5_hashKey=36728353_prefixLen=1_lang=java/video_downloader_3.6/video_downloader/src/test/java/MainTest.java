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
        // No exception is thrown, and no IO is performed.
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        Main.DownloadRequest request = new Main.DownloadRequest(
                "https://example.com/video", Main.Format.MP4, "myVideo.mp4");
        Main.Task task = downloader.enqueue(request);

        downloader.tick(); // Transition PENDING to RUNNING
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // Progress to 25
        downloader.tick(); // Progress to 50
        downloader.tick(); // Progress to 75
        downloader.tick(); // Progress to 100

        assertEquals(100, task.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.DownloadRequest request1 = new Main.DownloadRequest(
                "https://example.com/video", Main.Format.MP4, "demo-file.mp4");
        Main.DownloadRequest request2 = new Main.DownloadRequest(
                "https://example.com/another-video", Main.Format.MP4, "demo-file.mp4");

        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        downloader.tick(); // Transition PENDING to RUNNING for task1
        downloader.tick(); // Progress task1 to 25
        assertTrue(downloader.cancel(task1)); // Cancel task1
        assertFalse(downloader.cancel(task1)); // Canceling task1 again should return false

        assertEquals(25, task1.getProgress());
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());

        downloader.tick(); // No progress on cancelled task1; start task2
        downloader.tick(); // Progress task2 to 25
        downloader.tick(); // Progress task2 to 50
        downloader.tick(); // Progress task2 to 75
        downloader.tick(); // Progress task2 to 100

        assertEquals(25, task1.getProgress()); // task1's progress is frozen
        assertEquals(100, task2.getProgress());
        assertEquals("demo-file_1.mp4", task2.getOutputName());
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://example.com/path/to/resource"));
        assertTrue(Main.isValidUrl("https://example.com/"));

        assertFalse(Main.isValidUrl("ftp://example.com")); // Invalid scheme
        assertFalse(Main.isValidUrl("http:///")); // Empty host
        assertFalse(Main.isValidUrl("https://")); // Empty host
    }

    @Test
    public void testEnqueueWithInvalidUrlThrowsException() {
        Main.DownloadRequest request = new Main.DownloadRequest(
                "ftp://example.com/video", Main.Format.WEBM, "myVideo.webm");

        assertThrows(IllegalArgumentException.class, () -> {
            downloader.enqueue(request);
        }, "Should throw IllegalArgumentException for invalid URL");
    }
}