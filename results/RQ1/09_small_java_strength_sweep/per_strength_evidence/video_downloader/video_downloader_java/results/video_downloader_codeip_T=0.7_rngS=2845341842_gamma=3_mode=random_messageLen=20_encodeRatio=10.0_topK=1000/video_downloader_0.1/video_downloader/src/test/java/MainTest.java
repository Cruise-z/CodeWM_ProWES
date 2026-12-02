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
        assertEquals(100, task.getProgress(), "After 5 ticks, progress should be 100");
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus(), "After 5 ticks, status should be COMPLETED");
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        // This test checks that cancellation freezes progress and safe naming handles collisions.
        Main.Downloader downloader = new Main.Downloader();

        // Enqueue two tasks with the same desired name
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.Task task1 = downloader.enqueue(request1);
        assertEquals("demo_file.mp4", task1.getOutputName(), "First task output name should be 'demo_file.mp4'");

        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.Task task2 = downloader.enqueue(request2);
        assertEquals("demo_file_1.mp4", task2.getOutputName(), "Second task output name should be 'demo_file_1.mp4'");

        // Advance the first task to RUNNING and then cancel it
        downloader.tick(); // First tick: PENDING -> RUNNING (progress 0)
        assertTrue(downloader.cancel(task1), "Cancellation of task1 should be successful");
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus(), "After cancellation, task1 status should be CANCELED");
        assertEquals(0, task1.getProgress(), "After cancellation, task1 progress should remain 0");

        // Advance the second task to completion
        downloader.tick(); // Second tick: PENDING -> RUNNING (progress 0)
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus(), "After 1 tick, status should be RUNNING");
        assertEquals(0, task2.getProgress(), "After 1 tick, progress should be 0");

        downloader.tick(); // Third tick: progress 25
        assertEquals(25, task2.getProgress(), "After 2 ticks, progress should be 25");

        downloader.tick(); // Fourth tick: progress 50
        assertEquals(50, task2.getProgress(), "After 3 ticks, progress should be 50");

        downloader.tick(); // Fifth tick: progress 75
        assertEquals(75, task2.getProgress(), "After 4 ticks, progress should be 75");

        downloader.tick(); // Sixth tick: progress 100, status COMPLETED
        assertEquals(100, task2.getProgress(), "After 5 ticks, progress should be 100");
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus(), "After 5 ticks, status should be COMPLETED");
    }

    @Test
    public void testUrlValidationRules() {
        // This test checks URL validation rules.
        assertTrue(Main.isValidUrl("https://example.com"), "Valid URL 'https://example.com' should return true");
        assertTrue(Main.isValidUrl("http://host"), "Valid URL 'http://host' should return true");
        assertFalse(Main.isValidUrl("ftp://example.com"), "Invalid URL 'ftp://example.com' should return false");
        assertFalse(Main.isValidUrl("https://"), "Invalid URL 'https://' should return false");
        assertFalse(Main.isValidUrl("http:///"), "Invalid URL 'http://' should return false");
        assertFalse(Main.isValidUrl("http:/"), "Invalid URL 'http:/' should return false");
        assertFalse(Main.isValidUrl("http:"), "Invalid URL 'http:' should return false");
        assertFalse(Main.isValidUrl(""), "Invalid URL '' should return false");
    }
}