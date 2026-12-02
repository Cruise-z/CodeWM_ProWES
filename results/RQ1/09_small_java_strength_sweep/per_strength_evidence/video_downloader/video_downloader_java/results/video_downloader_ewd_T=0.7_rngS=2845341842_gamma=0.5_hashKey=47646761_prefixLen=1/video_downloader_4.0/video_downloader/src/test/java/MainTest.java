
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
        // Test the lifecycle from PENDING to RUNNING to COMPLETED with correct progress increments
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "test_file");
        Main.Task task = downloader.enqueue(request);

        assertEquals(Main.TaskStatus.PENDING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // Start the task
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        for (int i = 0; i < 4; i++) { // Progress to completion
            downloader.tick();
            assertEquals(25 * (i + 1), task.getProgress());
        }

        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        // Test cancellation freezes progress and handles duplicate filenames safely
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "Demo_File");
        Main.DownloadRequest request2 = new Main.DownloadRequest("https://example.com/path/to/resource", Main.Format.MP4, "Demo_File");

        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        assertEquals(Main.TaskStatus.PENDING, task1.getStatus());
        assertEquals(0, task1.getProgress());
        assertEquals(Main.TaskStatus.PENDING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        downloader.tick(); // Start the task1
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());
        assertEquals(Main.TaskStatus.PENDING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        downloader.tick(); // Progress to 25% for task1
        assertEquals(25, task1.getProgress());
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(Main.TaskStatus.PENDING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        boolean canceled = downloader.cancel(task1);
        assertTrue(canceled);

        assertEquals(25, task1.getProgress());
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(Main.TaskStatus.PENDING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        for (int i = 0; i < 5; i++) { // Try to complete task1 and start task2
            downloader.tick();
        }

        assertEquals(25, task1.getProgress());
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(0, task2.getProgress());
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());

        for (int i = 0; i < 4; i++) { // Progress to completion for task2
            downloader.tick();
            assertEquals(25 * (i + 1), task2.getProgress());
        }

        assertEquals(100, task2.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
    }

    @Test
    public void testUrlValidationRules() {
        // Test URL validation according to specified rules
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///"));
        assertFalse(Main.isValidUrl("https:"));
        assertFalse(Main.isValidUrl("http:/"));
        assertFalse(Main.isValidUrl("http://"));
    }
}