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
        // Setup: Create a downloader and enqueue a task.
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("https://example.com/video", Main.Format.MP4, "output");
        Main.Task task = downloader.enqueue(request);

        // Act: Advance the downloader's state with ticks.
        downloader.tick(); // First tick: PENDING -> RUNNING
        downloader.tick(); // Second tick: Progress 0 -> 25
        downloader.tick(); // Third tick: Progress 25 -> 50
        downloader.tick(); // Fourth tick: Progress 50 -> 75
        downloader.tick(); // Fifth tick: Progress 75 -> 100, RUNNING -> COMPLETED

        // Assert: Verify the task's final state.
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        // Setup: Create a downloader and enqueue two tasks with the same desired name.
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request1 = new Main.DownloadRequest("https://example.com/video1", Main.Format.MP4, "demo_file");
        Main.DownloadRequest request2 = new Main.DownloadRequest("https://example.com/video2", Main.Format.MP4, "demo_file");
        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        // Act: Advance the downloader's state with ticks and cancel the first task.
        downloader.tick(); // First tick: PENDING -> RUNNING
        downloader.tick(); // Second tick: Progress 0 -> 25
        assertTrue(downloader.cancel(task1)); // Cancel the first task
        downloader.tick(); // Third tick: Task 1 stays CANCELLED, Task 2 stays PENDING
        downloader.tick(); // Fourth tick: Task 1 stays CANCELLED, Task 2 stays PENDING
        downloader.tick(); // Fifth tick: Task 1 stays CANCELLED, Task 2 stays PENDING
        downloader.tick(); // Sixth tick: Task 1 stays CANCELLED, Task 2 becomes RUNNING

        // Assert: Verify the task1's final state after cancellation.
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Assert: Verify the task2's final state after starting.
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        // Assert: Verify the safe naming of the output files.
        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());
    }

    @Test
    public void testUrlValidationRules() {
        // Test valid URLs
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));

        // Test invalid URLs
        assertFalse(Main.isValidUrl("ftp://example.com")); // Invalid scheme
        assertFalse(Main.isValidUrl("https://")); // Empty host
        assertFalse(Main.isValidUrl("http://")); // Empty host
    }
}