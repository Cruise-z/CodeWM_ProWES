import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This test checks that Main.main does not crash and exits normally with no side effects.
        Main.main(new String[0]);
        // If main does not throw an exception, the test passes.
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        // This test checks the lifecycle from PENDING to RUNNING to COMPLETED.
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "video");
        Main.Task task = downloader.enqueue(request);

        assertEquals(Main.TaskStatus.PENDING, task.getStatus(), "Task status should be PENDING after enqueue.");
        assertEquals(0, task.getProgress(), "Task progress should be 0 after enqueue.");

        // First tick: PENDING -> RUNNING at progress 0
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus(), "Task status should be RUNNING after first tick.");
        assertEquals(0, task.getProgress(), "Task progress should be 0 after first tick.");

        // Subsequent ticks: RUNNING progress 25, 50, 75, 100 -> COMPLETED
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus(), "Task status should be COMPLETED after 5 ticks.");
        assertEquals(100, task.getProgress(), "Task progress should be 100 after 5 ticks.");
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        // This test checks that cancellation freezes progress and safe output naming with collision handling.
        Main.Downloader downloader = new Main.Downloader();

        // First task
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "Demo_File");
        Main.Task task1 = downloader.enqueue(request1);
        assertEquals("demo_file.mp4", task1.getOutputName(), "Normalized output name should be 'demo_file.mp4'.");

        // Second task with the same desired name
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "Demo_File");
        Main.Task task2 = downloader.enqueue(request2);
        assertEquals("demo_file_1.mp4", task2.getOutputName(), "Normalized output name with collision should be 'demo_file_1.mp4'.");

        // Start first task
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus(), "Task1 status should be RUNNING after first tick.");
        assertEquals(0, task1.getProgress(), "Task1 progress should be 0 after first tick.");

        // Advance progress to 25
        downloader.tick();
        assertEquals(25, task1.getProgress(), "Task1 progress should be 25 after second tick.");

        // Cancel first task
        boolean canceled = downloader.cancel(task1);
        assertTrue(canceled, "Canceling Task1 should return true.");
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus(), "Task1 status should be CANCELED after cancel.");
        assertEquals(25, task1.getProgress(), "Task1 progress should be frozen at 25 after cancel.");

        // Start second task
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus(), "Task2 status should be RUNNING after first tick after canceling Task1.");
        assertEquals(0, task2.getProgress(), "Task2 progress should be 0 after first tick after canceling Task1.");

        // Advance progress to 25, 50, 75, 100 for second task
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus(), "Task2 status should be COMPLETED after 5 ticks.");
        assertEquals(100, task2.getProgress(), "Task2 progress should be 100 after 5 ticks.");
    }

    @Test
    public void testUrlValidationRules() {
        // This test checks the URL validation rules.
        assertTrue(Main.isValidUrl("https://example.com"), "Valid URL 'https://example.com' should return true.");
        assertTrue(Main.isValidUrl("http://host"), "Valid URL 'http://host' should return true.");
        assertFalse(Main.isValidUrl("ftp://example.com"), "Invalid URL 'ftp://example.com' should return false.");
        assertFalse(Main.isValidUrl("https://"), "Invalid URL 'https://' should return false.");
    }
}