import org.junit.jupiter.api.Test;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This test checks that Main.main() returns without throwing any exceptions
        Main.main(new String[]{});
        // No exception is expected, so if we reach here, the test passes
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        // Create a downloader instance
        Main.Downloader downloader = new Main.Downloader();

        // Enqueue a valid download request
        Main.DownloadRequest request = new Main.DownloadRequest(
            "https://example.com/video",
            Main.Format.MP4,
            "demo_file.mp4"
        );
        Main.Task task = downloader.enqueue(request);

        // First tick should start the task
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        // Subsequent ticks should increase progress
        downloader.tick();
        assertEquals(25, task.getProgress());

        downloader.tick();
        assertEquals(50, task.getProgress());

        downloader.tick();
        assertEquals(75, task.getProgress());

        // Final tick should complete the task
        downloader.tick();
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        // Create a downloader instance
        Main.Downloader downloader = new Main.Downloader();

        // Enqueue two download requests with the same desired name
        Main.DownloadRequest request1 = new Main.DownloadRequest(
            "https://example.com/video1",
            Main.Format.MP4,
            "demo_file.mp4"
        );
        Main.Task task1 = downloader.enqueue(request1);

        Main.DownloadRequest request2 = new Main.DownloadRequest(
            "https://example.com/video2",
            Main.Format.MP4,
            "demo_file.mp4"
        );
        Main.Task task2 = downloader.enqueue(request2);

        // Check the output names are correctly normalized and differentiated
        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        // Start the first task
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());

        // Tick once more to reach 25% progress
        downloader.tick();
        assertEquals(25, task1.getProgress());

        // Cancel the first task
        assertTrue(downloader.cancel(task1));

        // Further ticks should not change the progress of the canceled task
        downloader.tick();
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // The second task should start after the first one is canceled
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        // Complete the second task
        downloader.tick();
        assertEquals(25, task2.getProgress());

        downloader.tick();
        assertEquals(50, task2.getProgress());

        downloader.tick();
        assertEquals(75, task2.getProgress());

        downloader.tick();
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());
    }

    @Test
    public void testUrlValidationRules() {
        // Test valid URLs
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));

        // Test invalid URLs
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///"));
        assertFalse(Main.isValidUrl("http://"));
        assertFalse(Main.isValidUrl("http:/"));
        assertFalse(Main.isValidUrl("http:"));
        assertFalse(Main.isValidUrl("https:"));
        assertFalse(Main.isValidUrl("http:// "));
        assertFalse(Main.isValidUrl(" https://example.com"));
        assertFalse(Main.isValidUrl("https://example.com "));
    }
}