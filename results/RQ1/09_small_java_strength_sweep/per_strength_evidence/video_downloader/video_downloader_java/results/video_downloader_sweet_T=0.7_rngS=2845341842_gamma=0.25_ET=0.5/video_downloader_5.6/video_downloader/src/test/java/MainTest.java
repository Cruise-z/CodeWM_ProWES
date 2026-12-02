
import org.junit.jupiter.api.Test;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This test checks that Main.main does not throw any exceptions and exits normally without side effects.
        Main.main(new String[]{});
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        // This test checks the proper progress lifecycle: a task transitions from PENDING to RUNNING with 1 tick,
        // then advances to 25, 50, 75, and completes at 100.
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "video_name");
        Main.Task task = downloader.enqueue(request);

        // After 1 tick: the task should be RUNNING with progress 0.
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        // After 4 more ticks: the task should progress to 25, 50, 75, and reach progress 100.
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        // This test checks that:
        // 1. Two tasks with the same desired name and format are correctly assigned safe unique names.
        // 2. When cancelled, progress of the running task remains frozen until it reaches COMPLETED or is manually handled.
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo-file");
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo-file");

        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        // Verify unique safe task names.
        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        // Advance task1 to 25 progress with one tick.
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Cancel task1 after advancing it. Ensure the cancel operation succeeded, progress froze at 25, and status became CANCELLED.
        assertTrue(downloader.cancel(task1));
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Progress of the canceled task remains frozen on later ticks.
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // task2 transitions from PENDING to RUNNING with 1 tick.
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        // After 4 more ticks, task2 reaches COMPLETED and exits with 100.
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());
    }

    @Test
    public void testUrlValidationRules() {
        // This test checks different URL scenarios: validating that http and https URLs with valid hosts are accepted while invalid host URLs are rejected.
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///path"));
        assertFalse(Main.isValidUrl("http:"));
        assertFalse(Main.isValidUrl(""));
        
        // Additional URL tests with optional path and ports to ensure robust validation.
        assertTrue(Main.isValidUrl("http://example.com/path/to/resource"));
        assertTrue(Main.isValidUrl("https://example.com:8080"));
        assertFalse(Main.isValidUrl("http://examplecom."));
        assertFalse(Main.isValidUrl("http://example/."));
        assertFalse(Main.isValidUrl("http://example///resource"));
    }
}