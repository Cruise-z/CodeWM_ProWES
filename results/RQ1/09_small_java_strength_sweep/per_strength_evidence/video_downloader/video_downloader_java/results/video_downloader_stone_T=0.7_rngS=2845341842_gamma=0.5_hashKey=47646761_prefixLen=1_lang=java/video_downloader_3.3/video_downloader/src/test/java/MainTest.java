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
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "Demo_File");
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "Demo_File");
        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        assertEquals("demo_file.mp4", task1.getOutputName(), "Output name should be normalized and safe");
        assertEquals("demo_file_1.mp4", task2.getOutputName(), "Output name should have a collision suffix");

        downloader.tick(); // Start the task
        assertEquals(0, task1.getProgress(), "Progress should be 0 after 1 tick");

        downloader.tick(); // Progress to 25%
        assertEquals(25, task1.getProgress(), "Progress should be 25 after 2 ticks");

        assertTrue(downloader.cancel(task1), "Canceling the task should return true");
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus(), "Task status should be CANCELED after cancel");
        assertEquals(25, task1.getProgress(), "Progress should be frozen at 25 after cancel");

        downloader.tick(); // This should start the next task
        assertEquals(0, task2.getProgress(), "Second task should start with progress 0 after 5 ticks");

        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }
        assertEquals(100, task2.getProgress(), "Second task should reach progress 100 after 5 ticks");
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus(), "Second task should be COMPLETED after 5 ticks");
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"), "Valid https URL with host should be valid");
        assertTrue(Main.isValidUrl("http://host"), "Valid http URL with host should be valid");
        assertFalse(Main.isValidUrl("ftp://example.com"), "Invalid URL with ftp scheme should be invalid");
        assertFalse(Main.isValidUrl("https:///"), "Invalid URL without host should be invalid");
        assertFalse(Main.isValidUrl(""), "Empty URL should be invalid");
        assertFalse(Main.isValidUrl(null), "Null URL should be invalid");
        assertFalse(Main.isValidUrl("http:///"), "Invalid http URL without host should be invalid");
        assertTrue(Main.isValidUrl("http://example.com/path/to/resource"), "Valid URL with path should be valid");
        assertTrue(Main.isValidUrl("https://example.com/path/to/resource?query=param"), "Valid URL with query string should be valid");
        assertTrue(Main.isValidUrl("http://example.com#fragment"), "Valid URL with fragment should be valid");
        assertFalse(Main.isValidUrl("http:/example.com"), "Invalid URL with malformed http scheme should be invalid");
        assertFalse(Main.isValidUrl("https:example.com"), "Invalid URL with malformed https scheme should be invalid");
        assertFalse(Main.isValidUrl("http//example.com"), "Invalid URL missing : after http://example.com should be invalid");
        assertFalse(Main.isValidUrl("http:/"), "Invalid URL missing host after http:/ should be invalid");
        assertFalse(Main.isValidUrl("//example.com"), "Invalid URL missing scheme should be invalid");
        assertFalse(Main.isValidUrl("/path/to/resource"), "Invalid relative path URL without host should be invalid");
        assertFalse(Main.isValidUrl("./local/file.txt"), "Invalid relative file URL without host should be invalid");
        assertFalse(Main.isValidUrl("../parent/directory"), "Invalid parent directory URL without host should be invalid");
        assertFalse(Main.isValidUrl("?query=param"), "Invalid query string URL without host should be invalid");
        assertFalse(Main.isValidUrl("#fragment"), "Invalid fragment URL without host should be invalid");
    }
}