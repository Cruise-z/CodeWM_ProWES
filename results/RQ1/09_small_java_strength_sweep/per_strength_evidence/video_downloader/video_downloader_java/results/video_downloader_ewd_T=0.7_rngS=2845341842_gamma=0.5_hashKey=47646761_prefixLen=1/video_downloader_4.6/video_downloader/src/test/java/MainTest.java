
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This test checks that Main.main does not crash
        Main.main(new String[]{});
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        // Test task progression from PENDING to RUNNING (0%) and finally COMPLETED (100%) over ticks
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "test_video");

        Main.Task task = downloader.enqueue(request);

        assertEquals(Main.TaskStatus.PENDING, task.getStatus(), "Task status should be PENDING after enqueue");
        assertEquals(0, task.getProgress(), "Task progress should be 0 after enqueue");
        assertEquals("test_video.mp4", task.getOutputName(), "Task output name should be 'test_video.mp4'");

        downloader.tick(); // Move from PENDING to RUNNING (0%)
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus(), "Task status should be RUNNING after one tick");
        assertEquals(0, task.getProgress(), "Task progress should be 0 after one tick");

        for (int i = 0; i < 4; i++) { // Advance progress to 100%
            downloader.tick();
        }

        assertEquals(100, task.getProgress(), "Task progress should be 100 after five ticks");
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus(), "Task status should be COMPLETED after five ticks");

        assertEquals("test_video.mp4", task.getOutputName(), "Task output name should still be 'test_video.mp4'");
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        // Test task cancellation freezes progress and safe output names handling collisions
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.WEBM, "Demo_File");
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.WEBM, "Demo_File");

        Main.Task task1 = downloader.enqueue(request1);
        assertEquals("demo_file.webm", task1.getOutputName(), "Task1 output name should be 'demo_file.webm'");

        Main.Task task2 = downloader.enqueue(request2);
        assertEquals("demo_file_1.webm", task2.getOutputName(), "Task2 output name should be 'demo_file_1.webm'");

        downloader.tick(); // Start task1
        assertEquals(0, task1.getProgress(), "Task1 progress should be 0 after one tick");
        assertEquals(0, task2.getProgress(), "Task2 progress should be 0 after one tick");

        for (int i = 0; i < 1; i++) { // Advance progress to 25% for task1
            downloader.tick();
        }

        assertEquals(25, task1.getProgress(), "Task1 progress should be 25 after two ticks");

        boolean canceled = downloader.cancel(task1); // Cancel task1
        assertTrue(canceled, "Task1 cancellation should be successful");

        assertEquals(25, task1.getProgress(), "Task1 progress should still be 25 after cancellation"); // Ensure frozen progress
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus(), "Task1 status should be CANCELED after cancellation"); 

        for (int i = 0; i < 5; i++) { 
            // Advance time to ensure task2 progresses
            downloader.tick();
        }

        assertEquals(0, task1.getProgress(), "Task1 progress should still be 25 after cancellation"); // Ensure still frozen progress
        assertEquals(100, task2.getProgress(), "Task2 progress should be 100 after five ticks");  
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus(), "Task2 status should be COMPLETED after five ticks");

        assertEquals("demo_file_1.webm", task2.getOutputName(), "Task2 output name should still be 'demo_file_1.webm'");
    }

    @Test
    public void testUrlValidationRules() {
        // Test URL validation
        assertTrue(Main.isValidUrl("https://example.com"), "Valid URL https://example.com should be valid.");
        assertTrue(Main.isValidUrl("http://host"), "Valid URL http://host should be valid.");
        
        assertFalse(Main.isValidUrl("ftp://example.com"), "Invalid URL schema ftp should be invalid.");
        assertFalse(Main.isValidUrl("https:///"), "Invalid URL https:/// with empty host should be invalid.");
        
        // Test optional path
        assertTrue(Main.isValidUrl("https://example.com/path/to/resource"), "Valid URL https://example.com/path/to/resource should be valid.");
    }
}