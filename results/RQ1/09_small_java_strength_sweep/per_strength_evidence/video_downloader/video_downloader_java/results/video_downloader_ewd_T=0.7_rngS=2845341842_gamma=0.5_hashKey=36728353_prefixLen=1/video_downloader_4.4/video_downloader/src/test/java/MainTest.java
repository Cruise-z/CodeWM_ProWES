import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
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
    }

    @Test
    void testProgressLifecycleToCompleted() {
        Main.DownloadRequest request = new Main.DownloadRequest(
                "https://example.com/video.mp4",
                Main.Format.MP4,
                "myVideo"
        );

        Main.Task task = downloader.enqueue(request);

        downloader.tick(); // Start
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // Progress to 25
        downloader.tick(); // Progress to 50
        downloader.tick(); // Progress to 75
        downloader.tick(); // Progress to 100
        assertEquals(100, task.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
    }

    @Test
    void testCancellationFreezesProgressAndSafeNames() {
        String urlBase = "https://example.com/clip.";
        String desiredOutputName = "Demo File";
        
        // First Task Enqueue
        Main.DownloadRequest request1 = new Main.DownloadRequest(
                urlBase + "mp4",
                Main.Format.MP4,
                desiredOutputName
        );

        Main.Task task1 = downloader.enqueue(request1);
        assertEquals("demo_file.mp4", task1.getOutputName());

        downloader.tick(); // Start
        downloader.tick(); // Progress to 25
        downloader.cancel(task1); // Cancel the task
        assertEquals(25, task1.getProgress());
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());

        // Second Task Enqueue (with same desired name)
        Main.DownloadRequest request2 = new Main.DownloadRequest(
                urlBase + "webm",
                Main.Format.WEBM,
                desiredOutputName
        );

        Main.Task task2 = downloader.enqueue(request2);
        assertEquals("demo_file_1.webm", task2.getOutputName());

        downloader.tick(); // Start
        downloader.tick(); // Progress to 25
        downloader.tick(); // Progress to 50
        downloader.tick(); // Progress to 75
        downloader.tick(); // Progress to 100
        assertEquals(100, task2.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());

        downloader.cancel(task2); // Cancel the second task (should have no effect now since it's COMPLETED)
        assertFalse(downloader.cancel(task2)); // Cancel should fail for a COMPLETED task
    }

    @Test
    void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com")); // Invalid scheme
        assertFalse(Main.isValidUrl("https:///"));         // Empty host

        Exception exception = assertThrows(
                IllegalArgumentException.class,
                () -> downloader.enqueue(new Main.DownloadRequest(
                        "ftp://example.com",
                        Main.Format.WEBM,
                        "outputName"
                ))
        );

        exception = assertThrows(
                IllegalArgumentException.class,
                () -> downloader.enqueue(new Main.DownloadRequest(
                        "https:///invalid_url",
                        Main.Format.WEBM,
                        "outputName"
                ))
        );
    }
}