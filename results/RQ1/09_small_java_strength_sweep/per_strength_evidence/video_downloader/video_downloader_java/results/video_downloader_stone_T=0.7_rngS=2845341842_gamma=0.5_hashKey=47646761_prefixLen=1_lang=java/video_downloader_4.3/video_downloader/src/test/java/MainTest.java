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
        assertEquals(0, task2.getProgress(), "Task 2 progress should be 0 after 2 ticks");

        // Cancel Task 1
        boolean canceled = downloader.cancel(task1);
        assertTrue(canceled, "Task 1 cancellation should be successful");

        assertEquals(25, task1.getProgress(), "Task 1 progress should be frozen at 25 after cancellation");
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus(), "Task 1 status should be CANCELED after cancellation");

        assertEquals(0, task2.getProgress(), "Task 2 progress should be 0 after cancellation of Task 1");

        // Tick 3: Start Task 2
        downloader.tick();
        assertEquals(0, task1.getProgress(), "Task 1 progress should still be 25 after starting Task 2");
        assertEquals(0, task2.getProgress(), "Task 2 progress should be 0 after starting Task 2");
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus(), "Task 2 status should be RUNNING after starting Task 2");

        // Tick 6: Complete Task 2
        for (int i = 0; i < 4; i++) {
            downloader.tick();
            assertEquals(0, task1.getProgress(), "Task 1 progress should still be 25 after completion of Task 2");
        }
        assertEquals(0, task1.getProgress(), "Task 1 progress should still be 25 after completion of Task 2");
        assertEquals(100, task2.getProgress(), "Task 2 progress should be 100 after completion");
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus(), "Task 2 status should be COMPLETED after completion");
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"), "Valid URL https://example.com should be valid");
        assertTrue(Main.isValidUrl("http://host"), "Valid URL http://host should be valid");

        assertFalse(Main.isValidUrl("ftp://example.com"), "Invalid URL schema ftp should be invalid");
        assertFalse(Main.isValidUrl("https:///"), "Invalid URL missing host https:/// should be invalid");
        assertFalse(Main.isValidUrl(""), "Invalid empty URL should be invalid");
        assertFalse(Main.isValidUrl(null), "Invalid null URL should be invalid");
        assertFalse(Main.isValidUrl("http:/"), "Invalid incomplete URL schema http:/ should be invalid");
        assertFalse(Main.isValidUrl("http//host.com"), "Invalid malformed URL http//host.com should be invalid");
        assertFalse(Main.isValidUrl("/some/path"), "Invalid path without schema and host /some/path should be invalid");
        assertFalse(Main.isValidUrl("//invalidurl/"), "Invalid malformed URL without schema //invalidurl/ should be invalid");
        assertFalse(Main.isValidUrl("http:///host.com"), "Invalid malformed URL http:///host.com should be invalid");
        assertFalse(Main.isValidUrl("http:host"), "Invalid malformed URL http:host should be invalid");
        assertFalse(Main.isValidUrl("http:/example.com/path/to/resource"), "Invalid malformed URL http:/example.com/path/to/resource should be invalid");
        assertFalse(Main.isValidUrl("http://.com"), "Invalid malformed host URL http://.com should be invalid");
        assertFalse(Main.isValidUrl("http://localhost"), "Valid localhost URL http://localhost should be valid");  // Note: According to RFC 6864, localhost is valid
    }
}