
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
        Main.main(new String[]{}); // This should return without crashing.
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

        // Advance task 25% and cancel it
        downloader.tick(); // 25%
        assertTrue(downloader.cancel(firstTask));
        assertEquals(Main.TaskStatus.CANCELED, firstTask.getStatus());
        assertEquals(25, firstTask.getProgress());

        // Ensure first task remains cancelled after additional ticks
        for (int i = 0; i < 4; i++) {
            downloader.tick();
            assertEquals(Main.TaskStatus.CANCELED, firstTask.getStatus());
            assertEquals(25, firstTask.getProgress());
        }

        // Ensure the second task starts and completes properly
        assertEquals(Main.TaskStatus.PENDING, secondTask.getStatus());

        // Start second task with first tick
        downloader.tick(); // Start second task

        // Progress second task to completion
        for (int i = 0; i < 4; i++) {
            downloader.tick(); // 25%, 50%, 75%, 100%
        }
        assertEquals(Main.TaskStatus.COMPLETED, secondTask.getStatus());
        assertEquals(100, secondTask.getProgress());
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https://"));  // Host is required
        assertFalse(Main.isValidUrl("http:example"));  // Scheme must include //
    }
}