import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import java.util.Locale;

class MainTest {

    @Test
    void testMainEntryPoint_noCrash() {
        // This test ensures that Main.main() returns without throwing any exceptions.
        Main.main(new String[]{});
    }

    @Test
    void testProgressLifecycleToCompleted() {
        // This test checks the lifecycle of a task from PENDING to RUNNING to COMPLETED.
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

        // After 4 more ticks, the task should be COMPLETED with 100 progress.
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

        // Enqueue the first task.
        Main.DownloadRequest firstRequest = new Main.DownloadRequest(
                "http://example.com/video1",
                Main.Format.MP4,
                "demo_file.mp4"
        );
        Main.Task firstTask = downloader.enqueue(firstRequest);

        // Enqueue the second task with the same name and format.
        Main.DownloadRequest secondRequest = new Main.DownloadRequest(
                "http://example.com/video2",
                Main.Format.MP4,
                "demo_file.mp4"
        );
        Main.Task secondTask = downloader.enqueue(secondRequest);

        // Verify the normalized names are correct.
        assertEquals("demo_file.mp4", firstTask.getOutputName());
        assertEquals("demo_file_1.mp4", secondTask.getOutputName());

        // Start the first task.
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, firstTask.getStatus());

        // Cancel the first task after reaching progress 25%.
        for (int i = 0; i < 1; i++) {
            downloader.tick();
        }
        assertTrue(downloader.cancel(firstTask));
        assertEquals(Main.TaskStatus.CANCELED, firstTask.getStatus());
        assertEquals(25, firstTask.getProgress());

        // Subsequent ticks should not change the progress of the canceled task.
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.CANCELED, firstTask.getStatus());
        assertEquals(25, firstTask.getProgress());

        // The second task should now start running.
        assertEquals(Main.TaskStatus.RUNNING, secondTask.getStatus());
        assertEquals(0, secondTask.getProgress());

        // Complete the second task.
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.COMPLETED, secondTask.getStatus());
        assertEquals(100, secondTask.getProgress());
    }

    @Test
    void testUrlValidationRules() {
        // This test checks the URL validation rules.
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///"));
        assertFalse(Main.isValidUrl(""));
        assertFalse(Main.isValidUrl(null));
    }
}