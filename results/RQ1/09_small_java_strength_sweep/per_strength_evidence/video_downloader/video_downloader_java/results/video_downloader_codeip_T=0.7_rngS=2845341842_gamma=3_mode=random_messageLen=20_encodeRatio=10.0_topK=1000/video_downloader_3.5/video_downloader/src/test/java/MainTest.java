
import org.junit.jupiter.api.Test;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testMainEntryPoint_noCrash() {
        // This test checks that Main.main returns without throwing an exception
        Main.main(new String[]{});
        // Since the main method is expected to return normally with no IO, we do not expect any assertion other than successful execution
    }

    @Test
    void testProgressLifecycleToCompleted() {
        // This test checks the lifecycle of a task from PENDING to COMPLETED
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "test_video");
        Main.Task task = downloader.enqueue(request);

        assertEquals(Main.TaskStatus.PENDING, task.getStatus(), "Task should start in PENDING state");
        assertEquals(0, task.getProgress(), "Task initial progress should be 0");

        downloader.tick(); // Transition to RUNNING
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus(), "Task should transition to RUNNING after first tick");
        assertEquals(0, task.getProgress(), "Task progress should remain 0 at start of RUNNNIG");

        downloader.tick(); // Progress 25
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus(), "Task should remain RUNNING");
        assertEquals(25, task.getProgress(), "Task progress should now be 25");

        downloader.tick(); // Progress 50
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus(), "Task should remain RUNNING");
        assertEquals(50, task.getProgress(), "Task progress should now be 50");

        downloader.tick(); // Progress 75
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus(), "Task should remain RUNNING");
        assertEquals(75, task.getProgress(), "Task progress should now be 75");

        downloader.tick(); // Progress 100, COMPLETED
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus(), "Task should transition to COMPLETED");
        assertEquals(100, task.getProgress(), "Task progress should now be 100");
    }

    @Test
    void testCancellationFreezesProgressAndSafeNames() {
        // This test checks that cancellation freezes progress and safe naming handles collisions
        Main.Downloader downloader = new Main.Downloader();

        // Enqueue first task
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example1.com", Main.Format.MP4, "demo file");
        Main.Task task1 = downloader.enqueue(request1);
        assertEquals("demo_file.mp4", task1.getOutputName(), "Normalized output name should be 'demo_file.mp4'");

        // Enqueue second task with same desired name and format
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example2.com", Main.Format.MP4, "demo file");
        Main.Task task2 = downloader.enqueue(request2);
        assertEquals("demo_file_1.mp4", task2.getOutputName(), "Normalized output name should be 'demo_file_1.mp4' due to collision");

        // Advance first task to progress 25
        downloader.tick(); // Transition to RUNNING
        downloader.tick(); // Progress 25
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus(), "Task1 should transition to RUNNING");
        assertEquals(25, task1.getProgress(), "Task1 progress should now be 25");

        // Cancel first task
        assertTrue(downloader.cancel(task1), "Cancelling Task1 should succeed");
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus(), "Task1 should now be CANCELED");
        assertEquals(25, task1.getProgress(), "Task1 progress should remain frozen at 25");

        // Ensure subsequent ticks do not affect canceled task
        downloader.tick(); // Should not affect canceled task, should start second task instead
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus(), "Task2 should start RUNNING after Task1 was canceled");
        assertEquals(0, task2.getProgress(), "Task2 initial progress should be 0");

        // Advance second task to COMPLETED
        downloader.tick(); // Progress 25
        downloader.tick(); // Progress 50
        downloader.tick(); // Progress 75
        downloader.tick(); // Progress 100, COMPLETED
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus(), "Task2 should transition to COMPLETED");
        assertEquals(100, task2.getProgress(), "Task2 progress should now be 100");
    }

    @Test
    void testUrlValidationRules() {
        // This test checks the URL validation rules
        assertTrue(Main.isValidUrl("https://example.com"), "Valid URL 'https://example.com' should pass validation");
        assertTrue(Main.isValidUrl("http://host"), "Valid URL 'http://host' should pass validation");
        assertFalse(Main.isValidUrl("ftp://example.com"), "Invalid URL 'ftp://example.com' should fail validation");
        assertFalse(Main.isValidUrl("https://"), "Invalid URL 'https://' should fail validation due to empty host");
        assertTrue(Main.isValidUrl("http://sub.host.com/path/to/resource"), "Valid URL 'http://sub.host.com/path/to/resource' should pass validation with path");
    }
}