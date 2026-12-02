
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
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest(
                "http://example.com/video",
                Main.Format.MP4,
                "video"
        );
        Main.Task task = downloader.enqueue(request);

        // After 1 tick: task should be RUNNING with 0% progress.
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        // After 2 ticks: task should be 25% complete.
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(25, task.getProgress());

        // After 3 ticks: task should be 50% complete.
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(50, task.getProgress());

        // After 4 ticks: task should be 75% complete.
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(75, task.getProgress());

        // After 5 ticks: task should be COMPLETED.
        downloader.tick();
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    void testCancellationFreezesProgressAndSafeNames() {
        Main.Downloader downloader = new Main.Downloader();

        // Enqueue first task with desired name "Demo_File"
        Main.DownloadRequest firstRequest = new Main.DownloadRequest(
                "http://example.com/video1",
                Main.Format.MP4,
                "Demo_File"
        );
        Main.Task firstTask = downloader.enqueue(firstRequest);
        assertEquals("demo_file.mp4", firstTask.getOutputName());

        // Enqueue second task with the same desired name "Demo_File"
        Main.DownloadRequest secondRequest = new Main.DownloadRequest(
                "http://example.com/video2",
                Main.Format.MP4,
                "Demo_File"
        );
        Main.Task secondTask = downloader.enqueue(secondRequest);
        assertEquals("demo_file_1.mp4", secondTask.getOutputName());

        // After 2 ticks on first task: task should be canceled at progress 25%.
        downloader.tick(); // Start task (RUNNING)
        downloader.tick(); // Progress to 25%
        assertTrue(downloader.cancel(firstTask));

        // Subsequent ticks on cancelled task should freeze progress.
        for (int i = 0; i < 4; i++) {
            downloader.tick(); // Progress would normally go up, but task is canceled
        }
        assertEquals(Main.TaskStatus.CANCELED, firstTask.getStatus());
        assertEquals(25, firstTask.getProgress());

        // Subsequent tasks continue normally from 0.
        for (int i = 0; i < 4; i++) {
            downloader.tick(); // Progress second task normally to completion
        }
        assertEquals(Main.TaskStatus.COMPLETED, secondTask.getStatus());
        assertEquals(100, secondTask.getProgress());
    }

    @Test
    void testUrlValidationRules() {
        // Validate various URLs
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://example.com"));
        assertTrue(Main.isValidUrl("http://example.com/video"));
        assertTrue(Main.isValidUrl("http://example.com/video/path/segment?query=true"));

        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("http:/invalid/missing/host.com"));
        assertFalse(Main.isValidUrl(""));
        assertFalse(Main.isValidUrl("http://"));
        assertFalse(Main.isValidUrl("http://example..com"));
        assertFalse(Main.isValidUrl("http://example..com/path"));  
    }
}