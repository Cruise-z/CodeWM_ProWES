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
                "demo file"
        );
        Main.Task task1 = downloader.enqueue(request1);

        Main.DownloadRequest request2 = new Main.DownloadRequest(
                "http://example.com/video",
                Main.Format.MP4,
                "demo file"
        );
        Main.Task task2 = downloader.enqueue(request2);

        assertEquals("demo_file.mp4", task1.getOutputName()); // Normalized name
        assertEquals("demo_file_1.mp4", task2.getOutputName()); // Normalized name with collision suffix

        downloader.tick(); // First task becomes RUNNING at progress 0
        assertEquals(0, task1.getProgress());

        downloader.tick(); // First task progress 25
        assertEquals(25, task1.getProgress());

        assertTrue(downloader.cancel(task1)); // Cancel the first task

        downloader.tick(); // First task frozen at 25%
        assertEquals(25, task1.getProgress());
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());

        downloader.tick(); // Second task becomes RUNNING at progress 0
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
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///path")); // Invalid host
        assertFalse(Main.isValidUrl("https://"));       // Empty host
        assertFalse(Main.isValidUrl(null));            // Null URL
        assertFalse(Main.isValidUrl(""));              // Empty string
    }
}