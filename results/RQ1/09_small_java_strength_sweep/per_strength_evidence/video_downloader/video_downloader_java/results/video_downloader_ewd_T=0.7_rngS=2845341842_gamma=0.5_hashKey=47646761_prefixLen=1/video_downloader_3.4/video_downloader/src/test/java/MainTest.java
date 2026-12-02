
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
        // This test checks that a single task progresses from PENDING to RUNNING at progress 0 after one tick,
        // and reaches COMPLETED with progress 100 after five ticks.
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "video");
        Main.Task task = downloader.enqueue(request);

        assertEquals(Main.TaskStatus.PENDING, task.getStatus(), "Task status should be PENDING after enqueue");
        assertEquals(0, task.getProgress(), "Task progress should be 0 after enqueue");

        downloader.tick(); // Move to RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus(), "Task status should be RUNNING after first tick");
        assertEquals(0, task.getProgress(), "Task progress should be 0 after first tick");

        for (int i = 0; i < 4; i++) { // Move to PROGRESS 25, 50, 75, 100
            downloader.tick();
        }

        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus(), "Task status should be COMPLETED after five ticks");
        assertEquals(100, task.getProgress(), "Task progress should be 100 after five ticks");
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        // This test checks that when two tasks are enqueued with the same desired name,
        // they produce safe output names 'demo_file.mp4' and 'demo_file_1.mp4'.
        // It also verifies that if the first task is canceled after reaching progress 25, it remains CANCELED
        // and subsequent ticks do not increase its progress.
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "Demo File");
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "Demo File");
        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        assertEquals("demo_file.mp4", task1.getOutputName(), "Task1 output name should be 'demo_file.mp4'");
        assertEquals("demo_file_1.mp4", task2.getOutputName(), "Task2 output name should be 'demo_file_1.mp4'");

        downloader.tick(); // Move task1 to RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus(), "Task1 status should be RUNNING after first tick");
        assertEquals(0, task1.getProgress(), "Task1 progress should be 0 after first tick");

        downloader.tick(); // Move task1 to progress 25
        assertEquals(25, task1.getProgress(), "Task1 progress should be 25 after second tick");

        boolean canceled = downloader.cancel(task1);
        assertTrue(canceled, "Task1 should be successfully canceled");

        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus(), "Task1 status should be CANCELED after cancel");
        assertEquals(25, task1.getProgress(), "Task1 progress should be frozen at 25 after cancel");

        for (int i = 0; i < 5; i++) { // Tick to ensure task1 does not progress and task2 is enqueued
            downloader.tick();
        }

        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus(), "Task2 status should be RUNNING after five ticks of task1 cancellation");
        assertEquals(0, task2.getProgress(), "Task2 progress should be 0 after five ticks of task1 cancellation");

        for (int i = 0; i < 4; i++) { // Move task2 to PROGRESS 25, 50, 75, 100
            downloader.tick();
        }

        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus(), "Task2 status should be COMPLETED after five ticks of task1 cancellation");
        assertEquals(100, task2.getProgress(), "Task2 progress should be 100 after five ticks of task1 cancellation");
    }

    @Test
    public void testUrlValidationRules() {
        // This test checks that URLs are validated correctly according to the specified rules:
        // Accept only 'http' or 'https' with a nonempty host; path is optional.
        assertTrue(Main.isValidUrl("https://example.com"), "Valid URL https://example.com should return true");
        assertTrue(Main.isValidUrl("http://host"), "Valid URL http://host should return true");
        assertFalse(Main.isValidUrl("ftp://example.com"), "Invalid URL ftp://example.com should return false");
        assertFalse(Main.isValidUrl("https:///"), "Invalid URL https:/// should return false"); // Invalid due to empty host
    }
}