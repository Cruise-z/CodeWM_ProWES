import org.junit.jupiter.api.Test;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        Main.main(new String[]{}); // Main entry point should return without exceptions
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "video_output.mp4");
        Main.Task task = downloader.enqueue(request);

        assertEquals(Main.TaskStatus.PENDING, task.getStatus(), "Initial status should be PENDING");
        assertEquals(0, task.getProgress(), "Initial progress should be 0");

        downloader.tick(); // Start task
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus(), "After first tick, status should be RUNNING");
        assertEquals(0, task.getProgress(), "After first tick, progress should be 0");

        downloader.tick(); // Progress to 25
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus(), "After second tick, status should remain RUNNING");
        assertEquals(25, task.getProgress(), "After second tick, progress should be 25");

        downloader.tick(); // Progress to 50
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus(), "After third tick, status should remain RUNNING");
        assertEquals(50, task.getProgress(), "After third tick, progress should be 50");

        downloader.tick(); // Progress to 75
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus(), "After fourth tick, status should remain RUNNING");
        assertEquals(75, task.getProgress(), "After fourth tick, progress should be 75");

        downloader.tick(); // Complete task
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus(), "After fifth tick, status should be COMPLETED");
        assertEquals(100, task.getProgress(), "After fifth tick, progress should be 100");
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        assertEquals("demo_file.mp4", task1.getOutputName(), "First task should have output name 'demo_file.mp4'");
        assertEquals("demo_file_1.mp4", task2.getOutputName(), "Second task should have output name 'demo_file_1.mp4'");

        downloader.tick(); // Start task1
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus(), "After first tick, status of task1 should be RUNNING");
        assertEquals(0, task1.getProgress(), "After first tick, progress of task1 should be 0");

        downloader.tick(); // Progress task1 to 25
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus(), "After second tick, status of task1 should remain RUNNING");
        assertEquals(25, task1.getProgress(), "After second tick, progress of task1 should be 25");

        assertTrue(downloader.cancel(task1), "Cancellation of task1 should succeed");
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus(), "After cancellation, status of task1 should be CANCELED");
        assertEquals(25, task1.getProgress(), "After cancellation, progress of task1 should remain 25");

        downloader.tick(); // task1 is canceled, so no progress change
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus(), "After third tick, status of task1 should remain CANCELED");
        assertEquals(25, task1.getProgress(), "After third tick, progress of task1 should remain 25");

        downloader.tick(); // Start task2
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus(), "After fourth tick, status of task2 should be RUNNING");
        assertEquals(0, task2.getProgress(), "After fourth tick, progress of task2 should be 0");

        downloader.tick(); // Progress task2 to 25
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus(), "After fifth tick, status of task2 should remain RUNNING");
        assertEquals(25, task2.getProgress(), "After fifth tick, progress of task2 should be 25");

        downloader.tick(); // Progress task2 to 50
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus(), "After sixth tick, status of task2 should remain RUNNING");
        assertEquals(50, task2.getProgress(), "After sixth tick, progress of task2 should be 50");

        downloader.tick(); // Progress task2 to 75
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus(), "After seventh tick, status of task2 should remain RUNNING");
        assertEquals(75, task2.getProgress(), "After seventh tick, progress of task2 should be 75");

        downloader.tick(); // Complete task2
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus(), "After eighth tick, status of task2 should be COMPLETED");
        assertEquals(100, task2.getProgress(), "After eighth tick, progress of task2 should be 100");
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"), "Valid https URL without path should be accepted");
        assertTrue(Main.isValidUrl("http://host"), "Valid http URL without path should be accepted");
        assertFalse(Main.isValidUrl("ftp://example.com"), "Invalid URL scheme should be rejected");
        assertFalse(Main.isValidUrl("https://"), "Invalid URL without host should be rejected");
        assertTrue(Main.isValidUrl("http://example.com/path/to/resource"), "Valid URL with path should be accepted");
        assertFalse(Main.isValidUrl("http:/"), "Invalid URL without host or path should be rejected");
    }
}