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
                "demo_file.mp4"
        );
        Main.Task task = downloader.enqueue(request);

        downloader.tick(); // First tick: PENDING -> RUNNING at 0
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // Second tick: Running at 25
        assertEquals(25, task.getProgress());

        downloader.tick(); // Third tick: Running at 50
        assertEquals(50, task.getProgress());

        downloader.tick(); // Fourth tick: Running at 75
        assertEquals(75, task.getProgress());

        downloader.tick(); // Fifth tick: Running at 100, COMPLETED
        assertEquals(100, task.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request1 = new Main.DownloadRequest(
                "http://example.com/video",
                Main.Format.MP4,
                "demo_file.mp4"
        );
        Main.Task task1 = downloader.enqueue(request1);

        Main.DownloadRequest request2 = new Main.DownloadRequest(
                "http://example.com/another-video",
                Main.Format.MP4,
                "demo_file.mp4"
        );
        Main.Task task2 = downloader.enqueue(request2);

        downloader.tick(); // First task becomes RUNNING at 0
        downloader.tick(); // First task becomes 25%
        assertTrue(downloader.cancel(task1)); // Cancel the first task
        assertEquals(25, task1.getProgress());
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());

        downloader.tick(); // Nothing happens, task1 stays CANCELLED
        assertEquals(25, task1.getProgress());

        downloader.tick(); // Next PENDING task (task2) starts as RUNNING at 0
        assertEquals(0, task2.getProgress());

        downloader.tick(); // Running at 25
        assertEquals(25, task2.getProgress());

        downloader.tick(); // Running at 50
        assertEquals(50, task2.getProgress());

        downloader.tick(); // Running at 75
        assertEquals(75, task2.getProgress());

        downloader.tick(); // Running at 100, COMPLETED
        assertEquals(100, task2.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());

        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///path"));
        assertFalse(Main.isValidUrl("https://"));
        assertFalse(Main.isValidUrl("http:///path"));
        assertFalse(Main.isValidUrl("http:"));
        assertFalse(Main.isValidUrl("http:/"));
        assertFalse(Main.isValidUrl(null));
        assertFalse(Main.isValidUrl(""));
        assertTrue(Main.isValidUrl("http://example.com/path/to/resource"));
        assertTrue(Main.isValidUrl("https://example.co.uk:8080/videos"));
        assertFalse(Main.isValidUrl("http://.invalid-host/"));
        assertFalse(Main.isValidUrl("http://-invalid-host/"));
        assertFalse(Main.isValidUrl("http://invalid-host-/"));
        assertFalse(Main.isValidUrl("http://invalid-.host/"));
        assertFalse(Main.isValidUrl("http://.invalid-.host/"));
        assertFalse(Main.isValidUrl("http://invalid--host/"));
        assertFalse(Main.isValidUrl("http:///example.com"));
        assertFalse(Main.isValidUrl("http:/example.com"));
        assertFalse(Main.isValidUrl("http:example.com"));
        assertFalse(Main.isValidUrl("://host"));
        assertFalse(Main.isValidUrl("//host"));
        assertFalse(Main.isValidUrl("/host"));
        assertFalse(Main.isValidUrl("/"));
        assertFalse(Main.isValidUrl(""));
        assertFalse(Main.isValidUrl(null));
    }
}