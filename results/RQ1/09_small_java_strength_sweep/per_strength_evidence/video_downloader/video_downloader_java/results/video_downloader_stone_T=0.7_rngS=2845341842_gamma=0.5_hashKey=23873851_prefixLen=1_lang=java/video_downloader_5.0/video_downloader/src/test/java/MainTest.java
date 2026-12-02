import org.junit.jupiter.api.Test;
import java.io.IOException;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This test checks the entrypoint of main method
        Main.main(new String[]{});
        // No IOException expected, as main should return immediately without IO or external service usage
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        // This test checks the lifecycle from start to completion of task
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest(
                "https://example.com/file.mp4",
                Main.Format.MP4,
                "demoFile.mp4");
        Main.Task task = downloader.enqueue(request);

        // Tick 1: First task becomes Running at Progress 0
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        // Tick 2: Progress increased to 25
        downloader.tick();
        assertEquals(25, task.getProgress());

        // Tick 3: Progress increased to 50
        downloader.tick();
        assertEquals(50, task.getProgress());

        // Tick 4: Progress increased to 75
        downloader.tick();
        assertEquals(75, task.getProgress());

        // Tick 5: Progress increased to 100 and task becomes Completed
        downloader.tick();
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        // This test checks the cancellation and naming of task
        Main.Downloader downloader = new Main.Downloader();

        // Enqueue two download requests with same output name and format
        Main.DownloadRequest request1 = new Main.DownloadRequest(
                "https://example.com/file.mp4",
                Main.Format.MP4,
                "demo file.mp4");
        Main.DownloadRequest request2 = new Main.DownloadRequest(
                "https://example.com/file2.mp4",
                Main.Format.MP4,
                "demo file.mp4");
        
        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        // Verify safe output names
        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        // Tick 1: First task becomes Running at Progress 0
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());

        // Tick 2: Progress increased to 25
        downloader.tick();
        assertEquals(25, task1.getProgress());
        
        // Try to cancel task1
        boolean canceled = downloader.cancel(task1);
        assertTrue(canceled); 
        // After cancelling, task should remain CANCELED and not proceed further
        // Tick 3: No changes as previous RUNNING task got cancelled
        downloader.tick();
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());
        
        // Tick 4: Next PENDING task should become Running
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());  
        // Tick 5: Progress increased to 25
        downloader.tick();
        assertEquals(25, task2.getProgress());
    }

    @Test
    public void testUrlValidationRules() {
        // This tests checks URL validation rules
        // Valid URLs
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("https://example.com/file.mp4"));   
        assertTrue(Main.isValidUrl("https://host"));
        assertTrue(Main.isValidUrl("https:///"));  // Valid host-only URL
        assertTrue(Main.isValidUrl("https:///path"));  // Valid host-only URL
        
        // Invalid URLs
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///"));  // Invalid host-only URL
        assertFalse(Main.isValidUrl("https:")); 
        assertFalse(Main.isValidUrl("https:invalidhost"));
        assertFalse(Main.isValidUrl("https:///.."));  // Invalid host-only URL
        assertFalse(Main.isValidUrl("https:///../"));  // Invalid host-only URL
        assertFalse(Main.isValidUrl("https:///."));  // Invalid host-only URL
        assertFalse(Main.isValidUrl("https:///./"));  // Invalid host-only URL
        assertFalse(Main.isValidUrl("https:///path.."));  // Invalid host-only URL
        assertFalse(Main.isValidUrl("https:///path/../"));  // Invalid host-only URL
        assertFalse(Main.isValidUrl("https:///path/."));  // Invalid host-only URL
        assertFalse(Main.isValidUrl("https:///path/./"));  // Invalid host-only URL
        assertFalse(Main.isValidUrl("https:///path/path.."));  // Invalid host-only URL
        assertFalse(Main.isValidUrl("https:///path/path/../"));  // Invalid host-only URL
        assertFalse(Main.isValidUrl("https:///path/path/."));  // Invalid host-only URL
        assertFalse(Main.isValidUrl("https:///path/path/./"));  // Invalid host-only URL
        // Invalid URLs
        assertFalse(Main.isValidUrl("htp://example.com"));
        assertFalse(Main.isValidUrl("https://////"));  // Invalid host-only URL
        assertFalse(Main.isValidUrl("https://////path"));  // Invalid host-only URL
        assertFalse(Main.isValidUrl("https://////.."));  // Invalid host-only URL
        assertFalse(Main.isValidUrl("https://////../"));  // Invalid host-only URL
        assertFalse(Main.isValidUrl("https://////."));  // Invalid host-only URL
        assertFalse(Main.isValidUrl("https://////./"));  // Invalid host-only URL
        assertFalse(Main.isValidUrl("https://////path.."));  // Invalid host-only URL
        assertFalse(Main.isValidUrl("https://////path/../"));  // Invalid host-only URL
        assertFalse(Main.isValidUrl("https://////path/."));  // Invalid host-only URL
        assertFalse(Main.isValidUrl("https://////path/./"));  // Invalid host-only URL
        assertFalse(Main.isValidUrl("https://////path/path.."));  // Invalid host-only URL
        assertFalse(Main.isValidUrl("https://////path/path/../"));  // Invalid host-only URL
        assertFalse(Main.isValidUrl("https://////path/path/."));  // Invalid host-only URL
        assertFalse(Main.isValidUrl("https://////path/path/./"));  // Invalid host-only URL
    }
}