import org.junit.jupiter.api.Test;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This test checks that Main.main() returns without throwing any exceptions or leaving persistent state.
        Main.main(new String[]{});
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        // This test checks the deterministic tick lifecycle: enqueuing a task should result in PENDING initially,
        // RUNNING after the first tick, and COMPLETED after a total of 5 ticks.
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "sample");
        Main.Task task = downloader.enqueue(request);

        assertEquals(Main.TaskStatus.PENDING, task.getStatus(), "Initial status should be PENDING");

        downloader.tick();  // Move task to RUNNING with 0 progress
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus(), "Status after first tick should be RUNNING");
        assertEquals(0, task.getProgress(), "Progress after first tick should be 0");

        downloader.tick();  // Progress to 25
        assertEquals(25, task.getProgress(), "Progress after second tick should be 25");

        downloader.tick();  // Progress to 50
        assertEquals(50, task.getProgress(), "Progress after third tick should be 50");

        downloader.tick();  // Progress to 75
        assertEquals(75, task.getProgress(), "Progress after fourth tick should be 75");

        downloader.tick();  // Complete task with 100 progress
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus(), "Status after fifth tick should be COMPLETED");
        assertEquals(100, task.getProgress(), "Progress after fifth tick should be 100");
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        // This test checks that cancellation freezes progress and handles output name collisions correctly.
        Main.Downloader downloader = new Main.Downloader();

        // Enqueue first task
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com/video1", Main.Format.MP4, "demo_file");
        Main.Task task1 = downloader.enqueue(request1);

        // Enqueue second task with the same desired name and format
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com/video2", Main.Format.MP4, "demo_file");
        Main.Task task2 = downloader.enqueue(request2);

        // Check normalized names
        assertEquals("demo_file.mp4", task1.getOutputName(), "First task output name should be 'demo_file.mp4'");
        assertEquals("demo_file_1.mp4", task2.getOutputName(), "Second task output name should be 'demo_file_1.mp4'");

        // Advance the queue to start task1 and cancel it at progress 25
        downloader.tick();  // Move task1 to RUNNING with 0 progress
        downloader.tick();  // Progress to 25
        assertTrue(downloader.cancel(task1), "Cancellation of task1 should succeed");

        // Check that task1 is canceled and has frozen progress
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus(), "Status of canceled task should be CANCELED");
        assertEquals(25, task1.getProgress(), "Progress of canceled task should remain at 25");

        // Advance the queue to ensure task2 progresses correctly
        downloader.tick();  // task2 is now RUNNING with 0 progress
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus(), "Status of task2 after starting should be RUNNING");
        assertEquals(0, task2.getProgress(), "Progress of task2 after starting should be 0");

        downloader.tick();  // Progress to 25
        assertEquals(25, task2.getProgress(), "Progress of task2 after second tick should be 25");

        downloader.tick();  // Progress to 50
        assertEquals(50, task2.getProgress(), "Progress of task2 after third tick should be 50");

        downloader.tick();  // Progress to 75
        assertEquals(75, task2.getProgress(), "Progress of task2 after fourth tick should be 75");

        downloader.tick();  // Complete task2 with 100 progress
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus(), "Status of task2 after fifth tick should be COMPLETED");
        assertEquals(100, task2.getProgress(), "Progress of task2 after fifth tick should be 100");
    }

    @Test
    public void testUrlValidationRules() {
        // This test checks the URL validation rules: only 'http' and 'https' schemes with nonempty hosts are considered valid.
        assertTrue(Main.isValidUrl("https://example.com"), "Valid https URL with host should be accepted");
        assertTrue(Main.isValidUrl("http://host"), "Valid http URL with host should be accepted");
        assertFalse(Main.isValidUrl("ftp://example.com"), "Invalid URL with ftp scheme should be rejected");
        assertFalse(Main.isValidUrl("https://"), "Invalid URL with no host should be rejected");
        assertFalse(Main.isValidUrl("http:/"), "Invalid URL with no host after 'http:' should be rejected");
        assertFalse(Main.isValidUrl(""), "Empty URL should be rejected");
        assertFalse(Main.isValidUrl(null), "Null URL should be rejected");
        assertTrue(Main.isValidUrl("http://example.com/path/to/resource"), "Valid URL with path should be accepted");
        assertTrue(Main.isValidUrl("https://example.com/resource?query=abc&xyz=456"), "Valid URL with query parameters should be accepted");
        assertTrue(Main.isValidUrl("http://example.com/resource#fragment"), "Valid URL with fragment should be accepted");
    }
}