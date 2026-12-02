import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    private Main.Downloader downloader;

    @BeforeEach
    public void setUp() {
        downloader = new Main.Downloader();
    }

    @Test
    public void testMainEntryPoint_noCrash() {
        Main.main(new String[]{});
        // Main.main should return normally without crashing
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        Main.DownloadRequest request = new Main.DownloadRequest(
                "https://example.com",
                Main.Format.MP4,
                "output_file");

        Main.Task task = downloader.enqueue(request);

        downloader.tick(); // First tick: PENDING -> RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // Progress 25%
        downloader.tick(); // Progress 50%
        downloader.tick(); // Progress 75%
        downloader.tick(); // Progress 100%, status COMPLETED

        assertEquals(100, task.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.DownloadRequest request1 = new Main.DownloadRequest(
                "https://example.com",
                Main.Format.MP4,
                "Demo file");

        Main.DownloadRequest request2 = new Main.DownloadRequest(
                "https://example2.com",
                Main.Format.WEBM,
                "Demo file");

        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        downloader.tick(); // First tick: PENDING -> RUNNING at progress 0
        downloader.tick(); // Progress 25%

        assertTrue(downloader.cancel(task1)); // Cancel first task

        downloader.tick(); // No progression for task1, next PENDING task (task2) is not started yet
        downloader.tick(); // No progression for task1, task2 still in PENDING
        downloader.tick(); // No progression for task1, task2 still in PENDING

        assertEquals(25, task1.getProgress());
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());

        downloader.tick(); // task2 transitions from PENDING -> RUNNING at progress 0
        downloader.tick(); // task2 progress 25%
        downloader.tick(); // task2 progress 50%
        downloader.tick(); // task2 progress 75%
        downloader.tick(); // task2 progress 100%, status COMPLETED

        assertEquals(25, task1.getProgress());
        assertEquals("demo_file_1.mp4", task2.getOutputName());
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(100, task2.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://example.org"));

        assertFalse(Main.isValidUrl("ftp://example.com")); // Scheme is not http/https
        assertFalse(Main.isValidUrl("https://"));             // Empty host
    }
}