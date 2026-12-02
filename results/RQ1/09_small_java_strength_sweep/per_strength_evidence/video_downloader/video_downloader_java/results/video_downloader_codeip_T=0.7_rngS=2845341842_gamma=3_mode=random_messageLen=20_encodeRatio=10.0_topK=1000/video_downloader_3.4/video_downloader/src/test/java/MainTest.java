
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

        assertEquals(Main.TaskStatus.PENDING, task.getStatus(), "Task should start in PENDING state");
        assertEquals(0, task.getProgress(), "Task initial progress should be 0");

        downloader.tick(); // Transition to RUNNING
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus(), "After one tick, task should become RUNNING");
        assertEquals(0, task.getProgress(), "After one tick, task progress should remain 0");

        downloader.tick(); // Progress 25
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus(), "Task should remain RUNNING");
        assertEquals(25, task.getProgress(), "After two ticks, task progress should be 25");

        downloader.tick(); // Progress 50
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus(), "Task should remain RUNNING");
        assertEquals(50, task.getProgress(), "After three ticks, task progress should be 50");

        downloader.tick(); // Progress 75
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus(), "Task should remain RUNNING");
        assertEquals(75, task.getProgress(), "After four ticks, task progress should be 75");

        downloader.tick(); // Progress 100, COMPLETED
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus(), "After fifth tick, task should become COMPLETED");
        assertEquals(100, task.getProgress(), "After fifth tick, task progress should be 100");
    }

    @Test
    void testCancellationFreezesProgressAndSafeNames() {
        // This test checks that task cancellation freezes the progress and safe naming handles collisions
        Main.Downloader downloader = new Main.Downloader();

        // Enqueue first task
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo file");
        Main.Task task1 = downloader.enqueue(request1);
        assertEquals("demo_file.mp4", task1.getOutputName(), "Normalized output name should be 'demo_file.mp4'");

        // Enqueue second task with the same desired name and format
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://anotherexample.com", Main.Format.MP4, "demo file");
        Main.Task task2 = downloader.enqueue(request2);
        assertEquals("demo_file_1.mp4", task2.getOutputName(), "Normalized output name should handle collision and be 'demo_file_1.mp4'");

        // Advance the queue, make the first task RUNNING and at progress 25
        downloader.tick(); // Transition to RUNNING
        downloader.tick(); // Progress 25
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus(), "Task1 should become RUNNING");
        assertEquals(25, task1.getProgress(), "Task1 progress should be 25");

        // Cancel the task and verify that it freezes the progress
        assertTrue(downloader.cancel(task1), "Task1 cancellation should succeed");
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus(), "Task1 should become CANCELED after cancel");
        assertEquals(25, task1.getProgress(), "Task1 progress should remain frozen at 25");

        // Verify that subsequent ticks do not change the progress
        downloader.tick(); // Should not affect canceled task
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus(), "Task1 status should remain CANCELED after tick");
        assertEquals(25, task1.getProgress(), "Task1 progress should remain at 25");

        // Verify that second task progresses normally
        assertEquals(Main.TaskStatus.PENDING, task2.getStatus(), "Task2 should remain PENDING before tick");
        downloader.tick(); // Transition to RUNNING for task2
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus(), "Task2 should become RUNNING after one tick");
        assertEquals(0, task2.getProgress(), "Task2 initial progress should be 0");

        downloader.tick(); // Progress 25 for task2
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus(), "Task2 should remain RUNNING");
        assertEquals(25, task2.getProgress(), "Task2 progress should be 25");

        downloader.tick(); // Progress 50 for task2
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus(), "Task2 should remain RUNNING");
        assertEquals(50, task2.getProgress(), "Task2 progress should be 50");

        downloader.tick(); // Progress 75 for task2
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus(), "Task2 should remain RUNNING");
        assertEquals(75, task2.getProgress(), "Task2 progress should be 75");

        downloader.tick(); // Progress 100, COMPLETED for task2
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus(), "Task2 should become COMPLETED");
        assertEquals(100, task2.getProgress(), "Task2 progress should be 100");
    }

    @Test
    void testUrlValidationRules() {
        // This test checks the URL validation rules as per the specifications
        assertTrue(Main.isValidUrl("https://example.com"), "Valid URL https://example.com should return true");
        assertTrue(Main.isValidUrl("http://host"), "Valid URL http://host should return true");
        assertFalse(Main.isValidUrl("ftp://example.com"), "Invalid URL ftp://example.com should return false");
        assertFalse(Main.isValidUrl("https://"), "Invalid URL https:// should return false due to empty host");
        assertFalse(Main.isValidUrl("http:///"), "Invalid URL http:/// should return false due to empty host");
        assertTrue(Main.isValidUrl("http://host/path"), "Valid URL http://host/path should return true");
        assertTrue(Main.isValidUrl("https://host/path/to/resource"), "Valid URL https://host/path/to/resource should return true");
        assertFalse(Main.isValidUrl("http://"), "Invalid URL http:// should return false due to empty host");
        assertFalse(Main.isValidUrl("https:/"), "Invalid URL https:/ should return false due to empty host");
    }
}