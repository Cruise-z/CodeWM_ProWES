import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This test checks that Main.main() starts and returns without throwing exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest(
                "https://example.com/video", Main.Format.MP4, "demo_file"
        );
        Main.Task task = downloader.enqueue(request);

        // After 1 tick, task should be RUNNING at progress 0
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        // After 5 total ticks, task should be COMPLETED at progress 100
        downloader.tick();
        downloader.tick();
        downloader.tick();
        downloader.tick();
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.Downloader downloader = new Main.Downloader();

        // Enqueue two tasks with the same desired name and format
        Main.DownloadRequest request1 = new Main.DownloadRequest(
                "https://example.com/video1", Main.Format.MP4, "demo_file"
        );
        Main.DownloadRequest request2 = new Main.DownloadRequest(
                "https://example.com/video2", Main.Format.MP4, "demo_file"
        );
        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        // Verify safe output names
        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        // Cancel the first task after reaching progress 25 (after 2 ticks)
        downloader.tick();
        downloader.tick();
        boolean canceled = downloader.cancel(task1);
        assertTrue(canceled);
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Subsequent ticks should not increase canceled task's progress
        downloader.tick();
        downloader.tick();
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());
    }

    @Test
    public void testUrlValidationRules() {
        // Valid URLs
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertTrue(Main.isValidUrl("https://example.com/path/to/resource"));

        // Invalid URLs
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///path/to/resource")); // Missing host
        assertFalse(Main.isValidUrl("https:")); // Missing host
    }
}