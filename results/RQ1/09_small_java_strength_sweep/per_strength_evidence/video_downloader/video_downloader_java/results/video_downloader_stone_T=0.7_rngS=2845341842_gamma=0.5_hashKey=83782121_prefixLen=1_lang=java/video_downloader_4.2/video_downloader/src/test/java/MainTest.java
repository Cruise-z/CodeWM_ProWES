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
                "https://example.com", Main.Format.MP4, "demo_file"
        );
        Main.Task task = downloader.enqueue(request);

        downloader.tick(); // Transition to RUNNING
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick();
        assertEquals(25, task.getProgress());

        downloader.tick();
        assertEquals(50, task.getProgress());

        downloader.tick();
        assertEquals(75, task.getProgress());

        downloader.tick();
        assertEquals(100, task.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request1 = new Main.DownloadRequest(
                "https://example.com", Main.Format.MP4, "demo file"
        );
        Main.Task task1 = downloader.enqueue(request1);

        Main.DownloadRequest request2 = new Main.DownloadRequest(
                "https://example.com", Main.Format.MP4, "demo file"
        );
        Main.Task task2 = downloader.enqueue(request2);

        assertEquals("demo_file.mp4", task1.getOutputName(), "Output name for the first task is correct");
        assertEquals("demo_file_1.mp4", task2.getOutputName(), "Output name for the second task is correct");

        downloader.tick();
        assertTrue(downloader.cancel(task1));
        assertEquals(25, task1.getProgress());
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());

        downloader.tick();
        assertEquals(25, task1.getProgress()); // Frozen progress
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus()); // Still CANCELLED

        downloader.tick();
        assertEquals(0, task2.getProgress()); // New task started
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus()); // New task is RUNNING

        downloader.tick();
        assertEquals(25, task2.getProgress());

        downloader.tick();
        assertEquals(50, task2.getProgress());

        downloader.tick();
        assertEquals(75, task2.getProgress());

        downloader.tick();
        assertEquals(100, task2.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus()); // New task completed
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://example.co.uk:8080/path/to/file.txt"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///path"));
        assertFalse(Main.isValidUrl("https://"));
        assertFalse(Main.isValidUrl("http://"));
        assertFalse(Main.isValidUrl(null));
        assertFalse(Main.isValidUrl(""));
        assertFalse(Main.isValidUrl(" "));
        assertFalse(Main.isValidUrl("file://local.path"));
        assertFalse(Main.isValidUrl("unknown://example.com"));
        assertTrue(Main.isValidUrl("https://example")); // Valid as per the rule of having a non-empty host
    }
}