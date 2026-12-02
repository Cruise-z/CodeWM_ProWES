import org.junit.jupiter.api.Test;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        Main.main(new String[]{});
        // Main.main returns without throwing; process exits normally with no persistent global state.
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com/video", Main.Format.MP4, "video_output.mp4");
        Main.Task task = downloader.enqueue(request);

        assertEquals(Main.TaskStatus.PENDING, task.getStatus(), "Initial status should be PENDING");
        assertEquals(0, task.getProgress(), "Initial progress should be 0");

        downloader.tick(); // Move from PENDING to RUNNING
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus(), "After first tick, status should be RUNNING");
        assertEquals(0, task.getProgress(), "After first tick, progress should be 0");

        downloader.tick(); // Progress to 25
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus(), "After second tick, status should be RUNNING");
        assertEquals(25, task.getProgress(), "After second tick, progress should be 25");

        downloader.tick(); // Progress to 50
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus(), "After third tick, status should be RUNNING");
        assertEquals(50, task.getProgress(), "After third tick, progress should be 50");

        downloader.tick(); // Progress to 75
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus(), "After fourth tick, status should be RUNNING");
        assertEquals(75, task.getProgress(), "After fourth tick, progress should be 75");

        downloader.tick(); // Complete to 100
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus(), "After fifth tick, status should be COMPLETED");
        assertEquals(100, task.getProgress(), "After fifth tick, progress should be 100");
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.Downloader downloader = new Main.Downloader();

        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com/video1", Main.Format.MP4, "demo_file.mp4");
        Main.Task task1 = downloader.enqueue(request1);

        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com/video2", Main.Format.MP4, "demo_file.mp4");
        Main.Task task2 = downloader.enqueue(request2);

        assertEquals("demo_file.mp4", task1.getOutputName(), "First task output name should be 'demo_file.mp4'");
        assertEquals("demo_file_1.mp4", task2.getOutputName(), "Second task output name should be 'demo_file_1.mp4'");

        downloader.tick(); // Move task1 from PENDING to RUNNING
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus(), "After first tick, task1 status should be RUNNING");
        assertEquals(0, task1.getProgress(), "After first tick, task1 progress should be 0");

        downloader.tick(); // Progress task1 to 25
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus(), "After second tick, task1 status should be RUNNING");
        assertEquals(25, task1.getProgress(), "After second tick, task1 progress should be 25");

        assertTrue(downloader.cancel(task1), "Cancellation of task1 should be successful");
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus(), "After cancellation, task1 status should be CANCELED");
        assertEquals(25, task1.getProgress(), "After cancellation, task1 progress should remain at 25");

        downloader.tick(); // No effect on cancelled task1, next PENDING task2 should start
        assertEquals(Main.TaskStatus.PENDING, task2.getStatus(), "Before third tick, task2 status should be PENDING");
        assertEquals(0, task2.getProgress(), "Before third tick, task2 progress should be 0");

        downloader.tick(); // Move task2 from PENDING to RUNNING
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus(), "After third tick, task2 status should be RUNNING");
        assertEquals(0, task2.getProgress(), "After third tick, task2 progress should be 0");

        downloader.tick(); // Progress task2 to 25
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus(), "After fourth tick, task2 status should be RUNNING");
        assertEquals(25, task2.getProgress(), "After fourth tick, task2 progress should be 25");

        downloader.tick(); // Progress task2 to 50
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus(), "After fifth tick, task2 status should be RUNNING");
        assertEquals(50, task2.getProgress(), "After fifth tick, task2 progress should be 50");

        downloader.tick(); // Progress task2 to 75
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus(), "After sixth tick, task2 status should be RUNNING");
        assertEquals(75, task2.getProgress(), "After sixth tick, task2 progress should be 75");

        downloader.tick(); // Complete task2 to 100
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus(), "After seventh tick, task2 status should be COMPLETED");
        assertEquals(100, task2.getProgress(), "After seventh tick, task2 progress should be 100");
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"), "Valid https URL should be accepted");
        assertTrue(Main.isValidUrl("http://host"), "Valid http URL without path should be accepted");
        assertFalse(Main.isValidUrl("ftp://example.com"), "Invalid URL scheme should be rejected");
        assertFalse(Main.isValidUrl("https://"), "Invalid URL without host should be rejected");
        assertFalse(Main.isValidUrl(""), "Empty URL should be rejected");
        assertFalse(Main.isValidUrl(null), "Null URL should be rejected");
    }
}