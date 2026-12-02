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
        Main.DownloadRequest request = new Main.DownloadRequest(
                "https://example.com/video.mp4",
                Main.Format.MP4,
                "demoFile.mp4");
        Main.Task task = downloader.enqueue(request);

        // After 1 tick: status should be RUNNING, progress 0
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        // After another 4 ticks: status should be COMPLETED, progress 100
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }

        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.Downloader downloader = new Main.Downloader();

        // Enqueue two tasks with same desired name and format
        Main.DownloadRequest request1 = new Main.DownloadRequest(
                "https://example.com/video.mp4",
                Main.Format.MP4,
                "demo file.mp4");
        Main.DownloadRequest request2 = new Main.DownloadRequest(
                "https://example.com/another_video.mp4",
                Main.Format.MP4,
                "demo file.mp4");
        
        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        // Verify safe output names with collision suffix applied
        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        // After first 2 ticks: First task should be canceled after reaching progress 25 (one start + one progress tick)
        downloader.tick();
        downloader.tick();
        assertTrue(downloader.cancel(task1));

        // Verify canceled task does not move forward in progress; remains at 25 and status as CANCELED
        assertEquals(25, task1.getProgress());
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());

        // Additional ticks should only affect non-CANCELLED tasks
        // Second task should be started and progressed
        downloader.tick();
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(25, task2.getProgress());
    }

    @Test
    public void testUrlValidationRules() {
        // Valid URLs
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        // Invalid URLs
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///"));  // Invalid host
        assertFalse(Main.isValidUrl("https:"));     // No double slash
        assertFalse(Main.isValidUrl("https:////"));// Invalid host
        // Optional path is acceptable
        assertTrue(Main.isValidUrl("https://host/some/path"));
        // Trailing slash in URL is acceptable
        assertTrue(Main.isValidUrl("https://host/some/path/"));
        // Query parameters in URL is acceptable
        assertTrue(Main.isValidUrl("https://host/some/path?query=value"));

        // Invalid URLs (Host absence or incorrect format)
        assertFalse(Main.isValidUrl("https:"));       // Missing host
        assertFalse(Main.isValidUrl("https:///"));     // Incorrect host
        assertFalse(Main.isValidUrl("https://////"));  // Incorrect host
        assertFalse(Main.isValidUrl("https:invalidhost"));
        // Malformed scheme
        assertFalse(Main.isValidUrl("htp://host"));
        // Missing scheme
        assertFalse(Main.isValidUrl("https:host"));    // Missing //
    }

}