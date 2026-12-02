
import org.junit.jupiter.api.Test;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This test checks that Main.main() returns without throwing any exceptions or leaving persistent state.
        Main.main(new String[]{});
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        // This test checks the deterministic tick lifecycle: enqueuing a task should result in RUNNING status after the first tick
        // and COMPLETED status after a total of 5 ticks, including the initial tick.

        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com/video", Main.Format.MP4, "video_output.mp4");
        Main.Task task = downloader.enqueue(request);

        assertEquals(Main.TaskStatus.PENDING, task.getStatus());

        // After 1 tick, the task should be RUNNING with 0% progress.
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        // After 2 ticks, the task should have 25% progress.
        downloader.tick();
        assertEquals(25, task.getProgress());

        // After 3 ticks, the task should have 50% progress.
        downloader.tick();
        assertEquals(50, task.getProgress());

        // After 4 ticks, the task should have 75% progress.
        downloader.tick();
        assertEquals(75, task.getProgress());

        // After 5 ticks, the task should be COMPLETED with 100% progress.
        downloader.tick();
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        // This test checks that cancellation freezes progress and safe handling of output naming collisions.

        Main.Downloader downloader = new Main.Downloader();

        // Enqueue first task with desired name and format.
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com/video1", Main.Format.MP4, "demo_file.mp4");
        Main.Task task1 = downloader.enqueue(request1);

        // Enqueue second task with the same desired name and format, expecting it to be renamed to handle collision.
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com/video2", Main.Format.MP4, "demo_file.mp4");
        Main.Task task2 = downloader.enqueue(request2);

        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        // Advance the queue to start task1.
        downloader.tick(); // task1 becomes RUNNING with 0% progress.
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());

        // Advance the queue again to set progress on task1.
        downloader.tick(); // task1 progress becomes 25%.
        assertEquals(25, task1.getProgress());

        // Cancel task1.
        assertTrue(downloader.cancel(task1));
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress()); // Progress frozen upon cancellation.

        // Verify task2 remains pending.
        assertEquals(Main.TaskStatus.PENDING, task2.getStatus());

        // Advance the queue to start task2.
        downloader.tick(); // task2 becomes RUNNING with 0% progress.
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        // Advance the queue again to set progress on task2.
        downloader.tick(); // task2 progress becomes 25%.
        assertEquals(25, task2.getProgress());

        // Advance the queue again to set progress on task2.
        downloader.tick(); // task2 progress becomes 50%.
        assertEquals(50, task2.getProgress());

        // Advance the queue again to set progress on task2.
        downloader.tick(); // task2 progress becomes 75%.
        assertEquals(75, task2.getProgress());

        // Advance the queue again to set progress on task2.
        downloader.tick(); // task2 progress becomes 100% and status becomes COMPLETED.
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());
    }

    @Test
    public void testUrlValidationRules() {
        // This test checks that the URL validation adheres to the defined rules.

        // Valid URLs.
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertTrue(Main.isValidUrl("http://example.com/path/to/resource"));

        // Invalid URLs.
        assertFalse(Main.isValidUrl("ftp://example.com")); // Scheme is not http/https.
        assertFalse(Main.isValidUrl("https://"));           // Host is empty.
        assertFalse(Main.isValidUrl("http:example.com"));   // Scheme separator '://' is missing.
        assertFalse(Main.isValidUrl("example.com"));        // Scheme is missing.
        assertFalse(Main.isValidUrl("http:///path"));       // Host is empty, scheme separator '://' is present.
    }
}