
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
        // This test checks that cancellation freezes progress and safe naming collision handling.
        // When enqueuing two tasks with the same desired name, their output names should be
        // 'demo_file.mp4' and 'demo_file_1.mp4'. Canceling the first task should freeze its progress,
        // and the second task should only start after the cancellation and proceed to completion after its respective ticks.

        Main.Downloader downloader = new Main.Downloader();

        // Enqueue first task with desired name and format
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com/video1", Main.Format.MP4, "Demo_File");
        Main.Task task1 = downloader.enqueue(request1);

        // Enqueue second task with the same desired name and format
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com/video2", Main.Format.MP4, "Demo_File");
        Main.Task task2 = downloader.enqueue(request2);

        // Verify the safe and normalized output names
        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        // Advance the queue to start the first task (RUNNING at progress 0)
        downloader.tick(); 

        // Advance the queue to progress of 25% and cancel the running task
        downloader.tick(); 
        assertTrue(downloader.cancel(task1));

        // Verify the canceled task's status and frozen progress
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // No progression for task1, next PENDING task starts (task2)
        downloader.tick(); 

        // task2 progresses to 25%
        downloader.tick(); 
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(25, task2.getProgress());

        // task2 progresses to 50%
        downloader.tick(); 
        assertEquals(50, task2.getProgress());

        // task2 progresses to 75%
        downloader.tick(); 
        assertEquals(75, task2.getProgress());

        // task2 progresses to 100% and completes
        downloader.tick(); 
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());
    }

    @Test
    public void testUrlValidationRules() {
        // This test checks the URL validation rules.
        // It should accept URLs with schemes 'http' or 'https' and a non-empty host, regardless of the presence of a path.

        // Valid URLs
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertTrue(Main.isValidUrl("http://example.com/path/to/resource"));

        // Invalid URLs
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///"));
        assertFalse(Main.isValidUrl("http:/invalid/"));
        assertFalse(Main.isValidUrl(""));
        assertFalse(Main.isValidUrl(null));
    }
}