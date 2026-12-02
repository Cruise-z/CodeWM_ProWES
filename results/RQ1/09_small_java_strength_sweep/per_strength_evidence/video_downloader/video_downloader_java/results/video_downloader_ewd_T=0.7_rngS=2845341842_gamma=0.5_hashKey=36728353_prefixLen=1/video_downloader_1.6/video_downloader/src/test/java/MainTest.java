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
        // No exception is thrown and no IO operations are performed
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file.mp4");
        Main.Task task = downloader.enqueue(request);

        downloader.tick(); // Transition to RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // Progress to 25
        assertEquals(25, task.getProgress());

        downloader.tick(); // Progress to 50
        assertEquals(50, task.getProgress());

        downloader.tick(); // Progress to 75
        assertEquals(75, task.getProgress());

        downloader.tick(); // Progress to 100 and COMPLETED
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file.mp4");
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file.mp4");
        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        downloader.tick(); // Transition task1 to RUNNING at progress 0
        downloader.tick(); // Progress task1 to 25
        assertTrue(downloader.cancel(task1)); // Cancel task1 at 25%

        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        downloader.tick(); // No effect on cancelled task1; start task2
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        downloader.tick(); // Progress task2 to 25
        assertEquals(25, task2.getProgress());

        downloader.tick(); // Progress task2 to 50
        assertEquals(50, task2.getProgress());

        downloader.tick(); // Progress task2 to 75
        assertEquals(75, task2.getProgress());

        downloader.tick(); // Progress task2 to 100 and COMPLETED
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https://"));
        assertFalse(Main.isValidUrl(""));
        assertFalse(Main.isValidUrl(null));
        assertFalse(Main.isValidUrl("http:///"));
        assertFalse(Main.isValidUrl("https:// "));
        assertFalse(Main.isValidUrl("http://.."));
        assertFalse(Main.isValidUrl("http://localhost:8080/path"));
        assertTrue(Main.isValidUrl("http://localhost:8080"));
        assertTrue(Main.isValidUrl("https://example.com/path/to/resource"));
        assertTrue(Main.isValidUrl("http://example.co.uk"));
    }

    @Test
    public void testEnqueueWithInvalidUrlThrowsException() {
        Main.DownloadRequest request = new Main.DownloadRequest("ftp://example.com", Main.Format.MP4, "demo_file.mp4");
        assertThrows(IllegalArgumentException.class, () -> downloader.enqueue(request));
    }
}