import org.junit.jupiter.api.Test;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This test checks that Main.main() returns without throwing any exceptions.
        Main.main(new String[]{});
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        // This test checks the lifecycle of a task from PENDING to COMPLETED.
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "video");
        Main.Task task = downloader.enqueue(request);

        assertEquals(Main.TaskStatus.PENDING, task.getStatus(), "Initial status should be PENDING");

        downloader.tick();  // Start the task
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus(), "Status after first tick should be RUNNING");
        assertEquals(0, task.getProgress(), "Progress after first tick should be 0");

        downloader.tick();  // Progress to 25%
        assertEquals(25, task.getProgress(), "Progress after second tick should be 25");

        downloader.tick();  // Progress to 50%
        assertEquals(50, task.getProgress(), "Progress after third tick should be 50");

        downloader.tick();  // Progress to 75%
        assertEquals(75, task.getProgress(), "Progress after fourth tick should be 75");

        downloader.tick();  // Complete the task
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus(), "Status after fifth tick should be COMPLETED");
        assertEquals(100, task.getProgress(), "Progress after fifth tick should be 100");
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        // This test checks that cancellation freezes progress and handles safe output naming collisions.
        Main.Downloader downloader = new Main.Downloader();

        // Enqueue first task
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.Task task1 = downloader.enqueue(request1);

        // Enqueue second task with the same desired name
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.Task task2 = downloader.enqueue(request2);

        assertEquals("demo_file.mp4", task1.getOutputName(), "First task output name should be 'demo_file.mp4'");
        assertEquals("demo_file_1.mp4", task2.getOutputName(), "Second task output name should be 'demo_file_1.mp4'");

        // Start and cancel the first task
        downloader.tick();  // Start the first task
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus(), "First task status after first tick should be RUNNING");
        assertEquals(0, task1.getProgress(), "First task progress after first tick should be 0");

        downloader.tick();  // Progress to 25%
        assertEquals(25, task1.getProgress(), "First task progress after second tick should be 25");

        assertTrue(downloader.cancel(task1), "Cancellation of first task should succeed");
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus(), "First task status after cancellation should be CANCELED");
        assertEquals(25, task1.getProgress(), "First task progress after cancellation should remain 25");

        // Ensure the second task starts after the first task is cancelled
        downloader.tick();  // No effect, first task is canceled
        assertEquals(Main.TaskStatus.PENDING, task2.getStatus(), "Second task status after first tick should be PENDING");

        downloader.tick();  // Start the second task
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus(), "Second task status after second tick should be RUNNING");
        assertEquals(0, task2.getProgress(), "Second task progress after second tick should be 0");

        downloader.tick();  // Progress to 25%
        assertEquals(25, task2.getProgress(), "Second task progress after third tick should be 25");

        downloader.tick();  // Progress to 50%
        assertEquals(50, task2.getProgress(), "Second task progress after fourth tick should be 50");

        downloader.tick();  // Progress to 75%
        assertEquals(75, task2.getProgress(), "Second task progress after fifth tick should be 75");

        downloader.tick();  // Complete the second task
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus(), "Second task status after sixth tick should be COMPLETED");
        assertEquals(100, task2.getProgress(), "Second task progress after sixth tick should be 100");
    }

    @Test
    public void testUrlValidationRules() {
        // This test checks the URL validation rules.
        assertTrue(Main.isValidUrl("https://example.com"), "Valid URL with https and nonempty host should be accepted");
        assertTrue(Main.isValidUrl("http://host"), "Valid URL with http and nonempty host should be accepted");
        assertFalse(Main.isValidUrl("ftp://example.com"), "Invalid URL with ftp scheme should be rejected");
        assertFalse(Main.isValidUrl("https://"), "Invalid URL with only scheme and no host should be rejected");
        assertFalse(Main.isValidUrl("http:///path"), "Invalid URL with only scheme and path but no host should be rejected");
        assertFalse(Main.isValidUrl(""), "Invalid URL with empty string should be rejected");
        assertFalse(Main.isValidUrl(null), "Invalid URL with null should be rejected");
    }
}