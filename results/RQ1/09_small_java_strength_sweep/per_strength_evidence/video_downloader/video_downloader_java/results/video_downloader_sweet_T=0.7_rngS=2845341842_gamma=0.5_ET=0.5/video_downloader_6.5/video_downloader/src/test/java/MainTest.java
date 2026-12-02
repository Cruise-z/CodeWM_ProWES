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

        // Advance the queue one tick to start the running task:
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus(), "After first tick, status should be RUNNING");
        assertEquals(0, task.getProgress(), "After first tick, progress should be 0");

        // Advance the queue four more ticks to complete the task:
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus(), "After five total ticks, status should be COMPLETED");
        assertEquals(100, task.getProgress(), "After five total ticks, progress should be 100");
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        // This test checks that cancellation freezes a task's progress and safe handling of output naming collisions.
        Main.Downloader downloader = new Main.Downloader();

        // Enqueue first task:
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com/video1", Main.Format.MP4, "demo_file.mp4");
        Main.Task task1 = downloader.enqueue(request1);

        // Enqueue second task with the same desired name and format:
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com/video2", Main.Format.MP4, "demo_file.mp4");
        Main.Task task2 = downloader.enqueue(request2);

        assertEquals("demo_file.mp4", task1.getOutputName(), "First task should have output name 'demo_file.mp4'");
        assertEquals("demo_file_1.mp4", task2.getOutputName(), "Second task should have output name 'demo_file_1.mp4' due to collision handling");

        // Start first task with one tick:
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus(), "After first tick, first task should be RUNNING");
        assertEquals(0, task1.getProgress(), "After first tick, first task's progress should be 0");

        // Cancel first task:
        assertTrue(downloader.cancel(task1), "Cancellation of first task should succeed");
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus(), "First task should be CANCELED after successful cancellation");
        assertEquals(0, task1.getProgress(), "Canceled task should have its progress frozen at the point of cancellation");

        // Progress further should not affect first task:
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus(), "Canceled task's status should remain CANCELED despite additional ticks");
        assertEquals(0, task1.getProgress(), "Canceled task's progress should remain at 0 despite additional ticks");

        // Verify the second task's lifecycle unaffected by the cancellation of the first task:
        assertEquals(Main.TaskStatus.PENDING, task2.getStatus(), "Second task should remain PENDING after first task's cancellation");

        // Start second task with one tick:
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus(), "After first tick for second task, status should be RUNNING");
        assertEquals(0, task2.getProgress(), "After first tick for second task, progress should be 0");

        // Complete the second task with four more ticks:
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus(), "After five total ticks for second task, status should be COMPLETED");
        assertEquals(100, task2.getProgress(), "After five total ticks for second task, progress should be 100");
    }

    @Test
    public void testUrlValidationRules() {
        // This test validates the URL scheme and host checking mechanism defined in Main.isValidUrl().
        assertTrue(Main.isValidUrl("https://example.com"), "Valid https URL without path should be accepted");
        assertTrue(Main.isValidUrl("http://host"), "Valid http URL without path should be accepted");
        assertFalse(Main.isValidUrl("ftp://example.com"), "Invalid URL scheme other than http/https should be rejected");
        assertFalse(Main.isValidUrl("https://"), "Invalid URL without host should be rejected");
        assertTrue(Main.isValidUrl("http://example.com/path/to/resource"), "Valid https URL with path should be accepted");
        assertTrue(Main.isValidUrl("https://another-host/path/to/resource?query=true#fragment"), "Valid https URL with path, query, and fragment should be accepted");
        assertFalse(Main.isValidUrl("http:/host"), "Invalid URL scheme separator should be rejected");
    }
}