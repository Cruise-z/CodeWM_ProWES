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
        Main.DownloadRequest request = new Main.DownloadRequest("https://example.com", Main.Format.MP4, "video");
        Main.Task task = downloader.enqueue(request);

        assertEquals(Main.TaskStatus.PENDING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // First tick, PENDING -> RUNNING
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // Second tick, progress 25%
        assertEquals(25, task.getProgress());

        downloader.tick(); // Third tick, progress 50%
        assertEquals(50, task.getProgress());

        downloader.tick(); // Fourth tick, progress 75%
        assertEquals(75, task.getProgress());

        downloader.tick(); // Fifth tick, progress 100%, COMPLETED
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request1 = new Main.DownloadRequest("https://example.com", Main.Format.MP4, "demo file");
        Main.DownloadRequest request2 = new Main.DownloadRequest("https://example.com", Main.Format.MP4, "demo file");

        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        downloader.tick(); // First tick, PENDING -> RUNNING
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());

        downloader.tick(); // Second tick, progress 25%
        assertEquals(25, task1.getProgress());

        assertTrue(downloader.cancel(task1)); // Cancel the task
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress()); // Progress frozen at 25%

        downloader.tick(); // Tick, CANCELED task does not progress
        assertEquals(25, task1.getProgress());
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());

        downloader.tick(); // Next PENDING task (task2) starts
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        downloader.tick(); // Fourth tick, progress 25%
        assertEquals(25, task2.getProgress());

        downloader.tick(); // Fifth tick, progress 50%
        assertEquals(50, task2.getProgress());

        downloader.tick(); // Sixth tick, progress 75%
        assertEquals(75, task2.getProgress());

        downloader.tick(); // Seventh tick, progress 100%, COMPLETED
        assertEquals(100, task2.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///"));
        assertFalse(Main.isValidUrl("http://"));
        assertFalse(Main.isValidUrl("https:"));
        assertFalse(Main.isValidUrl("http:/"));
        assertFalse(Main.isValidUrl("http:// "));
        assertFalse(Main.isValidUrl("http://example..com"));
        assertFalse(Main.isValidUrl("http://.com"));
    }
}