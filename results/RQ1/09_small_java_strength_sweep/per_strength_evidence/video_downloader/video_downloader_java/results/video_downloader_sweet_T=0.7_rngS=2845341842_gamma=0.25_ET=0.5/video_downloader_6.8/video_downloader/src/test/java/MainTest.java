
import org.junit.jupiter.api.Test;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This test checks that Main.main does not throw
        Main.main(new String[]{});
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest(
            "http://example.com/video",
            Main.Format.MP4,
            "video"
        );
        Main.Task task = downloader.enqueue(request);

        // After 1 tick: the single task should be RUNNING with progress 0
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        // After 4 more ticks: the single task should be COMPLETED with progress 100
        for (int i = 0; i < Main.Downloader.TICKS_FOR_COMPLETION; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request1 = new Main.DownloadRequest(
            "http://example.com/video1",
            Main.Format.MP4,
            "demo-file"
        );
        Main.DownloadRequest request2 = new Main.DownloadRequest(
            "http://example.com/video2",
            Main.Format.MP4,
            "demo-file"
        );

        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        // After 1 tick: the first task should be RUNNING with progress 0
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());

        // After 1 more tick: the first task should have progress 25
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Cancel the first task; subsequent ticks won't affect task1 further
        assertTrue(downloader.cancel(task1));
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // After 4 more ticks: the canceled task remains cancelled with 25 progress,
        // while the second task transitions from PENDING to RUNNING with 0 progress,
        // then advances to progress 25
        for (int i = 0; i < Main.Downloader.TICKS_FOR_COMPLETION; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(25, task2.getProgress());

        // Verify task output names conform to Safe Naming specifications
        assertEquals("demo_file.mp4", task1.getOutputName().toLowerCase(Locale.ROOT));
        assertEquals("demo_file_1.mp4", task2.getOutputName().toLowerCase(Locale.ROOT));
    }

    @Test
    public void testUrlValidationRules() {
        // URL scheme must be HTTP or HTTPS with a non-empty host

        // Valid URLs
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));

        // Invalid URLs
        assertFalse(Main.isValidUrl("ftp://example.com"));  // Scheme is wrong
        assertFalse(Main.isValidUrl("https:///"));            // No host component
        assertFalse(Main.isValidUrl("http://"));              // No host component
        assertFalse(Main.isValidUrl("http:example.com"));        // Scheme is wrong format
    }
}