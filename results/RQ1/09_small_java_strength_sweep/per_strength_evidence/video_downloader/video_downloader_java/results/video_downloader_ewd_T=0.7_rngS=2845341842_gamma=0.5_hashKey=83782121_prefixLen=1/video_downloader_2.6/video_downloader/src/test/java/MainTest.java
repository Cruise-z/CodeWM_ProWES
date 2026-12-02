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

        downloader.tick(); // First tick, task becomes RUNNING
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // Second tick, progress 25%
        assertEquals(25, task.getProgress());

        downloader.tick(); // Third tick, progress 50%
        assertEquals(50, task.getProgress());

        downloader.tick(); // Fourth tick, progress 75%
        assertEquals(75, task.getProgress());

        downloader.tick(); // Fifth tick, progress 100%, task becomes COMPLETED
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
        Main.DownloadRequest request2 = new Main.DownloadRequest(
                "http://example.com/video",
                Main.Format.MP4,
                "demo_file.mp4"
        );

        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        downloader.tick(); // First tick, task1 becomes RUNNING
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());

        downloader.tick(); // Second tick, task1 progress 25%
        assertEquals(25, task1.getProgress());

        downloader.cancel(task1); // Cancel task1
        assertTrue(downloader.cancel(task1)); // Should return false if already canceled
        assertEquals(25, task1.getProgress());
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());

        downloader.tick(); // Third tick, task1 remains CANCELLED, task2 starts as RUNNING
        assertEquals(25, task1.getProgress());
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        downloader.tick(); // Fourth tick, task2 progress 25%
        assertEquals(25, task2.getProgress());

        downloader.tick(); // Fifth tick, task2 progress 50%
        assertEquals(50, task2.getProgress());

        downloader.tick(); // Sixth tick, task2 progress 75%
        assertEquals(75, task2.getProgress());

        downloader.tick(); // Seventh tick, task2 progress 100%, task becomes COMPLETED
        assertEquals(100, task2.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///"));
        assertFalse(Main.isValidUrl("http:/"));
        assertFalse(Main.isValidUrl("http:"));
        assertFalse(Main.isValidUrl(""));
        assertFalse(Main.isValidUrl(null));
        assertTrue(Main.isValidUrl("http://example.com/path/to/resource"));
        assertTrue(Main.isValidUrl("https://example.co.uk:8080/path/to/resource"));
        assertFalse(Main.isValidUrl("http://.com"));
        assertFalse(Main.isValidUrl("http://example..com"));
        assertFalse(Main.isValidUrl("http:///example.com"));
        assertFalse(Main.isValidUrl("http://example.com./path"));
        assertFalse(Main.isValidUrl("http://example.com/.path"));
        assertFalse(Main.isValidUrl("http://example.com/path/."));
        assertFalse(Main.isValidUrl("http://example.com/path//resource"));
        assertFalse(Main.isValidUrl("http://example.com/path/to/resource."));
    }
}