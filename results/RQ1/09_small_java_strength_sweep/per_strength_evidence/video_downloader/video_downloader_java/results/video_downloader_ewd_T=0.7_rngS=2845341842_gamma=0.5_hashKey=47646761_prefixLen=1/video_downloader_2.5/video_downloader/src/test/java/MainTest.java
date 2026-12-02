import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This test checks that Main.main does not crash and exits normally without side effects.
        Main.main(new String[]{});
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        // This test checks that a single task progresses from PENDING to RUNNING and finally COMPLETED.
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "video");
        Main.Task task = downloader.enqueue(request);

        assertEquals(Main.TaskStatus.PENDING, task.getStatus(), "Task should be PENDING after enqueue.");
        
        downloader.tick(); // First tick, starts the task
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus(), "Task should be RUNNING after one tick.");
        assertEquals(0, task.getProgress(), "Task progress should be 0 after one tick.");

        for (int i = 0; i < 4; i++) { // Next 4 ticks, progress to completion
            downloader.tick();
        }

        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus(), "Task should be COMPLETED after five ticks.");
        assertEquals(100, task.getProgress(), "Task progress should be 100 after five ticks.");
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        // This test checks that cancellation freezes progress and safe naming handles collisions correctly.
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo file");
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo file");

        Main.Task task1 = downloader.enqueue(request1);
        assertEquals("demo_file.mp4", task1.getOutputName(), "First task should have output name 'demo_file.mp4'");

        Main.Task task2 = downloader.enqueue(request2);
        assertEquals("demo_file_1.mp4", task2.getOutputName(), "Second task should have output name 'demo_file_1.mp4'");

        downloader.tick(); // First tick, starts the first task
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus(), "Task1 should be RUNNING after one tick.");

        downloader.tick(); // Second tick, progress 25%
        assertEquals(25, task1.getProgress(), "Task1 progress should be 25 after two ticks.");
        
        boolean canceled = downloader.cancel(task1);
        assertTrue(canceled, "Task1 should be successfully canceled.");

        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus(), "Task1 should be CANCELED after cancel call.");
        assertEquals(25, task1.getProgress(), "Task1 progress should remain at 25 after cancel call.");

        for (int i = 0; i < 5; i++) { // Next 5 ticks, ensure task1 stays CANCELED
            downloader.tick();
        }

        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus(), "Task1 should still be CANCELED after further ticks.");
        assertEquals(25, task1.getProgress(), "Task1 progress should still be 25 after further ticks.");

        for (int i = 0; i < 5; i++) { // Ensure task2 progresses normally
            downloader.tick();
        }

        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus(), "Task2 should be COMPLETED after five ticks.");
        assertEquals(100, task2.getProgress(), "Task2 progress should be 100 after five ticks.");
    }

    @Test
    public void testUrlValidationRules() {
        // This test checks that URLs are validated correctly according to specified rules.
        assertTrue(Main.isValidUrl("https://example.com"), "Valid https URL with host should be valid.");
        assertTrue(Main.isValidUrl("http://host"), "Valid http URL with host should be valid.");
        assertFalse(Main.isValidUrl("ftp://example.com"), "Invalid URL with ftp scheme should be invalid.");
        assertFalse(Main.isValidUrl("https://"), "Invalid https URL without host should be invalid.");
    }
}