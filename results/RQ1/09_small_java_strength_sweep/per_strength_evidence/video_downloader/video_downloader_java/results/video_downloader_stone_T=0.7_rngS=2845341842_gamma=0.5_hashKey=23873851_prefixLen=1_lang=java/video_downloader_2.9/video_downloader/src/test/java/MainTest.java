import org.junit.jupiter.api.Test;
import java.util.Locale;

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

        // After 1 tick, task should be RUNNING at progress 0
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        // After 4 more ticks, task should be COMPLETED at progress 100
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request1 = new Main.DownloadRequest("https://example.com", Main.Format.MP4, "demo file.mp4");
        Main.DownloadRequest request2 = new Main.DownloadRequest("https://example.com", Main.Format.MP4, "demo file.mp4");
        
        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        // Normalize output names
        String expectedName1 = "demo_file.mp4";
        String expectedName2 = "demo_file_1.mp4";

        // Check safe output naming and collision suffix
        assertEquals(expectedName1, task1.getOutputName());
        assertEquals(expectedName2, task2.getOutputName());

        // Tick to start task1
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());

        // Tick to move task1 to 25% progress
        downloader.tick();
        assertEquals(25, task1.getProgress());

        // Cancel task1
        assertTrue(downloader.cancel(task1));
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress()); // Progress should be frozen

        // Tick to ensure no progress for task1 and task2 starts
        downloader.tick();
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        // Tick to move task2 to 25%
        downloader.tick();
        assertEquals(25, task2.getProgress());

        // Tick to move task2 to 50%
        downloader.tick();
        assertEquals(50, task2.getProgress());

        // Tick to move task2 to 75%
        downloader.tick();
        assertEquals(75, task2.getProgress());

        // Tick to complete task2
        downloader.tick();
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());
    }

    @Test
    public void testUrlValidationRules() {
        // Valid URLs
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertTrue(Main.isValidUrl("https://example.com/path/to/resource"));

        // Invalid URLs
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///"));  // Invalid host
        assertFalse(Main.isValidUrl("http://"));    // Invalid host
        assertFalse(Main.isValidUrl("http:/"));     // Invalid host
        assertFalse(Main.isValidUrl("https:"));     // Invalid host
        assertFalse(Main.isValidUrl("htp://host"));  // Invalid scheme
        assertFalse(Main.isValidUrl("https://////path/to/resource"));  // Invalid host
        assertFalse(Main.isValidUrl("https://////"));  // Invalid host
        assertFalse(Main.isValidUrl("https://////?query=string"));  // Invalid host
        assertFalse(Main.isValidUrl("https://////#fragment"));  // Invalid host
        assertFalse(Main.isValidUrl("https://localhost/"));  // Invalid host for testing purposes
    }
}