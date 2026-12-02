import org.junit.jupiter.api.Test;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This test checks that Main.main() returns without throwing any exceptions
        Main.main(new String[]{});
        // No exception is expected, so if we reach here, the test passes
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        // Setup: Create a downloader and enqueue a task
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("https://example.com/video", Main.Format.MP4, "demo_file");
        Main.Task task = downloader.enqueue(request);

        // Act & Assert: After 1 tick, the task should be RUNNING at progress 0
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        // Act & Assert: After 5 total ticks, the task should be COMPLETED at progress 100
        for (int i = 1; i <= 4; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        // Setup: Create a downloader and enqueue two tasks with the same desired name
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request1 = new Main.DownloadRequest("https://example.com/video1", Main.Format.MP4, "demo_file");
        Main.DownloadRequest request2 = new Main.DownloadRequest("https://example.com/video2", Main.Format.MP4, "demo_file");
        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        // Act & Assert: Normalize output names, they should be 'demo_file.mp4' and 'demo_file_1.mp4'
        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        // Act & Assert: After 2 ticks, the first task should be CANCELED at progress 25
        downloader.tick(); // Start first task
        downloader.tick(); // Progress to 25%
        assertTrue(downloader.cancel(task1));
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Act & Assert: Subsequent ticks should not increase the progress of the canceled task
        downloader.tick();
        downloader.tick();
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Act & Assert: The second task should start and progress normally
        downloader.tick(); // Start second task
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        downloader.tick(); // Progress to 25%
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(25, task2.getProgress());

        downloader.tick(); // Progress to 50%
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(50, task2.getProgress());

        downloader.tick(); // Progress to 75%
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(75, task2.getProgress());

        downloader.tick(); // Progress to 100%, task completed
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());
    }

    @Test
    public void testUrlValidationRules() {
        // Act & Assert: Validate various URLs
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///"));
        assertFalse(Main.isValidUrl("http://")); // Invalid as host is empty
    }
}