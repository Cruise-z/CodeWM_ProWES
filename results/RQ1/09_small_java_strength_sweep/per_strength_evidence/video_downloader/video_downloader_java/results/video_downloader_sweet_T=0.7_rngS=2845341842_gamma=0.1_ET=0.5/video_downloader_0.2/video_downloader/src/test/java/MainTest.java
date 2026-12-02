import org.junit.jupiter.api.Test;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This test checks that Main.main() returns without throwing any exceptions.
        Main.main(new String[]{});
        // No exception is expected, so if we reach here, the test passes.
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        // This test checks the lifecycle of a task from PENDING to COMPLETED.
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.Task task = downloader.enqueue(request);

        assertEquals(Main.TaskStatus.PENDING, task.getStatus(), "Initial status should be PENDING");

        downloader.tick(); // First tick: PENDING -> RUNNING (progress 0)
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus(), "After 1 tick, status should be RUNNING");
        assertEquals(0, task.getProgress(), "After 1 tick, progress should be 0");

        downloader.tick(); // Second tick: progress 25
        assertEquals(25, task.getProgress(), "After 2 ticks, progress should be 25");

        downloader.tick(); // Third tick: progress 50
        assertEquals(50, task.getProgress(), "After 3 ticks, progress should be 50");

        downloader.tick(); // Fourth tick: progress 75
        assertEquals(75, task.getProgress(), "After 4 ticks, progress should be 75");

        downloader.tick(); // Fifth tick: progress 100, status COMPLETED
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus(), "After 5 ticks, status should be COMPLETED");
        assertEquals(100, task.getProgress(), "After 5 ticks, progress should be 100");
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        // This test checks that cancellation freezes progress and handles safe naming with collisions.
        Main.Downloader downloader = new Main.Downloader();

        // Enqueue first task
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.Task task1 = downloader.enqueue(request1);
        assertEquals("demo_file.mp4", task1.getOutputName(), "First task output name should be 'demo_file.mp4'");

        // Enqueue second task with the same desired name
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.Task task2 = downloader.enqueue(request2);
        assertEquals("demo_file_1.mp4", task2.getOutputName(), "Second task output name should be 'demo_file_1.mp4'");

        // Advance the first task to RUNNING and cancel it at progress 25%
        downloader.tick(); // First tick: PENDING -> RUNNING (progress 0)
        downloader.tick(); // Second tick: progress 25

        assertTrue(downloader.cancel(task1), "Canceling task1 should return true");
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus(), "Canceled task1 status should be CANCELED");
        assertEquals(25, task1.getProgress(), "Canceled task1 progress should remain 25");

        // Advance the queue to ensure task2 starts and completes
        downloader.tick(); // Third tick: task1 stays CANCELED, task2 starts as RUNNING (progress 0)
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus(), "After canceling task1, task2 should start as RUNNING");
        assertEquals(0, task2.getProgress(), "After canceling task1, task2 progress should be 0");

        downloader.tick(); // Fourth tick: task2 progress 25
        downloader.tick(); // Fifth tick: task2 progress 50
        downloader.tick(); // Sixth tick: task2 progress 75
        downloader.tick(); // Seventh tick: task2 progress 100, status COMPLETED

        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus(), "After 5 ticks, task2 status should be COMPLETED");
        assertEquals(100, task2.getProgress(), "After 5 ticks, task2 progress should be 100");
    }

    @Test
    public void testUrlValidationRules() {
        // This test checks the URL validation rules.
        assertTrue(Main.isValidUrl("https://example.com"), "https://example.com should be valid");
        assertTrue(Main.isValidUrl("http://host"), "http://host should be valid");
        assertFalse(Main.isValidUrl("ftp://example.com"), "ftp://example.com should be invalid");
        assertFalse(Main.isValidUrl("https://"), "https:/// should be invalid");
        assertFalse(Main.isValidUrl("http://"), "http:/// should be invalid");
    }
}