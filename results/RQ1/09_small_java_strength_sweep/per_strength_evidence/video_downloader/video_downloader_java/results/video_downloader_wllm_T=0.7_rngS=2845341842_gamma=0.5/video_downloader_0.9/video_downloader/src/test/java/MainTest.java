import org.junit.jupiter.api.Test;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        Main.main(new String[]{});
        // Main.main returns without throwing; process exits normally with no persistent global state.
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.Task task = downloader.enqueue(request);

        downloader.tick(); // Move from PENDING to RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // Progress to 25
        assertEquals(25, task.getProgress());

        downloader.tick(); // Progress to 50
        assertEquals(50, task.getProgress());

        downloader.tick(); // Progress to 75
        assertEquals(75, task.getProgress());

        downloader.tick(); // Progress to 100 and become COMPLETED
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "Demo File");
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "Demo File");

        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        // Normalize names
        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        downloader.tick(); // Move task1 from PENDING to RUNNING at progress 0
        downloader.tick(); // Progress task1 to 25

        assertTrue(downloader.cancel(task1)); // Cancel task1
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // task1 is frozen, no further progress
        downloader.tick();
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // task2 should start running after task1 is canceled
        downloader.tick(); // Move task2 from PENDING to RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        downloader.tick(); // Progress task2 to 25
        assertEquals(25, task2.getProgress());

        downloader.tick(); // Progress task2 to 50
        assertEquals(50, task2.getProgress());

        downloader.tick(); // Progress task2 to 75
        assertEquals(75, task2.getProgress());

        downloader.tick(); // Progress task2 to 100 and become COMPLETED
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https://"));
        assertFalse(Main.isValidUrl("http://")); // Invalid, host is empty
        assertFalse(Main.isValidUrl("http:example.com")); // Invalid, missing //
        assertFalse(Main.isValidUrl("example.com")); // Invalid, missing scheme
    }
}