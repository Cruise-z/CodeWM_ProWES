import org.junit.jupiter.api.Test;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This test checks that Main.main() returns without throwing.
        Main.main(new String[]{});
        // No assertion needed as the absence of an exception proves success.
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest(
                "https://example.com/video", Main.Format.MP4, "demo_file");
        Main.Task task = downloader.enqueue(request);

        downloader.tick(); // First tick: PENDING -> RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // Second tick: progress 25
        assertEquals(25, task.getProgress());

        downloader.tick(); // Third tick: progress 50
        assertEquals(50, task.getProgress());

        downloader.tick(); // Fourth tick: progress 75
        assertEquals(75, task.getProgress());

        downloader.tick(); // Fifth tick: progress 100, status COMPLETED
        assertEquals(100, task.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.Downloader downloader = new Main.Downloader();

        // Enqueue first request
        Main.DownloadRequest request1 = new Main.DownloadRequest(
                "https://example.com/video", Main.Format.MP4, "Demo File");
        Main.Task task1 = downloader.enqueue(request1);

        // Enqueue second request with the same desired name
        Main.DownloadRequest request2 = new Main.DownloadRequest(
                "https://example.com/another_video", Main.Format.MP4, "Demo File");
        Main.Task task2 = downloader.enqueue(request2);

        // Check that the output names are correctly normalized and differentiated
        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        downloader.tick(); // First tick: PENDING -> RUNNING at progress 0 for task1
        downloader.tick(); // Second tick: progress 25 for task1
        assertEquals(25, task1.getProgress());

        boolean cancelled = downloader.cancel(task1); // Cancel task1
        assertTrue(cancelled);
        assertEquals(25, task1.getProgress()); // Progress should remain frozen at 25
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());

        downloader.tick(); // Third tick: task1 remains canceled, task2 should start
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        downloader.tick(); // Fourth tick: progress 25 for task2
        downloader.tick(); // Fifth tick: progress 50 for task2
        downloader.tick(); // Sixth tick: progress 75 for task2
        downloader.tick(); // Seventh tick: progress 100, status COMPLETED for task2
        assertEquals(100, task2.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com")); // Invalid scheme
        assertFalse(Main.isValidUrl("https://")); // Empty host
    }
}