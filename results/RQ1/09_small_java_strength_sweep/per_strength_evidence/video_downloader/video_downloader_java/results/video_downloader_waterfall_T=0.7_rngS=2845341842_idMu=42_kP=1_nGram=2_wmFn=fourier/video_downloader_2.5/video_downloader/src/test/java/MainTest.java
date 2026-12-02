import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This test ensures that Main.main() runs without throwing exceptions and exits normally.
        Main.main(new String[]{});
        // No assertions needed as the method should simply return without any side effects.
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        // This test checks the lifecycle of a task from PENDING to COMPLETED.
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.Task task = downloader.enqueue(request);

        // First tick: PENDING -> RUNNING at progress 0
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        // Second tick: progress = 25
        downloader.tick();
        assertEquals(25, task.getProgress());

        // Third tick: progress = 50
        downloader.tick();
        assertEquals(50, task.getProgress());

        // Fourth tick: progress = 75
        downloader.tick();
        assertEquals(75, task.getProgress());

        // Fifth tick: progress = 100, COMPLETED
        downloader.tick();
        assertEquals(100, task.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        // This test checks that cancellation freezes the task's progress and safe naming handles collisions correctly.
        Main.Downloader downloader = new Main.Downloader();

        // Enqueue two tasks with the same desired output name
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://another.com", Main.Format.MP4, "demo_file");
        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        // Normalize the output names and check for correct safe naming and collision handling
        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        // Start the first task
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());

        // Advance progress to 25%
        downloader.tick();
        assertEquals(25, task1.getProgress());

        // Cancel the first task
        assertTrue(downloader.cancel(task1));
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress()); // Progress should be frozen

        // Start the second task
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        // Advance progress to 100% for the second task
        downloader.tick();
        assertEquals(25, task2.getProgress());
        downloader.tick();
        assertEquals(50, task2.getProgress());
        downloader.tick();
        assertEquals(75, task2.getProgress());
        downloader.tick();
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
        assertFalse(Main.isValidUrl("http://.com"));
        assertFalse(Main.isValidUrl("http://com."));
        assertFalse(Main.isValidUrl("http://.."));
        assertFalse(Main.isValidUrl("http://../"));
        assertFalse(Main.isValidUrl("http://..com"));
        assertFalse(Main.isValidUrl("http://com..com"));
        assertFalse(Main.isValidUrl("http://.com.com"));
        assertFalse(Main.isValidUrl("http://com."));
        assertFalse(Main.isValidUrl("http://com?query=string"));
        assertFalse(Main.isValidUrl("http://com#fragment"));
        assertFalse(Main.isValidUrl("http://com/path/to/resource"));
        assertTrue(Main.isValidUrl("https://example.com/path/to/resource"));
    }
}