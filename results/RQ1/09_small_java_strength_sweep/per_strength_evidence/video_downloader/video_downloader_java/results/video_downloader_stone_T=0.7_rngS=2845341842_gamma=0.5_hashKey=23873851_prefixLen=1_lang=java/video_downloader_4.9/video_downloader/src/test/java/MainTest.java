import org.junit.jupiter.api.Test;
import java.io.IOException;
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
                "https://example.com/file.mp4", Main.Format.MP4, "demoFile.mp4");
        
        Main.Task task = downloader.enqueue(request);
        assertEquals(Main.TaskStatus.PENDING, task.getStatus());
        
        // Start task with first tick
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());
        
        // Progress ticks
        int[] expectedProgress = {0, 25, 50, 75, 100};
        for (int progress : expectedProgress) {
            assertEquals(progress, task.getProgress());
            assertEquals(Main.TaskStatus.RUNNING, task.getStatus()); // Not yet completed
            downloader.tick();
        }
        // After last tick
        assertEquals(100, task.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        // This tests that cancellation stops progress, handles output naming collisions
        Main.Downloader downloader = new Main.Downloader();
        
        Main.DownloadRequest request1 = new Main.DownloadRequest(
                "https://example.com/file.mp4", Main.Format.MP4, "demoFile.mp4");
        
        Main.DownloadRequest request2 = new Main.DownloadRequest(
                "https://example.com/file2.mp4", Main.Format.MP4, "demoFile.mp4");
        
        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);        
        
        // Verify safe naming with suffix
        assertEquals("demofile.mp4", task1.getOutputName());
        assertEquals("demofile_1.mp4", task2.getOutputName());

        // Start task with first tick
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());        
        
        // Advance progress to 25%
        downloader.tick();
        assertEquals(25, task1.getProgress());
        
        // Cancel task
        boolean canceled = downloader.cancel(task1);
        assertTrue(canceled);        
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus()); 
        // Progress should be frozen at 25%
        int remainingProgressTicks = 3;
        for (int i = 0; i < remainingProgressTicks; i++){
            downloader.tick();
        }
        // Check canceled task
        assertEquals(25, task1.getProgress());
        
        // Check second task starts and completes
        // One start + four additional ticks
        downloader.tick();
        int[] expectedProgress = {0, 25, 50, 75, 100};
        for (int progress : expectedProgress) {
            assertEquals(progress, task2.getProgress());
            assertEquals(Main.TaskStatus.RUNNING, task2.getStatus()); // Not yet completed
            downloader.tick();
        }
        // After last tick
        assertEquals(100, task2.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());  
        
        // Check completed task2 and canceled task1
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus()); 
        assertEquals(25, task1.getProgress());
    }

    @Test
    public void testUrlValidationRules() {
        // This tests the url validation rules
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("https://example.com/"));
        assertTrue(Main.isValidUrl("https://host"));
        assertTrue(Main.isValidUrl("https://host:8484/file.mp4"));
        assertTrue(Main.isValidUrl("https://host:8484/file.mp4?q=100"));
        assertTrue(Main.isValidUrl("https://host:8484/file.mp4#fragment"));
        assertTrue(Main.isValidUrl("https://user:pass@localhost:4000"));
        assertTrue(Main.isValidUrl("https://user:pass@localhost:4000/file"));
        assertTrue(Main.isValidUrl("https://user:pass@localhost:4000/?query=string"));
        assertTrue(Main.isValidUrl("https://user:pass@localhost:4000/#fragments"));
        assertTrue(Main.isValidUrl("https://user:pass@localhost:4000/?query=string#fragment"));
        // http
        assertTrue(Main.isValidUrl("http://host"));
        // Invalid URLs
        assertFalse(Main.isValidUrl("ftp://host"));
        assertFalse(Main.isValidUrl("https:///"));  // Missing host
        assertFalse(Main.isValidUrl("https://"));   // Missing host
        assertFalse(Main.isValidUrl("https:"));     // Missing host
        assertFalse(Main.isValidUrl("https://////"));  // Missing host
        assertFalse(Main.isValidUrl("https://////path"));  // Missing host
        // Invalid port
        assertFalse(Main.isValidUrl("https://host:-8484/file.mp4")); // Negative port
        // Invalid domain
        assertFalse(Main.isValidUrl("https:///path"));       // Missing host
        assertFalse(Main.isValidUrl("https:///path?q=string"));  // Missing host
        assertFalse(Main.isValidUrl("https:///path#fragment"));  // Missing host
        // Invalid fragment
        // Invalid query
        // Invalid user:pass@
    }
}