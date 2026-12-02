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

        // After 2 ticks, task should be at progress 25
        downloader.tick();
        assertEquals(25, task.getProgress());

        // After 3 ticks, task should be at progress 50
        downloader.tick();
        assertEquals(50, task.getProgress());

        // After 4 ticks, task should be at progress 75
        downloader.tick();
        assertEquals(75, task.getProgress());

        // After 5 ticks, task should be COMPLETED at progress 100
        downloader.tick();
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.Downloader downloader = new Main.Downloader();

        // Enqueue two tasks with the same desired name
        Main.DownloadRequest request1 = new Main.DownloadRequest("https://example.com", Main.Format.MP4, "demo_file.mp4");
        Main.DownloadRequest request2 = new Main.DownloadRequest("https://example.com", Main.Format.MP4, "demo_file.mp4");
        
        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        // Normalize names and check they are correct
        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        // Advance the queue to make task1 RUNNING and then cancel it
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());
        
        // Progress to 25%
        downloader.tick();
        assertEquals(25, task1.getProgress());
        
        // Cancel task1
        boolean cancelResult = downloader.cancel(task1);
        assertTrue(cancelResult);
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress()); // Progress should be frozen
        
        // Subsequent ticks should not change task1's progress
        downloader.tick();
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());
        
        // task2 should eventually become RUNNING and COMPLETED
        // After 3 more ticks, task2 should be started and at progress 0
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());
        
        // After 4 ticks, task2 should be at progress 25
        downloader.tick();
        assertEquals(25, task2.getProgress());
        
        // After 5 ticks, task2 should be at progress 50
        downloader.tick();
        assertEquals(50, task2.getProgress());
        
        // After 6 ticks, task2 should be at progress 75
        downloader.tick();
        assertEquals(75, task2.getProgress());
        
        // After 7 ticks, task2 should be COMPLETED at progress 100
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
        assertFalse(Main.isValidUrl("ftp://example.com")); // Invalid scheme
        assertFalse(Main.isValidUrl("https:///"));          // No host
        assertFalse(Main.isValidUrl("http:/host"));         // Invalid slashes
        assertFalse(Main.isValidUrl("https:"));              // No slashes after scheme
        assertFalse(Main.isValidUrl("https://"));           // No host
        assertFalse(Main.isValidUrl("http://"));             // No host
    }
}