import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This test checks that Main.main() returns normally without throwing any exceptions
        Main.main(new String[]{});
        // No assertions needed as the method should simply exit normally
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.Task task = downloader.enqueue(request);

        // First tick: task should move from PENDING to RUNNING at progress 0
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        // Next 4 ticks: task should progress to 25, 50, 75, and 100, then become COMPLETED
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.Downloader downloader = new Main.Downloader();

        // Enqueue two tasks with the same desired output name
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.Task task1 = downloader.enqueue(request1);

        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.Task task2 = downloader.enqueue(request2);

        // The output names should be safe and handle collisions correctly
        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        // Advance the first task to RUNNING and then cancel it
        downloader.tick(); // Move task1 to RUNNING
        downloader.cancel(task1); // Cancel task1

        // task1 should remain CANCELED with progress frozen at 0
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(0, task1.getProgress());

        // Next tick: task2 should start running since task1 is canceled
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        // Let task2 progress to completion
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
        assertFalse(Main.isValidUrl("https:///"));
        assertFalse(Main.isValidUrl("http://")); // Missing host
        assertFalse(Main.isValidUrl("http:/")); // Incorrect scheme format
        assertFalse(Main.isValidUrl("http:")); // Incorrect scheme format
        assertFalse(Main.isValidUrl("")); // Empty URL
        assertFalse(Main.isValidUrl(null)); // Null URL
    }
}