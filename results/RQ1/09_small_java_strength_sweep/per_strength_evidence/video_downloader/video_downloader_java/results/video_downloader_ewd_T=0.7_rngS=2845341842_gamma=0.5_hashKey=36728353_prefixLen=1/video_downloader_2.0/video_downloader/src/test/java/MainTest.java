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
        // If the main method returns without throwing, the test passes.
    }

    @Test
    void testProgressLifecycleToCompleted() {
        Main.DownloadRequest request = new Main.DownloadRequest("https://example.com", Main.Format.MP4, "demo");
        Main.Task task = downloader.enqueue(request);

        downloader.tick(); // Move to RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // Progress to 25
        downloader.tick(); // Progress to 50
        downloader.tick(); // Progress to 75
        downloader.tick(); // Progress to 100 and COMPLETED

        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    void testCancellationFreezesProgressAndSafeNames() {
        Main.DownloadRequest request1 = new Main.DownloadRequest("https://example.com", Main.Format.MP4, "demo file");
        Main.DownloadRequest request2 = new Main.DownloadRequest("https://example.com", Main.Format.MP4, "demo file");

        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        downloader.tick(); // Move task1 to RUNNING at progress 0
        downloader.tick(); // Progress task1 to 25
        downloader.cancel(task1); // Cancel task1 at progress 25

        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        downloader.tick(); // task2 should start running
        downloader.tick(); // Progress task2 to 25
        downloader.tick(); // Progress task2 to 50
        downloader.tick(); // Progress task2 to 75
        downloader.tick(); // Progress task2 to 100 and COMPLETED

        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());

        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());
    }

    @Test
    void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https://"));

        assertThrows(IllegalArgumentException.class, () -> {
            Main.DownloadRequest request = new Main.DownloadRequest("ftp://example.com", Main.Format.MP4, "demo");
            downloader.enqueue(request);
        });

        assertThrows(IllegalArgumentException.class, () -> {
            Main.DownloadRequest request = new Main.DownloadRequest("https://", Main.Format.MP4, "demo");
            downloader.enqueue(request);
        });
    }

    private void assertTrue(boolean condition) {
        if (!condition) {
            throw new AssertionError("Assertion failed: Expected true but was false.");
        }
    }

    private void assertFalse(boolean condition) {
        if (condition) {
            throw new AssertionError("Assertion failed: Expected false but was true.");
        }
    }
}