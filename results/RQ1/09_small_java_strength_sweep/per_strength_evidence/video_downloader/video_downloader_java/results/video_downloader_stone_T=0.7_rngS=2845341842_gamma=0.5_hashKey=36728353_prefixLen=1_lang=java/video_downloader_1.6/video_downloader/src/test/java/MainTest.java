import org.junit.jupiter.api.Test;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        Main.main(new String[]{});
        // Main.main should return normally without throwing and without persistent global state.
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest(
                "http://example.com/video",
                Main.Format.MP4,
                "demo_video.mp4"
        );
        Main.Task task = downloader.enqueue(request);

        downloader.tick(); // First tick: PENDING -> RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // Second tick: progress 25
        downloader.tick(); // Third tick: progress 50
        downloader.tick(); // Fourth tick: progress 75
        downloader.tick(); // Fifth tick: progress 100, status COMPLETED

        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.Downloader downloader = new Main.Downloader();

        // Enqueue first task
        Main.DownloadRequest request1 = new Main.DownloadRequest(
                "http://example.com/video1",
                Main.Format.MP4,
                "demo_file.mp4"
        );
        Main.Task task1 = downloader.enqueue(request1);

        // Enqueue second task with the same desired name
        Main.DownloadRequest request2 = new Main.DownloadRequest(
                "http://example.com/video2",
                Main.Format.MP4,
                "demo_file.mp4"
        );
        Main.Task task2 = downloader.enqueue(request2);

        // Check safe naming collision handling
        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        downloader.tick(); // Start first task: PENDING -> RUNNING at progress 0
        downloader.tick(); // Progress 25
        assertTrue(downloader.cancel(task1)); // Cancel first task

        // Subsequent ticks do not increase progress; status remains CANCELED and progress remains 25
        downloader.tick();
        downloader.tick();

        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Next PENDING task can start
        downloader.tick(); // Start second task: PENDING -> RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        downloader.tick(); // Progress 25
        downloader.tick(); // Progress 50
        downloader.tick(); // Progress 75
        downloader.tick(); // Progress 100, status COMPLETED

        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///"));
        assertFalse(Main.isValidUrl("http://")); // Invalid, host is empty
    }
}