import org.junit.jupiter.api.Test;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This test checks that Main.main() returns without throwing any exceptions.
        Main.main(new String[]{});
        // No exception is expected, so if we reach here, the test passes.
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        // Setup
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.Task task = downloader.enqueue(request);

        // After 1 tick on a fresh queue, the single task is RUNNING at progress 0.
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        // After 5 total ticks (1 start + 4 progress), status is COMPLETED and progress is 100.
        downloader.tick();
        downloader.tick();
        downloader.tick();
        downloader.tick();
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        // Setup
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");

        // Enqueue two tasks with the same desired name
        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        // First task is canceled after reaching progress 25 (after 2 ticks)
        downloader.tick(); // Start first task
        downloader.tick(); // Progress to 25%
        assertTrue(downloader.cancel(task1));

        // Subsequent ticks do not increase the progress of the canceled task
        downloader.tick(); // Progress for task1 should remain at 25%, task2 should start
        downloader.tick(); // Progress for task2 should be 25%
        downloader.tick(); // Progress for task2 should be 50%
        downloader.tick(); // Progress for task2 should be 75%
        downloader.tick(); // Progress for task2 should be 100%, task2 should be COMPLETED

        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());
        assertEquals("demo_file.mp4", task1.getOutputName());

        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());
        assertEquals("demo_file_1.mp4", task2.getOutputName());
    }

    @Test
    public void testUrlValidationRules() {
        // Valid URLs
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));

        // Invalid URLs
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///"));
        assertFalse(Main.isValidUrl("http://")); // Empty host
        assertFalse(Main.isValidUrl("http:/example.com")); // Missing double slashes

        // Edge cases
        assertTrue(Main.isValidUrl("http://localhost"));
        assertTrue(Main.isValidUrl("https://example.com/path/to/resource"));
        assertFalse(Main.isValidUrl("http://")); // No host
        assertFalse(Main.isValidUrl("https://:8080")); // Empty host
    }
}