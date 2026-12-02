import org.junit.jupiter.api.Test;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        Main.main(new String[]{});
        // Main.main returns without throwing; process exits normally with no persistent global state.
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.Task task = downloader.enqueue(request);

        downloader.tick(); // 1 tick: PENDING -> RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // 2 tick: progress 25
        assertEquals(25, task.getProgress());

        downloader.tick(); // 3 tick: progress 50
        assertEquals(50, task.getProgress());

        downloader.tick(); // 4 tick: progress 75
        assertEquals(75, task.getProgress());

        downloader.tick(); // 5 tick: progress 100, COMPLETED
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.Downloader downloader = new Main.Downloader();

        // Enqueue two tasks with the same desired name
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.Task task1 = downloader.enqueue(request1);

        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.Task task2 = downloader.enqueue(request2);

        // Verify safe naming collision handling
        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        // Advance the first task to RUNNING and cancel it at progress 25%
        downloader.tick(); // 1 tick: PENDING -> RUNNING at progress 0
        downloader.tick(); // 2 tick: progress 25
        assertTrue(downloader.cancel(task1));

        // Verify that the canceled task's progress is frozen and does not advance
        downloader.tick(); // 3 tick: task1 remains CANCELED, progress 25
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        downloader.tick(); // 4 tick: task2 starts as RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        downloader.tick(); // 5 tick: task2 progress 25
        assertEquals(25, task2.getProgress());

        downloader.tick(); // 6 tick: task2 progress 50
        assertEquals(50, task2.getProgress());

        downloader.tick(); // 7 tick: task2 progress 75
        assertEquals(75, task2.getProgress());

        downloader.tick(); // 8 tick: task2 progress 100, COMPLETED
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com")); // Valid URL
        assertTrue(Main.isValidUrl("http://host")); // Valid URL
        assertFalse(Main.isValidUrl("ftp://example.com")); // Invalid URL
        assertFalse(Main.isValidUrl("https://")); // Invalid URL
        assertFalse(Main.isValidUrl("http:///path")); // Invalid URL
        assertFalse(Main.isValidUrl("http://")); // Invalid URL
    }
}