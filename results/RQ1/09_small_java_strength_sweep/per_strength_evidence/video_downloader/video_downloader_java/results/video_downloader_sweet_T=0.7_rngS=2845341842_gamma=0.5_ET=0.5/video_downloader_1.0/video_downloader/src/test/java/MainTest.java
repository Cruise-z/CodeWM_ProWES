import org.junit.jupiter.api.Test;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This test checks that Main.main() returns without throwing any exceptions.
        Main.main(new String[]{});
        // No exception thrown, test passes.
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        // This test checks the lifecycle of a task from PENDING to COMPLETED.
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "video");
        Main.Task task = downloader.enqueue(request);

        assertEquals(Main.TaskStatus.PENDING, task.getStatus());

        // First tick: task becomes RUNNING
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        // Second tick: progress becomes 25
        downloader.tick();
        assertEquals(25, task.getProgress());

        // Third tick: progress becomes 50
        downloader.tick();
        assertEquals(50, task.getProgress());

        // Fourth tick: progress becomes 75
        downloader.tick();
        assertEquals(75, task.getProgress());

        // Fifth tick: progress becomes 100 and task becomes COMPLETED
        downloader.tick();
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        // This test checks that cancellation freezes progress and handles safe naming collisions.
        Main.Downloader downloader = new Main.Downloader();

        // Enqueue first task
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo file");
        Main.Task task1 = downloader.enqueue(request1);
        assertEquals("demo_file.mp4", task1.getOutputName());

        // Enqueue second task with the same desired name
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo file");
        Main.Task task2 = downloader.enqueue(request2);
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        // First tick: task1 becomes RUNNING
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());

        // Second tick: progress of task1 becomes 25
        downloader.tick();
        assertEquals(25, task1.getProgress());

        // Cancel task1
        assertTrue(downloader.cancel(task1));
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress()); // Progress is frozen

        // Subsequent ticks do not change progress of task1
        downloader.tick();
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Fifth tick: task2 becomes RUNNING
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        // Sixth tick: progress of task2 becomes 25
        downloader.tick();
        assertEquals(25, task2.getProgress());

        // Seventh tick: progress of task2 becomes 50
        downloader.tick();
        assertEquals(50, task2.getProgress());

        // Eighth tick: progress of task2 becomes 75
        downloader.tick();
        assertEquals(75, task2.getProgress());

        // Ninth tick: progress of task2 becomes 100 and task2 becomes COMPLETED
        downloader.tick();
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());
    }

    @Test
    public void testUrlValidationRules() {
        // This test checks the URL validation rules.
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///"));
        assertFalse(Main.isValidUrl("http://"));
        assertFalse(Main.isValidUrl("http:/"));
        assertFalse(Main.isValidUrl("http:"));
        assertFalse(Main.isValidUrl(""));
    }
}