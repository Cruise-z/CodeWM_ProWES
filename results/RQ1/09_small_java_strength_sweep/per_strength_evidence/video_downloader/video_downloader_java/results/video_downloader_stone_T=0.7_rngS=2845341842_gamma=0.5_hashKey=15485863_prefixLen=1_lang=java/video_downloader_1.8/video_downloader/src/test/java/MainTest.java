import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This test checks that Main.main() returns normally without throwing.
        Main.main(new String[]{});
        // No exception expected, if we reach here the test passes.
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        // This test checks the progress lifecycle from PENDING to COMPLETED.
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "video.mp4");
        Main.Task task = downloader.enqueue(request);

        assertEquals(Main.TaskStatus.PENDING, task.getStatus());
        assertEquals(0, task.getProgress());

        // First tick: PENDING -> RUNNING at progress 0
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        // Second tick: RUNNING at progress 25
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(25, task.getProgress());

        // Third tick: RUNNING at progress 50
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(50, task.getProgress());

        // Fourth tick: RUNNING at progress 75
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(75, task.getProgress());

        // Fifth tick: RUNNING at progress 100 -> COMPLETED
        downloader.tick();
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        // This test checks that cancellation freezes progress and safe naming collision handling.
        Main.Downloader downloader = new Main.Downloader();
        
        // Enqueue first task
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file.mp4");
        Main.Task task1 = downloader.enqueue(request1);
        
        // Enqueue second task with the same desired name
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file.mp4");
        Main.Task task2 = downloader.enqueue(request2);

        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        // First tick: task1 becomes RUNNING at progress 0
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());

        // Second tick: task1 at progress 25
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Cancel task1
        assertTrue(downloader.cancel(task1));
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());  // Progress is frozen

        // Next tick: task2 becomes RUNNING at progress 0
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        // Fourth tick: task2 at progress 25
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(25, task2.getProgress());

        // Fifth tick: task2 at progress 50
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(50, task2.getProgress());

        // Sixth tick: task2 at progress 75
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(75, task2.getProgress());

        // Seventh tick: task2 at progress 100 -> COMPLETED
        downloader.tick();
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());
    }

    @Test
    public void testUrlValidationRules() {
        // This test checks URL validation rules.
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///"));
        assertFalse(Main.isValidUrl("http://"));  // Host is empty
        assertFalse(Main.isValidUrl(""));  // Empty URL
        assertFalse(Main.isValidUrl(null));  // Null URL
        assertFalse(Main.isValidUrl("http://.com"));  // Invalid host
        assertFalse(Main.isValidUrl("http://..com"));  // Invalid host
        assertFalse(Main.isValidUrl("http://...com"));  // Invalid host
        assertFalse(Main.isValidUrl("http://example."));  // Invalid host
        assertFalse(Main.isValidUrl("http://example..com"));  // Invalid host
        assertFalse(Main.isValidUrl("http://example...com"));  // Invalid host
        assertFalse(Main.isValidUrl("http://-.com"));  // Invalid host
        assertFalse(Main.isValidUrl("http://-example.com"));  // Invalid host
        assertFalse(Main.isValidUrl("http://example-.com"));  // Invalid host
        assertFalse(Main.isValidUrl("http://example.com-"));  // Invalid host
        assertFalse(Main.isValidUrl("http://example..com"));  // Invalid host
        assertFalse(Main.isValidUrl("http://example.-com"));  // Invalid host
        assertFalse(Main.isValidUrl("http://example.com.-"));  // Invalid host
        assertFalse(Main.isValidUrl("http://3..com"));  // Invalid host
        assertFalse(Main.isValidUrl("http://example..com"));  // Invalid host
        assertFalse(Main.isValidUrl("http://.example.com"));  // Invalid host
        assertFalse(Main.isValidUrl("http://example.com."));  // Invalid host
        assertFalse(Main.isValidUrl("http://com"));  // Invalid host
        assertFalse(Main.isValidUrl("http://localhost"));  // Valid but not allowed by our strict rule
        assertFalse(Main.isValidUrl("http://127.0.0.1"));  // Valid but not allowed by our strict rule
        assertFalse(Main.isValidUrl("http://[::1]"));  // Valid but not allowed by our strict rule
        assertFalse(Main.isValidUrl("http://[2001:db8::1]"));  // Valid but not allowed by our strict rule
    }
}