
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
        // This test checks that task cancellation freezes progress and safe name collision handling
        Main.Downloader downloader = new Main.Downloader();

        // Enqueue first task
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "Demo file");
        Main.Task task1 = downloader.enqueue(request1);
        assertEquals("demo_file.mp4", task1.getOutputName(), "Normalized output name should be 'demo_file.mp4'");

        // Enqueue second task with the same desired name to test collision handling
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://anotherexample.com", Main.Format.MP4, "Demo file");
        Main.Task task2 = downloader.enqueue(request2);
        assertEquals("demo_file_1.mp4", task2.getOutputName(), "Normalized output name should be 'demo_file_1.mp4' due to collision");

        // Advance the first task to progress 25 and cancel it
        downloader.tick(); // Transition to RUNNING
        downloader.tick(); // Progress 25
        assertTrue(downloader.cancel(task1), "Cancelling a PENDING/RUNNING task should return true");

        // Ensure that task1 is in CANCELED state and progress is frozen at 25
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus(), "Cancelled task should have status CANCELED");
        assertEquals(25, task1.getProgress(), "Cancelled task progress should remain frozen at 25");

        // Ensure that task2 progresses through its own lifecycle
        downloader.tick(); // Task1 is canceled, Task2 should start
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus(), "Task2 should become RUNNING after Task1 is canceled");
        assertEquals(0, task2.getProgress(), "Task2 initial progress should be 0");

        downloader.tick(); // Progress 25
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus(), "Task2 should remain RUNNING");
        assertEquals(25, task2.getProgress(), "After one tick, Task2 progress should be 25");

        downloader.tick(); // Progress 50
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus(), "Task2 should remain RUNNING");
        assertEquals(50, task2.getProgress(), "After two ticks, Task2 progress should be 50");

        downloader.tick(); // Progress 75
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus(), "Task2 should remain RUNNING");
        assertEquals(75, task2.getProgress(), "After three ticks, Task2 progress should be 75");

        downloader.tick(); // Progress 100, COMPLETED
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus(), "After four ticks, Task2 should become COMPLETED");
        assertEquals(100, task2.getProgress(), "After four ticks, Task2 progress should be 100");

        // Ensure that task1 remains in CANCELED state and progress remains frozen
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus(), "Cancelled task should remain CANCELED after Task2 progresses");
        assertEquals(25, task1.getProgress(), "Cancelled task progress should remain frozen at 25");
    }

    @Test
    void testUrlValidationRules() {
        // This test checks URL validation according to the rules specified
        assertTrue(Main.isValidUrl("https://example.com"), "Valid URL https://example.com should return true");
        assertTrue(Main.isValidUrl("http://host"), "Valid URL http://host should return true");
        assertFalse(Main.isValidUrl("ftp://example.com"), "Invalid URL ftp://example.com should return false");
        assertFalse(Main.isValidUrl("https://"), "Invalid URL https:// (only protocol, no host) should return false");

        // Additional cases to ensure robustness
        assertTrue(Main.isValidUrl("http://host/path"), "Valid URL with path http://host/path should return true");
        assertTrue(Main.isValidUrl("https://subdomain.example.co.uk"), "Valid URL https://subdomain.example.co.uk should return true");
        assertTrue(Main.isValidUrl("http://localhost"), "Valid URL for local host http://localhost should return true");
        assertTrue(Main.isValidUrl("https://192.168.0.1"), "Valid URL for IP address https://192.168.0.1 should return true");

        // Negative cases to ensure invalid URLs
        assertFalse(Main.isValidUrl(""), "Empty URL should return false");
        assertFalse(Main.isValidUrl(null), "Null URL should return false");
        assertFalse(Main.isValidUrl("htp://invalid"), "Invalid protocol htp://invalid should return false");
        assertFalse(Main.isValidUrl("http:///"), "Invalid URL without host http:/// should return false");
        assertFalse(Main.isValidUrl("http://."), "Invalid URL with single dot http://. should return false");
        assertFalse(Main.isValidUrl("http://localhost/"), "Valid URL without hostname http://localhost/ should still be valid");
    }
}