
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
        downloader = new Main.Downloader();
    }

    @Test
    public void testMainEntryPoint_noCrash() {
        Main.main(new String[]{}); // This should return without any issues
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

        // Start task with first tick
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        // Progress to completion
        for (int i = 0; i < 4; i++) {
            downloader.tick();
            assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        }
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.DownloadRequest firstRequest = new Main.DownloadRequest(
                "http://example.com/video1",
                Main.Format.MP4,
                "demo_file.mp4"
        );
        Main.DownloadRequest secondRequest = new Main.DownloadRequest(
                "http://example.com/video2",
                Main.Format.MP4,
                "demo_file.mp4"
        );

        Main.Task firstTask = downloader.enqueue(firstRequest);
        Main.Task secondTask = downloader.enqueue(secondRequest);

        assertEquals("demo_file.mp4", firstTask.getOutputName());
        assertEquals("demo_file_1.mp4", secondTask.getOutputName());

        // Start first task with first tick
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, firstTask.getStatus());

        // Progress first task partially and cancel it
        for (int i = 0; i < 1; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.RUNNING, firstTask.getStatus());
        assertEquals(25, firstTask.getProgress());

        assertTrue(downloader.cancel(firstTask));
        assertEquals(Main.TaskStatus.CANCELED, firstTask.getStatus());

        // Ensure the canceled progress is frozen
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.CANCELED, firstTask.getStatus());
        assertEquals(25, firstTask.getProgress());

        // Ensure the second task starts properly
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.COMPLETED, secondTask.getStatus());
        assertEquals(100, secondTask.getProgress());
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https://"));  // Host is required to be non-empty
    }
}