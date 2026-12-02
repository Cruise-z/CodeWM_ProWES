import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    private Main.Downloader downloader;
    private Main.DownloadRequest request1;
    private Main.DownloadRequest request2;

    @BeforeEach
    public void setUp() {
        downloader = new Main.Downloader();
        request1 = new Main.DownloadRequest("https://example.com/video", Main.Format.MP4, "Demo File");
        request2 = new Main.DownloadRequest("https://example.com/another_video", Main.Format.WEBM, "Demo File");
    }

    @Test
    public void testMainEntryPoint_noCrash() {
        Main.main(new String[]{});
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        Main.Task task = downloader.enqueue(request1);
        downloader.tick(); // Move to RUNNING
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // Progress to 25%
        downloader.tick(); // Progress to 50%
        downloader.tick(); // Progress to 75%
        downloader.tick(); // Progress to 100% and COMPLETED

        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.Task task1 = downloader.enqueue(request1);
        downloader.enqueue(request2); // Same desired name, different format

        downloader.tick(); // Move task1 to RUNNING
        downloader.tick(); // Progress task1 to 25%

        assertTrue(downloader.cancel(task1)); // Cancel task1

        downloader.tick(); // Try to make progress on canceled task1
        downloader.tick(); // Start next PENDING task (task2)

        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        downloader.tick(); // Progress task2 to 25%
        downloader.tick(); // Progress task2 to 50%
        downloader.tick(); // Progress task2 to 75%
        downloader.tick(); // Progress task2 to 100% and COMPLETED

        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file.webm", downloader.tasks.get(1).getOutputName()); // task2
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));

        assertFalse(Main.isValidUrl("ftp://example.com")); // Invalid scheme
        assertFalse(Main.isValidUrl("https://")); // Empty host
    }
}