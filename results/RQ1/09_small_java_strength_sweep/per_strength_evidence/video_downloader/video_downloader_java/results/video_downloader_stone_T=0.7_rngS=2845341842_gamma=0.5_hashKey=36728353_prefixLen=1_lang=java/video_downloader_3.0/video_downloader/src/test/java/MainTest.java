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
        request1 = new Main.DownloadRequest("https://example.com/video", Main.Format.MP4, "Demo File");
        request2 = new Main.DownloadRequest("https://example.com/another-video", Main.Format.MP4, "Demo File");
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

        downloader.tick(); // Progress to 25
        downloader.tick(); // Progress to 50
        downloader.tick(); // Progress to 75
        downloader.tick(); // Progress to 100
        assertEquals(100, task.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        downloader.tick(); // Move task1 to RUNNING
        downloader.tick(); // Progress task1 to 25
        assertTrue(downloader.cancel(task1)); // Cancel task1
        downloader.tick(); // No progress change for task1
        downloader.tick(); // No progress change for task1
        downloader.tick(); // No progress change for task1
        downloader.tick(); // No progress change for task1
        assertEquals(25, task1.getProgress());
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());

        downloader.tick(); // Move task2 to RUNNING
        downloader.tick(); // Progress task2 to 25
        downloader.tick(); // Progress task2 to 50
        downloader.tick(); // Progress task2 to 75
        downloader.tick(); // Progress task2 to 100
        assertEquals(100, task2.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());

        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https://"));
        assertThrows(IllegalArgumentException.class, () -> downloader.enqueue(new Main.DownloadRequest("ftp://example.com", Main.Format.WEBM, "InvalidUrl")));
        assertThrows(IllegalArgumentException.class, () -> downloader.enqueue(new Main.DownloadRequest("https://", Main.Format.WEBM, "InvalidUrl")));
    }
}