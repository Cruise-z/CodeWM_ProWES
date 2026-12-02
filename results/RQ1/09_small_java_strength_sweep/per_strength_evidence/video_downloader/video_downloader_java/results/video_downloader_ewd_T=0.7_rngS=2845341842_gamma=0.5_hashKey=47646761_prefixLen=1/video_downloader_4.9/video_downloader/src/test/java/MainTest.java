
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This test checks that Main.main does not crash
        Main.main(new String[]{});
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        // Test setup
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("https://example.com", Main.Format.MP4, "test_file");
        Main.Task task = downloader.enqueue(request);

        // First tick starts the task
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus(), "Task should be running after first tick");
        assertEquals(0, task.getProgress(), "Progress should be 0 after first tick");

        // Subsequent ticks increase progress to 100 and task completes
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }
        assertEquals(100, task.getProgress(), "Progress should be 100 after five ticks (start + four progress)");
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus(), "Task should be completed after five ticks (start + four progress)");
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        // Test setup for task collision handling and cancellation
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request1 = new Main.DownloadRequest("https://example.com", Main.Format.MP4, "Demo_File");
        Main.DownloadRequest request2 = new Main.DownloadRequest("https://example.com", Main.Format.MP4, "Demo_File");

        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        assertEquals("demo_file.mp4", task1.getOutputName(), "Output name should be normalized and safe (first task)");
        assertEquals("demo_file_1.mp4", task2.getOutputName(), "Output name should be normalized and safe with collision handling (second task)");

        // Start the task1 and cancel it after reaching progress 25%
        downloader.tick(); // Start task1
        assertEquals(0, task1.getProgress(), "Progress should be 0 after first tick (start of task1)");
        downloader.tick(); // Move to 25% progress and cancel task1
        assertEquals(25, task1.getProgress(), "Progress should be 25 after second tick (start + one progress)");
        boolean canceled = downloader.cancel(task1);
        assertTrue(canceled, "Task1 cancel attempt should be successful");

        assertEquals(25, task1.getProgress(), "Progress should freeze after cancellation of task1 (should remain at 25%)");
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus(), "Task1 should be canceled");

        // Ensure task2 does not start due to task1 being cancelled and in queue
        for (int i = 0; i < 5; i++) { 
            downloader.tick();
        }
        assertEquals(0, task2.getProgress(), "Progress should still be 0 for task2 as it was waiting behind task1");

        // Start task2 and allow completion
        for (int i = 0; i < 5; i++) { 
            downloader.tick();
        }
        assertEquals(100, task2.getProgress(), "Progress should reach 100 after five ticks (start + four progress)");
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus(), "Task2 should be marked completed after five ticks (start + four progress)");
    }

    @Test
    public void testUrlValidationRules() {
        // Test URL validation
        assertTrue(Main.isValidUrl("https://example.com"), "Valid URL https://example.com should be valid");
        assertTrue(Main.isValidUrl("http://host"), "Valid URL http://host should be valid");

        assertFalse(Main.isValidUrl("ftp://example.com"), "Invalid URL ftp://example.com should be invalid due to incorrect protocol");
        assertFalse(Main.isValidUrl("https:///"), "Invalid URL https:/// should be invalid due to empty host");

        // Edge case: Host-only URLs with http and https schemes should be valid (non-empty hosts are allowed even if path and query are empty)
        assertTrue(Main.isValidUrl("http://example.com/"), "Valid URL http://example.com/ should be valid (optional path allowed)");
        assertTrue(Main.isValidUrl("https://example.com/path/to/resource?param=123#fragment"), "Valid URL https://example.com/path/to/resource?param=123#fragment should be valid (with full path and query)");
    }
}