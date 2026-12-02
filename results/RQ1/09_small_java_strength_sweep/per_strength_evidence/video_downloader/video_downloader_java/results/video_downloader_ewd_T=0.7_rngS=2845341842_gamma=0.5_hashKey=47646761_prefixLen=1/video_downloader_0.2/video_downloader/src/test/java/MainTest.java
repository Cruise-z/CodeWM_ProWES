import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This test ensures that Main.main() returns normally without any exceptions or side effects.
        Main.main(new String[]{});
        // No assertion needed as the method should simply return without error.
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("https://example.com", Main.Format.MP4, "demo_file");
        Main.Task task = downloader.enqueue(request);

        // After 1 tick, the task should be RUNNING with progress 0.
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        // After 5 total ticks, the task should be COMPLETED with progress 100.
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.Downloader downloader = new Main.Downloader();

        // Enqueue two tasks with the same desired name and format.
        Main.DownloadRequest request1 = new Main.DownloadRequest("https://example.com", Main.Format.MP4, "demo_file");
        Main.Task task1 = downloader.enqueue(request1);

        Main.DownloadRequest request2 = new Main.DownloadRequest("https://another-example.com", Main.Format.MP4, "demo_file");
        Main.Task task2 = downloader.enqueue(request2);

        // Verify that the output names are correctly normalized and handle collisions.
        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        // Cancel the first task after it reaches progress 25.
        downloader.tick(); // Start the first task.
        downloader.tick(); // Progress to 25.
        assertTrue(downloader.cancel(task1));

        // Subsequent ticks should not affect the canceled task's progress or status.
        downloader.tick(); // Progress would normally go to 50, but it's canceled.
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // The second task should start after the first task is canceled.
        downloader.tick(); // Start the second task.
        downloader.tick(); // Progress the second task to 25.
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(25, task2.getProgress());

        // Complete the second task.
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());
    }

    @Test
    public void testUrlValidationRules() {
        // Valid URLs
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));

        // Invalid URLs
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///")); // Missing host
        assertFalse(Main.isValidUrl("http://")); // Missing host
    }
}