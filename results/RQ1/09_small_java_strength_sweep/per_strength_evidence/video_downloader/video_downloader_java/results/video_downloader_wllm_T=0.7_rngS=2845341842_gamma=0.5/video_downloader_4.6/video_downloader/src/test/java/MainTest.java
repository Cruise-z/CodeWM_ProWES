
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {
    private Main.Downloader downloader;

    @BeforeEach
    public void setUp() {
        this.downloader = new Main.Downloader();
    }

    @Test
    public void testMainEntryPoint_noCrash() {
        Main.main(new String[]{});
        // If we reach here, Main.main returned normally without crashing.
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        Main.DownloadRequest request = new Main.DownloadRequest(
                "http://example.com/video",
                Main.Format.MP4,
                "video_output.mp4"
        );

        Main.Task task = downloader.enqueue(request);

        assertEquals(Main.TaskStatus.PENDING, task.getStatus());

        // Advance the queue to start running the task (one tick)
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());

        // Progress to completion (four more ticks, total five)
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus(), "After five ticks, status is COMPLETED and progress is 100");
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.DownloadRequest request1 = new Main.DownloadRequest(
                "http://example.com/video1",
                Main.Format.MP4,
                "Demo_File"
        );

        Main.DownloadRequest request2 = new Main.DownloadRequest(
                "http://example.com/video2",
                Main.Format.MP4,
                "Demo_File"
        );

        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        // Normalize names are checked here: demo_file.mp4 and demo_file_1.mp4
        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        // Start first task (one tick)
        downloader.tick();

        // Progress first task (one tick)
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus(), "First task should be in RUNNING status after the second tick");

        // Cancel the first task (task status changes to CANCELED)
        assertTrue(downloader.cancel(task1), "Cancellation should be successful");
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus(), "First task should be in CANCELED state");
        assertEquals(25, task1.getProgress(), "Progress should be 25 after cancelling the running task");

        // Check that the canceled progress does not change on subsequent ticks
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus(), "First task should remain in CANCELED state");
        assertEquals(25, task1.getProgress(), "Progress should remain at 25 after subsequent ticks on cancelled task");

        // Start second task (one tick)
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus(), "Second task should be in RUNNING status after the fifth tick");

        // Progress second task (four more ticks, total five)
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus(), "After five more ticks, status is COMPLETED and progress is 100");
        assertEquals(100, task2.getProgress());
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https://"));  // This should be considered invalid because the host component cannot be empty
        assertFalse(Main.isValidUrl("http:/invalid"));  // This should be considered invalid because the scheme separator should be '//'
        assertFalse(Main.isValidUrl("http:invalid"));  // This should be considered invalid because the scheme separator should be '//'
        assertFalse(Main.isValidUrl("invalid://example.com"));  // This should be considered invalid because the scheme must be http/https
        assertFalse(Main.isValidUrl("http:/"));
        assertFalse(Main.isValidUrl("http:"));
        assertFalse(Main.isValidUrl(""));
        assertFalse(Main.isValidUrl("http//host"));  // This should be considered invalid because the scheme separator should be '//'
    }
}