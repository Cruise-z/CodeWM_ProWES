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
        
        downloader.tick(); // First tick, task should become RUNNING.
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus(), "Task status should be RUNNING after first tick.");
        assertEquals(0, task.getProgress(), "Task progress should be 0 after first tick.");

        for (int i = 0; i < 4; i++) { // Next 4 ticks, progress should increase by 25 each time.
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus(), "Task status should be COMPLETED after 5 ticks.");
        assertEquals(100, task.getProgress(), "Task progress should be 100 after 5 ticks.");
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        // This test checks that cancellation freezes progress and safe naming with collision handling.
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        assertEquals("demo_file.mp4", task1.getOutputName(), "Output name should be 'demo_file.mp4'.");
        assertEquals("demo_file_1.mp4", task2.getOutputName(), "Output name should be 'demo_file_1.mp4'.");

        downloader.tick(); // First tick, task1 should become RUNNING.
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus(), "Task1 status should be RUNNING after first tick.");
        assertEquals(0, task1.getProgress(), "Task1 progress should be 0 after first tick.");

        downloader.tick(); // Second tick, task1 progress should be 25.
        assertEquals(25, task1.getProgress(), "Task1 progress should be 25 after second tick.");

        assertTrue(downloader.cancel(task1), "Cancellation of task1 should be successful.");
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus(), "Task1 status should be CANCELED after cancellation.");
        assertEquals(25, task1.getProgress(), "Task1 progress should remain at 25 after cancellation.");

        downloader.tick(); // Third tick, task2 should start and become RUNNING.
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus(), "Task2 status should be RUNNING after third tick.");
        assertEquals(0, task2.getProgress(), "Task2 progress should be 0 after third tick.");

        for (int i = 0; i < 4; i++) { // Next 4 ticks, progress should increase by 25 each time.
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus(), "Task2 status should be COMPLETED after 5 ticks.");
        assertEquals(100, task2.getProgress(), "Task2 progress should be 100 after 5 ticks.");
    }

    @Test
    public void testUrlValidationRules() {
        // This test checks the URL validation rules.
        assertTrue(Main.isValidUrl("https://example.com"), "Valid URL https://example.com should return true.");
        assertTrue(Main.isValidUrl("http://host"), "Valid URL http://host should return true.");
        assertFalse(Main.isValidUrl("ftp://example.com"), "Invalid URL ftp://example.com should return false.");
        assertFalse(Main.isValidUrl("https://"), "Invalid URL https:// should return false.");
    }
}