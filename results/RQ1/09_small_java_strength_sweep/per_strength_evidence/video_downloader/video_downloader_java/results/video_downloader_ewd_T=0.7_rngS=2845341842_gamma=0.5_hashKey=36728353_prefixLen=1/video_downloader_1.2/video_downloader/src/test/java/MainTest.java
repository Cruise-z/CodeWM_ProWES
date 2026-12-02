import org.junit.jupiter.api.Test;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This test checks that Main.main() returns without throwing any exceptions.
        Main.main(new String[]{});
        // No exception is expected, so if we reach here, the test passes.
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        // This test verifies the lifecycle of a task from PENDING to COMPLETED.
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "test.mp4");
        Main.Task task = downloader.enqueue(request);

        downloader.tick(); // Move to RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // Progress to 25
        assertEquals(25, task.getProgress());

        downloader.tick(); // Progress to 50
        assertEquals(50, task.getProgress());

        downloader.tick(); // Progress to 75
        assertEquals(75, task.getProgress());

        downloader.tick(); // Progress to 100 and COMPLETED
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        // This test checks that cancellation freezes progress and handles safe naming collisions.
        Main.Downloader downloader = new Main.Downloader();

        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.Task task1 = downloader.enqueue(request1);

        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.Task task2 = downloader.enqueue(request2);

        // First task is enqueued as demo_file.mp4
        assertEquals("demo_file.mp4", task1.getOutputName());

        // Second task is enqueued as demo_file_1.mp4 due to collision
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        downloader.tick(); // Move first task to RUNNING at progress 0
        downloader.tick(); // Progress to 25
        assertEquals(25, task1.getProgress());

        downloader.cancel(task1); // Cancel the first task
        assertTrue(task1.getStatus() == Main.TaskStatus.CANCELED);

        // Progress of canceled task remains frozen at 25
        downloader.tick(); // No change for task1
        assertEquals(25, task1.getProgress());

        // Second task should start running after the first one is canceled
        downloader.tick(); // Move to RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        downloader.tick(); // Progress to 25
        downloader.tick(); // Progress to 50
        downloader.tick(); // Progress to 75
        downloader.tick(); // Progress to 100 and COMPLETED
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());
    }

    @Test
    public void testUrlValidationRules() {
        // This test verifies the URL validation rules.
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///"));
        assertFalse(Main.isValidUrl("http://")); // Empty host
    }
}