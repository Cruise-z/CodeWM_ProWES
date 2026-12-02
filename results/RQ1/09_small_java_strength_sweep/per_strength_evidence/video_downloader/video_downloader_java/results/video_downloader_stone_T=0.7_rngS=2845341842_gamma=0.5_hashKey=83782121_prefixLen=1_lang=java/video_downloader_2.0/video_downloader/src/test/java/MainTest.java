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

        downloader.tick(); // First tick: PENDING -> RUNNING at 0
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // Second tick: Progress -> 25
        assertEquals(25, task.getProgress());

        downloader.tick(); // Third tick: Progress -> 50
        assertEquals(50, task.getProgress());

        downloader.tick(); // Fourth tick: Progress -> 75
        assertEquals(75, task.getProgress());

        downloader.tick(); // Fifth tick: Progress -> 100, COMPLETED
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
        Main.DownloadRequest request2 = new Main.DownloadRequest(
                "http://example.com/video2",
                Main.Format.MP4,
                "demo_file"
        );

        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        downloader.tick(); // First tick: task1 PENDING -> RUNNING at 0
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());

        downloader.tick(); // Second tick: task1 Progress -> 25
        assertEquals(25, task1.getProgress());

        assertTrue(downloader.cancel(task1)); // Cancel task1
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        downloader.tick(); // Third tick: task1 stays CANCELLED, task2 PENDING -> RUNNING at 0
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        downloader.tick(); // Fourth tick: task2 Progress -> 25
        assertEquals(25, task2.getProgress());

        downloader.tick(); // Fifth tick: task2 Progress -> 50
        assertEquals(50, task2.getProgress());

        downloader.tick(); // Sixth tick: task2 Progress -> 75
        assertEquals(75, task2.getProgress());

        downloader.tick(); // Seventh tick: task2 Progress -> 100, COMPLETED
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
        assertFalse(Main.isValidUrl("https:///"));
        assertFalse(Main.isValidUrl("http:/"));
        assertFalse(Main.isValidUrl("http://"));
        assertFalse(Main.isValidUrl("https://."));
        assertFalse(Main.isValidUrl("http://.com"));
        assertFalse(Main.isValidUrl("http://example..com"));
        assertFalse(Main.isValidUrl("http://example/.com"));
        assertFalse(Main.isValidUrl("http://example.com/./path"));
        assertFalse(Main.isValidUrl("http://example.com/../path"));
        assertFalse(Main.isValidUrl("http://example.com/path?query=string"));
        assertFalse(Main.isValidUrl("http://example.com/path#fragment"));
        assertTrue(Main.isValidUrl("http://example.com/path/to/resource"));
        assertTrue(Main.isValidUrl("https://example.co.uk:8080/path/to/resource"));
    }
}