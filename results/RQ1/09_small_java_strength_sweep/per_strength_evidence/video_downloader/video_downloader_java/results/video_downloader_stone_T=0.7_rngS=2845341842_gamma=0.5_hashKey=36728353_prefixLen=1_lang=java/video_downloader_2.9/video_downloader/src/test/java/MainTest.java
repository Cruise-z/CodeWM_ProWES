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
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo");
        Main.Task task = downloader.enqueue(request);

        downloader.tick(); // Transition to RUNNING
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // Progress to 25
        downloader.tick(); // Progress to 50
        downloader.tick(); // Progress to 75
        downloader.tick(); // Progress to 100
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo");
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo");
        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        downloader.tick(); // task1 becomes RUNNING
        downloader.tick(); // task1 progress to 25
        assertTrue(downloader.cancel(task1)); // Cancel task1
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        downloader.tick(); // No progress on cancelled task1
        downloader.tick(); // task2 becomes RUNNING
        downloader.tick(); // task2 progress to 25
        downloader.tick(); // task2 progress to 50
        downloader.tick(); // task2 progress to 75
        downloader.tick(); // task2 progress to 100
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());

        assertEquals("demo.mp4", task1.getOutputName());
        assertEquals("demo_1.mp4", task2.getOutputName());
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///"));
        assertFalse(Main.isValidUrl("http:"));
        assertFalse(Main.isValidUrl("http:///"));
        assertFalse(Main.isValidUrl("http:invalid"));

        assertThrows(IllegalArgumentException.class, () -> {
            downloader.enqueue(new Main.DownloadRequest("ftp://example.com", Main.Format.WEBM, "output"));
        });

        assertThrows(IllegalArgumentException.class, () -> {
            downloader.enqueue(new Main.DownloadRequest("https:///", Main.Format.WEBM, "output"));
        });

        assertThrows(IllegalArgumentException.class, () -> {
            downloader.enqueue(new Main.DownloadRequest("http:", Main.Format.WEBM, "output"));
        });

        assertThrows(IllegalArgumentException.class, () -> {
            downloader.enqueue(new Main.DownloadRequest("http://", Main.Format.WEBM, "output"));
        });

        assertThrows(IllegalArgumentException.class, () -> {
            downloader.enqueue(new Main.DownloadRequest("http:invalid", Main.Format.WEBM, "output"));
        });
    }
}