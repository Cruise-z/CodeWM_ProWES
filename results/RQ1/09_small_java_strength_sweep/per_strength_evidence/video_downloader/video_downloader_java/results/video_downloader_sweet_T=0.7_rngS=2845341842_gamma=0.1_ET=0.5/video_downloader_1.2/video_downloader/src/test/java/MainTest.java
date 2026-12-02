import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This test ensures that Main.main() returns normally without any exceptions or side effects.
        Main.main(new String[]{});
        // No assertion needed as the main method should simply return without any issues.
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        // Create a downloader instance
        Main.Downloader downloader = new Main.Downloader();
        
        // Enqueue a valid download request
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.Task task = downloader.enqueue(request);
        
        // First tick should start the task
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());
        
        // Additional ticks should increment progress
        downloader.tick(); // Progress should be 25
        assertEquals(25, task.getProgress());
        
        downloader.tick(); // Progress should be 50
        assertEquals(50, task.getProgress());
        
        downloader.tick(); // Progress should be 75
        assertEquals(75, task.getProgress());
        
        downloader.tick(); // Progress should be 100 and status should be COMPLETED
        assertEquals(100, task.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        // Create a downloader instance
        Main.Downloader downloader = new Main.Downloader();
        
        // Enqueue two download requests with the same desired output name
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        
        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);
        
        // Verify the output names are correctly normalized and handle collisions
        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());
        
        // First tick should start the first task
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());
        
        // Cancel the first task after one tick (progress should be 25)
        downloader.tick(); // Progress should be 25
        assertTrue(downloader.cancel(task1));
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());
        
        // Subsequent ticks should not affect the canceled task's progress
        downloader.tick();
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());
        
        // Next tick should start the second task
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());
        
        // Additional ticks should increment progress for the second task
        downloader.tick(); // Progress should be 25
        assertEquals(25, task2.getProgress());
        
        downloader.tick(); // Progress should be 50
        assertEquals(50, task2.getProgress());
        
        downloader.tick(); // Progress should be 75
        assertEquals(75, task2.getProgress());
        
        downloader.tick(); // Progress should be 100 and status should be COMPLETED
        assertEquals(100, task2.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
    }

    @Test
    public void testUrlValidationRules() {
        // Valid URLs
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertTrue(Main.isValidUrl("http://host/path/to/resource"));
        assertTrue(Main.isValidUrl("https://example.com?query=param"));
        
        // Invalid URLs
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///path"));
        assertFalse(Main.isValidUrl("http://"));
        assertFalse(Main.isValidUrl("http://."));
        assertFalse(Main.isValidUrl("http://.."));
        assertFalse(Main.isValidUrl("http://../"));
        assertFalse(Main.isValidUrl("http://example.com:port/path"));
        assertFalse(Main.isValidUrl("http://example.com/path with spaces"));
    }
}