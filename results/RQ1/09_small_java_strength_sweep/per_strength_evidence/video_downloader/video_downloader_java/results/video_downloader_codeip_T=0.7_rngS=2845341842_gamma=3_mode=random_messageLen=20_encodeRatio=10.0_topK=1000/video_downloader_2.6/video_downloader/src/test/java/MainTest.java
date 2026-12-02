import org.junit.jupiter.api.Test;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testMainEntryPoint_noCrash() {
        Main.main(new String[]{});
        // Since the main method is expected to return normally without IO, we simply call it and expect no exceptions.
    }

    @Test
    void testProgressLifecycleToCompleted() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "test_video");
        Main.Task task = downloader.enqueue(request);

        assertEquals(Main.TaskStatus.PENDING, task.getStatus(), "Task should start as PENDING");

        downloader.tick(); // First tick, transition to RUNNING
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus(), "Task should transition to RUNNING after one tick");
        assertEquals(0, task.getProgress(), "Task progress should be 0 after one tick");

        downloader.tick(); // Progress 25
        assertEquals(25, task.getProgress(), "Task progress should be 25 after two ticks");

        downloader.tick(); // Progress 50
        assertEquals(50, task.getProgress(), "Task progress should be 50 after three ticks");

        downloader.tick(); // Progress 75
        assertEquals(75, task.getProgress(), "Task progress should be 75 after four ticks");

        downloader.tick(); // Progress 100, status COMPLETED
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus(), "Task should transition to COMPLETED after five ticks");
        assertEquals(100, task.getProgress(), "Task progress should be 100 after five ticks");
    }

    @Test
    void testCancellationFreezesProgressAndSafeNames() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo file");
        Main.Task task1 = downloader.enqueue(request1);

        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo file");
        Main.Task task2 = downloader.enqueue(request2);

        assertEquals("demo_file.mp4", task1.getOutputName(), "First task should have name demo_file.mp4");
        assertEquals("demo_file_1.mp4", task2.getOutputName(), "Second task should have name demo_file_1.mp4");

        downloader.tick(); // Task1 becomes RUNNING at progress 0
        downloader.tick(); // Task1 progress 25
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus(), "Task1 should be RUNNING");
        assertEquals(25, task1.getProgress(), "Task1 progress should be 25");

        assertTrue(downloader.cancel(task1), "Cancellation should succeed");
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus(), "Task1 should be CANCELED after cancel");
        assertEquals(25, task1.getProgress(), "Task1 progress should remain 25 after cancel");

        downloader.tick(); // Task2 becomes RUNNING at progress 0
        downloader.tick(); // Task2 progress 25
        downloader.tick(); // Task2 progress 50
        downloader.tick(); // Task2 progress 75
        downloader.tick(); // Task2 progress 100, status COMPLETED
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus(), "Task2 should transition to COMPLETED after five ticks");
        assertEquals(100, task2.getProgress(), "Task2 progress should be 100 after five ticks");
    }

    @Test
    void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"), "URL with https scheme should be valid");
        assertTrue(Main.isValidUrl("http://host"), "URL with http scheme should be valid");
        assertFalse(Main.isValidUrl("ftp://example.com"), "URL with ftp scheme should be invalid");
        assertFalse(Main.isValidUrl("https://"), "URL with missing host should be invalid");
    }
}