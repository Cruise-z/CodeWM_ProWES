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
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo file");
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo file");

        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        assertEquals("demo_file.mp4", task1.getOutputName(), "First task should have safe output name 'demo_file.mp4'");
        assertEquals("demo_file_1.mp4", task2.getOutputName(), "Second task should have safe output name 'demo_file_1.mp4'");

        downloader.tick(); // Start the task
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus(), "Task1 should be RUNNING after 1 tick");
        assertEquals(0, task1.getProgress(), "Progress should be 0 after 1 tick");

        downloader.tick();
        assertEquals(25, task1.getProgress(), "Progress should be 25 after 2 ticks");

        assertTrue(downloader.cancel(task1), "Cancellation of task1 should be successful");

        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus(), "Task1 should be CANCELED after cancellation");
        assertEquals(25, task1.getProgress(), "Progress should be frozen at 25 after cancellation");

        downloader.tick(); // Task1 does not progress
        assertEquals(25, task1.getProgress(), "Progress should remain at 25 after cancellation");

        downloader.tick(); // Start the next task (task2)
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus(), "Task2 should be RUNNING after 3rd tick");
        assertEquals(0, task2.getProgress(), "Progress should be 0 for task2");

        for (int i = 0; i < 4; i++) {
            downloader.tick(); // Advance progress for task2
        }

        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus(), "Task2 should be COMPLETED after 5 ticks");
        assertEquals(100, task2.getProgress(), "Progress should be 100 for task2");
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"), "Valid URL https://example.com should return true");
        assertTrue(Main.isValidUrl("http://host"), "Valid URL http://host should return true");
        assertFalse(Main.isValidUrl("ftp://example.com"), "Invalid URL ftp://example.com should return false");
        assertFalse(Main.isValidUrl("https:///"), "Invalid URL https:/// should return false");
        assertFalse(Main.isValidUrl(""), "Invalid empty URL should return false");
        assertFalse(Main.isValidUrl("http:/"), "Invalid URL http:/ should return false");
        assertFalse(Main.isValidUrl("https:"), "Invalid URL https: should return false");
        assertFalse(Main.isValidUrl("http://"), "Invalid URL http:// should return false");
        assertFalse(Main.isValidUrl("https://.com"), "Invalid URL https://.com should return false");
        assertFalse(Main.isValidUrl("https:///path"), "Invalid URL https:///path should return false");
        assertTrue(Main.isValidUrl("http://localhost/path/to/resource"), "Valid URL http://localhost/path/to/resource should return true");
        assertTrue(Main.isValidUrl("https://example.com/path/to/resource?query=param#fragment"), "Valid URL https://example.com/path/to/resource?query=param#fragment should return true");
    }
}