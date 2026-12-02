import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    private Main.Downloader downloader;

    @BeforeEach
    void setUp() {
        downloader = new Main.Downloader();
    }

    @Test
    void testMainEntryPoint_noCrash() {
        Main.main(new String[]{});
        // If the test method is called, it means the application has returned normally without crashing.
    }

    @Test
    void testProgressLifecycleToCompleted() {
        Main.DownloadRequest request = new Main.DownloadRequest(
                "https://example.com/video.mp4",
                Main.Format.MP4,
                "myVideo"
        );

        Main.Task task = downloader.enqueue(request);

        downloader.tick(); // First tick starts task
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // Progress to 25
        assertEquals(25, task.getProgress());

        downloader.tick(); // Progress to 50
        assertEquals(50, task.getProgress());

        downloader.tick(); // Progress to 75
        assertEquals(75, task.getProgress());

        downloader.tick(); // Progress to 100
        assertEquals(100, task.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
    }

    @Test
    void testCancellationFreezesProgressAndSafeNames() {
        Main.DownloadRequest request1 = new Main.DownloadRequest(
                "https://example.com/video.mp4",
                Main.Format.MP4,
                "Demo file  1"
        );

        Main.DownloadRequest request2 = new Main.DownloadRequest(
                "https://example.com/video.mp4",
                Main.Format.MP4,
                "Demo file  1"
        );

        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        downloader.tick(); // First tick starts task1
        downloader.tick(); // Progress task1 to 25
        downloader.cancel(task1); // Cancel task1 at 25%

        downloader.tick(); // task2 should start running
        downloader.tick(); // Progress task2 to 25
        downloader.tick(); // Progress task2 to 50
        downloader.tick(); // Progress task2 to 75
        downloader.tick(); // Progress task2 to 100
        assertEquals(100, task2.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());

        assertEquals("demo_file_1.mp4", task2.getOutputName());
        assertEquals("demo_file_1_1.mp4", task1.getOutputName());

        assertFalse(downloader.cancel(task1)); // Already canceled
        assertEquals(25, task1.getProgress());
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
    }

    @Test
    void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));

        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///"));
        assertFalse(Main.isValidUrl("http://"));

        Exception exception = assertThrows(
                IllegalArgumentException.class,
                () -> {
                    downloader.enqueue(new Main.DownloadRequest(
                            "ftp://example.com",
                            Main.Format.WEBM,
                            "myVideo"
                    ));
                }
        );

        exception = assertThrows(
                IllegalArgumentException.class,
                () -> {
                    downloader.enqueue(new Main.DownloadRequest(
                            "https://",
                            Main.Format.WEBM,
                            "myVideo"
                    ));
                }
        );

        exception = assertThrows(
                IllegalArgumentException.class,
                () -> {
                    downloader.enqueue(new Main.DownloadRequest(
                            "http://",
                            Main.Format.WEBM,
                            "myVideo"
                    ));
                }
        );
    }
}