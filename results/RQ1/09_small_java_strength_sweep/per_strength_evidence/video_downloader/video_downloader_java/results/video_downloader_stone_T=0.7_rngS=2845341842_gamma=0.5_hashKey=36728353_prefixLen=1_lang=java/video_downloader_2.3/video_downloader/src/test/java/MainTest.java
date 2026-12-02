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
        // No exception is thrown, and no IO is performed
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo");
        Main.Task task = downloader.enqueue(request);

        downloader.tick(); // Transition to RUNNING
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // Progress to 25
        assertEquals(25, task.getProgress());

        downloader.tick(); // Progress to 50
        assertEquals(50, task.getProgress());

        downloader.tick(); // Progress to 75
        assertEquals(75, task.getProgress());

        downloader.tick(); // Progress to 100 and COMPLETED
        assertEquals(100, task.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo file");
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo file");

        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        downloader.tick(); // Transition task1 to RUNNING
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());

        downloader.tick(); // Progress task1 to 25
        assertEquals(25, task1.getProgress());

        assertTrue(downloader.cancel(task1)); // Cancel task1
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress()); // Progress remains frozen

        downloader.tick(); // No effect on canceled task1
        assertEquals(25, task1.getProgress());

        downloader.tick(); // Start task2
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        downloader.tick(); // Progress task2 to 25
        assertEquals(25, task2.getProgress());

        downloader.tick(); // Progress task2 to 50
        assertEquals(50, task2.getProgress());

        downloader.tick(); // Progress task2 to 75
        assertEquals(75, task2.getProgress());

        downloader.tick(); // Progress task2 to 100 and COMPLETED
        assertEquals(100, task2.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());

        // Check output names
        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));

        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https://"));
        assertFalse(Main.isValidUrl("http:///"));
        assertFalse(Main.isValidUrl("http://"));
        assertFalse(Main.isValidUrl("http:example.com"));

        assertThrows(IllegalArgumentException.class, () -> downloader.enqueue(new Main.DownloadRequest("ftp://example.com", Main.Format.MP4, "demo")));
        assertThrows(IllegalArgumentException.class, () -> downloader.enqueue(new Main.DownloadRequest("https://", Main.Format.MP4, "demo")));
        assertThrows(IllegalArgumentException.class, () -> downloader.enqueue(new Main.DownloadRequest("http://", Main.Format.MP4, "demo")));
        assertThrows(IllegalArgumentException.class, () -> downloader.enqueue(new Main.DownloadRequest("http:example.com", Main.Format.MP4, "demo")));
    }
}