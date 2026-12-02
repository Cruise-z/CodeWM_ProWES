import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This test checks that Main.main does not throw any exceptions and returns normally
        Main.main(new String[]{});
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        // Test the lifecycle of a single task from PENDING to COMPLETED
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "video");
        Main.Task task = downloader.enqueue(request);

        assertEquals(Main.TaskStatus.PENDING, task.getStatus(), "Task should be PENDING initially");

        downloader.tick(); // First tick: PENDING -> RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus(), "Task should be RUNNING after 1 tick");
        assertEquals(0, task.getProgress(), "Progress should be 0 after 1 tick");

        downloader.tick(); // Second tick: progress +25
        assertEquals(25, task.getProgress(), "Progress should be 25 after 2 ticks");

        downloader.tick(); // Third tick: progress +25
        assertEquals(50, task.getProgress(), "Progress should be 50 after 3 ticks");

        downloader.tick(); // Fourth tick: progress +25
        assertEquals(75, task.getProgress(), "Progress should be 75 after 4 ticks");

        downloader.tick(); // Fifth tick: progress +25 -> COMPLETED
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus(), "Task should be COMPLETED after 5 ticks");
        assertEquals(100, task.getProgress(), "Progress should be 100 after 5 ticks");
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        // Test cancellation freezes progress and safe naming with collision handling
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo file");
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo file");

        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        assertEquals("demo_file.mp4", task1.getOutputName(), "First task should have output name 'demo_file.mp4'");
        assertEquals("demo_file_1.mp4", task2.getOutputName(), "Second task should have output name 'demo_file_1.mp4'");

        downloader.tick(); // First tick: PENDING -> RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus(), "First task should be RUNNING after 1 tick");
        assertEquals(0, task1.getProgress(), "Progress should be 0 after 1 tick");

        downloader.tick(); // Second tick: progress +25
        assertEquals(25, task1.getProgress(), "Progress should be 25 after 2 ticks");

        downloader.cancel(task1); // Cancel the first task
        assertTrue(downloader.cancel(task1), "Canceling the same task again should return false");
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus(), "First task should be CANCELED after cancel");
        assertEquals(25, task1.getProgress(), "Progress should be frozen at 25 after cancellation");

        downloader.tick(); // Third tick: no advancement for CANCELED task, start the second task
        assertEquals(Main.TaskStatus.PENDING, task1.getStatus(), "First task should remain CANCELED after another tick");
        assertEquals(25, task1.getProgress(), "Progress should remain frozen at 25 after cancellation");
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus(), "Second task should be RUNNING after 3 ticks");
        assertEquals(0, task2.getProgress(), "Progress should be 0 after starting the second task");

        downloader.tick(); // Fourth tick: progress +25 for the second task
        assertEquals(25, task2.getProgress(), "Progress should be 25 after 4 ticks");

        downloader.tick(); // Fifth tick: progress +25 for the second task
        assertEquals(50, task2.getProgress(), "Progress should be 50 after 5 ticks");

        downloader.tick(); // Sixth tick: progress +25 for the second task
        assertEquals(75, task2.getProgress(), "Progress should be 75 after 6 ticks");

        downloader.tick(); // Seventh tick: progress +25 -> COMPLETED for the second task
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus(), "Second task should be COMPLETED after 7 ticks");
        assertEquals(100, task2.getProgress(), "Progress should be 100 after 7 ticks");
    }

    @Test
    public void testUrlValidationRules() {
        // Test URL validation rules
        assertTrue(Main.isValidUrl("https://example.com"), "Valid URL 'https://example.com' should be accepted");
        assertTrue(Main.isValidUrl("http://host"), "Valid URL 'http://host' should be accepted");
        assertFalse(Main.isValidUrl("ftp://example.com"), "Invalid URL 'ftp://example.com' should be rejected");
        assertFalse(Main.isValidUrl("https:///"), "Invalid URL 'https://' should be rejected");
        assertFalse(Main.isValidUrl("http://"), "Invalid URL 'http://' should be rejected");
        assertFalse(Main.isValidUrl(""), "Invalid URL '' should be rejected");
        assertFalse(Main.isValidUrl(null), "Invalid URL 'null' should be rejected");
    }
}