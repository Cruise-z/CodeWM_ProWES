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
        // If the main method returns without crashing, this test passes.
    }

    @Test
    void testProgressLifecycleToCompleted() {
        Main.DownloadRequest request = new Main.DownloadRequest(
                "https://example.com",
                Main.Format.MP4,
                "demo_file");
        Main.Task task = downloader.enqueue(request);

        downloader.tick(); // Start running the task (RUNNING, progress 0)
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // Progress to 25
        downloader.tick(); // Progress to 50
        downloader.tick(); // Progress to 75
        downloader.tick(); // Progress to 100, task completes

        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
        assertEquals("demo_file.mp4", task.getOutputName());
    }

    @Test
    void testCancellationFreezesProgressAndSafeNames() {
        Main.DownloadRequest request1 = new Main.DownloadRequest(
                "https://example.com",
                Main.Format.MP4,
                "Demo file!");
        Main.DownloadRequest request2 = new Main.DownloadRequest(
                "https://example.org",
                Main.Format.WEBM,
                "Demo file!");
        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        downloader.tick(); // Start running the task (RUNNING, progress 0)
        downloader.tick(); // Progress to 25
        downloader.cancel(task1); // Cancel the task (CANCELED, progress 25)

        downloader.tick(); // Start running the second task (RUNNING, progress 0)
        downloader.tick(); // Progress to 25
        downloader.tick(); // Progress to 50
        downloader.tick(); // Progress to 75
        downloader.tick(); // Progress to 100, task completes

        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());
        assertEquals("demo_file.mp4", task1.getOutputName());

        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());
        assertEquals("demo_file_1.webm", task2.getOutputName());
    }

    @Test
    void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));

        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///"));
        assertFalse(Main.isValidUrl("http:///"));
        assertFalse(Main.isValidUrl("http:example.com"));
        assertFalse(Main.isValidUrl("https:example.org"));
        assertFalse(Main.isValidUrl("http"));
        assertFalse(Main.isValidUrl("https"));
        assertFalse(Main.isValidUrl(""));
    }
}