import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This test checks that Main.main() returns normally without throwing any exceptions
        Main.main(new String[]{});
        // No assertions needed as the method should simply exit normally
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "video.mp4");
        Main.Task task = downloader.enqueue(request);

        // First tick: task should be RUNNING at progress 0
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        // Four more ticks: progress should be 25, 50, 75, 100
        downloader.tick();
        assertEquals(25, task.getProgress());

        downloader.tick();
        assertEquals(50, task.getProgress());

        downloader.tick();
        assertEquals(75, task.getProgress());

        downloader.tick();
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.Downloader downloader = new Main.Downloader();

        // Enqueue two tasks with the same desired name
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo file.mp4");
        Main.Task task1 = downloader.enqueue(request1);

        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo file.mp4");
        Main.Task task2 = downloader.enqueue(request2);

        // Expected output names
        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        // First tick: task1 should be RUNNING at progress 0
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());

        // Second tick: task1 should be at progress 25
        downloader.tick();
        assertEquals(25, task1.getProgress());

        // Cancel task1
        assertTrue(downloader.cancel(task1));
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Next ticks: task1 should remain CANCELED with progress 25
        downloader.tick();
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // task2 should start and progress normally after task1 is canceled
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        downloader.tick();
        assertEquals(25, task2.getProgress());

        downloader.tick();
        assertEquals(50, task2.getProgress());

        downloader.tick();
        assertEquals(75, task2.getProgress());

        downloader.tick();
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///"));
        assertFalse(Main.isValidUrl("http://"));
        assertFalse(Main.isValidUrl("http:/"));
        assertFalse(Main.isValidUrl("http:"));
        assertFalse(Main.isValidUrl(""));
        assertFalse(Main.isValidUrl(null));
        assertFalse(Main.isValidUrl("htp://example.com"));
    }
}