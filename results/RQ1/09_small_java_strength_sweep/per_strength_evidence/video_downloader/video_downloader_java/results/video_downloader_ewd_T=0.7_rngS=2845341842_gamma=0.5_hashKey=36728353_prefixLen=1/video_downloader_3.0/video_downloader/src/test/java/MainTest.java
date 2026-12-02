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
        // If the main method returns without throwing an exception, the test passes.
    }

    @Test
    void testProgressLifecycleToCompleted() {
        Main.DownloadRequest request = new Main.DownloadRequest(
                "https://example.com",
                Main.Format.MP4,
                "demo.mp4"
        );

        Main.Task task = downloader.enqueue(request);

        downloader.tick(); // PENDING -> RUNNING
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // RUNNING -> 25%
        assertEquals(25, task.getProgress());

        downloader.tick(); // RUNNING -> 50%
        assertEquals(50, task.getProgress());

        downloader.tick(); // RUNNING -> 75%
        assertEquals(75, task.getProgress());

        downloader.tick(); // RUNNING -> 100%, COMPLETED
        assertEquals(100, task.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
    }

    @Test
    void testCancellationFreezesProgressAndSafeNames() {
        Main.DownloadRequest request1 = new Main.DownloadRequest(
                "https://example.com",
                Main.Format.MP4,
                "Demo file.mp4"
        );

        Main.DownloadRequest request2 = new Main.DownloadRequest(
                "https://example.com",
                Main.Format.MP4,
                "Demo file.mp4"
        );

        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        downloader.tick(); // PENDING -> RUNNING
        downloader.tick(); // RUNNING -> 25%

        boolean canceled = downloader.cancel(task1); // Cancel the task
        assertTrue(canceled);
        assertEquals(25, task1.getProgress());
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());

        downloader.tick(); // No effect on canceled task
        assertEquals(25, task1.getProgress());

        downloader.tick(); // PENDING -> RUNNING for task2
        downloader.tick(); // RUNNING -> 25% for task2
        downloader.tick(); // RUNNING -> 50% for task2
        downloader.tick(); // RUNNING -> 75% for task2

        downloader.tick(); // RUNNING -> 100%, COMPLETED for task2
        assertEquals(100, task2.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());

        // Check output names
        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());
    }

    @Test
    void testUrlValidationRules() {
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///"));
        assertFalse(Main.isValidUrl("http://"));

        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host/path/to/resource"));

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.DownloadRequest request = new Main.DownloadRequest(
                    "ftp://example.com",
                    Main.Format.WEBM,
                    "output.webm"
            );
            downloader.enqueue(request);
        });

        assertEquals("Invalid URL", exception.getMessage());
    }
}