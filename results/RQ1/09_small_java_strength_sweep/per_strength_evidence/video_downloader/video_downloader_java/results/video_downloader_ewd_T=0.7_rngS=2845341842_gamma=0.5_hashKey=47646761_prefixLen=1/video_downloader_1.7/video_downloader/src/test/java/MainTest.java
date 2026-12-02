import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This test checks that Main.main does not crash and returns normally
        Main.main(new String[]{});
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        // This test checks the lifecycle from PENDING to COMPLETED via ticks
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "video");
        Main.Task task = downloader.enqueue(request);

        assertEquals(Main.TaskStatus.PENDING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // Task becomes RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // Task progresses to 25%
        assertEquals(25, task.getProgress());

        downloader.tick(); // Task progresses to 50%
        assertEquals(50, task.getProgress());

        downloader.tick(); // Task progresses to 75%
        assertEquals(75, task.getProgress());

        downloader.tick(); // Task completes
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        // This test checks that cancellation freezes progress and handles name collisions
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo file");
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo file");

        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        downloader.tick(); // Task1 becomes RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());

        downloader.tick(); // Task1 progresses to 25%
        assertEquals(25, task1.getProgress());

        assertTrue(downloader.cancel(task1)); // Task1 is canceled
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress()); // Progress is frozen

        downloader.tick(); // Task2 becomes RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        downloader.tick(); // Task2 progresses to 25%
        assertEquals(25, task2.getProgress());

        downloader.tick(); // Task2 progresses to 50%
        assertEquals(50, task2.getProgress());

        downloader.tick(); // Task2 progresses to 75%
        assertEquals(75, task2.getProgress());

        downloader.tick(); // Task2 completes
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());
    }

    @Test
    public void testUrlValidationRules() {
        // This test checks URL validation rules
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///"));
        assertFalse(Main.isValidUrl("http://"));
        assertFalse(Main.isValidUrl("https://example.com/path"));
        assertFalse(Main.isValidUrl("http://example.com/path/to/resource"));
    }
}