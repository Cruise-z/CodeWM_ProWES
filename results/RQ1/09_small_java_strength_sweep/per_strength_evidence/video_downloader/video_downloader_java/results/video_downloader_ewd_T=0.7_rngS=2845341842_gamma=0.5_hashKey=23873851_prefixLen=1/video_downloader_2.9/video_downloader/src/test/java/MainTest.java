import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This test ensures that Main.main() starts and returns normally without throwing
        Main.main(new String[]{});
        // No assertions needed as long as main does not throw an exception
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "video.mp4");
        Main.Task task = downloader.enqueue(request);

        // After 1 tick, the task should be RUNNING at progress 0
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        // After 5 total ticks (1 start + 4 progress), status should be COMPLETED and progress 100
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }

        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.Downloader downloader = new Main.Downloader();

        // Enqueue two tasks with the same desired name and format
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo file.mp4");
        Main.DownloadRequest request2 = new Main.DownloadRequest("https://example.com", Main.Format.MP4, "demo file.mp4");
        
        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        // Safe output names should be 'demo_file.mp4' and 'demo_file_1.mp4'
        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        // Advance the queue to make the first task running and at progress 25 after two ticks
        downloader.tick();
        downloader.tick();

        // Cancel the first task
        assertTrue(downloader.cancel(task1));

        // Progress should remain 25 and status should be CANCELED
        assertEquals(25, task1.getProgress());
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());

        // Subsequent ticks should not increase its progress
        downloader.tick();
        assertEquals(25, task1.getProgress());
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());

        // The second task should eventually become COMPLETED
        // After another 3 ticks (1 start + 2 progress), second task should be RUNNING at progress 25
        downloader.tick();
        downloader.tick();

        // After another 2 ticks (more progress), second task should be COMPLETED at progress 100
        downloader.tick();
        downloader.tick();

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
        assertFalse(Main.isValidUrl("https:///"));  // Missing host
        assertFalse(Main.isValidUrl("htp://host"));  // Invalid scheme
        assertFalse(Main.isValidUrl("http:"));       // Missing host
        assertFalse(Main.isValidUrl("https:"));      // Missing host
    }
}