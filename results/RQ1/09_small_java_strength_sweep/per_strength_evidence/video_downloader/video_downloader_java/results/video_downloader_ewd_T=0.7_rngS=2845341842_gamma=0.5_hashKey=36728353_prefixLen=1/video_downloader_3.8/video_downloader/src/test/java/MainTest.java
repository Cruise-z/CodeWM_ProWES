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
        // If the program reaches here without crashing, the test passes.
    }

    @Test
    void testProgressLifecycleToCompleted() {
        Main.DownloadRequest request = new Main.DownloadRequest(
                "https://example.com",
                Main.Format.MP4,
                "video"
        );

        Main.Task task = downloader.enqueue(request);

        downloader.tick(); // Start running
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
                "https://example.com",
                Main.Format.MP4,
                "Demo file"
        );

        Main.DownloadRequest request2 = new Main.DownloadRequest(
                "https://example.com",
                Main.Format.MP4,
                "Demo file"
        );

        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        downloader.tick(); // Start running the first task
        downloader.tick(); // Progress to 25
        downloader.cancel(task1); // Cancel the first task

        downloader.tick(); // First task remains at 25
        downloader.tick(); // First task remains at 25
        downloader.tick(); // First task remains at 25
        downloader.tick(); // First task remains at 25
        downloader.tick(); // First task remains at 25
        downloader.tick(); // Start running the second task

        downloader.tick(); // Progress to 25
        downloader.tick(); // Progress to 50
        downloader.tick(); // Progress to 75
        downloader.tick(); // Progress to 100
        assertEquals(25, task1.getProgress());
        assertEquals(100, task2.getProgress());
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());

        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());
    }

    @Test
    void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https://"));
        assertFalse(Main.isValidUrl("http:///"));
        assertFalse(Main.isValidUrl("http"));
        assertFalse(Main.isValidUrl(""));
        assertFalse(Main.isValidUrl(null));
    }
}