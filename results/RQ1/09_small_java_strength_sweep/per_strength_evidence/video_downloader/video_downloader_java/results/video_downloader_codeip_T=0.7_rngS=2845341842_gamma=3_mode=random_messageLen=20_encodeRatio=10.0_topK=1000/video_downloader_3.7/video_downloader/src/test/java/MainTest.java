
import org.junit.jupiter.api.Test;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testMainEntryPoint_noCrash() {
        // This test checks that Main.main returns without throwing an exception
        Main.main(new String[]{});
        // Since the main method is intended to return normally with no IO, we do not expect any assertion other than successful execution
    }

    @Test
    void testProgressLifecycleToCompleted() {
        // This test checks the lifecycle of a task from PENDING to COMPLETED
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "test_video");
        Main.Task task = downloader.enqueue(request);

        assertEquals(Main.TaskStatus.PENDING, task.getStatus());

        // Advance the queue by ticks to move the task through its lifecycle
        downloader.tick(); // Task is now RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // Progress at 25
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(25, task.getProgress());

        downloader.tick(); // Progress at 50
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(50, task.getProgress());

        downloader.tick(); // Progress at 75
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(75, task.getProgress());

        downloader.tick(); // Progress at 100, status is now COMPLETED
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());

        // Verify that task output name matches the safe, normalized name based on the request
        assertEquals("test_video.mp4", task.getOutputName().toLowerCase(Locale.ROOT));
    }

    @Test
    void testCancellationFreezesProgressAndSafeNames() {
        // This test checks that tasks can be cancelled and that output filenames are correctly normalized
        Main.Downloader downloader = new Main.Downloader();

        // Create and enqueue the first task
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com/one", Main.Format.MP4, "Demo file  one");
        Main.Task task1 = downloader.enqueue(request1);
        assertEquals("demo_file_one.mp4", task1.getOutputName().toLowerCase(Locale.ROOT));

        // Create and enqueue the second task, which will collide in naming
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com/two", Main.Format.MP4, "Demo file  one");
        Main.Task task2 = downloader.enqueue(request2);
        assertEquals("demo_file_one_1.mp4", task2.getOutputName().toLowerCase(Locale.ROOT));

        // Advance the queue by ticks to move the first task to progress 25 and cancel it
        downloader.tick(); // Task is now RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());

        downloader.tick(); // Progress at 25
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Cancel the task and verify its status remains CANCELED with frozen progress
        assertTrue(downloader.cancel(task1)); // Task is successfully marked as CANCELED
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress()); // Progress does not change after canceling

        // Advance the queue by ticks to move the second task through its lifecycle
        downloader.tick(); // Task is now RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        downloader.tick(); // Progress at 25
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(25, task2.getProgress());

        downloader.tick(); // Progress at 50
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(50, task2.getProgress());

        downloader.tick(); // Progress at 75
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(75, task2.getProgress());

        downloader.tick(); // Progress at 100, status is now COMPLETED
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());

        // Verify that task output name matches the safe, normalized name based on the request
        assertEquals("demo_file_one_1.mp4", task2.getOutputName().toLowerCase(Locale.ROOT));
    }

    @Test
    void testUrlValidationRules() {
        // This test checks the URL validation logic in isValidUrl
        assertTrue(Main.isValidUrl("https://example.com"));  // Host-only valid https URL should be valid
        assertTrue(Main.isValidUrl("http://host"));         // Host-only valid http URL should be valid

        assertFalse(Main.isValidUrl("ftp://example.com"));  // Non-http/s URLs should be invalid
        assertFalse(Main.isValidUrl("https://"));             // Missing host should make the URL invalid
        assertFalse(Main.isValidUrl("http://"));              // Missing host should make the URL invalid
    }
}