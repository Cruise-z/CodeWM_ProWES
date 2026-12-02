import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This test checks that Main.main does not throw any exceptions and exits normally
        Main.main(new String[]{});
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        // Test the lifecycle from PENDING to COMPLETED with proper progress increments
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "video");
        Main.Task task = downloader.enqueue(request);

        assertEquals(Main.TaskStatus.PENDING, task.getStatus(), "Task should be PENDING initially");

        downloader.tick(); // First tick: PENDING -> RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus(), "Task should be RUNNING after one tick");
        assertEquals(0, task.getProgress(), "Task progress should be 0 after one tick");

        downloader.tick(); // Second tick: progress 25
        assertEquals(25, task.getProgress(), "Task progress should be 25 after two ticks");

        downloader.tick(); // Third tick: progress 50
        assertEquals(50, task.getProgress(), "Task progress should be 50 after three ticks");

        downloader.tick(); // Fourth tick: progress 75
        assertEquals(75, task.getProgress(), "Task progress should be 75 after four ticks");

        downloader.tick(); // Fifth tick: progress 100, COMPLETED
        assertEquals(100, task.getProgress(), "Task progress should be 100 after five ticks");
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus(), "Task should be COMPLETED after five ticks");
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        // Test cancellation freezes progress and safe naming with collision handling
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo file");
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo file");

        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        assertEquals("demo_file.mp4", task1.getOutputName(), "First task output name should be 'demo_file.mp4'");
        assertEquals("demo_file_1.mp4", task2.getOutputName(), "Second task output name should be 'demo_file_1.mp4'");

        downloader.tick(); // First tick: PENDING -> RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus(), "First task should be RUNNING after one tick");

        downloader.tick(); // Second tick: progress 25
        assertEquals(25, task1.getProgress(), "First task progress should be 25 after two ticks");

        assertTrue(downloader.cancel(task1), "Cancellation of first task should be successful");

        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus(), "First task should be CANCELED after cancellation");
        assertEquals(25, task1.getProgress(), "First task progress should remain 25 after cancellation");

        downloader.tick(); // Third tick: second task should start at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus(), "Second task should be RUNNING after one tick");
        assertEquals(0, task2.getProgress(), "Second task progress should be 0 after one tick");

        downloader.tick(); // Fourth tick: second task progress 25
        assertEquals(25, task2.getProgress(), "Second task progress should be 25 after two ticks");

        downloader.tick(); // Fifth tick: second task progress 50
        assertEquals(50, task2.getProgress(), "Second task progress should be 50 after three ticks");

        downloader.tick(); // Sixth tick: second task progress 75
        assertEquals(75, task2.getProgress(), "Second task progress should be 75 after four ticks");

        downloader.tick(); // Seventh tick: second task progress 100, COMPLETED
        assertEquals(100, task2.getProgress(), "Second task progress should be 100 after five ticks");
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus(), "Second task should be COMPLETED after five ticks");
    }

    @Test
    public void testUrlValidationRules() {
        // Test URL validation rules
        assertTrue(Main.isValidUrl("https://example.com"), "Valid https URL should be accepted");
        assertTrue(Main.isValidUrl("http://host"), "Valid http URL with just host should be accepted");
        assertFalse(Main.isValidUrl("ftp://example.com"), "Invalid ftp URL should be rejected");
        assertFalse(Main.isValidUrl("https://"), "Invalid https URL with empty host should be rejected");
        assertFalse(Main.isValidUrl("http:///"), "Invalid http URL with empty host should be rejected");
        assertFalse(Main.isValidUrl(""), "Empty URL should be rejected");
        assertFalse(Main.isValidUrl("http://"), "Invalid http URL with empty host should be rejected");
        assertFalse(Main.isValidUrl("https:/example.com"), "Invalid https URL missing double slashes should be rejected");
        assertFalse(Main.isValidUrl("http:/example.com"), "Invalid http URL missing double slashes should be rejected");
        assertFalse(Main.isValidUrl("http//example.com"), "Invalid http URL missing double slashes should be rejected");
        assertFalse(Main.isValidUrl("https:example.com"), "Invalid https URL missing double slashes should be rejected");
        assertFalse(Main.isValidUrl("http:example.com"), "Invalid http URL missing double slashes should be rejected");
    }
}