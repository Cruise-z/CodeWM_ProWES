import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This test ensures that Main.main() starts and returns normally without throwing exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        // Test the lifecycle of a task from PENDING to COMPLETED
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("https://example.com", Main.Format.MP4, "demo_file.mp4");
        Main.Task task = downloader.enqueue(request);

        // After 1 tick, the task should be RUNNING with progress 0
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        // After 5 total ticks (1 start + 4 progress), the task should be COMPLETED with progress 100
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        // Test cancellation and safe naming with name collision handling
        Main.Downloader downloader = new Main.Downloader();

        // Enqueue two tasks with the same desired name and format
        Main.DownloadRequest request1 = new Main.DownloadRequest("https://example.com", Main.Format.MP4, "demo file.mp4");
        Main.Task task1 = downloader.enqueue(request1);
        Main.DownloadRequest request2 = new Main.DownloadRequest("https://example.com", Main.Format.MP4, "demo file.mp4");
        Main.Task task2 = downloader.enqueue(request2);

        // Check normalized output names
        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        // Cancel the first task after reaching progress 25
        downloader.tick(); // Start task1
        downloader.tick(); // Progress 25
        assertTrue(downloader.cancel(task1));

        // Subsequent ticks should not increase the progress of task1
        downloader.tick(); // Progress should remain 25
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Check that the second task starts and completes correctly
        downloader.tick(); // Start task2
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        // Complete task2
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());
    }

    @Test
    public void testUrlValidationRules() {
        // Test URL validation rules
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///")); // Invalid URL with empty host
        assertFalse(Main.isValidUrl("http://")); // Invalid URL with empty host
        assertFalse(Main.isValidUrl("https://.")); // Invalid URL with invalid host
        assertFalse(Main.isValidUrl("https://..")); // Invalid URL with invalid host
        assertTrue(Main.isValidUrl("https://example.com/path/to/resource")); // Valid URL with path
        assertTrue(Main.isValidUrl("http://host/path/to/resource")); // Valid URL with path
    }
}