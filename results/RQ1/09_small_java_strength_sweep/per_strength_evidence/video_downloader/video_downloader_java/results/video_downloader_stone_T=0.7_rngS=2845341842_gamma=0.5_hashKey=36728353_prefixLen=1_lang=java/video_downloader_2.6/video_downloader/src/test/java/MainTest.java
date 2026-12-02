import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    private Main.Downloader downloader;

    @BeforeEach
    public void setUp() {
        downloader = new Main.Downloader();
    }

    @Test
    public void testMainEntryPoint_noCrash() {
        Main.main(new String[]{});
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        Main.DownloadRequest request = new Main.DownloadRequest(
                "https://example.com/video", Main.Format.MP4, "myVideo"
        );

        Main.Task task = downloader.enqueue(request);

        downloader.tick(); // Transition from PENDING to RUNNING
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // Progress to 25%
        assertEquals(25, task.getProgress());

        downloader.tick(); // Progress to 50%
        assertEquals(50, task.getProgress());

        downloader.tick(); // Progress to 75%
        assertEquals(75, task.getProgress());

        downloader.tick(); // Progress to 100% and COMPLETED
        assertEquals(100, task.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.DownloadRequest request1 = new Main.DownloadRequest(
                "https://example.com/video", Main.Format.MP4, "demo file"
        );
        Main.DownloadRequest request2 = new Main.DownloadRequest(
                "https://example.com/another_video", Main.Format.MP4, "demo file"
        );

        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        downloader.tick(); // Start first task
        downloader.tick(); // Progress first task to 25%
        assertTrue(downloader.cancel(task1));
        assertEquals(25, task1.getProgress());
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());

        downloader.tick(); // No progress change on canceled task
        assertEquals(25, task1.getProgress());
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());

        downloader.tick(); // Start second task
        downloader.tick(); // Progress second task to 25%
        downloader.tick(); // Progress second task to 50%
        downloader.tick(); // Progress second task to 75%
        downloader.tick(); // Progress second task to 100% and COMPLETED
        assertEquals(100, task2.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());

        // Check safe naming
        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https://")); // Invalid due to empty host
        assertFalse(Main.isValidUrl("http:///")); // Invalid due to empty host
        assertFalse(Main.isValidUrl("http:example.com")); // Invalid due to missing //
        assertFalse(Main.isValidUrl("http//example.com")); // Invalid due to missing :
        assertFalse(Main.isValidUrl("http:example")); // Invalid due to missing //
        assertFalse(Main.isValidUrl("http:")); // Invalid due to empty host
    }

    @Test
    public void testEnqueueWithInvalidUrlThrowsException() {
        Main.DownloadRequest request = new Main.DownloadRequest(
                "ftp://example.com", Main.Format.WEBM, "invalid_url_video"
        );

        assertThrows(IllegalArgumentException.class, () -> {
            downloader.enqueue(request);
        });
    }
}