import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    private Main.Downloader downloader;

    @BeforeEach
    void setUp() {
        downloader = new Main.Downloader();
    }

    @Test
    void testMainEntryPoint_noCrash() {
        Main.main(new String[]{});
    }

    @Test
    void testProgressLifecycleToCompleted() {
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "output");
        Main.Task task = downloader.enqueue(request);

        downloader.tick(); // PENDING -> RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // Progress -> 25
        downloader.tick(); // Progress -> 50
        downloader.tick(); // Progress -> 75
        downloader.tick(); // Progress -> 100, COMPLETED

        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    void testCancellationFreezesProgressAndSafeNames() {
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        downloader.tick(); // task1 -> RUNNING at progress 0
        downloader.tick(); // task1 -> RUNNING at progress 25
        assertTrue(downloader.cancel(task1)); // task1 -> CANCELLED

        downloader.tick(); // task2 -> RUNNING at progress 0
        downloader.tick(); // task2 -> RUNNING at progress 25
        downloader.tick(); // task2 -> RUNNING at progress 50
        downloader.tick(); // task2 -> RUNNING at progress 75
        downloader.tick(); // task2 -> RUNNING at progress 100, COMPLETED

        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());
    }

    @Test
    void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///"));
        assertFalse(Main.isValidUrl("http://")); // Invalid due to empty host
    }

    @Test
    void testEnqueueInvalidUrlThrowsException() {
        Main.DownloadRequest request = new Main.DownloadRequest("ftp://example.com", Main.Format.MP4, "output");
        assertThrows(IllegalArgumentException.class, () -> {
            downloader.enqueue(request);
        });
    }
}