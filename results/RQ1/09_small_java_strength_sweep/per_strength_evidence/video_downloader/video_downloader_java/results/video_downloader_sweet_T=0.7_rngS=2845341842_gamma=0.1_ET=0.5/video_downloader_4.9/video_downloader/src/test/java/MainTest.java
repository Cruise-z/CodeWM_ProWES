
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.Downloader downloader;
    private Main.Task task1;
    private Main.Task task2;

    @BeforeEach
    public void setUp() {
        downloader = new Main.Downloader();
        task1 = downloader.enqueue(new Main.DownloadRequest("http://example.com/video1", Main.Format.MP4, "demo_file.mp4"));
        task2 = downloader.enqueue(new Main.DownloadRequest("http://example.com/video2", Main.Format.MP4, "demo_file.mp4"));
    }

    @Test
    public void testMainEntryPoint_noCrash() {
        Main.main(new String[]{});
        // Ensures that Main.main does not throw any exceptions and exits normally.
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        assertNotNull(task1, "Task should not be null");

        downloader.tick(); // task1 becomes RUNNING with progress 0
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus(), "Task should be RUNNING after first tick");
        assertEquals(0, task1.getProgress(), "Progress should be 0 after first tick");

        downloader.tick(); // task1 becomes 25% complete
        assertEquals(25, task1.getProgress(), "Progress should be 25 after second tick");

        downloader.tick(); // task1 becomes 50% complete
        assertEquals(50, task1.getProgress(), "Progress should be 50 after third tick");

        downloader.tick(); // task1 becomes 75% complete
        assertEquals(75, task1.getProgress(), "Progress should be 75 after fourth tick");

        downloader.tick(); // task1 becomes 100% complete and COMPLETED
        assertEquals(Main.TaskStatus.COMPLETED, task1.getStatus(), "Task should be COMPLETED after fifth tick");
        assertEquals(100, task1.getProgress(), "Progress should be 100 after fifth tick");
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        assertNotNull(task1, "Task1 should not be null");
        assertNotNull(task2, "Task2 should not be null");

        downloader.tick(); // task1 becomes RUNNING with progress 0
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus(), "Task1 should be RUNNING after first tick");
        assertEquals(0, task1.getProgress(), "Progress should be 0 after first tick");

        downloader.tick(); // task1 becomes 25% complete
        assertEquals(25, task1.getProgress(), "Progress should be 25 after second tick");

        assertTrue(downloader.cancel(task1), "Cancellation should be successful");
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus(), "Task1 should be CANCELED after cancellation");
        assertEquals(25, task1.getProgress(), "Progress should remain 25 after cancellation");

        downloader.tick(); // task2 remains PENDING as task1 is CANCELED
        assertEquals(Main.TaskStatus.PENDING, task2.getStatus(), "Task2 should remain PENDING");
        assertEquals(0, task2.getProgress(), "Progress should remain 0");

        downloader.tick(); // task2 becomes RUNNING with progress 0
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus(), "Task2 should be RUNNING after first tick");
        assertEquals(0, task2.getProgress(), "Progress should be 0 after first tick");

        downloader.tick(); // task2 becomes 25% complete
        assertEquals(25, task2.getProgress(), "Progress should be 25 after second tick");

        downloader.tick(); // task2 becomes 50% complete
        assertEquals(50, task2.getProgress(), "Progress should be 50 after third tick");

        downloader.tick(); // task2 becomes 75% complete
        assertEquals(75, task2.getProgress(), "Progress should be 75 after fourth tick");

        downloader.tick(); // task2 becomes 100% complete and COMPLETED
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus(), "Task2 should be COMPLETED after fifth tick");
        assertEquals(100, task2.getProgress(), "Progress should be 100 after fifth tick");

        // Verify safe naming
        assertEquals("demo_file.mp4", task1.getOutputName(), "First task output name should be 'demo_file.mp4'");
        assertEquals("demo_file_1.mp4", task2.getOutputName(), "Second task output name should be 'demo_file_1.mp4'");
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"), "HTTPS URL with host should be valid");
        assertTrue(Main.isValidUrl("http://host"), "HTTP URL with host should be valid");
        assertFalse(Main.isValidUrl("ftp://example.com"), "FTP URL should be invalid");
        assertFalse(Main.isValidUrl("https://"), "HTTPS URL without host should be invalid");
        assertFalse(Main.isValidUrl("http://"), "HTTP URL without host should be invalid");
        assertFalse(Main.isValidUrl("http:///path"), "HTTP URL without host but with path should be invalid");
        assertFalse(Main.isValidUrl(""), "Empty URL should be invalid");
        assertFalse(Main.isValidUrl(null), "Null URL should be invalid");
    }
}