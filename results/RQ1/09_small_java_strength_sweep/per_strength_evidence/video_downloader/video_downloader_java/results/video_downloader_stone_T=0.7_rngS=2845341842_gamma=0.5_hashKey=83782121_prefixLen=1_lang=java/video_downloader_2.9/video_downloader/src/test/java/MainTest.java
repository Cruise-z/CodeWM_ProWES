import org.junit.jupiter.api.Test;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        Main.main(new String[]{});
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest(
                "http://example.com/video",
                Main.Format.MP4,
                "demo_file"
        );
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

        downloader.tick(); // Fifth tick: progress 100, COMPLETED
        assertEquals(100, task.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request1 = new Main.DownloadRequest(
                "http://example.com/video",
                Main.Format.MP4,
                "demo_file"
        );
        Main.DownloadRequest request2 = new Main.DownloadRequest(
                "http://example.com/another-video",
                Main.Format.MP4,
                "demo_file"
        );

        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        downloader.tick(); // First task becomes RUNNING
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());

        downloader.tick(); // First task progress 25
        assertEquals(25, task1.getProgress());

        downloader.cancel(task1); // Cancel the first task
        assertTrue(downloader.cancel(task1)); // Should return true for successful cancellation
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        downloader.tick(); // No advancement for canceled task, next PENDING starts
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus()); // Second task becomes RUNNING
        assertEquals(0, task2.getProgress());

        downloader.tick(); // Second task progress 25
        assertEquals(25, task2.getProgress());

        downloader.tick(); // Second task progress 50
        assertEquals(50, task2.getProgress());

        downloader.tick(); // Second task progress 75
        assertEquals(75, task2.getProgress());

        downloader.tick(); // Second task progress 100, COMPLETED
        assertEquals(100, task2.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());

        assertEquals("demo_file.mp4", task1.getOutputName()); // Normalized name
        assertEquals("demo_file_1.mp4", task2.getOutputName()); // Collision handled
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https://"));
        assertFalse(Main.isValidUrl("http:///path")); // No host
        assertFalse(Main.isValidUrl("invalid-url"));
        assertFalse(Main.isValidUrl(null));
        assertFalse(Main.isValidUrl(""));
    }
}