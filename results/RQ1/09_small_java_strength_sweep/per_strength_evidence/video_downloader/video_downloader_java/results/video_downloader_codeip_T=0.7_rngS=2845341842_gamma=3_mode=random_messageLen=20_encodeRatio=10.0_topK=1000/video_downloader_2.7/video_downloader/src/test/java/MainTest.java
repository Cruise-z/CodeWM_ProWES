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

        assertEquals("demo_file.mp4", task1.getOutputName(), "First output name should be 'demo_file.mp4'");
        assertEquals("demo_file_1.mp4", task2.getOutputName(), "Second output name should be 'demo_file_1.mp4'");

        downloader.tick(); // Start the first task
        downloader.tick(); // Progress 25 for the first task

        assertTrue(downloader.cancel(task1), "Cancelling the task should return true");

        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus(), "Task1 should be CANCELED after cancel()");
        assertEquals(25, task1.getProgress(), "Task1 progress should remain 25 after cancel()");

        downloader.tick(); // This should start the second task
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus(), "Task2 should start RUNNING after the first task is canceled");
        assertEquals(0, task2.getProgress(), "Task2 progress should start at 0");

        downloader.tick(); // Progress 25 for the second task
        assertEquals(25, task2.getProgress(), "Task2 progress should be 25 after one tick");

        downloader.tick(); // Progress 50 for the second task
        assertEquals(50, task2.getProgress(), "Task2 progress should be 50 after two ticks");

        downloader.tick(); // Progress 75 for the second task
        assertEquals(75, task2.getProgress(), "Task2 progress should be 75 after three ticks");

        downloader.tick(); // Progress 100 for the second task, status COMPLETED
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus(), "Task2 should transition to COMPLETED after five ticks");
        assertEquals(100, task2.getProgress(), "Task2 progress should be 100 after five ticks");
    }

    @Test
    void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"), "Valid URL https://example.com should return true");
        assertTrue(Main.isValidUrl("http://host"), "Valid URL http://host should return true");
        assertFalse(Main.isValidUrl("ftp://example.com"), "Invalid URL ftp://example.com should return false");
        assertFalse(Main.isValidUrl("https://"), "Invalid URL https:// should return false");
    }
}