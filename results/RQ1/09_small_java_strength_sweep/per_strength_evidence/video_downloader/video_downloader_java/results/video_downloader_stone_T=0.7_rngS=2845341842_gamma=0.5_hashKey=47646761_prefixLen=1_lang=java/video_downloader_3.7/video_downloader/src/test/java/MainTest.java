import org.junit.jupiter.api.Test;
import java.util.ArrayList;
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
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "Demo_File");
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "Demo_File");
        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        assertEquals("demo_file.mp4", task1.getOutputName(), "Output name should be normalized and safe");
        assertEquals("demo_file_1.mp4", task2.getOutputName(), "Output name should have a suffix for collision");

        downloader.tick(); // Start the task
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus(), "Task1 should be RUNNING after 1 tick");
        assertEquals(0, task1.getProgress(), "Progress should be 0 after 1 tick");

        downloader.tick();
        assertEquals(25, task1.getProgress(), "Progress should be 25 after 2 ticks");

        boolean canceled = downloader.cancel(task1);
        assertTrue(canceled, "Cancel operation should be successful");

        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus(), "Task1 should be CANCELED after cancel");
        assertEquals(25, task1.getProgress(), "Progress should be frozen at 25 after cancel");

        downloader.tick(); // This should start task2
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus(), "Task2 should be RUNNING after 1 tick of task1 cancellation");
        assertEquals(0, task2.getProgress(), "Progress should be 0 after 1 tick of task1 cancellation");

        for (int i = 0; i < 4; i++) {
            downloader.tick(); // Advance task2 to completion
        }
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus(), "Task2 should be COMPLETED after 5 ticks (1 start + 4 progress)");
        assertEquals(100, task2.getProgress(), "Progress should be 100 after 5 ticks (1 start + 4 progress)");
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"), "Valid https URL should return true");
        assertTrue(Main.isValidUrl("http://host"), "Valid http URL without path should return true");
        assertFalse(Main.isValidUrl("ftp://example.com"), "Invalid ftp URL should return false");
        assertFalse(Main.isValidUrl("https://"), "Invalid https URL without host should return false");
        assertFalse(Main.isValidUrl(""), "Empty URL should return false");
        assertFalse(Main.isValidUrl(null), "Null URL should return false");
        assertTrue(Main.isValidUrl("http://example.com/path/to/resource"), "Valid http URL with path should return true");
        assertTrue(Main.isValidUrl("https://example.com/path/to/resource?query=param#fragment"), "Valid https URL with path, query, and fragment should return true");
    }
}