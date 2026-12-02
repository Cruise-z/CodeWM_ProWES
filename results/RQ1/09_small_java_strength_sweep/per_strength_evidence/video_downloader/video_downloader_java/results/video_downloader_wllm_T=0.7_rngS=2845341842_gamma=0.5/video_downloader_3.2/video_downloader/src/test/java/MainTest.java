
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import java.util.Locale;

class MainTest {

    @Test
    void testMainEntryPoint_noCrash() {
        // This test ensures that Main.main() returns without throwing any exception.
        Main.main(new String[]{});
    }

    @Test
    void testProgressLifecycleToCompleted() {
        // This test checks the lifecycle of a task from PENDING to RUNNING, then COMPLETED over several ticks.
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest(
                "http://example.com/video",
                Main.Format.MP4,
                "video_output.mp4"
        );
        Main.Task task = downloader.enqueue(request);

        assertEquals(Main.TaskStatus.PENDING, task.getStatus());
        assertEquals(0, task.getProgress());

        // Advance the queue to RUNNING
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        // Progress to 25
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(25, task.getProgress());

        // Progress to 50
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(50, task.getProgress());

        // Progress to 75
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(75, task.getProgress());

        // Progress to 100 and become COMPLETED
        downloader.tick();
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    void testCancellationFreezesProgressAndSafeNames() {
        // This test checks that canceling a task freezes its progress and handles output naming collisions.
        Main.Downloader downloader = new Main.Downloader();

        // Enqueue first task with desired name "demo_file.mp4"
        Main.DownloadRequest firstRequest = new Main.DownloadRequest(
                "http://example.com/video1",
                Main.Format.MP4,
                "Demo_File"
        );
        Main.Task firstTask = downloader.enqueue(firstRequest);
        assertEquals("demo_file.mp4", firstTask.getOutputName());

        // Enqueue second task with the same desired name, expect "demo_file_1.mp4"
        Main.DownloadRequest secondRequest = new Main.DownloadRequest(
                "http://example.com/video2",
                Main.Format.MP4,
                "Demo_File"
        );
        Main.Task secondTask = downloader.enqueue(secondRequest);
        assertEquals("demo_file_1.mp4", secondTask.getOutputName());

        // Start first task
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, firstTask.getStatus());
        assertEquals(0, firstTask.getProgress());

        // Progress first task to 25
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, firstTask.getStatus());
        assertEquals(25, firstTask.getProgress());

        // Cancel first task
        assertTrue(downloader.cancel(firstTask));
        assertEquals(Main.TaskStatus.CANCELED, firstTask.getStatus());
        assertEquals(25, firstTask.getProgress()); // Progress frozen

        // Start second task
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, secondTask.getStatus());
        assertEquals(0, secondTask.getProgress());

        // Progress second task to 25
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, secondTask.getStatus());
        assertEquals(25, secondTask.getProgress());

        // Progress second task to 50
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, secondTask.getStatus());
        assertEquals(50, secondTask.getProgress());

        // Progress second task to 75
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, secondTask.getStatus());
        assertEquals(75, secondTask.getProgress());

        // Progress second task to 100 and become COMPLETED
        downloader.tick();
        assertEquals(Main.TaskStatus.COMPLETED, secondTask.getStatus());
        assertEquals(100, secondTask.getProgress());
    }

    @Test
    void testUrlValidationRules() {
        // This test checks the URL validation functionality.
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https://"));  // Host is empty
        assertFalse(Main.isValidUrl("http:/invalid"));  // Scheme is incomplete
        assertFalse(Main.isValidUrl("http:missinghost"));  // Host is missing
        assertFalse(Main.isValidUrl("http:missing//host"));  // Host is malformed
    }
}