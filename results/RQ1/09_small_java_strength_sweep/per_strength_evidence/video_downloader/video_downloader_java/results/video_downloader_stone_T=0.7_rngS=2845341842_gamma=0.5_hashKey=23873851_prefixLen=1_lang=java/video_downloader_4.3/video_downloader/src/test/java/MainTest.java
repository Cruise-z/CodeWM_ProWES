import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This test checks the entrypoint does not crash
        Main.main(new String[]{});
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        // This test checks the lifecycle from PENDING to COMPLETED
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest(
                "https://example.com/video", Main.Format.MP4, "demo");
        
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
        // This test checks the cancellation and naming collisions
        Main.Downloader downloader = new Main.Downloader();
        
        // Enqueue two tasks with the same desired name
        Main.DownloadRequest request1 = new Main.DownloadRequest(
                "https://example.com/video", Main.Format.MP4, "demo");
        Main.DownloadRequest request2 = new Main.DownloadRequest(
                "https://example.com/another_video", Main.Format.MP4, "demo");
        
        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);
        
        // After 2 ticks, task1 should be canceled after reaching progress 25
        downloader.tick();
        downloader.tick();
        boolean canceled = downloader.cancel(task1);
        assertTrue(canceled); // Successfully canceled task1
        
        // Subsequent tick does not increase task1 progress
        downloader.tick();
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());
        
        // task2 takes over and becomes RUNNING at next tick
        // task2 goes to PROGRESS 0
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());
        
        // After 3 more ticks, task2 completes
        // Total 6 ticks since task2 started: 0 -> 25 -> 50 -> 75 -> 100
        downloader.tick();
        downloader.tick();
        downloader.tick();
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());
        
        // Check safe naming
        // task1 name is 'demo.mp4'
        // task2 name is 'demo_1.mp4'
        List<String> outputNames = List.of(task1.getOutputName(), task2.getOutputName());
        assertTrue(outputNames.contains("demo.mp4"), "task1 name is correct");
        assertTrue(outputNames.contains("demo_1.mp4"), "task2 name is correct");
    }

    @Test
    public void testUrlValidationRules() {
        // This test checks the url validation rules
        // Valid urls
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("https://example.com/"));
        assertTrue(Main.isValidUrl("https://example.com/video"));
        assertTrue(Main.isValidUrl("https://a.b.c.d.e"));
        assertTrue(Main.isValidUrl("https://host"));
        assertTrue(Main.isValidUrl("https://host:80"));
        assertTrue(Main.isValidUrl("https://host:80/path"));
        assertTrue(Main.isValidUrl("https://host:80/path?q=abc"));
        assertTrue(Main.isValidUrl("https://host:80/path?q=abc&a=xyz"));
        assertTrue(Main.isValidUrl("https://host/path?q=abc&a=xyz"));
        assertTrue(Main.isValidUrl("https:///path?q=abc&a=xyz"));  // Technically correct, but host is ""
        // Invalid urls
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("htp://example.com"));
        assertFalse(Main.isValidUrl("https:///"));  // No host
        assertFalse(Main.isValidUrl("https:"));       // No host
        assertFalse(Main.isValidUrl("https://"));     // No host
        assertFalse(Main.isValidUrl("https://////"));  // No host
        assertFalse(Main.isValidUrl("https://////path"));  // No host
        assertFalse(Main.isValidUrl("https:///path"));  // No host
        assertFalse(Main.isValidUrl("https://////path?q=abc&a=xyz"));  // No host
        assertFalse(Main.isValidUrl("https:///path?q=abc&a=xyz"));  // No host
        // Corner cases
        // Valid URLs
        assertTrue(Main.isValidUrl("https://a"));
        // Invalid URLs
        assertFalse(Main.isValidUrl("https:///"));  // No host
        assertFalse(Main.isValidUrl("https:"));       // No host
        assertFalse(Main.isValidUrl("https:///path"));  // No host
        // Valid URLs
        assertTrue(Main.isValidUrl("https://a.b"));
        // Invalid URLs
        assertFalse(Main.isValidUrl("https:///"));  // No host
        assertFalse(Main.isValidUrl("https:"));       // No host
        assertFalse(Main.isValidUrl("https:///path"));  // No host
    }
}