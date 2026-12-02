
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import java.util.Locale;

class MainTest {

    @Test
    void testMainEntryPoint_noCrash() {
        // This test ensures that Main.main() returns without crashing.
        Main.main(new String[]{});
    }

    @Test
    void testProgressLifecycleToCompleted() {
        // This test checks the deterministic lifecycle of a task: PENDING -> RUNNING -> ... -> COMPLETED
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest(
                "http://example.com/video",
                Main.Format.MP4,
                "video_output.mp4"
        );
        Main.Task task = downloader.enqueue(request);

        // After 1 tick, the task should be RUNNING with 0 progress.
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        // After 4 more ticks, progress should be 25, 50, 75, 100 and status should be COMPLETED.
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    void testCancellationFreezesProgressAndSafeNames() {
        // This test checks that cancellation freezes progress and safe naming collision handling.
        Main.Downloader downloader = new Main.Downloader();

        // Enqueue the first task with the desired name.
        Main.DownloadRequest request1 = new Main.DownloadRequest(
                "http://example.com/video1",
                Main.Format.MP4,
                "demo_file.mp4"
        );
        Main.Task task1 = downloader.enqueue(request1);

        // Enqueue the second task with the same desired name, which should result in a different name due to collisions.
        Main.DownloadRequest request2 = new Main.DownloadRequest(
                "http://example.com/video2",
                Main.Format.MP4,
                "demo_file.mp4"
        );
        Main.Task task2 = downloader.enqueue(request2);

        // Verify the normalized names are correct.
        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        // Start the first task (one tick), then cancel it at progress 25%.
        downloader.tick(); // Progress: 0 -> 25
        assertTrue(downloader.cancel(task1));

        // After canceling, progress should be 25% and status should be CANCELED.
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Subsequent ticks should not change progress or status of the canceled task.
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Verify the second task progresses correctly after the first task is canceled.
        assertEquals(Main.TaskStatus.PENDING, task2.getStatus());

        // Start the second task (one tick), then progress ticks to completion.
        downloader.tick(); // Progress: 0 -> 25
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());

        for (int i = 0; i < 4; i++) {
            downloader.tick(); // Progress: 25 -> 50 -> 75 -> 100
        }
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());
    }

    @Test
    void testUrlValidationRules() {
        // This test checks the URL validation functionality.
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://example.com/video"));
        assertTrue(Main.isValidUrl("http://example"));

        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("http:/"));
        assertFalse(Main.isValidUrl("http://")); // Empty host name is not valid
        assertFalse(Main.isValidUrl("http://example/video/path")); // Host-only URL considered valid with path
    }
}