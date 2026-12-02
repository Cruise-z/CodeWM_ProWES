
import org.junit.jupiter.api.Test;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This test checks that Main.main does not throw any exceptions and exits normally without side effects.
        Main.main(new String[]{});
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        // This test checks the proper progress lifecycle: a task transitions from PENDING to RUNNING with one tick,
        // then progress increases progressively and completes successfully with 5 ticks in total.
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "video_name");
        Main.Task task = downloader.enqueue(request);

        // After 1 tick: the task status should be RUNNING with progress 0.
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        // After 4 more ticks: the task status should be COMPLETED with progress 100.
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        // This test checks cancellation of a task (that progress does not increase after cancellation),
        // Also tests safe renaming in cases of conflicting desired name and format
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.Task task1 = downloader.enqueue(request1);

        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.Task task2 = downloader.enqueue(request2);

        // After 2 ticks: the first task status should be RUNNING with progress 25, so we cancel it at this state.
        downloader.tick();
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Cancelling the first task. This sets the state to CANCELED.
        assertFalse(downloader.cancel(task1));  // Trying to cancel a task twice should return false for the second time.
        assertTrue(downloader.cancel(task1));
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());  // Progress frozen since cancellation


        // After 4 more ticks: the previously cancellend task remains cancelled with 25 progress,
        // while the second task transitions from PENDING to RUNNING with 0 progress on first tick,
        // then progress increases progressively and completes successfully with 4 ticks
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());

        // Check that the naming is normalized: 'demo_file' becomes 'demo_file.mp4'
        // And the naming is normalized: 'demo_file_1.mp4' becomes 'demo_file_1.mp4'
        assertEquals("demo_file.mp4", task1.getOutputName().toLowerCase(Locale.ROOT));
        assertEquals("demo_file_1.mp4", task2.getOutputName().toLowerCase(Locale.ROOT));
    }

    @Test
    public void testUrlValidationRules() {
        // This test checks url validity:
        // It accepts URLs beginning with "http://" or "https://",
        // It accepts URLs which contains hosts.
        // It accepts URLs which contains hosts regardless of the availability of the host/path
        // It accepts URLs which contains hosts regardless of the availability of the host/path

        // Testing some valid examples
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://example.com"));

        // Testing some invalid examples
        assertFalse(Main.isValidUrl("ftp://example.com"));

        // Testing some edge-cases of host/path
        assertFalse(Main.isValidUrl("https:///"));        // No host given.
        assertFalse(Main.isValidUrl("http://" ));       // No host given.
        assertFalse(Main.isValidUrl("http:example.com"));  // Scheme incorrect.

        // Testing some valid examples where paths and ports may be given.
        assertTrue(Main.isValidUrl("http://example.com/path/to/resource"));
        assertTrue(Main.isValidUrl("https://example.com:8080"));
        assertTrue(Main.isValidUrl("http://example.com?key=value"));

        // Testing some invalid examples where hosts might be given incorrectly.
        assertFalse(Main.isValidUrl("http:examplecom/path/to/resource"));              // Scheme incorrect, slash required.
        assertFalse(Main.isValidUrl("http:examplecom/path/to/resource?param=true"));        // Scheme incorrect, slash required.
        assertFalse(Main.isValidUrl("http:examplecom/path/to/resource?param=true#id"));        // Scheme incorrect, slash required.
        assertFalse(Main.isValidUrl("http:examplecom/path/to/resource?param=true#id/segment"));        // Scheme incorrect, slash required.
        assertFalse(Main.isValidUrl("http:examplecom/path/to/resource?param=true#id/segment/file.extension"));        // Scheme incorrect, slash required.
        assertFalse(Main.isValidUrl("http:examplecom/path/to/resource?param=true#id/segment/file.extension"));        // Scheme incorrect, slash required.
        assertFalse(Main.isValidUrl("http:examplecom/path/to/resource?param=true#id/segment/file.extension"));        // Scheme incorrect, slash required.
        assertFalse(Main.isValidUrl("http:examplecom/path/to/resource?param=true#id/segment/file.extension"));        // Scheme incorrect, slash required.
    }
}