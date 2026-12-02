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
        Main.main(new String[0]);
        // The main method should return normally without any exceptions or side effects.
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "video.mp4");
        Main.Task task = downloader.enqueue(request);

        assertEquals(Main.TaskStatus.PENDING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // PENDING -> RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // Progress to 25
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(25, task.getProgress());

        downloader.tick(); // Progress to 50
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(50, task.getProgress());

        downloader.tick(); // Progress to 75
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(75, task.getProgress());

        downloader.tick(); // Progress to 100, COMPLETED
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo File");
        Main.Task task1 = downloader.enqueue(request1);

        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo File");
        Main.Task task2 = downloader.enqueue(request2);

        assertEquals(Main.TaskStatus.PENDING, task1.getStatus());
        assertEquals(Main.TaskStatus.PENDING, task2.getStatus());
        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        downloader.tick(); // PENDING -> RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());

        downloader.tick(); // Progress task1 to 25
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(25, task1.getProgress());

        assertTrue(downloader.cancel(task1));
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        downloader.tick(); // task1 remains canceled, task2 starts
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        downloader.tick(); // Progress task2 to 25
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(25, task2.getProgress());

        downloader.tick(); // Progress task2 to 50
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(50, task2.getProgress());

        downloader.tick(); // Progress task2 to 75
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(75, task2.getProgress());

        downloader.tick(); // Progress task2 to 100, COMPLETED
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(25, task1.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:/"));
        assertFalse(Main.isValidUrl("https://"));  // invalid as per the rule that host is required
        assertFalse(Main.isValidUrl("htp://example.com"));
        assertFalse(Main.isValidUrl("http:example.com"));
        assertFalse(Main.isValidUrl("justtext"));

        assertThrows(IllegalArgumentException.class, () -> {
            Main.DownloadRequest request = new Main.DownloadRequest("invalid_url_format", Main.Format.WEBM, "file");
            downloader.enqueue(request);
        });
    }
}