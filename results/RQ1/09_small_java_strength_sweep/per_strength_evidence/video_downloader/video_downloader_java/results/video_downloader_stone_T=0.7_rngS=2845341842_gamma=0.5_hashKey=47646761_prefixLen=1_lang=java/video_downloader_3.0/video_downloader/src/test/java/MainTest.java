import org.junit.jupiter.api.Test;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This test checks that Main.main does not throw any exceptions
        assertDoesNotThrow(() -> Main.main(new String[0]));
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "video");
        Main.Task task = downloader.enqueue(request);

        assertEquals(Main.TaskStatus.PENDING, task.getStatus(), "Task should be PENDING after enqueue");
        assertEquals(0, task.getProgress(), "Progress should be 0 after enqueue");

        downloader.tick(); // Start the task
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus(), "Task should be RUNNING after 1 tick");
        assertEquals(0, task.getProgress(), "Progress should be 0 after 1 tick");

        downloader.tick();
        assertEquals(25, task.getProgress(), "Progress should be 25 after 2 ticks");

        downloader.tick();
        assertEquals(50, task.getProgress(), "Progress should be 50 after 3 ticks");

        downloader.tick();
        assertEquals(75, task.getProgress(), "Progress should be 75 after 4 ticks");

        downloader.tick();
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus(), "Task should be COMPLETED after 5 ticks");
        assertEquals(100, task.getProgress(), "Progress should be 100 after 5 ticks");
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo file.mp4");
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo file.mp4");

        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        assertEquals("demo_file.mp4", task1.getOutputName(), "Output name should be normalized and safe");
        assertEquals("demo_file_1.mp4", task2.getOutputName(), "Second task should have a suffixed output name due to collision");

        downloader.tick(); // Start task1
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus(), "Task1 should be RUNNING after 1 tick");
        assertEquals(0, task1.getProgress(), "Progress should be 0 after 1 tick");

        downloader.tick();
        assertEquals(25, task1.getProgress(), "Progress should be 25 after 2 ticks");

        boolean canceled = downloader.cancel(task1);
        assertTrue(canceled, "Cancellation of task1 should be successful");

        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus(), "Task1 should be CANCELED after cancel");
        assertEquals(25, task1.getProgress(), "Progress should be frozen at 25 after cancellation");

        downloader.tick(); // Try to advance canceled task1
        assertEquals(25, task1.getProgress(), "Progress should still be 25 after another tick");

        downloader.tick(); // Start task2
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus(), "Task2 should be RUNNING after 3 ticks (1 for task1, 1 for task2)");

        downloader.tick();
        assertEquals(25, task2.getProgress(), "Progress should be 25 after 4 ticks");

        downloader.tick();
        assertEquals(50, task2.getProgress(), "Progress should be 50 after 5 ticks");

        downloader.tick();
        assertEquals(75, task2.getProgress(), "Progress should be 75 after 6 ticks");

        downloader.tick();
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus(), "Task2 should be COMPLETED after 9 ticks (1 for task1, 4 for task2)");
        assertEquals(100, task2.getProgress(), "Progress should be 100 after 9 ticks (1 for task1, 4 for task2)");
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"), "Valid https URL with host should be valid");
        assertTrue(Main.isValidUrl("http://host"), "Valid http URL with host should be valid");

        assertFalse(Main.isValidUrl("ftp://example.com"), "Invalid URL with ftp scheme should be invalid");
        assertFalse(Main.isValidUrl("https://"), "Invalid https URL without host should be invalid");
        assertFalse(Main.isValidUrl(""), "Empty URL should be invalid");
        assertFalse(Main.isValidUrl(null), "Null URL should be invalid");
    }
}