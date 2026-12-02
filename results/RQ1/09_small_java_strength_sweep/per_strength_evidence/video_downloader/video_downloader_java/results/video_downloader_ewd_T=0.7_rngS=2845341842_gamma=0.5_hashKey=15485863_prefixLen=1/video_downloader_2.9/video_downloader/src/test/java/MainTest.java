import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    private Main.Downloader downloader;
    private Main.DownloadRequest request1;
    private Main.DownloadRequest request2;

    @BeforeEach
    public void setUp() {
        downloader = new Main.Downloader();
        request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo File");
        request2 = new Main.DownloadRequest("https://example.com", Main.Format.WEBM, "demo File");
    }

    @Test
    public void testMainEntryPoint_noCrash() {
        Main.main(new String[]{});
        // This test simply checks that the main method runs without crashing
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        Main.Task task = downloader.enqueue(request1);
        assertEquals(Main.TaskStatus.PENDING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // PENDING -> RUNNING at 0
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // Progress 25%
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(25, task.getProgress());

        downloader.tick(); // Progress 50%
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(50, task.getProgress());

        downloader.tick(); // Progress 75%
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(75, task.getProgress());

        downloader.tick(); // Progress 100%, COMPLETED
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        assertEquals(Main.TaskStatus.PENDING, task1.getStatus());
        assertEquals(Main.TaskStatus.PENDING, task2.getStatus());
        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.webm", task2.getOutputName());

        downloader.tick(); // task1 -> RUNNING at 0
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(Main.TaskStatus.PENDING, task2.getStatus());
        assertEquals(0, task1.getProgress());

        downloader.tick(); // task1 -> RUNNING at 25%
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(Main.TaskStatus.PENDING, task2.getStatus());
        assertEquals(25, task1.getProgress());

        downloader.cancel(task1); // task1 -> CANCELED at 25%, task1 stops progressing
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(Main.TaskStatus.PENDING, task2.getStatus());
        assertEquals(25, task1.getProgress());

        downloader.tick(); // task1 -> CANCELED (no change), task2 -> RUNNING at 0
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(25, task1.getProgress());
        assertEquals(0, task2.getProgress());

        downloader.tick(); // task1 -> CANCELED (no change), task2 -> RUNNING at 25%
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(25, task1.getProgress());
        assertEquals(25, task2.getProgress());

        downloader.tick(); // task1 -> CANCELED (no change), task2 -> RUNNING at 50%
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(25, task1.getProgress());
        assertEquals(50, task2.getProgress());

        downloader.tick(); // task1 -> CANCELED (no change), task2 -> RUNNING at 75%
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(25, task1.getProgress());
        assertEquals(75, task2.getProgress());

        downloader.tick(); // task1 -> CANCELED (no change), task2 -> COMPLETED at 100%
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(25, task1.getProgress());
        assertEquals(100, task2.getProgress());
    }

    @Test
    public void testUrlValidationRules() {
        assertEquals(true, Main.isValidUrl("https://example.com"));
        assertEquals(true, Main.isValidUrl("http://host"));
        assertEquals(false, Main.isValidUrl("ftp://example.com"));
        assertEquals(false, Main.isValidUrl("https:///"));
        assertEquals(false, Main.isValidUrl("http:"));
        assertEquals(false, Main.isValidUrl("http:/"));
        assertEquals(false, Main.isValidUrl("http://"));
        assertEquals(false, Main.isValidUrl("http://."));
        assertEquals(false, Main.isValidUrl("http://.."));

        assertThrows(IllegalArgumentException.class, () -> downloader.enqueue(new Main.DownloadRequest("invalid_url", Main.Format.MP4, "file")));
        assertThrows(IllegalArgumentException.class, () -> downloader.enqueue(new Main.DownloadRequest("ftp://example.com", Main.Format.WEBM, "file")));
        assertThrows(IllegalArgumentException.class, () -> downloader.enqueue(new Main.DownloadRequest("http:", Main.Format.MP4, "file")));
        assertThrows(IllegalArgumentException.class, () -> downloader.enqueue(new Main.DownloadRequest("http:/", Main.Format.WEBM, "file")));
        assertThrows(IllegalArgumentException.class, () -> downloader.enqueue(new Main.DownloadRequest("http://", Main.Format.MP4, "file")));
        assertThrows(IllegalArgumentException.class, () -> downloader.enqueue(new Main.DownloadRequest("http://.", Main.Format.WEBM, "file")));
        assertThrows(IllegalArgumentException.class, () -> downloader.enqueue(new Main.DownloadRequest("http://..", Main.Format.MP4, "file")));
    }
}