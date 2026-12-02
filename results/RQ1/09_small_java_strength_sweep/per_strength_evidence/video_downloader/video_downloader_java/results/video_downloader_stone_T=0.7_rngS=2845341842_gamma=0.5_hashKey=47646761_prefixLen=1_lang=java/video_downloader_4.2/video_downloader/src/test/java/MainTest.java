import org.junit.jupiter.api.Test;
import java.util.Arrays;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This test checks that Main.main does not throw any exceptions
        assertDoesNotThrow(() -> Main.main(new String[] {}));
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        // Create a downloader instance
        Main.Downloader downloader = new Main.Downloader();
        
        // Create and enqueue a request
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "video");
        Main.Task task = downloader.enqueue(request);

        // First tick: should start the task
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus(), "Task status should be RUNNING after 1 tick");
        assertEquals(0, task.getProgress(), "Task progress should be 0 after 1 tick");

        // Next four ticks: should progress to completion
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus(), "Task status should be COMPLETED after 5 ticks");
        assertEquals(100, task.getProgress(), "Task progress should be 100 after 5 ticks");
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        // Create a downloader instance
        Main.Downloader downloader = new Main.Downloader();
        
        // Create and enqueue requests
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "Demo_File");
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "Demo_File");
        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        assertEquals("demo_file.mp4", task1.getOutputName(), "Task 1 output name should be 'demo_file.mp4'");
        assertEquals("demo_file_1.mp4", task2.getOutputName(), "Task 2 output name should be 'demo_file_1.mp4'");

        // Advance to RUNNING state for task1
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus(), "Task 1 status should be RUNNING after 1 tick");

        // Cancel the task
        boolean canceled = downloader.cancel(task1);
        assertTrue(canceled, "Task 1 cancellation should be successful");

        assertEquals(task1.getStatus(), Main.TaskStatus.CANCELED, "Task 1 status should be CANCELED after cancellation");
        assertEquals(task1.getProgress(), 0, "Task 1 progress should be 0 after cancellation");

        // Advance to RUNNING state for task2
        for (int i = 0; i < 5; i++) {
            downloader.tick();
        }
        assertEquals(task2.getStatus(), Main.TaskStatus.RUNNING, "Task 2 status should be RUNNING after 5 ticks");

        // Advance progress for task2
        downloader.tick();
        assertEquals(task2.getProgress(), 25, "Task 2 progress should be 25 after 6 ticks");

        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }
        assertEquals(task2.getProgress(), 100, "Task 2 progress should be 100 after 9 ticks");
        assertEquals(task2.getStatus(), Main.TaskStatus.COMPLETED, "Task 2 status should be COMPLETED after 9 ticks");

        assertEquals(task1.getStatus(), Main.TaskStatus.CANCELED, "Task 1 status should still be CANCELED after further ticks");
        assertEquals(task1.getProgress(), 0, "Task 1 progress should still be 0 after further ticks");
    }

    @Test
    public void testUrlValidationRules() {
        // Test various URLs to ensure they conform to validation rules
        assertTrue(Main.isValidUrl("https://example.com"), "Valid URL https://example.com should be valid.");
        assertTrue(Main.isValidUrl("http://host"), "Valid URL http://host should be valid.");
        assertFalse(Main.isValidUrl("ftp://example.com"), "Invalid URL ftp://example.com should be invalid.");
        assertFalse(Main.isValidUrl("https:///"), "Invalid URL https:/// (invalid format) should be invalid.");
    }
}