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

        // Enqueue two download requests with the same desired name and format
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

        // First tick should start the first task
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());

        // Second tick should progress the first task
        downloader.tick();
        assertEquals(25, task1.getProgress());

        // Cancel the first task
        assertTrue(downloader.cancel(task1));
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress()); // Progress should be frozen

        // Third tick should start the second task
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        // Fourth tick should progress the second task
        downloader.tick();
        assertEquals(25, task2.getProgress());

        // Fifth tick should progress the second task
        downloader.tick();
        assertEquals(50, task2.getProgress());

        // Sixth tick should progress the second task
        downloader.tick();
        assertEquals(75, task2.getProgress());

        // Seventh tick should complete the second task
        downloader.tick();
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());

        // Verify safe output names
        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());
    }

    @Test
    public void testUrlValidationRules() {
        // Valid URLs
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));

        // Invalid URLs
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https://"));
    }
}