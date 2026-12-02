import org.junit.jupiter.api.Test;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // Test that Main.main returns without throwing; process exits normally with no persistent global state.
        Main.main(new String[]{});
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        // Test deterministic tick lifecycle: enqueue valid task; after 1 tick RUNNING at 0; after total 5 ticks COMPLETED at 100.
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file.mp4");
        Main.Task task = downloader.enqueue(request);

        downloader.tick(); // First tick, task becomes RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // Second tick, progress becomes 25
        assertEquals(25, task.getProgress());

        downloader.tick(); // Third tick, progress becomes 50
        assertEquals(50, task.getProgress());

        downloader.tick(); // Fourth tick, progress becomes 75
        assertEquals(75, task.getProgress());

        downloader.tick(); // Fifth tick, progress becomes 100, task becomes COMPLETED
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        // Test cancellation freezes progress and safe naming collision handling: two tasks with same desired name -> demo_file.mp4 and demo_file_1.mp4; cancel first at 25%; progress frozen.
        Main.Downloader downloader = new Main.Downloader();

        // Enqueue first task
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file.mp4");
        Main.Task task1 = downloader.enqueue(request1);

        // Enqueue second task with the same desired name
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file.mp4");
        Main.Task task2 = downloader.enqueue(request2);

        // Check normalized output names
        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        // Tick twice to move the first task to progress 25
        downloader.tick(); // First tick, task1 becomes RUNNING at progress 0
        downloader.tick(); // Second tick, task1 progress becomes 25
        assertEquals(25, task1.getProgress());

        // Cancel the first task
        assertTrue(downloader.cancel(task1));
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress()); // Progress remains at 25

        // Tick three more times to ensure task1 does not advance and task2 starts and completes
        downloader.tick(); // Third tick, task2 starts as RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        downloader.tick(); // Fourth tick, task2 progress becomes 25
        assertEquals(25, task2.getProgress());

        downloader.tick(); // Fifth tick, task2 progress becomes 50
        assertEquals(50, task2.getProgress());

        downloader.tick(); // Sixth tick, task2 progress becomes 75
        assertEquals(75, task2.getProgress());

        downloader.tick(); // Seventh tick, task2 progress becomes 100, task2 becomes COMPLETED
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());
    }

    @Test
    public void testUrlValidationRules() {
        // Test URL validation rule: accept only http/https with non-empty host; path optional.
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///"));
        assertFalse(Main.isValidUrl("http://")); // Invalid as the host is empty
        assertTrue(Main.isValidUrl("https://example.com/path/to/resource")); // Path is optional and acceptable
    }
}