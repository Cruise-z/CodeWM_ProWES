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
        // No exception is thrown, and no IO is performed.
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        Main.DownloadRequest request = new Main.DownloadRequest(
                "https://example.com/video", Main.Format.MP4, "myVideo.mp4");
        Main.Task task = downloader.enqueue(request);

        downloader.tick(); // Transition PENDING to RUNNING
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // Progress to 25
        downloader.tick(); // Progress to 50
        downloader.tick(); // Progress to 75
        downloader.tick(); // Progress to 100

        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.DownloadRequest request1 = new Main.DownloadRequest(
                "https://example.com/video", Main.Format.MP4, "demo_file");
        Main.DownloadRequest request2 = new Main.DownloadRequest(
                "https://example.com/another_video", Main.Format.MP4, "demo_file");

        Main.Task task1 = downloader.enqueue(request1);
        downloader.enqueue(request2);

        downloader.tick(); // Start first task
        downloader.tick(); // Progress to 25
        assertTrue(downloader.cancel(task1));

        downloader.tick(); // No progress change for task1
        downloader.tick(); // No progress change for task1
        downloader.tick(); // No progress change for task1

        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        downloader.tick(); // Start second task
        downloader.tick(); // Progress to 25
        downloader.tick(); // Progress to 50
        downloader.tick(); // Progress to 75
        downloader.tick(); // Progress to 100

        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", downloader.tasks.get(1).getOutputName());
        assertEquals(Main.TaskStatus.RUNNING, downloader.tasks.get(1).getStatus());
        assertEquals(100, downloader.tasks.get(1).getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, downloader.tasks.get(1).getStatus());
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https://"));

        assertThrows(IllegalArgumentException.class, () -> {
            downloader.enqueue(new Main.DownloadRequest(
                    "ftp://example.com/video", Main.Format.WEBM, "video.webm"));
        });

        assertThrows(IllegalArgumentException.class, () -> {
            downloader.enqueue(new Main.DownloadRequest(
                    "https://", Main.Format.WEBM, "video.webm"));
        });

        downloader.enqueue(new Main.DownloadRequest(
                "https://example.com/video", Main.Format.WEBM, "video.webm"));
        downloader.enqueue(new Main.DownloadRequest(
                "http://another-host/path", Main.Format.WEBM, "another_video"));
    }
}