import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This test checks that Main.main does not crash and returns normally without side effects.
        Main.main(new String[]{});
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        // This test checks the lifecycle of a single task from PENDING to COMPLETED.
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "test_file");
        Main.Task task = downloader.enqueue(request);

        assertEquals(Main.TaskStatus.PENDING, task.getStatus(), "Task status should be PENDING after enqueue.");
        
        downloader.tick(); // Transition to RUNNING
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus(), "Task status should be RUNNING after one tick.");
        assertEquals(0, task.getProgress(), "Task progress should be 0 after one tick.");

        for (int i = 0; i < 4; i++) { // Increase progress to 100 in four ticks
            downloader.tick();
        }

        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus(), "Task status should be COMPLETED after five ticks.");
        assertEquals(100, task.getProgress(), "Task progress should be 100 after five ticks.");
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        // This test checks that cancellation freezes progress and safe naming handles collisions.
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");

        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        assertEquals("demo_file.mp4", task1.getOutputName(), "First task output name should be 'demo_file.mp4'.");
        assertEquals("demo_file_1.mp4", task2.getOutputName(), "Second task output name should be 'demo_file_1.mp4'. due to collision.");

        downloader.tick(); // Start first task
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus(), "First task should be RUNNING after one tick.");
        assertEquals(0, task1.getProgress(), "First task progress should be 0 after one tick.");

        downloader.tick(); // Increase progress to 25
        assertEquals(25, task1.getProgress(), "First task progress should be 25 after two ticks.");

        downloader.cancel(task1); // Cancel first task
        assertTrue(downloader.cancel(task1), "Canceling the first task should return true.");
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus(), "First task should be CANCELED after cancellation.");
        assertEquals(25, task1.getProgress(), "First task progress should be frozen at 25 after cancellation.");

        for (int i = 0; i < 5; i++) { // Try advancing both tasks
            downloader.tick();
        }

        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus(), "First task should remain CANCELED after further ticks.");
        assertEquals(25, task1.getProgress(), "First task progress should remain frozen at 25 after further ticks.");
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus(), "Second task should be COMPLETED after five ticks.");
        assertEquals(100, task2.getProgress(), "Second task progress should be 100 after five ticks.");
    }

    @Test
    public void testUrlValidationRules() {
        // This test checks URL validation rules.
        assertTrue(Main.isValidUrl("https://example.com"), "URL 'https://example.com' should be valid.");
        assertTrue(Main.isValidUrl("http://host"), "URL 'http://host' should be valid.");
        assertFalse(Main.isValidUrl("ftp://example.com"), "URL 'ftp://example.com' should be invalid.");
        assertFalse(Main.isValidUrl("https:///"), "URL 'https:///' should be invalid.");
    }
}