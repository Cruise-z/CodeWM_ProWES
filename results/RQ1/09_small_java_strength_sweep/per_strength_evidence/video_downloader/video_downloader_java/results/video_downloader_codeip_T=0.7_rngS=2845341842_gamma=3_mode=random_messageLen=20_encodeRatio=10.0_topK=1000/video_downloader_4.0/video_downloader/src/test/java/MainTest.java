
import org.junit.jupiter.api.Test;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testMainEntryPoint_noCrash() {
        // This test checks that Main.main returns normally without throwing
        Main.main(new String[]{});
        // Since the main method is defined as doing nothing, we check that no exception is thrown.
        // This is implicit since the test framework will fail on any uncaught exception.
    }

    @Test
    void testProgressLifecycleToCompleted() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://host", Main.Format.MP4, "output.mp4");
        Main.Task task = downloader.enqueue(request);

        assertEquals(Main.TaskStatus.PENDING, task.getStatus(), "Task should start in PENDING state");
        assertEquals(0, task.getProgress(), "Task initial progress should be 0");

        downloader.tick(); // Transition to RUNNING
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus(), "Task should become RUNNING after one tick");
        assertEquals(0, task.getProgress(), "Task progress should remain 0 in first tick");

        downloader.tick(); // Progress 25
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus(), "Task should still be RUNNING");
        assertEquals(25, task.getProgress(), "Task progress should now be 25");

        downloader.tick(); // Progress 50
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus(), "Task should still be RUNNING");
        assertEquals(50, task.getProgress(), "Task progress should now be 50");

        downloader.tick(); // Progress 75
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus(), "Task should still be RUNNING");
        assertEquals(75, task.getProgress(), "Task progress should now be 75");

        downloader.tick(); // Progress 100, COMPLETED
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus(), "Task should become COMPLETED");
        assertEquals(100, task.getProgress(), "Task progress should now be 100");

    }

    @Test
    void testCancellationFreezesProgressAndSafeNames() {
        Main.Downloader downloader = new Main.Downloader();

        // Enqueue first task
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://host", Main.Format.MP4, "Demo File.mp4");
        Main.Task task1 = downloader.enqueue(request1);
        assertEquals("demo_file.mp4", task1.getOutputName());

        // Enqueue second task with the same desired name
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://host", Main.Format.MP4, "Demo File.mp4");
        Main.Task task2 = downloader.enqueue(request2);
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        // Advance the queue until task1 is in progress
        downloader.tick(); // Transition to RUNNING
        downloader.tick(); // Progress 25
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Cancel task1
        assertTrue(downloader.cancel(task1));

        // task1's progress is frozen after cancel
        downloader.tick(); // task1's progress remains 25
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // task2 should take its place and advance independently
        downloader.tick(); // Transition to RUNNING for task2, progress 0 for task2
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        // Complete task2 progression
        downloader.tick(); // Progress 25
        downloader.tick(); // Progress 50
        downloader.tick(); // Progress 75
        downloader.tick(); // Progress 100, COMPLETED
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());

    }

    @Test
    void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"), "Valid URL should return true");
        assertTrue(Main.isValidUrl("http://host"), "Valid URL should return true");

        assertFalse(Main.isValidUrl("ftp://example.com"), "Invalid protocol should return false");
        assertFalse(Main.isValidUrl("https://"), "Host part empty should return false");

    }
}