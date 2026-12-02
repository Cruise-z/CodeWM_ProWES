import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This test ensures that Main.main() returns normally without throwing exceptions.
        Main.main(new String[]{});
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        // This test checks the progress lifecycle of a single task.
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.Task task = downloader.enqueue(request);

        downloader.tick(); // First tick: PENDING -> RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // Second tick: progress 25
        assertEquals(25, task.getProgress());

        downloader.tick(); // Third tick: progress 50
        assertEquals(50, task.getProgress());

        downloader.tick(); // Fourth tick: progress 75
        assertEquals(75, task.getProgress());

        downloader.tick(); // Fifth tick: progress 100, COMPLETED
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        // This test verifies that cancellation freezes progress and handles safe naming collisions.
        Main.Downloader downloader = new Main.Downloader();

        // Enqueue first task
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.Task task1 = downloader.enqueue(request1);

        // Enqueue second task with the same desired name
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://another-example.com", Main.Format.MP4, "demo_file");
        Main.Task task2 = downloader.enqueue(request2);

        // First task starts and reaches progress 25
        downloader.tick(); // First tick: PENDING -> RUNNING at progress 0
        downloader.tick(); // Second tick: progress 25

        assertTrue(downloader.cancel(task1)); // Cancel the first task
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Subsequent ticks do not affect the canceled task
        downloader.tick();
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Second task starts and completes
        downloader.tick(); // First tick: PENDING -> RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        downloader.tick(); // Second tick: progress 25
        downloader.tick(); // Third tick: progress 50
        downloader.tick(); // Fourth tick: progress 75
        downloader.tick(); // Fifth tick: progress 100, COMPLETED
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());

        // Verify safe output naming: first task should be "demo_file.mp4", second task should be "demo_file_1.mp4"
        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());
    }

    @Test
    public void testUrlValidationRules() {
        // This test checks the URL validation rules.
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https://"));
        assertFalse(Main.isValidUrl("http://"));
        assertFalse(Main.isValidUrl("http://.com"));
        assertFalse(Main.isValidUrl("http://example..com"));
        assertFalse(Main.isValidUrl("http:///example.com"));
    }
}