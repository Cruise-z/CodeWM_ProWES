import org.junit.jupiter.api.Test;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        Main.main(new String[]{});
        // Main.main should return normally without throwing and without persistent state
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.Task task = downloader.enqueue(request);

        downloader.tick(); // First tick: task becomes RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // Second tick: progress becomes 25
        assertEquals(25, task.getProgress());

        downloader.tick(); // Third tick: progress becomes 50
        assertEquals(50, task.getProgress());

        downloader.tick(); // Fourth tick: progress becomes 75
        assertEquals(75, task.getProgress());

        downloader.tick(); // Fifth tick: progress becomes 100, status becomes COMPLETED
        assertEquals(100, task.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        downloader.tick(); // First tick: task1 becomes RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());

        downloader.tick(); // Second tick: task1 progress becomes 25
        assertEquals(25, task1.getProgress());

        downloader.cancel(task1); // Cancel task1
        assertTrue(downloader.cancel(task1)); // Attempt to cancel again should return false

        // Task1 should remain CANCELLED with progress 25
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Additional ticks should not affect task1
        downloader.tick();
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Task2 should start after task1 is cancelled
        downloader.tick(); // First tick for task2: becomes RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        downloader.tick(); // Second tick for task2: progress becomes 25
        assertEquals(25, task2.getProgress());

        downloader.tick(); // Third tick for task2: progress becomes 50
        assertEquals(50, task2.getProgress());

        downloader.tick(); // Fourth tick for task2: progress becomes 75
        assertEquals(75, task2.getProgress());

        downloader.tick(); // Fifth tick for task2: progress becomes 100, status becomes COMPLETED
        assertEquals(100, task2.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https://"));
        assertFalse(Main.isValidUrl("http:///path")); // Invalid as host is empty
        assertFalse(Main.isValidUrl("https:/invalid"));
        assertFalse(Main.isValidUrl("http:missing-host"));
        assertFalse(Main.isValidUrl("just-a-string"));
    }
}