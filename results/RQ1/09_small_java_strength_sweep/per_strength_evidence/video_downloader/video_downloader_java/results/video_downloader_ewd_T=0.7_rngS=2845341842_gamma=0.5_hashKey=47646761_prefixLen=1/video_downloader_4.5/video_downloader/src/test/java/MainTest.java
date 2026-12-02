
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This method should start and return normally without performing I/O or relying on external services
        Main.main(new String[0]);
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "test_file");
        Main.Task task = downloader.enqueue(request);

        assertEquals(Main.TaskStatus.PENDING, task.getStatus(), "Task status should be PENDING after enqueue.");
        assertEquals(0, task.getProgress(), "Task progress should be 0 after enqueue.");

        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus(), "Task status should be RUNNING after one tick.");
        assertEquals(0, task.getProgress(), "Task progress should be 0 after one tick.");

        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }

        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus(), "Task status should be COMPLETED after five ticks.");
        assertEquals(100, task.getProgress(), "Task progress should be 100 after five ticks.");
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo file");
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo file");

        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        assertEquals("demo_file.mp4", task1.getOutputName(), "Task1 output name should be 'demo_file.mp4'.");
        assertEquals("demo_file_1.mp4", task2.getOutputName(), "Task2 output name should be 'demo_file_1.mp4'.");

        assertEquals(Main.TaskStatus.PENDING, task1.getStatus(), "Task1 status should be PENDING after enqueue.");
        assertEquals(0, task1.getProgress(), "Task1 progress should be 0 after enqueue.");

        for (int i = 0; i < 2; i++) {
            downloader.tick();
        }

        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus(), "Task1 status should be RUNNING after one tick.");
        assertEquals(25, task1.getProgress(), "Task1 progress should be 25 after two ticks.");

        boolean canceled = downloader.cancel(task1);
        assertTrue(canceled, "Task1 cancellation should be successful.");

        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus(), "Task1 status should be CANCELED after cancellation.");
        assertEquals(25, task1.getProgress(), "Task1 progress should be frozen at 25 after cancellation.");

        for (int i = 0; i < 5; i++) {
            downloader.tick();
        }

        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus(), "Task2 status should be RUNNING after five ticks.");
        assertEquals(0, task2.getProgress(), "Task2 progress should be 0 after five ticks.");
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"), "Valid https URL.");
        assertTrue(Main.isValidUrl("http://host"), "Valid http URL.");
        assertFalse(Main.isValidUrl("ftp://example.com"), "Invalid ftp URL.");
        assertFalse(Main.isValidUrl("https:///"), "Invalid https URL without host.");
    }
}