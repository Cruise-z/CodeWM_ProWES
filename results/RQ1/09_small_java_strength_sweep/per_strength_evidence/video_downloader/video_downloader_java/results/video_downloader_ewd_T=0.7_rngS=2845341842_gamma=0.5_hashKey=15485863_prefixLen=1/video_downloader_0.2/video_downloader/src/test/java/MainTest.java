import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This test ensures that Main.main() returns normally without throwing any exceptions
        Main.main(new String[]{});
        // No assertion needed as the method should not throw any exceptions
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        // This test checks the lifecycle of a task from PENDING to COMPLETED
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file.mp4");
        Main.Task task = downloader.enqueue(request);

        // After 1 tick, the task should be RUNNING at progress 0
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        // After 5 total ticks, the task should be COMPLETED at progress 100
        for (int i = 1; i <= 4; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        // This test checks that cancellation freezes progress and handles safe naming with collisions
        Main.Downloader downloader = new Main.Downloader();

        // Enqueue two tasks with the same desired name
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file.mp4");
        Main.Task task1 = downloader.enqueue(request1);

        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file.mp4");
        Main.Task task2 = downloader.enqueue(request2);

        // First task should have output name 'demo_file.mp4'
        assertEquals("demo_file.mp4", task1.getOutputName());

        // Second task should have output name 'demo_file_1.mp4'
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        // After 2 ticks, the first task should be CANCELED at progress 25
        downloader.tick(); // Start first task
        downloader.tick(); // Progress to 25%
        assertTrue(downloader.cancel(task1));
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Subsequent ticks should not change the progress of the canceled task
        for (int i = 1; i <= 4; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // The second task should now be RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        // After 5 total ticks, the second task should be COMPLETED at progress 100
        for (int i = 1; i <= 4; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());
    }

    @Test
    public void testUrlValidationRules() {
        // This test checks the URL validation rules
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///"));
        assertFalse(Main.isValidUrl("http://")); // Invalid as host is empty
        assertFalse(Main.isValidUrl("http:/")); // Invalid as host is empty
        assertFalse(Main.isValidUrl("http:")); // Invalid as host is empty
        assertFalse(Main.isValidUrl("")); // Invalid as URL is empty
        assertFalse(Main.isValidUrl(null)); // Invalid as URL is null
    }
}