import org.junit.jupiter.api.Test;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // Test that Main.main returns without throwing; process exits normally with no persistent global state.
        Main.main(new String[]{});
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        // After 1 tick on a fresh queue, the single task is RUNNING at progress 0.
        // After 5 total ticks (1 start + 4 progress), status is COMPLETED and progress is 100.
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.Task task = downloader.enqueue(request);

        downloader.tick(); // First tick: PENDING -> RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // Second tick: Progress 25
        assertEquals(25, task.getProgress());

        downloader.tick(); // Third tick: Progress 50
        assertEquals(50, task.getProgress());

        downloader.tick(); // Fourth tick: Progress 75
        assertEquals(75, task.getProgress());

        downloader.tick(); // Fifth tick: Progress 100, COMPLETED
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        // Two tasks enqueued with the same desired name and format yield output names 'demo_file.mp4' and 'demo_file_1.mp4'.
        // If the first task is canceled after reaching progress 25 (after 2 ticks), subsequent ticks do not increase its progress;
        // status remains CANCELED and progress remains 25.
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");

        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        downloader.tick(); // First tick: task1 becomes RUNNING
        downloader.tick(); // Second tick: task1 progress 25

        assertTrue(downloader.cancel(task1)); // Cancel task1

        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        downloader.tick(); // Third tick: task1 remains CANCELED, task2 becomes RUNNING
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        downloader.tick(); // Fourth tick: task2 progress 25
        assertEquals(25, task2.getProgress());

        downloader.tick(); // Fifth tick: task2 progress 50
        assertEquals(50, task2.getProgress());

        downloader.tick(); // Sixth tick: task2 progress 75
        assertEquals(75, task2.getProgress());

        downloader.tick(); // Seventh tick: task2 progress 100, COMPLETED
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());
    }

    @Test
    public void testUrlValidationRules() {
        // isValidUrl("https://example.com") == true;
        // isValidUrl("http://host") == true;
        // isValidUrl("ftp://example.com") == false;
        // isValidUrl("https://") == false;
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https://"));
    }
}