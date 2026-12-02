
import org.junit.jupiter.api.Test;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This test checks that Main.main does not throw any exceptions and exits normally without side effects.
        Main.main(new String[]{});
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        // This test checks the proper progress lifecycle: a task transitions from PENDING to RUNNING with one tick,
        // then progress increases progressively and completes successfully with 5 ticks in total.
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "video_name");
        Main.Task task = downloader.enqueue(request);

        // After 1 tick: the task status should be RUNNING with progress 0.
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        // After 4 more ticks: the task status should be COMPLETED with progress 100.
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        // This test checks cancellation of a task (that progress does not increase after cancellation),
        // Also tests safe renaming in cases of conflicting desired name and format
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.Task task1 = downloader.enqueue(request1);

        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.Task task2 = downloader.enqueue(request2);

        // After 2 ticks: the first task status should be RUNNING with progress 25, so we cancel it at this state.
        downloader.tick();
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Cancelling the first task. This sets the state to CANCELED.
        assertFalse(downloader.cancel(task1));  // Trying to cancel a task twice should return false for subsequent attempts.
        assertTrue(downloader.cancel(task1));

        // Progress of the canceled task remains at 25, regardless of ticks
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Check the naming is proper with safe renaming collision resolution (second same name should have "_1" appended).
        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        // Check the state transition of the second task. Since task1 is canceled after first 4 ticks
        // task2 will start running on 5th tick according to lifecycle rules provided.

        // Check progress of the second task starting with one PENDING to RUNNING with one tick,
        // then progress increases progressively and completes successfully with 5 ticks in total since task2 is started on 5th tick.
        // After 4 ticks post-cancellation, progress of the running task2 is checked.
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }

        // task2 is expected to start running at this tick post-cancellation, hence progress = 0.
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        // After 4 more ticks post-tick5, progress of the running task2 is expected to complete. Total 9 ticks post-cancellation.
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());
    }

    @Test
    public void testUrlValidationRules() {
        // This test validates the functionality of the `isValidUrl` function according to defined rules.

        // Testing for http and https URLs which must return true.
        assertTrue(Main.isValidUrl("https://example.com"), "HTTPS URL without path should be valid.");
        assertTrue(Main.isValidUrl("http://host"), "HTTP URL without path should be valid.");

        // Testing for non-http non-https URL which must return false.
        assertFalse(Main.isValidUrl("ftp://example.com"), "FTP URL should be invalid because of unsupported scheme");
        assertFalse(Main.isValidUrl("http:example.com"), "Invalid URL without slashes should be marked as invalid because of unsupported scheme");
        assertFalse(Main.isValidUrl("http:example"), "Invalid URL without slashes should be marked as invalid because of unsupported scheme");

        // Testing for http and https URLs which must return false for nonempty schemes with empty hosts.
        assertFalse(Main.isValidUrl("https://"), "HTTPS URL without any domain should be marked as invalid because of nonempty scheme and empty host");
        assertFalse(Main.isValidUrl("http://"), "HTTP URL without any domain should be marked as invalid because of nonempty scheme and empty host");

        // Testing for http and https URLs which must return true.
        assertTrue(Main.isValidUrl("http://example.com/path/to/resource"), "Valid URLs with path should pass validation");
        assertTrue(Main.isValidUrl("https://example"), "HTTPS URL without path should pass validation");
        assertTrue(Main.isValidUrl("http://example"), "HTTP URL without path should pass validation");
        assertTrue(Main.isValidUrl("http://example/resource?param=true"), "Valid URLs with path and querystring should pass validation");
        assertTrue(Main.isValidUrl("http://example/resource?param=true#fragment"), "Valid URLs with path, querystring and fragment should pass validation");
        assertTrue(Main.isValidUrl("http://example/resource/?param=true#fragment"), "Valid URLs with path with trailing slash, querystring and fragment should pass validation");
    }
}