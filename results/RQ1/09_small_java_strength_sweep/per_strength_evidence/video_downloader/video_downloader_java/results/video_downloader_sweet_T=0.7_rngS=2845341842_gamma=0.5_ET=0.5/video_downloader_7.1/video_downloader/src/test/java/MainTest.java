
import org.junit.jupiter.api.Test;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This test checks that Main.main() returns without throwing any exceptions or leaving persistent state.
        Main.main(new String[]{}); // No IO or external services should be involved.
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        // This test checks the deterministic tick lifecycle of a task: FROM PENDING to RUNNING(0) after 1 tick and to COMPLETED(100) after 5 total ticks.
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com/video", Main.Format.MP4, "video_output.mp4");
        Main.Task task = downloader.enqueue(request);

        assertEquals(Main.TaskStatus.PENDING, task.getStatus(), "Initial status should be PENDING");
        assertEquals(0, task.getProgress(), "Initial progress should be 0");

        downloader.tick(); // Start the single task: Running at progress 0.
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus(), "Status after first tick should be RUNNING");
        assertEquals(0, task.getProgress(), "Progress after first tick should be 0");

        for (int i = 0; i < 4; i++) { // Increase progress from 0 to 100 in four ticks.
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus(), "Status after fifth tick should be COMPLETED");
        assertEquals(100, task.getProgress(), "Progress after fifth tick should be 100");
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        // This test checks that cancellation freezes progress and safe handling of naming collisions.
        Main.Downloader downloader = new Main.Downloader();

        // Enqueue first task with desired name and format.
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com/video1", Main.Format.MP4, "demo_file.mp4");
        Main.Task task1 = downloader.enqueue(request1);

        // Enqueue second task with the same desired name and format, expecting safe renaming with collision handling.
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com/video2", Main.Format.MP4, "demo_file.mp4");
        Main.Task task2 = downloader.enqueue(request2);

        assertEquals("demo_file.mp4", task1.getOutputName(), "First task's output name should be safe and collision-free.");
        assertEquals("demo_file_1.mp4", task2.getOutputName(), "Second task's output name should be safe and handle collision.");

        // Start first task: Running at progress 0.
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus(), "First task's status after first tick should be RUNNING");
        assertEquals(0, task1.getProgress(), "First task's progress after first tick should be 0");

        // Advance task 1 to progress 25, then cancel it.
        downloader.tick();
        assertTrue(downloader.cancel(task1), "Cancellation of first task should succeed");

        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus(), "First task's status after cancellation should be CANCELED");
        assertEquals(25, task1.getProgress(), "First task's progress after cancellation should be frozen at 25");

        // Start second task: Running at progress 0.
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus(), "Second task's status after first tick should be RUNNING");
        assertEquals(0, task2.getProgress(), "Second task's progress after first tick should be 0");

        // Advance second task until completion after total five ticks for its lifecycle.
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus(), "Second task's status after fifth tick should be COMPLETED");
        assertEquals(100, task2.getProgress(), "Second task's progress after fifth tick should be 100");
    }

    @Test
    public void testUrlValidationRules() {
        // This test checks the URL validation rules.
        assertTrue(Main.isValidUrl("https://example.com"), "Valid https URL with host only should be accepted");
        assertTrue(Main.isValidUrl("http://host"), "Valid http URL with host only should be accepted");
        assertFalse(Main.isValidUrl("ftp://example.com"), "Invalid URL with ftp scheme should be rejected");
        assertFalse(Main.isValidUrl("https://"), "Invalid URL without host should be rejected");
        assertFalse(Main.isValidUrl("http:/"), "Invalid URL without host or double slashes should be rejected");
        assertTrue(Main.isValidUrl("http://example.com/path/to/resource"), "Valid https URL with host and path should be accepted");
        assertTrue(Main.isValidUrl("https://example.com/resource"), "Valid https URL with host and minimal path should be accepted");
    }
}