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
        request1 = new Main.DownloadRequest("http://example.com/video1", Main.Format.MP4, "demo_file.mp4");
        request2 = new Main.DownloadRequest("http://example.com/video2", Main.Format.WEBM, "demo_file.webm");
    }

    @Test
    public void testMainEntryPoint_noCrash() {
        Main.main(new String[]{});
        // This test simply checks that the main method completes without throwing any exceptions.
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        Main.Task task = downloader.enqueue(request1);
        assertEquals(Main.TaskStatus.PENDING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // First tick: PENDING -> RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // Second tick: RUNNING at progress 25
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(25, task.getProgress());

        downloader.tick(); // Third tick: RUNNING at progress 50
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(50, task.getProgress());

        downloader.tick(); // Fourth tick: RUNNING at progress 75
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(75, task.getProgress());

        downloader.tick(); // Fifth tick: RUNNING at progress 100 -> COMPLETED
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request1); // Same desired name should get a different name due to collision

        assertEquals(Main.TaskStatus.PENDING, task1.getStatus());
        assertEquals(Main.TaskStatus.PENDING, task2.getStatus());
        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        downloader.tick(); // First tick: PENDING -> RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());

        downloader.tick(); // Second tick: RUNNING at progress 25
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(25, task1.getProgress());

        downloader.cancel(task1); // Cancel the first task
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress()); // Progress should be frozen

        downloader.tick(); // Third tick: no advancement of canceled task; second PENDING task starts
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        downloader.tick(); // Fourth tick: second task progresses
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(25, task2.getProgress());

        downloader.tick(); // Fifth tick: second task progresses
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(50, task2.getProgress());

        downloader.tick(); // Sixth tick: second task progresses
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(75, task2.getProgress());

        downloader.tick(); // Seventh tick: second task completes
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());
    }

    @Test
    public void testUrlValidationRules() {
        assertEquals(true, Main.isValidUrl("https://example.com"));
        assertEquals(true, Main.isValidUrl("http://host"));
        assertEquals(false, Main.isValidUrl("ftp://example.com"));
        assertEquals(false, Main.isValidUrl("https:///"));
        assertEquals(false, Main.isValidUrl("http:/"));
        assertEquals(false, Main.isValidUrl("justtext"));

        assertThrows(IllegalArgumentException.class, () -> downloader.enqueue(new Main.DownloadRequest("invalid_url", Main.Format.MP4, "output.mp4")));
        assertThrows(IllegalArgumentException.class, () -> downloader.enqueue(new Main.DownloadRequest("ftp://example.com", Main.Format.WEBM, "output.webm")));
        assertThrows(IllegalArgumentException.class, () -> downloader.enqueue(new Main.DownloadRequest("http://", Main.Format.MP4, "output.mp4")));
        assertThrows(IllegalArgumentException.class, () -> downloader.enqueue(new Main.DownloadRequest("justtext", Main.Format.WEBM, "output.webm")));
    }
}