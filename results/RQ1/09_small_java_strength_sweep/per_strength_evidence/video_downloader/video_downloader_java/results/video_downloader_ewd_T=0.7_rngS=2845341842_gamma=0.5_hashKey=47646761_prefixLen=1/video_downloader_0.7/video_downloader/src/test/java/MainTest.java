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

        downloader.tick(); // Transition to RUNNING
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus(), "Task should be RUNNING after 1 tick");
        assertEquals(0, task.getProgress(), "Progress should be 0 after 1 tick");

        downloader.tick(); // Progress to 25%
        assertEquals(25, task.getProgress(), "Progress should be 25 after 2 ticks");

        downloader.tick(); // Progress to 50%
        assertEquals(50, task.getProgress(), "Progress should be 50 after 3 ticks");

        downloader.tick(); // Progress to 75%
        assertEquals(75, task.getProgress(), "Progress should be 75 after 4 ticks");

        downloader.tick(); // Progress to 100% and COMPLETED
        assertEquals(100, task.getProgress(), "Progress should be 100 after 5 ticks");
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus(), "Task should be COMPLETED after 5 ticks");
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        // Test cancellation of a task and safe output name handling
        Main.Downloader downloader = new Main.Downloader();

        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo file");
        Main.Task task1 = downloader.enqueue(request1);
        assertEquals("demo_file.mp4", task1.getOutputName(), "First task should have output name 'demo_file.mp4'");

        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo file");
        Main.Task task2 = downloader.enqueue(request2);
        assertEquals("demo_file_1.mp4", task2.getOutputName(), "Second task should have output name 'demo_file_1.mp4'");

        downloader.tick(); // Start first task
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus(), "First task should be RUNNING after 1 tick");

        downloader.tick(); // Progress first task to 25%
        assertEquals(25, task1.getProgress(), "First task should be at progress 25 after 2 ticks");

        boolean canceled = downloader.cancel(task1);
        assertTrue(canceled, "Cancellation of first task should be successful");
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus(), "First task should be CANCELED after cancellation");
        assertEquals(25, task1.getProgress(), "Progress should be frozen at 25 after cancellation");

        downloader.tick(); // Next tick should not affect the canceled task
        assertEquals(25, task1.getProgress(), "Progress should remain 25 after another tick");

        downloader.tick(); // Start second task
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus(), "Second task should be RUNNING after 4 ticks");

        downloader.tick(); // Progress second task to 25%
        assertEquals(25, task2.getProgress(), "Second task should be at progress 25 after 5 ticks");

        downloader.tick(); // Progress second task to 50%
        assertEquals(50, task2.getProgress(), "Second task should be at progress 50 after 6 ticks");

        downloader.tick(); // Progress second task to 75%
        assertEquals(75, task2.getProgress(), "Second task should be at progress 75 after 7 ticks");

        downloader.tick(); // Complete second task
        assertEquals(100, task2.getProgress(), "Second task should be at progress 100 after 8 ticks");
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus(), "Second task should be COMPLETED after 8 ticks");
    }

    @Test
    public void testUrlValidationRules() {
        // Test URL validation rules
        assertTrue(Main.isValidUrl("https://example.com"), "Valid URL https://example.com should be accepted");
        assertTrue(Main.isValidUrl("http://host"), "Valid URL http://host should be accepted");
        assertFalse(Main.isValidUrl("ftp://example.com"), "Invalid URL ftp://example.com should be rejected");
        assertFalse(Main.isValidUrl("https://"), "Invalid URL https:/// should be rejected");
        assertFalse(Main.isValidUrl("http://"), "Invalid URL http:/// should be rejected");
        assertFalse(Main.isValidUrl(""), "Empty URL should be rejected");
        assertFalse(Main.isValidUrl(null), "Null URL should be rejected");
    }
}