import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    private Main.Downloader downloader;

    @BeforeEach
    public void setUp() {
        downloader = new Main.Downloader();
    }

    @Test
    public void testMainEntryPoint_noCrash() {
        Main.main(new String[]{});
        // If this method returns without throwing, the test passes.
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        Main.DownloadRequest request = new Main.DownloadRequest(
                "https://example.com/video", Main.Format.MP4, "myVideo"
        );
        Main.Task task = downloader.enqueue(request);

        downloader.tick(); // Start the task (RUNNING)
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // Progress to 25
        downloader.tick(); // Progress to 50
        downloader.tick(); // Progress to 75
        downloader.tick(); // Progress to 100 (COMPLETED)

        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
        assertEquals("myvideo.mp4", task.getOutputName());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.DownloadRequest request1 = new Main.DownloadRequest(
                "https://example.com/video1", Main.Format.MP4, "demo_file"
        );
        Main.DownloadRequest request2 = new Main.DownloadRequest(
                "https://example.com/video2", Main.Format.MP4, "demo_file"
        );

        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        downloader.tick(); // Start the first task (RUNNING)
        downloader.tick(); // Progress to 25 (CANCEL)

        assertTrue(downloader.cancel(task1));
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());
        assertEquals("demo_file.mp4", task1.getOutputName());

        downloader.tick(); // No effect on canceled task
        downloader.tick(); // No effect on canceled task

        downloader.tick(); // Start the second task (RUNNING)
        downloader.tick(); // Progress to 25
        downloader.tick(); // Progress to 50
        downloader.tick(); // Progress to 75
        downloader.tick(); // Progress to 100 (COMPLETED)

        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());
        assertEquals("demo_file_1.mp4", task2.getOutputName());
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));

        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///"));
        assertFalse(Main.isValidUrl("http:///"));
        assertFalse(Main.isValidUrl("http:example.com"));
        assertFalse(Main.isValidUrl("https:example.com"));
        assertFalse(Main.isValidUrl("http://"));
        assertFalse(Main.isValidUrl("https://"));

        // Validating enqueue with invalid URL should throw IllegalArgumentException
        Main.DownloadRequest invalidRequest = new Main.DownloadRequest(
                "ftp://example.com", Main.Format.WEBM, "invalidVideo"
        );

        assertThrows(IllegalArgumentException.class, () -> {
            downloader.enqueue(invalidRequest);
        });
    }
}