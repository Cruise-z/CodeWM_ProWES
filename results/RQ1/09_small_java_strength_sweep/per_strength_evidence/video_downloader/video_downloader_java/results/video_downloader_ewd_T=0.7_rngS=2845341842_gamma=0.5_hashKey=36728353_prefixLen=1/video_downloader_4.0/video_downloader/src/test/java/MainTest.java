import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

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
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "myVideo");
        Main.Task task = downloader.enqueue(request);

        downloader.tick(); // Transition PENDING -> RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // Progress -> 25
        downloader.tick(); // Progress -> 50
        downloader.tick(); // Progress -> 75
        downloader.tick(); // Progress -> 100
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    void testCancellationFreezesProgressAndSafeNames() {
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com/first", Main.Format.WEBM, "Demo file!");
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com/second", Main.Format.WEBM, "Demo file!");
        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        downloader.tick(); // Transition PENDING -> RUNNING at progress 0
        downloader.tick(); // Progress -> 25
        assertTrue(downloader.cancel(task1));
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        downloader.tick(); // Start second task PENDING -> RUNNING at progress 0
        downloader.tick(); // Progress -> 25
        downloader.tick(); // Progress -> 50
        downloader.tick(); // Progress -> 75
        downloader.tick(); // Progress -> 100
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());

        assertEquals("demo_file.webm", task1.getOutputName());
        assertEquals("demo_file_1.webm", task2.getOutputName());
    }

    @Test
    void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://example.com/path/to/resource?query=string#fragment"));
        assertTrue(Main.isValidUrl("http://example.com/"));

        assertTrue(!Main.isValidUrl("ftp://example.com")); // Invalid scheme
        assertTrue(!Main.isValidUrl("https:///"));         // Empty host
    }
}