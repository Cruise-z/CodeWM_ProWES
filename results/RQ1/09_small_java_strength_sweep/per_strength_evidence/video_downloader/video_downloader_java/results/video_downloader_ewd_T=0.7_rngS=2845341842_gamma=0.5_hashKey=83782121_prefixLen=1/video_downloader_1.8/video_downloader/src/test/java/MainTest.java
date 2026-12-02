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

        downloader.tick(); // First tick: PENDING -> RUNNING at 0%
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // Second tick: Progress -> 25%
        assertEquals(25, task.getProgress());

        downloader.tick(); // Third tick: Progress -> 50%
        assertEquals(50, task.getProgress());

        downloader.tick(); // Fourth tick: Progress -> 75%
        assertEquals(75, task.getProgress());

        downloader.tick(); // Fifth tick: Progress -> 100%, Status -> COMPLETED
        assertEquals(100, task.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.Downloader downloader = new Main.Downloader();

        Main.DownloadRequest request1 = new Main.DownloadRequest(
                "http://example.com/video1",
                Main.Format.MP4,
                "demo_file"
        );
        Main.Task task1 = downloader.enqueue(request1);

        Main.DownloadRequest request2 = new Main.DownloadRequest(
                "http://example.com/video2",
                Main.Format.MP4,
                "demo_file"
        );
        Main.Task task2 = downloader.enqueue(request2);

        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        downloader.tick(); // First tick: PENDING -> RUNNING at 0%
        downloader.tick(); // Second tick: Progress -> 25%
        assertEquals(25, task1.getProgress());

        downloader.cancel(task1); // Cancel the first task
        assertTrue(downloader.cancel(task1)); // Should return false since it's already canceled

        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress()); // Progress frozen

        downloader.tick(); // Third tick: Second task starts as PENDING -> RUNNING at 0%
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        downloader.tick(); // Fourth tick: Progress -> 25%
        assertEquals(25, task2.getProgress());

        downloader.tick(); // Fifth tick: Progress -> 50%
        assertEquals(50, task2.getProgress());

        downloader.tick(); // Sixth tick: Progress -> 75%
        assertEquals(75, task2.getProgress());

        downloader.tick(); // Seventh tick: Progress -> 100%, Status -> COMPLETED
        assertEquals(100, task2.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///"));
        assertFalse(Main.isValidUrl(""));
        assertFalse(Main.isValidUrl(null));
        assertTrue(Main.isValidUrl("http://example.com/path/to/resource"));
        assertTrue(Main.isValidUrl("https://example.com/path/to/resource?query=param"));
        assertFalse(Main.isValidUrl("http://"));
        assertFalse(Main.isValidUrl("https://."));
    }
}