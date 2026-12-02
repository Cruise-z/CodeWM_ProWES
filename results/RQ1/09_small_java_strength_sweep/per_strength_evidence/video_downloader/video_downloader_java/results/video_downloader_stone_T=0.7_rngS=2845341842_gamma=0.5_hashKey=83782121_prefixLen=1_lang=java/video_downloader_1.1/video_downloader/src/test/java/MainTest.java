import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This test ensures that Main.main() returns normally without any exceptions or side effects.
        Main.main(new String[]{});
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        // This test checks the lifecycle of a single task from PENDING to COMPLETED.
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.Task task = downloader.enqueue(request);

        assertEquals(Main.TaskStatus.PENDING, task.getStatus());
        assertEquals(0, task.getProgress());

        // First tick: PENDING to RUNNING at progress 0
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        // Second tick: progress 25
        downloader.tick();
        assertEquals(25, task.getProgress());

        // Third tick: progress 50
        downloader.tick();
        assertEquals(50, task.getProgress());

        // Fourth tick: progress 75
        downloader.tick();
        assertEquals(75, task.getProgress());

        // Fifth tick: progress 100, status COMPLETED
        downloader.tick();
        assertEquals(100, task.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        // This test checks that cancellation freezes progress and handles safe naming with collisions.
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        // Advance task1 to progress 25
        downloader.tick(); // PENDING -> RUNNING
        downloader.tick(); // progress 25

        assertEquals(25, task1.getProgress());

        // Cancel task1
        assertTrue(downloader.cancel(task1));

        // Task1 should remain CANCELED with progress 25
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Advance to complete task2
        downloader.tick(); // PENDING -> RUNNING
        downloader.tick(); // progress 25
        downloader.tick(); // progress 50
        downloader.tick(); // progress 75
        downloader.tick(); // progress 100, status COMPLETED

        assertEquals(100, task2.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
    }

    @Test
    public void testUrlValidationRules() {
        // This test checks the URL validation rules.
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///"));
        assertFalse(Main.isValidUrl("http://"));
        assertFalse(Main.isValidUrl("http://."));
        assertFalse(Main.isValidUrl("http://.."));
        assertFalse(Main.isValidUrl("http://../"));
        assertFalse(Main.isValidUrl("http://?"));
        assertFalse(Main.isValidUrl("http://#"));
        assertFalse(Main.isValidUrl("http:// "));
        assertFalse(Main.isValidUrl("http://example .com"));
        assertFalse(Main.isValidUrl("http://example.com/ "));
        assertFalse(Main.isValidUrl("http:///example.com"));
        assertFalse(Main.isValidUrl("https://example.com/path/to/resource"));
        assertTrue(Main.isValidUrl("http://localhost"));
        assertTrue(Main.isValidUrl("http://192.168.1.1"));
        assertTrue(Main.isValidUrl("https://[::1]"));
    }
}