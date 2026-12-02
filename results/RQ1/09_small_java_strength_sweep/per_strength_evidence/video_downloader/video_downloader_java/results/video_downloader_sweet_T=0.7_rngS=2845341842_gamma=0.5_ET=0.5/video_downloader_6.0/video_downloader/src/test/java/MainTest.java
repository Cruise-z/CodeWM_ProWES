import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This test ensures that Main.main() returns without throwing any exceptions or leaving persistent state.
        Main.main(new String[] {});
        // No assertions needed as long as the method execution completes successfully.
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        // This test checks the deterministic tick lifecycle of a task: FROM PENDING to RUNNING, then COMPLETED over several ticks.
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "video_output.mp4");
        Main.Task task = downloader.enqueue(request);

        assertEquals(Main.TaskStatus.PENDING, task.getStatus(), "Initial status should be PENDING");
        assertEquals(0, task.getProgress(), "Initial progress should be 0");

        // Advance the queue one tick to start the task (RUNNING at progress 0).
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus(), "After first tick, status should be RUNNING");
        assertEquals(0, task.getProgress(), "After first tick, progress should be 0");

        // Advance the queue four more ticks to complete the task (25, 50, 75, 100).
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus(), "After five total ticks, status should be COMPLETED");
        assertEquals(100, task.getProgress(), "After five total ticks, progress should be 100");
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        // This test checks that cancellation freezes progress and handles output name collisions correctly.
        Main.Downloader downloader = new Main.Downloader();

        // Enqueue the first task with the desired name and format.
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com/video1", Main.Format.WEBM, "demo_file.webm");
        Main.Task task1 = downloader.enqueue(request1);

        // Enqueue the second task with the same desired name and format, causing it to be renamed.
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com/video2", Main.Format.WEBM, "demo_file.webm");
        Main.Task task2 = downloader.enqueue(request2);

        assertEquals("demo_file.webm", task1.getOutputName(), "First task output name should be safe and properly normalized.");
        assertEquals("demo_file_1.webm", task2.getOutputName(), "Second task output name should be safe and properly normalized with collision suffix.");

        // Start the first task (one tick to RUNNING).
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus(), "First task status should be RUNNING after first tick");

        // Cancel the first task (freeze progress); subsequent ticks won't advance the canceled task.
        assertTrue(downloader.cancel(task1), "Cancellation should succeed for a RUNNING task.");
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus(), "Canceled task status should be CANCELED");

        // Progress of the canceled task should remain at the point of cancellation (25%).
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus(), "Canceled task status should remain CANCELED even after additional ticks.");
        assertEquals(25, task1.getProgress(), "Canceled task progress should remain at 25% even after additional ticks.");

        // Verify the second task's progression.
        assertEquals(Main.TaskStatus.PENDING, task2.getStatus(), "Second task should remain PENDING after first task's cancellation");
        for (int i = 0; i < 5; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus(), "Second task should be COMPLETED after total five ticks");
        assertEquals(100, task2.getProgress(), "Second task should have progressed to 100% after total five ticks");
    }

    @Test
    public void testUrlValidationRules() {
        // This test checks the URL validation functionality.
        assertTrue(Main.isValidUrl("https://example.com"), "Valid https URL without path should be accepted.");
        assertTrue(Main.isValidUrl("http://host"), "Valid http URL without path should be accepted.");
        assertFalse(Main.isValidUrl("ftp://example.com"), "Invalid URL scheme 'ftp' should be rejected.");
        assertFalse(Main.isValidUrl("https://"), "Invalid URL without host should be rejected.");
        assertTrue(Main.isValidUrl("http://example.com/path/to/resource"), "Valid URL with path should be accepted.");
        assertTrue(Main.isValidUrl("https://example.com/resource?query=abc"), "Valid URL with query param should be accepted.");
    }
}