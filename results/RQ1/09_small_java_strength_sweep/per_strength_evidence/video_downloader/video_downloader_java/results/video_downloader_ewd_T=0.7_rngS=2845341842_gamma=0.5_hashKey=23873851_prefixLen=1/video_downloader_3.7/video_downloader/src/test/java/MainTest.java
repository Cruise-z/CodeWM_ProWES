import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        Main.main(new String[]{});
        // No assertions needed as main should return normally without throwing
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("https://example.com", Main.Format.MP4, "demo_file.mp4");
        Main.Task task = downloader.enqueue(request);

        // After 1 tick: RUNNING at progress 0
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        // After total 5 ticks: COMPLETED at progress 100
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.Downloader downloader = new Main.Downloader();

        // Enqueue two tasks with the same desired name
        Main.DownloadRequest request1 = new Main.DownloadRequest("https://example.com", Main.Format.MP4, "demo file.mp4");
        Main.DownloadRequest request2 = new Main.DownloadRequest("https://host", Main.Format.MP4, "demo file.mp4");
        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        // Normalize output names and verify they are correct
        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        // After 2 ticks: First task at progress 25, second still PENDING
        downloader.tick();
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(25, task1.getProgress());
        assertEquals(Main.TaskStatus.PENDING, task2.getStatus());

        // Cancel the first task
        boolean canceled = downloader.cancel(task1);
        assertTrue(canceled);
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress()); // Progress should be frozen

        // Subsequent tick does not increase progress for the canceled task
        downloader.tick();
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Second task should now start
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());
    }

    @Test
    public void testUrlValidationRules() {
        // Valid URLs
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        // Invalid URLs
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///"));  // No host
        assertFalse(Main.isValidUrl("https:"));     // No slash
        assertFalse(Main.isValidUrl("htp://host"));  // Invalid scheme
        assertFalse(Main.isValidUrl("https:host"));   // Missing slashes
    }
}