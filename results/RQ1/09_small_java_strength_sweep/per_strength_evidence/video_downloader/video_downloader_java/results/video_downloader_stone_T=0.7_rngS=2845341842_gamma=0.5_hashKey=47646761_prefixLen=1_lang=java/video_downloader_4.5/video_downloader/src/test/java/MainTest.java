import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This test checks that Main.main does not throw any exceptions
        assertDoesNotThrow(() -> Main.main(new String[0]));
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "video");
        Main.Task task = downloader.enqueue(request);

        assertEquals(Main.TaskStatus.PENDING, task.getStatus(), "Task status should be PENDING after enqueue");
        assertEquals(0, task.getProgress(), "Task progress should be 0 after enqueue");
        assertEquals("video.mp4", task.getOutputName(), "Task output name should be 'video.mp4'");

        // First tick: PENDING -> RUNNING
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus(), "Task status should be RUNNING after 1 tick");
        assertEquals(0, task.getProgress(), "Task progress should be 0 after 1 tick");

        // Subsequent ticks: RUNNING -> PROGRESS
        for (int i = 0; i < 4; i++) {
            downloader.tick();
            assertEquals(25 * (i + 1), task.getProgress(), "Task progress should be " + (25 * (i + 1)) + " after " + (2 + i) + " ticks");
        }

        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus(), "Task status should be COMPLETED after 5 ticks");
        assertEquals(100, task.getProgress(), "Task progress should be 100 after 5 ticks");
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.WEBM, "Demo file!!!");
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.WEBM, "Demo file!!!");
        
        Main.Task task1 = downloader.enqueue(request1);
        assertEquals("demo_file.webm", task1.getOutputName(), "Task 1 output name should be 'demo_file.webm'");

        Main.Task task2 = downloader.enqueue(request2);
        assertEquals("demo_file_1.webm", task2.getOutputName(), "Task 2 output name should be 'demo_file_1.webm'");

        assertEquals(Main.TaskStatus.PENDING, task1.getStatus(), "Task 1 status should be PENDING after enqueue");
        assertEquals(0, task1.getProgress(), "Task 1 progress should be 0 after enqueue");
        assertEquals(0, task2.getProgress(), "Task 2 progress should be 0 after enqueue");
        assertEquals(Main.TaskStatus.PENDING, task2.getStatus(), "Task 2 status should be PENDING after enqueue");
    
        // Tick 1: PENDING -> RUNNING
        downloader.tick();
        assertEquals(0, task1.getProgress(), "Task 1 progress should be 0 after 1 tick");
        assertEquals(0, task2.getProgress(), "Task 2 progress should be 0 after 1 tick");
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus(), "Task 1 status should be RUNNING after 1 tick");
        assertEquals(Main.TaskStatus.PENDING, task2.getStatus(), "Task 2 status should be PENDING after 1 tick");

        // Tick 2: PROGRESS
        downloader.tick();
        assertEquals(25, task1.getProgress(), "Task 1 progress should be 25 after 2 ticks");

        boolean canceled = downloader.cancel(task1);
        assertTrue(canceled, "Task 1 cancellation should be successful");

        assertEquals(25, task1.getProgress(), "Task 1 progress should be frozen at 25 after cancellation");
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus(), "Task 1 status should be CANCELED after cancellation");

        assertEquals(0, task2.getProgress(), "Task 2 progress should be 0 after cancellation of task 1");

        // Tick 3: PENDING -> RUNNING for task 2
        downloader.tick();
        assertEquals(0, task1.getProgress(), "Task 1 progress should remain frozen at 25 after cancellation");
        assertEquals(0, task2.getProgress(), "Task 2 progress should be 0 after 3rd tick, moving to RUNNING");
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus(), "Task 2 status should be RUNNING after 3rd tick, moving to RUNNING");

        for (int i = 0; i < 4; i++) {
            downloader.tick();
            assertEquals(25 * (i + 1), task2.getProgress(), "Task 2 progress should be " + (25 * (i + 1)) + " after " + (4 + i) + " ticks");
        }

        assertEquals(100, task2.getProgress(), "Task 2 progress should be 100 after 8 ticks, completing task 2");
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus(), "Task 2 status should be COMPLETED after 8 ticks, completing task 2");
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"), "Valid https url should be valid.");
        assertTrue(Main.isValidUrl("http://example.com/path/to/resource?param=value"), "Valid http url with path and query parameters should be valid.");
        assertTrue(Main.isValidUrl("http://localhost:8080"), "Valid http localhost url with port should be valid.");
        
        assertFalse(Main.isValidUrl("http:///no_host_specified"), "Url without host should be invalid.");
        assertFalse(Main.isValidUrl("https:///no_host_specified"), "Url without host should be invalid.");
        
        assertFalse(Main.isValidUrl(""), "Empty string url should be invalid.");
        assertFalse(Main.isValidUrl(null), "Null url should be invalid.");
        
        assertFalse(Main.isValidUrl("http:/"), "Url without host part (just scheme) should be invalid.");
        assertFalse(Main.isValidUrl("https:"), "Url without host part (just scheme) should be invalid.");
        
        assertFalse(Main.isValidUrl("http:/invalid_url_with_colon_without_slash"), "Url without slash after host part (just scheme) should be invalid.");
        
        assertFalse(Main.isValidUrl("ftp://example.com"), "Non-http/https url should be invalid.");
    }
}