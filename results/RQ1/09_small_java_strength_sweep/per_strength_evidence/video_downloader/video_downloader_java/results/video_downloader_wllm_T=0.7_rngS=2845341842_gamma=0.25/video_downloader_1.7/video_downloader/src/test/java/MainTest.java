import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This test ensures that Main.main does not throw any exceptions and exits normally
        Main.main(new String[]{});
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        // Test the progress lifecycle: from PENDING to COMPLETED
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "video.mp4");
        Main.Task task = downloader.enqueue(request);

        // After 1 tick, the task should be RUNNING with progress 0
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        // After 4 more ticks, the task should be COMPLETED with progress 100
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        // Test cancellation freezes progress and handles safe naming collisions
        Main.Downloader downloader = new Main.Downloader();

        // Enqueue first task
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file.mp4");
        Main.Task task1 = downloader.enqueue(request1);

        // Enqueue second task with same name
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file.mp4");
        Main.Task task2 = downloader.enqueue(request2);

        // After 1 tick, first task should be RUNNING with progress 0
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());

        // Cancel first task after 1 tick (progress should be 25)
        downloader.tick();
        downloader.cancel(task1);
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Additional ticks should not change progress of first task
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Second task should now be RUNNING with progress 0
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        // After 4 more ticks, second task should be COMPLETED with progress 100
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());

        // Verify safe naming collision handling
        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());
    }

    @Test
    public void testUrlValidationRules() {
        // Test URL validation rules
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///")); // Invalid host
        assertFalse(Main.isValidUrl("http://")); // Invalid host
        assertFalse(Main.isValidUrl("http://.")); // Invalid host
        assertFalse(Main.isValidUrl("http://..")); // Invalid host
        assertFalse(Main.isValidUrl("http://...")); // Invalid host
        assertFalse(Main.isValidUrl("http://example..com")); // Invalid host
        assertFalse(Main.isValidUrl("http://example...com")); // Invalid host
        assertFalse(Main.isValidUrl("http://example.c..om")); // Invalid host
        assertFalse(Main.isValidUrl("http://example.c...om")); // Invalid host
    }
}