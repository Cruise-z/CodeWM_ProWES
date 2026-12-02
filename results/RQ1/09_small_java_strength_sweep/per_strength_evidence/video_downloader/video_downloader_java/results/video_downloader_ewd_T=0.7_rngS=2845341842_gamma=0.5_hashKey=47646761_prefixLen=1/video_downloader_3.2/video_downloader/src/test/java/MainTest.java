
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
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "video");
        Main.Task task = downloader.enqueue(request);

        assertEquals(Main.TaskStatus.PENDING, task.getStatus(), "Task should start in PENDING state");

        downloader.tick();  // Start task
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus(), "Task should be RUNNING after first tick");
        assertEquals(0, task.getProgress(), "Progress should be 0 after first tick");

        downloader.tick();  // First progress step
        assertEquals(25, task.getProgress(), "Progress should be 25 after second tick");

        downloader.tick();  // Second progress step
        assertEquals(50, task.getProgress(), "Progress should be 50 after third tick");

        downloader.tick();  // Third progress step
        assertEquals(75, task.getProgress(), "Progress should be 75 after fourth tick");

        downloader.tick();  // Fourth progress step
        assertEquals(100, task.getProgress(), "Progress should be 100 after fifth tick");
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus(), "Task should be COMPLETED after fifth tick");
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        // Test cancellation freezes progress and safe output names handling collisions
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "Demo_File");
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "Demo_File");
        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        assertEquals("demo_file.mp4", task1.getOutputName(), "Output name should be normalized and safe with collision handling");
        assertEquals("demo_file_1.mp4", task2.getOutputName(), "Second identical output name should have a suffix");

        downloader.tick();  // Start task1
        assertEquals(0, task1.getProgress(), "Progress should be 0 after first tick");

        downloader.tick();  // First progress step for task1
        assertEquals(25, task1.getProgress(), "Progress should be 25 after second tick");

        boolean canceled = downloader.cancel(task1);
        assertTrue(canceled, "Cancel operation should be successful");

        assertEquals(25, task1.getProgress(), "Progress should be frozen at 25 after cancellation");
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus(), "Task1 should be CANCELED after cancellation");

        downloader.tick();  // Start task2
        assertEquals(0, task2.getProgress(), "Progress should be 0 for task2 after starting");

        downloader.tick();  // First progress step for task2
        assertEquals(25, task2.getProgress(), "Progress should be 25 for task2 after first tick");

        downloader.tick();  // Second progress step for task2
        assertEquals(50, task2.getProgress(), "Progress should be 50 for task2 after second tick");

        downloader.tick();  // Third progress step for task2
        assertEquals(75, task2.getProgress(), "Progress should be 75 for task2 after third tick");

        downloader.tick();  // Fourth progress step for task2
        assertEquals(100, task2.getProgress(), "Progress should be 100 for task2 after fourth tick");
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus(), "Task2 should be COMPLETED after fourth tick");
    }

    @Test
    public void testUrlValidationRules() {
        // Test URL validation rules
        assertTrue(Main.isValidUrl("https://example.com"), "Valid https URL with host should be accepted");
        assertTrue(Main.isValidUrl("http://host"), "Valid http URL with host should be accepted");
        assertFalse(Main.isValidUrl("ftp://example.com"), "Invalid URL with ftp scheme should be rejected");
        assertFalse(Main.isValidUrl("https://"), "Invalid https URL without host should be rejected");
        assertFalse(Main.isValidUrl(""), "Empty URL should be rejected");
        assertFalse(Main.isValidUrl(null), "Null URL should be rejected");
        assertTrue(Main.isValidUrl("https://example.com/path/to/resource"), "Valid https URL with host and path should be accepted");
        assertTrue(Main.isValidUrl("http://localhost:8080"), "Valid http URL with localhost and port should be accepted");
        assertFalse(Main.isValidUrl("http:///no_host_or_path"), "Invalid http URL without host or path should be rejected");
    }
}