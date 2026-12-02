
import org.junit.jupiter.api.Test;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testMainEntryPoint_noCrash() {
        // This test checks that Main.main returns normally without throwing
        Main.main(new String[]{});
        // Since the main method is defined as doing nothing, we check that no exception is thrown.
        // This test does not assert anything beyond the method completing successfully.
        assertTrue(true); // Placeholder assert since main is a no-operation method
    }

    @Test
    void testProgressLifecycleToCompleted() {
        // This test checks the lifecycle of a task from PENDING to COMPLETED
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("https://example.com", Main.Format.MP4, "test_video");
        Main.Task task = downloader.enqueue(request);

        // Initial state after enqueue
        assertEquals(Main.TaskStatus.PENDING, task.getStatus());
        assertEquals(0, task.getProgress());

        // First tick should start the task as RUNNING at progress 0
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        // Progress should now increase with each tick
        downloader.tick(); // progress 25
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(25, task.getProgress());

        downloader.tick(); // progress 50
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(50, task.getProgress());

        downloader.tick(); // progress 75
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(75, task.getProgress());

        downloader.tick(); // progress 100, COMPLETED
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());

        // Verify that task outputName follows naming conventions correctly
        assertEquals("test_video.mp4", task.getOutputName().toLowerCase(Locale.ROOT));
    }

    @Test
    void testCancellationFreezesProgressAndSafeNames() {
        // This test checks cancellation and naming collision handling
        Main.Downloader downloader = new Main.Downloader();

        // Enqueue first task
        Main.DownloadRequest request1 = new Main.DownloadRequest("https://example.com", Main.Format.MP4, "Demo file");
        Main.Task task1 = downloader.enqueue(request1);
        assertEquals("demo_file.mp4", task1.getOutputName().toLowerCase(Locale.ROOT));

        // Enqueue second task with colliding desiredOutputName
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://host", Main.Format.WEBM, "Demo file");
        Main.Task task2 = downloader.enqueue(request2);
        assertEquals("demo_file_1.webm", task2.getOutputName().toLowerCase(Locale.ROOT));

        // Advance the queue until task1 is in progress
        downloader.tick(); // task1 is started as RUNNING at progress 0
        downloader.tick(); // task1 progress is 25
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Cancel the task while it is still RUNNING at progress 25
        assertTrue(downloader.cancel(task1));

        // Progress should remain frozen after cancel
        downloader.tick(); // task1 progress remains 25
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // task2 should start after canceling task1
        downloader.tick(); // task2 is started as RUNNING at progress 0 for task2
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        // Progress should now increase with each tick for task2
        downloader.tick(); // progress 25 for task2
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(25, task2.getProgress());

        downloader.tick(); // progress 50 for task2
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(50, task2.getProgress());

        downloader.tick(); // progress 75 for task2
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(75, task2.getProgress());

        downloader.tick(); // progress 100, COMPLETED for task2
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());

        // Verify that task outputName follows naming conventions correctly after collisions
        assertEquals("demo_file_1.webm", task2.getOutputName().toLowerCase(Locale.ROOT));

        // Ensure that task1 remains CANCELED with frozen progress
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());
    }

    @Test
    void testUrlValidationRules() {
        // This test checks URL validation rules

        // Valid URLs
        assertTrue(Main.isValidUrl("https://example.com")); // Host-only valid URL
        assertTrue(Main.isValidUrl("http://host"));         // Host-only valid URL

        // Invalid URLs
        assertFalse(Main.isValidUrl("ftp://example.com"));    // Incorrect scheme
        assertFalse(Main.isValidUrl("https:///"));             // Missing host (only scheme)
        assertFalse(Main.isValidUrl("http://"));              // Missing host (only scheme)
        assertFalse(Main.isValidUrl("https"));                 // Missing host (only scheme)
        assertFalse(Main.isValidUrl("http://."));              // Host cannot be empty
        assertFalse(Main.isValidUrl("http://:8080"));         // Host cannot be empty
        assertFalse(Main.isValidUrl("http://localhost/"));    // Host cannot be empty (localhost)
    }
}