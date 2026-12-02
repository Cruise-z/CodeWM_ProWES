import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        Main.main(new String[]{});
        // Main.main should return without throwing any exception
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com/video", Main.Format.MP4, "video.mp4");
        Main.Task task = downloader.enqueue(request);

        // After 1 tick, the task should be RUNNING with progress 0
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        // After 4 more ticks, the task should be COMPLETED with progress 100
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.Downloader downloader = new Main.Downloader();

        // Enqueue first task
        Main.DownloadRequest firstRequest = new Main.DownloadRequest("http://example.com/video1", Main.Format.MP4, "demo_file.mp4");
        Main.Task firstTask = downloader.enqueue(firstRequest);

        // Enqueue second task with the same desired name and format
        Main.DownloadRequest secondRequest = new Main.DownloadRequest("http://example.com/video2", Main.Format.MP4, "demo_file.mp4");
        Main.Task secondTask = downloader.enqueue(secondRequest);

        // Verify output names are correctly handled
        assertEquals("demo_file.mp4", firstTask.getOutputName());
        assertEquals("demo_file_1.mp4", secondTask.getOutputName());

        // Advance the queue to start the first task
        downloader.tick(); // firstTask should be RUNNING

        // Cancel the first task after reaching progress 25
        for (int i = 0; i < 2; i++) {
            downloader.tick(); // progress increases to 25
        }
        assertTrue(downloader.cancel(firstTask));

        // Progress and status of the canceled task should be frozen
        assertEquals(Main.TaskStatus.CANCELED, firstTask.getStatus());
        assertEquals(25, firstTask.getProgress());

        // Subsequent ticks should not affect the canceled task's progress/status
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.CANCELED, firstTask.getStatus());
        assertEquals(25, firstTask.getProgress());

        // Second task should now start running
        assertEquals(Main.TaskStatus.RUNNING, secondTask.getStatus());
        assertEquals(0, secondTask.getProgress());

        // Complete the second task
        for (int i = 0; i < 4; i++) {
            downloader.tick(); // progress increases to 25, 50, 75, 100
        }
        assertEquals(Main.TaskStatus.COMPLETED, secondTask.getStatus());
        assertEquals(100, secondTask.getProgress());
    }

    @Test
    public void testUrlValidationRules() {
        // Valid URLs
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));

        // Invalid URLs
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https://")); // Host is empty
    }
}