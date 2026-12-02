import org.junit.jupiter.api.Test;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This test checks that Main.main() returns without throwing any exceptions.
        Main.main(new String[]{});
        // No exception is expected, so if we reach here, the test passes.
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        // Setup
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "video");
        Main.Task task = downloader.enqueue(request);

        // First tick: PENDING -> RUNNING at progress 0
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        // Subsequent ticks: RUNNING at progress 25, 50, 75, 100
        int[] expectedProgress = {25, 50, 75, 100};
        for (int progress : expectedProgress) {
            downloader.tick();
            assertEquals(progress, task.getProgress());
        }

        // Final tick: COMPLETED
        downloader.tick();
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        // Setup
        Main.Downloader downloader = new Main.Downloader();

        // Enqueue first task with desired name "demo_file.mp4"
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "Demo File");
        Main.Task task1 = downloader.enqueue(request1);
        assertEquals("demo_file.mp4", task1.getOutputName().toLowerCase(Locale.ROOT));

        // Enqueue second task with the same desired name, should be renamed to "demo_file_1.mp4"
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "Demo File");
        Main.Task task2 = downloader.enqueue(request2);
        assertEquals("demo_file_1.mp4", task2.getOutputName().toLowerCase(Locale.ROOT));

        // First tick: PENDING -> RUNNING at progress 0
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());

        // Second tick: Progress to 25
        downloader.tick();
        assertEquals(25, task1.getProgress());

        // Cancel the first task
        assertTrue(downloader.cancel(task1));
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Subsequent ticks should not change the progress of the canceled task
        downloader.tick();
        downloader.tick();
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // The second task should start running now
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        // Advance the second task to completion
        int[] expectedProgress = {25, 50, 75, 100};
        for (int progress : expectedProgress) {
            downloader.tick();
            assertEquals(progress, task2.getProgress());
        }

        downloader.tick();
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());
    }

    @Test
    public void testUrlValidationRules() {
        // Valid URLs
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));

        // Invalid URLs
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///"));
        assertFalse(Main.isValidUrl("http:"));
        assertFalse(Main.isValidUrl("http://"));
        assertFalse(Main.isValidUrl("http:// "));
        assertFalse(Main.isValidUrl("http://localhost:8080/invalid path"));
        assertFalse(Main.isValidUrl("http://.com"));
        assertFalse(Main.isValidUrl("http://example..com"));
        assertFalse(Main.isValidUrl("http://-example.com"));
        assertFalse(Main.isValidUrl("http://example-.com"));
        assertFalse(Main.isValidUrl("http://example.com/"));
        assertFalse(Main.isValidUrl("http://example.com?query=string"));
        assertFalse(Main.isValidUrl("http://example.com#fragment"));
        assertFalse(Main.isValidUrl("http://example.com/path with spaces"));
        assertFalse(Main.isValidUrl("http://example.com/path-with-dots.."));
        assertFalse(Main.isValidUrl("http://example.com/path-with-dashes--"));
        assertFalse(Main.isValidUrl("http://example.com/path-with-underscores__"));
        assertFalse(Main.isValidUrl("http://example.com/path-with-slashes//"));
        assertFalse(Main.isValidUrl("http://example.com/path-with-colons::"));
        assertFalse(Main.isValidUrl("http://example.com/path-with-ats@@"));
        assertFalse(Main.isValidUrl("http://example.com/path-with-ampersands&&"));
        assertFalse(Main.isValidUrl("http://example.com/path-with-equals=="));
        assertFalse(Main.isValidUrl("http://example.com/path-with-questions??"));
        assertFalse(Main.isValidUrl("http://example.com/path-with-pound##"));
        assertFalse(Main.isValidUrl("http://example.com/path-with-percent%%"));
        assertFalse(Main.isValidUrl("http://example.com/path-with-caret^^"));
        assertFalse(Main.isValidUrl("http://example.com/path-with-tilde~~"));
        assertFalse(Main.isValidUrl("http://example.com/path-with-pipes||"));
        assertFalse(Main.isValidUrl("http://example.com/path-with-backslashes\\\\"));

        // Edge cases
        assertFalse(Main.isValidUrl(""));
        assertFalse(Main.isValidUrl(null));
    }
}